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
public final class vpd implements e8 {
    public static final AccelerateInterpolator x = new AccelerateInterpolator();
    public static final DecelerateInterpolator y = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public if3 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public upd i;
    public upd j;
    public ab7 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public f6d s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final tpd u = new tpd(this, (byte) 0);
    public final tpd v = new tpd(this, (byte) 1);
    public final r39 w = new r39(this, (byte) 25);

    public vpd(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (!z) {
            this.g = decorView.findViewById(16908290);
        }
    }

    public final void a(boolean z) {
        d6d i;
        d6d d6dVar;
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
        WeakHashMap weakHashMap = m4d.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        if3 if3Var = this.e;
        if (isLaidOut) {
            if (z) {
                jic jicVar = (jic) if3Var;
                i = m4d.a(jicVar.a);
                i.a(0.0f);
                i.c(100L);
                i.d(new iic(jicVar, 4));
                d6dVar = this.f.i(0, 200L);
            } else {
                jic jicVar2 = (jic) if3Var;
                d6d a = m4d.a(jicVar2.a);
                a.a(1.0f);
                a.c(200L);
                a.d(new iic(jicVar2, 0));
                i = this.f.i(8, 100L);
                d6dVar = a;
            }
            f6d f6dVar = new f6d();
            ArrayList arrayList = (ArrayList) f6dVar.c;
            arrayList.add(i);
            View view = (View) i.a.get();
            if (view != null) {
                j = view.animate().getDuration();
            } else {
                j = 0;
            }
            View view2 = (View) d6dVar.a.get();
            if (view2 != null) {
                view2.animate().setStartDelay(j);
            }
            arrayList.add(d6dVar);
            f6dVar.b();
        } else if (z) {
            ((jic) if3Var).a.setVisibility(4);
            this.f.setVisibility(0);
        } else {
            ((jic) if3Var).a.setVisibility(0);
            this.f.setVisibility(8);
        }
    }

    public final void b(View view) {
        String str;
        if3 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(2131296413);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        View findViewById = view.findViewById(2131296305);
        if (findViewById instanceof if3) {
            wrapper = (if3) findViewById;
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
        if3 if3Var = this.e;
        if (if3Var != null && this.f != null && actionBarContainer != null) {
            Context context = ((jic) if3Var).a.getContext();
            this.a = context;
            if ((((jic) this.e).b & 4) != 0) {
                this.h = true;
            }
            int i = context.getApplicationInfo().targetSdkVersion;
            this.e.getClass();
            if (!context.getResources().getBoolean(2131034112)) {
                ((jic) this.e).getClass();
                this.d.setTabContainer(null);
            } else {
                this.d.setTabContainer(null);
                ((jic) this.e).getClass();
            }
            this.e.getClass();
            ((jic) this.e).a.setCollapsible(false);
            this.c.setHasNonEmbeddedTabs(false);
            TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, qj9.a, 2130968581, 0);
            if (obtainStyledAttributes.getBoolean(14, false)) {
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
                if (actionBarOverlayLayout2.n) {
                    this.t = true;
                    actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
                } else {
                    w5c.h("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                    return;
                }
            }
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
            if (dimensionPixelSize != 0) {
                ActionBarContainer actionBarContainer2 = this.d;
                WeakHashMap weakHashMap = m4d.a;
                e4d.h(actionBarContainer2, dimensionPixelSize);
            }
            obtainStyledAttributes.recycle();
            return;
        }
        w5c.h(vpd.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
    }

    public final void c(boolean z) {
        int i;
        if (!this.h) {
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            jic jicVar = (jic) this.e;
            int i2 = jicVar.b;
            this.h = true;
            jicVar.a((i & 4) | (i2 & (-5)));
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
        rob robVar = null;
        r39 r39Var = this.w;
        View view = this.g;
        if (z2) {
            if (!z4) {
                this.r = true;
                f6d f6dVar = this.s;
                if (f6dVar != null) {
                    f6dVar.a();
                }
                this.d.setVisibility(0);
                int i = this.n;
                tpd tpdVar = this.v;
                if (i == 0 && z) {
                    this.d.setTranslationY(0.0f);
                    float f = -this.d.getHeight();
                    if (z) {
                        this.d.getLocationInWindow(new int[]{0, 0});
                        f -= iArr2[1];
                    }
                    this.d.setTranslationY(f);
                    f6d f6dVar2 = new f6d();
                    ArrayList arrayList = (ArrayList) f6dVar2.c;
                    d6d a = m4d.a(this.d);
                    a.e(0.0f);
                    View view2 = (View) a.a.get();
                    if (view2 != null) {
                        if (r39Var != null) {
                            robVar = new rob(r39Var, view2, (byte) 2);
                        }
                        view2.animate().setUpdateListener(robVar);
                    }
                    if (!f6dVar2.b) {
                        arrayList.add(a);
                    }
                    if (this.o && view != null) {
                        view.setTranslationY(f);
                        d6d a2 = m4d.a(view);
                        a2.e(0.0f);
                        if (!f6dVar2.b) {
                            arrayList.add(a2);
                        }
                    }
                    boolean z5 = f6dVar2.b;
                    if (!z5) {
                        f6dVar2.d = y;
                    }
                    if (!z5) {
                        f6dVar2.a = 250L;
                    }
                    if (!z5) {
                        f6dVar2.e = tpdVar;
                    }
                    this.s = f6dVar2;
                    f6dVar2.b();
                } else {
                    this.d.setAlpha(1.0f);
                    this.d.setTranslationY(0.0f);
                    if (this.o && view != null) {
                        view.setTranslationY(0.0f);
                    }
                    tpdVar.c();
                }
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = m4d.a;
                    c4d.c(actionBarOverlayLayout);
                }
            }
        } else if (z4) {
            this.r = false;
            f6d f6dVar3 = this.s;
            if (f6dVar3 != null) {
                f6dVar3.a();
            }
            int i2 = this.n;
            tpd tpdVar2 = this.u;
            if (i2 == 0 && z) {
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                f6d f6dVar4 = new f6d();
                ArrayList arrayList2 = (ArrayList) f6dVar4.c;
                float f2 = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f2 -= iArr[1];
                }
                d6d a3 = m4d.a(this.d);
                a3.e(f2);
                View view3 = (View) a3.a.get();
                if (view3 != null) {
                    if (r39Var != null) {
                        robVar = new rob(r39Var, view3, (byte) 2);
                    }
                    view3.animate().setUpdateListener(robVar);
                }
                if (!f6dVar4.b) {
                    arrayList2.add(a3);
                }
                if (this.o && view != null) {
                    d6d a4 = m4d.a(view);
                    a4.e(f2);
                    if (!f6dVar4.b) {
                        arrayList2.add(a4);
                    }
                }
                boolean z6 = f6dVar4.b;
                if (!z6) {
                    f6dVar4.d = x;
                }
                if (!z6) {
                    f6dVar4.a = 250L;
                }
                if (!z6) {
                    f6dVar4.e = tpdVar2;
                }
                this.s = f6dVar4;
                f6dVar4.b();
                return;
            }
            tpdVar2.c();
        }
    }

    public vpd(er erVar) {
        b(erVar.getWindow().getDecorView());
    }
}
