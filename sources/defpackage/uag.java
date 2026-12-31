package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;
public final class uag implements e8 {
    public static final AccelerateInterpolator x = new AccelerateInterpolator();
    public static final DecelerateInterpolator y = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public pa3 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public tag i;
    public tag j;
    public e17 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public asf s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final sag u = new sag(this, (byte) 0);
    public final sag v = new sag(this, (byte) 1);
    public final m59 w = new m59(this, (byte) 26);

    public uag(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (!z) {
            this.g = decorView.findViewById(16908290);
        }
    }

    public final void a(boolean z) {
        yrf i;
        yrf yrfVar;
        long j;
        boolean z2 = this.q;
        if (z) {
            if (!z2) {
                this.q = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                d(false);
            }
        } else if (z2) {
            this.q = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            d(false);
        }
        ActionBarContainer actionBarContainer = this.d;
        WeakHashMap weakHashMap = fqf.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        pa3 pa3Var = this.e;
        if (isLaidOut) {
            if (z) {
                j4f j4fVar = (j4f) pa3Var;
                i = fqf.a(j4fVar.a);
                i.a(0.0f);
                i.c(100L);
                i.d(new i4f(j4fVar, 4));
                yrfVar = this.f.i(0, 200L);
            } else {
                j4f j4fVar2 = (j4f) pa3Var;
                yrf a = fqf.a(j4fVar2.a);
                a.a(1.0f);
                a.c(200L);
                a.d(new i4f(j4fVar2, 0));
                i = this.f.i(8, 100L);
                yrfVar = a;
            }
            asf asfVar = new asf();
            ArrayList arrayList = (ArrayList) asfVar.c;
            arrayList.add(i);
            View view = (View) i.a.get();
            if (view != null) {
                j = view.animate().getDuration();
            } else {
                j = 0;
            }
            View view2 = (View) yrfVar.a.get();
            if (view2 != null) {
                view2.animate().setStartDelay(j);
            }
            arrayList.add(yrfVar);
            asfVar.b();
        } else if (z) {
            ((j4f) pa3Var).a.setVisibility(4);
            this.f.setVisibility(0);
        } else {
            ((j4f) pa3Var).a.setVisibility(0);
            this.f.setVisibility(8);
        }
    }

    public final void b(View view) {
        String str;
        pa3 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(2131296413);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        View findViewById = view.findViewById(2131296305);
        if (findViewById instanceof pa3) {
            wrapper = (pa3) findViewById;
        } else if (findViewById instanceof Toolbar) {
            wrapper = ((Toolbar) findViewById).getWrapper();
        } else {
            if (findViewById != null) {
                str = findViewById.getClass().getSimpleName();
            } else {
                str = "null";
            }
            throw new IllegalStateException("Can't make a decor toolbar out of ".concat(str));
        }
        this.e = wrapper;
        this.f = (ActionBarContextView) view.findViewById(2131296313);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(2131296307);
        this.d = actionBarContainer;
        pa3 pa3Var = this.e;
        if (pa3Var != null && this.f != null && actionBarContainer != null) {
            Context context = ((j4f) pa3Var).a.getContext();
            this.a = context;
            if ((((j4f) this.e).b & 4) != 0) {
                this.h = true;
            }
            int i = context.getApplicationInfo().targetSdkVersion;
            this.e.getClass();
            if (!context.getResources().getBoolean(2131034112)) {
                ((j4f) this.e).getClass();
                this.d.setTabContainer(null);
            } else {
                this.d.setTabContainer(null);
                ((j4f) this.e).getClass();
            }
            this.e.getClass();
            ((j4f) this.e).a.setCollapsible(false);
            this.c.setHasNonEmbeddedTabs(false);
            TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, v69.a, 2130968581, 0);
            if (obtainStyledAttributes.getBoolean(14, false)) {
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
                if (actionBarOverlayLayout2.n) {
                    this.t = true;
                    actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
                } else {
                    une.b("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                    return;
                }
            }
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
            if (dimensionPixelSize != 0) {
                ActionBarContainer actionBarContainer2 = this.d;
                WeakHashMap weakHashMap = fqf.a;
                xpf.h(actionBarContainer2, dimensionPixelSize);
            }
            obtainStyledAttributes.recycle();
            return;
        }
        une.b(uag.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
    }

    public final void c(boolean z) {
        int i;
        if (!this.h) {
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            j4f j4fVar = (j4f) this.e;
            int i2 = j4fVar.b;
            this.h = true;
            j4fVar.a((i & 4) | (i2 & (-5)));
        }
    }

    public final void d(boolean z) {
        boolean z2;
        int[] iArr;
        int[] iArr2;
        boolean z3 = this.p;
        if (!this.q && z3) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean z4 = this.r;
        r7b r7bVar = null;
        m59 m59Var = this.w;
        View view = this.g;
        if (z2) {
            if (!z4) {
                this.r = true;
                asf asfVar = this.s;
                if (asfVar != null) {
                    asfVar.a();
                }
                this.d.setVisibility(0);
                int i = this.n;
                sag sagVar = this.v;
                if (i == 0 && z) {
                    this.d.setTranslationY(0.0f);
                    float f = -this.d.getHeight();
                    if (z) {
                        this.d.getLocationInWindow(new int[]{0, 0});
                        f -= iArr2[1];
                    }
                    this.d.setTranslationY(f);
                    asf asfVar2 = new asf();
                    ArrayList arrayList = (ArrayList) asfVar2.c;
                    yrf a = fqf.a(this.d);
                    a.e(0.0f);
                    View view2 = (View) a.a.get();
                    if (view2 != null) {
                        if (m59Var != null) {
                            r7bVar = new r7b(m59Var, view2, (byte) 2);
                        }
                        view2.animate().setUpdateListener(r7bVar);
                    }
                    if (!asfVar2.b) {
                        arrayList.add(a);
                    }
                    if (this.o && view != null) {
                        view.setTranslationY(f);
                        yrf a2 = fqf.a(view);
                        a2.e(0.0f);
                        if (!asfVar2.b) {
                            arrayList.add(a2);
                        }
                    }
                    boolean z5 = asfVar2.b;
                    if (!z5) {
                        asfVar2.d = y;
                    }
                    if (!z5) {
                        asfVar2.a = 250L;
                    }
                    if (!z5) {
                        asfVar2.e = sagVar;
                    }
                    this.s = asfVar2;
                    asfVar2.b();
                } else {
                    this.d.setAlpha(1.0f);
                    this.d.setTranslationY(0.0f);
                    if (this.o && view != null) {
                        view.setTranslationY(0.0f);
                    }
                    sagVar.c();
                }
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = fqf.a;
                    vpf.c(actionBarOverlayLayout);
                }
            }
        } else if (z4) {
            this.r = false;
            asf asfVar3 = this.s;
            if (asfVar3 != null) {
                asfVar3.a();
            }
            int i2 = this.n;
            sag sagVar2 = this.u;
            if (i2 == 0 && z) {
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                asf asfVar4 = new asf();
                ArrayList arrayList2 = (ArrayList) asfVar4.c;
                float f2 = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f2 -= iArr[1];
                }
                yrf a3 = fqf.a(this.d);
                a3.e(f2);
                View view3 = (View) a3.a.get();
                if (view3 != null) {
                    if (m59Var != null) {
                        r7bVar = new r7b(m59Var, view3, (byte) 2);
                    }
                    view3.animate().setUpdateListener(r7bVar);
                }
                if (!asfVar4.b) {
                    arrayList2.add(a3);
                }
                if (this.o && view != null) {
                    yrf a4 = fqf.a(view);
                    a4.e(f2);
                    if (!asfVar4.b) {
                        arrayList2.add(a4);
                    }
                }
                boolean z6 = asfVar4.b;
                if (!z6) {
                    asfVar4.d = x;
                }
                if (!z6) {
                    asfVar4.a = 250L;
                }
                if (!z6) {
                    asfVar4.e = sagVar2;
                }
                this.s = asfVar4;
                asfVar4.b();
                return;
            }
            sagVar2.c();
        }
    }

    public uag(rq rqVar) {
        b(rqVar.getWindow().getDecorView());
    }
}
