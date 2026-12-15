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
public final class tcd implements e8 {
    public static final AccelerateInterpolator x = new AccelerateInterpolator();
    public static final DecelerateInterpolator y = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public uc3 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public scd i;
    public scd j;
    public vj2 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public ltc s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final rcd u = new rcd(this, (byte) 0);
    public final rcd v = new rcd(this, (byte) 1);
    public final lx8 w = new lx8(this, (byte) 28);

    public tcd(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (!z) {
            this.g = decorView.findViewById(16908290);
        }
    }

    public final void a(boolean z) {
        jtc i;
        jtc jtcVar;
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
        WeakHashMap weakHashMap = trc.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        uc3 uc3Var = this.e;
        if (isLaidOut) {
            if (z) {
                u7c u7cVar = (u7c) uc3Var;
                i = trc.a(u7cVar.a);
                i.a(0.0f);
                i.c(100L);
                i.d(new t7c(u7cVar, 4));
                jtcVar = this.f.i(0, 200L);
            } else {
                u7c u7cVar2 = (u7c) uc3Var;
                jtc a = trc.a(u7cVar2.a);
                a.a(1.0f);
                a.c(200L);
                a.d(new t7c(u7cVar2, 0));
                i = this.f.i(8, 100L);
                jtcVar = a;
            }
            ltc ltcVar = new ltc();
            ArrayList arrayList = (ArrayList) ltcVar.c;
            arrayList.add(i);
            View view = (View) i.a.get();
            if (view != null) {
                j = view.animate().getDuration();
            } else {
                j = 0;
            }
            View view2 = (View) jtcVar.a.get();
            if (view2 != null) {
                view2.animate().setStartDelay(j);
            }
            arrayList.add(jtcVar);
            ltcVar.b();
        } else if (z) {
            ((u7c) uc3Var).a.setVisibility(4);
            this.f.setVisibility(0);
        } else {
            ((u7c) uc3Var).a.setVisibility(0);
            this.f.setVisibility(8);
        }
    }

    public final void b(View view) {
        String str;
        uc3 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(2131296413);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        View findViewById = view.findViewById(2131296305);
        if (findViewById instanceof uc3) {
            wrapper = (uc3) findViewById;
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
        uc3 uc3Var = this.e;
        if (uc3Var != null && this.f != null && actionBarContainer != null) {
            Context context = ((u7c) uc3Var).a.getContext();
            this.a = context;
            if ((((u7c) this.e).b & 4) != 0) {
                this.h = true;
            }
            int i = context.getApplicationInfo().targetSdkVersion;
            this.e.getClass();
            if (!context.getResources().getBoolean(2131034112)) {
                ((u7c) this.e).getClass();
                this.d.setTabContainer(null);
            } else {
                this.d.setTabContainer(null);
                ((u7c) this.e).getClass();
            }
            this.e.getClass();
            ((u7c) this.e).a.setCollapsible(false);
            this.c.setHasNonEmbeddedTabs(false);
            TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, za9.a, 2130968581, 0);
            if (obtainStyledAttributes.getBoolean(14, false)) {
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
                if (actionBarOverlayLayout2.n) {
                    this.t = true;
                    actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
                } else {
                    trb.b("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                    return;
                }
            }
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
            if (dimensionPixelSize != 0) {
                ActionBarContainer actionBarContainer2 = this.d;
                WeakHashMap weakHashMap = trc.a;
                lrc.h(actionBarContainer2, dimensionPixelSize);
            }
            obtainStyledAttributes.recycle();
            return;
        }
        trb.b(tcd.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
    }

    public final void c(boolean z) {
        int i;
        if (!this.h) {
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            u7c u7cVar = (u7c) this.e;
            int i2 = u7cVar.b;
            this.h = true;
            u7cVar.a((i & 4) | (i2 & (-5)));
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
        afb afbVar = null;
        lx8 lx8Var = this.w;
        View view = this.g;
        if (z2) {
            if (!z4) {
                this.r = true;
                ltc ltcVar = this.s;
                if (ltcVar != null) {
                    ltcVar.a();
                }
                this.d.setVisibility(0);
                int i = this.n;
                rcd rcdVar = this.v;
                if (i == 0 && z) {
                    this.d.setTranslationY(0.0f);
                    float f = -this.d.getHeight();
                    if (z) {
                        this.d.getLocationInWindow(new int[]{0, 0});
                        f -= iArr2[1];
                    }
                    this.d.setTranslationY(f);
                    ltc ltcVar2 = new ltc();
                    ArrayList arrayList = (ArrayList) ltcVar2.c;
                    jtc a = trc.a(this.d);
                    a.e(0.0f);
                    View view2 = (View) a.a.get();
                    if (view2 != null) {
                        if (lx8Var != null) {
                            afbVar = new afb(lx8Var, view2, (byte) 2);
                        }
                        view2.animate().setUpdateListener(afbVar);
                    }
                    if (!ltcVar2.b) {
                        arrayList.add(a);
                    }
                    if (this.o && view != null) {
                        view.setTranslationY(f);
                        jtc a2 = trc.a(view);
                        a2.e(0.0f);
                        if (!ltcVar2.b) {
                            arrayList.add(a2);
                        }
                    }
                    boolean z5 = ltcVar2.b;
                    if (!z5) {
                        ltcVar2.d = y;
                    }
                    if (!z5) {
                        ltcVar2.a = 250L;
                    }
                    if (!z5) {
                        ltcVar2.e = rcdVar;
                    }
                    this.s = ltcVar2;
                    ltcVar2.b();
                } else {
                    this.d.setAlpha(1.0f);
                    this.d.setTranslationY(0.0f);
                    if (this.o && view != null) {
                        view.setTranslationY(0.0f);
                    }
                    rcdVar.c();
                }
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = trc.a;
                    jrc.c(actionBarOverlayLayout);
                }
            }
        } else if (z4) {
            this.r = false;
            ltc ltcVar3 = this.s;
            if (ltcVar3 != null) {
                ltcVar3.a();
            }
            int i2 = this.n;
            rcd rcdVar2 = this.u;
            if (i2 == 0 && z) {
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                ltc ltcVar4 = new ltc();
                ArrayList arrayList2 = (ArrayList) ltcVar4.c;
                float f2 = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f2 -= iArr[1];
                }
                jtc a3 = trc.a(this.d);
                a3.e(f2);
                View view3 = (View) a3.a.get();
                if (view3 != null) {
                    if (lx8Var != null) {
                        afbVar = new afb(lx8Var, view3, (byte) 2);
                    }
                    view3.animate().setUpdateListener(afbVar);
                }
                if (!ltcVar4.b) {
                    arrayList2.add(a3);
                }
                if (this.o && view != null) {
                    jtc a4 = trc.a(view);
                    a4.e(f2);
                    if (!ltcVar4.b) {
                        arrayList2.add(a4);
                    }
                }
                boolean z6 = ltcVar4.b;
                if (!z6) {
                    ltcVar4.d = x;
                }
                if (!z6) {
                    ltcVar4.a = 250L;
                }
                if (!z6) {
                    ltcVar4.e = rcdVar2;
                }
                this.s = ltcVar4;
                ltcVar4.b();
                return;
            }
            rcdVar2.c();
        }
    }

    public tcd(dq dqVar) {
        b(dqVar.getWindow().getDecorView());
    }
}
