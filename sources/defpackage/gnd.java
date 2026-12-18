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
public final class gnd implements e8 {
    public static final AccelerateInterpolator x = new AccelerateInterpolator();
    public static final DecelerateInterpolator y = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public ee3 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public fnd i;
    public fnd j;
    public yk2 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public v3d s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final end u = new end(this, (byte) 0);
    public final end v = new end(this, (byte) 1);
    public final d99 w = new d99(this, (byte) 21);

    public gnd(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (!z) {
            this.g = decorView.findViewById(16908290);
        }
    }

    public final void a(boolean z) {
        t3d i;
        t3d t3dVar;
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
        WeakHashMap weakHashMap = c2d.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        ee3 ee3Var = this.e;
        if (isLaidOut) {
            if (z) {
                dgc dgcVar = (dgc) ee3Var;
                i = c2d.a(dgcVar.a);
                i.a(0.0f);
                i.c(100L);
                i.d(new cgc(dgcVar, 4));
                t3dVar = this.f.i(0, 200L);
            } else {
                dgc dgcVar2 = (dgc) ee3Var;
                t3d a = c2d.a(dgcVar2.a);
                a.a(1.0f);
                a.c(200L);
                a.d(new cgc(dgcVar2, 0));
                i = this.f.i(8, 100L);
                t3dVar = a;
            }
            v3d v3dVar = new v3d();
            ArrayList arrayList = (ArrayList) v3dVar.c;
            arrayList.add(i);
            View view = (View) i.a.get();
            if (view != null) {
                j = view.animate().getDuration();
            } else {
                j = 0;
            }
            View view2 = (View) t3dVar.a.get();
            if (view2 != null) {
                view2.animate().setStartDelay(j);
            }
            arrayList.add(t3dVar);
            v3dVar.b();
        } else if (z) {
            ((dgc) ee3Var).a.setVisibility(4);
            this.f.setVisibility(0);
        } else {
            ((dgc) ee3Var).a.setVisibility(0);
            this.f.setVisibility(8);
        }
    }

    public final void b(View view) {
        String str;
        ee3 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(2131296413);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        View findViewById = view.findViewById(2131296305);
        if (findViewById instanceof ee3) {
            wrapper = (ee3) findViewById;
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
        ee3 ee3Var = this.e;
        if (ee3Var != null && this.f != null && actionBarContainer != null) {
            Context context = ((dgc) ee3Var).a.getContext();
            this.a = context;
            if ((((dgc) this.e).b & 4) != 0) {
                this.h = true;
            }
            int i = context.getApplicationInfo().targetSdkVersion;
            this.e.getClass();
            if (!context.getResources().getBoolean(2131034112)) {
                ((dgc) this.e).getClass();
                this.d.setTabContainer(null);
            } else {
                this.d.setTabContainer(null);
                ((dgc) this.e).getClass();
            }
            this.e.getClass();
            ((dgc) this.e).a.setCollapsible(false);
            this.c.setHasNonEmbeddedTabs(false);
            TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, wh9.a, 2130968581, 0);
            if (obtainStyledAttributes.getBoolean(14, false)) {
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
                if (actionBarOverlayLayout2.n) {
                    this.t = true;
                    actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
                } else {
                    wzb.b("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                    return;
                }
            }
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
            if (dimensionPixelSize != 0) {
                ActionBarContainer actionBarContainer2 = this.d;
                WeakHashMap weakHashMap = c2d.a;
                u1d.h(actionBarContainer2, dimensionPixelSize);
            }
            obtainStyledAttributes.recycle();
            return;
        }
        wzb.b(gnd.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
    }

    public final void c(boolean z) {
        int i;
        if (!this.h) {
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            dgc dgcVar = (dgc) this.e;
            int i2 = dgcVar.b;
            this.h = true;
            dgcVar.a((i & 4) | (i2 & (-5)));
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
        umb umbVar = null;
        d99 d99Var = this.w;
        View view = this.g;
        if (z2) {
            if (!z4) {
                this.r = true;
                v3d v3dVar = this.s;
                if (v3dVar != null) {
                    v3dVar.a();
                }
                this.d.setVisibility(0);
                int i = this.n;
                end endVar = this.v;
                if (i == 0 && z) {
                    this.d.setTranslationY(0.0f);
                    float f = -this.d.getHeight();
                    if (z) {
                        this.d.getLocationInWindow(new int[]{0, 0});
                        f -= iArr2[1];
                    }
                    this.d.setTranslationY(f);
                    v3d v3dVar2 = new v3d();
                    ArrayList arrayList = (ArrayList) v3dVar2.c;
                    t3d a = c2d.a(this.d);
                    a.e(0.0f);
                    View view2 = (View) a.a.get();
                    if (view2 != null) {
                        if (d99Var != null) {
                            umbVar = new umb(d99Var, view2, (byte) 2);
                        }
                        view2.animate().setUpdateListener(umbVar);
                    }
                    if (!v3dVar2.b) {
                        arrayList.add(a);
                    }
                    if (this.o && view != null) {
                        view.setTranslationY(f);
                        t3d a2 = c2d.a(view);
                        a2.e(0.0f);
                        if (!v3dVar2.b) {
                            arrayList.add(a2);
                        }
                    }
                    boolean z5 = v3dVar2.b;
                    if (!z5) {
                        v3dVar2.d = y;
                    }
                    if (!z5) {
                        v3dVar2.a = 250L;
                    }
                    if (!z5) {
                        v3dVar2.e = endVar;
                    }
                    this.s = v3dVar2;
                    v3dVar2.b();
                } else {
                    this.d.setAlpha(1.0f);
                    this.d.setTranslationY(0.0f);
                    if (this.o && view != null) {
                        view.setTranslationY(0.0f);
                    }
                    endVar.c();
                }
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = c2d.a;
                    s1d.c(actionBarOverlayLayout);
                }
            }
        } else if (z4) {
            this.r = false;
            v3d v3dVar3 = this.s;
            if (v3dVar3 != null) {
                v3dVar3.a();
            }
            int i2 = this.n;
            end endVar2 = this.u;
            if (i2 == 0 && z) {
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                v3d v3dVar4 = new v3d();
                ArrayList arrayList2 = (ArrayList) v3dVar4.c;
                float f2 = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f2 -= iArr[1];
                }
                t3d a3 = c2d.a(this.d);
                a3.e(f2);
                View view3 = (View) a3.a.get();
                if (view3 != null) {
                    if (d99Var != null) {
                        umbVar = new umb(d99Var, view3, (byte) 2);
                    }
                    view3.animate().setUpdateListener(umbVar);
                }
                if (!v3dVar4.b) {
                    arrayList2.add(a3);
                }
                if (this.o && view != null) {
                    t3d a4 = c2d.a(view);
                    a4.e(f2);
                    if (!v3dVar4.b) {
                        arrayList2.add(a4);
                    }
                }
                boolean z6 = v3dVar4.b;
                if (!z6) {
                    v3dVar4.d = x;
                }
                if (!z6) {
                    v3dVar4.a = 250L;
                }
                if (!z6) {
                    v3dVar4.e = endVar2;
                }
                this.s = v3dVar4;
                v3dVar4.b();
                return;
            }
            endVar2.c();
        }
    }

    public gnd(eq eqVar) {
        b(eqVar.getWindow().getDecorView());
    }
}
