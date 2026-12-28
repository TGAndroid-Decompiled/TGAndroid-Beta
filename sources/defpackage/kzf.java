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
public final class kzf implements c8 {
    public static final AccelerateInterpolator x = new AccelerateInterpolator();
    public static final DecelerateInterpolator y = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public dc3 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public jzf i;
    public jzf j;
    public v37 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public zff s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final izf u = new izf(this, (byte) 0);
    public final izf v = new izf(this, (byte) 1);
    public final afe w = new afe(this, (byte) 7);

    public kzf(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (!z) {
            this.g = decorView.findViewById(16908290);
        }
    }

    public final void a(boolean z) {
        xff i;
        xff xffVar;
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
        WeakHashMap weakHashMap = fef.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        dc3 dc3Var = this.e;
        if (isLaidOut) {
            if (z) {
                mse mseVar = (mse) dc3Var;
                i = fef.a(mseVar.a);
                i.a(0.0f);
                i.c(100L);
                i.d(new lse(mseVar, 4));
                xffVar = this.f.i(0, 200L);
            } else {
                mse mseVar2 = (mse) dc3Var;
                xff a = fef.a(mseVar2.a);
                a.a(1.0f);
                a.c(200L);
                a.d(new lse(mseVar2, 0));
                i = this.f.i(8, 100L);
                xffVar = a;
            }
            zff zffVar = new zff();
            ArrayList arrayList = (ArrayList) zffVar.c;
            arrayList.add(i);
            View view = (View) i.a.get();
            if (view != null) {
                j = view.animate().getDuration();
            } else {
                j = 0;
            }
            View view2 = (View) xffVar.a.get();
            if (view2 != null) {
                view2.animate().setStartDelay(j);
            }
            arrayList.add(xffVar);
            zffVar.b();
        } else if (z) {
            ((mse) dc3Var).a.setVisibility(4);
            this.f.setVisibility(0);
        } else {
            ((mse) dc3Var).a.setVisibility(0);
            this.f.setVisibility(8);
        }
    }

    public final void b(View view) {
        String str;
        dc3 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(2131296413);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        View findViewById = view.findViewById(2131296305);
        if (findViewById instanceof dc3) {
            wrapper = (dc3) findViewById;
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
        dc3 dc3Var = this.e;
        if (dc3Var != null && this.f != null && actionBarContainer != null) {
            Context context = ((mse) dc3Var).a.getContext();
            this.a = context;
            if ((((mse) this.e).b & 4) != 0) {
                this.h = true;
            }
            int i = context.getApplicationInfo().targetSdkVersion;
            this.e.getClass();
            if (!context.getResources().getBoolean(2131034112)) {
                ((mse) this.e).getClass();
                this.d.setTabContainer(null);
            } else {
                this.d.setTabContainer(null);
                ((mse) this.e).getClass();
            }
            this.e.getClass();
            ((mse) this.e).a.setCollapsible(false);
            this.c.setHasNonEmbeddedTabs(false);
            TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, ka9.a, 2130968581, 0);
            if (obtainStyledAttributes.getBoolean(14, false)) {
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
                if (actionBarOverlayLayout2.n) {
                    this.t = true;
                    actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
                } else {
                    vce.b("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                    return;
                }
            }
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
            if (dimensionPixelSize != 0) {
                ActionBarContainer actionBarContainer2 = this.d;
                WeakHashMap weakHashMap = fef.a;
                xdf.h(actionBarContainer2, dimensionPixelSize);
            }
            obtainStyledAttributes.recycle();
            return;
        }
        vce.b(kzf.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
    }

    public final void c(boolean z) {
        int i;
        if (!this.h) {
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            mse mseVar = (mse) this.e;
            int i2 = mseVar.b;
            this.h = true;
            mseVar.a((i & 4) | (i2 & (-5)));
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
        bdb bdbVar = null;
        afe afeVar = this.w;
        View view = this.g;
        if (z2) {
            if (!z4) {
                this.r = true;
                zff zffVar = this.s;
                if (zffVar != null) {
                    zffVar.a();
                }
                this.d.setVisibility(0);
                int i = this.n;
                izf izfVar = this.v;
                if (i == 0 && z) {
                    this.d.setTranslationY(0.0f);
                    float f = -this.d.getHeight();
                    if (z) {
                        this.d.getLocationInWindow(new int[]{0, 0});
                        f -= iArr2[1];
                    }
                    this.d.setTranslationY(f);
                    zff zffVar2 = new zff();
                    ArrayList arrayList = (ArrayList) zffVar2.c;
                    xff a = fef.a(this.d);
                    a.e(0.0f);
                    View view2 = (View) a.a.get();
                    if (view2 != null) {
                        if (afeVar != null) {
                            bdbVar = new bdb(afeVar, view2, (byte) 2);
                        }
                        view2.animate().setUpdateListener(bdbVar);
                    }
                    if (!zffVar2.b) {
                        arrayList.add(a);
                    }
                    if (this.o && view != null) {
                        view.setTranslationY(f);
                        xff a2 = fef.a(view);
                        a2.e(0.0f);
                        if (!zffVar2.b) {
                            arrayList.add(a2);
                        }
                    }
                    boolean z5 = zffVar2.b;
                    if (!z5) {
                        zffVar2.d = y;
                    }
                    if (!z5) {
                        zffVar2.a = 250L;
                    }
                    if (!z5) {
                        zffVar2.e = izfVar;
                    }
                    this.s = zffVar2;
                    zffVar2.b();
                } else {
                    this.d.setAlpha(1.0f);
                    this.d.setTranslationY(0.0f);
                    if (this.o && view != null) {
                        view.setTranslationY(0.0f);
                    }
                    izfVar.c();
                }
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = fef.a;
                    vdf.c(actionBarOverlayLayout);
                }
            }
        } else if (z4) {
            this.r = false;
            zff zffVar3 = this.s;
            if (zffVar3 != null) {
                zffVar3.a();
            }
            int i2 = this.n;
            izf izfVar2 = this.u;
            if (i2 == 0 && z) {
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                zff zffVar4 = new zff();
                ArrayList arrayList2 = (ArrayList) zffVar4.c;
                float f2 = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f2 -= iArr[1];
                }
                xff a3 = fef.a(this.d);
                a3.e(f2);
                View view3 = (View) a3.a.get();
                if (view3 != null) {
                    if (afeVar != null) {
                        bdbVar = new bdb(afeVar, view3, (byte) 2);
                    }
                    view3.animate().setUpdateListener(bdbVar);
                }
                if (!zffVar4.b) {
                    arrayList2.add(a3);
                }
                if (this.o && view != null) {
                    xff a4 = fef.a(view);
                    a4.e(f2);
                    if (!zffVar4.b) {
                        arrayList2.add(a4);
                    }
                }
                boolean z6 = zffVar4.b;
                if (!z6) {
                    zffVar4.d = x;
                }
                if (!z6) {
                    zffVar4.a = 250L;
                }
                if (!z6) {
                    zffVar4.e = izfVar2;
                }
                this.s = zffVar4;
                zffVar4.b();
                return;
            }
            izfVar2.c();
        }
    }

    public kzf(pq pqVar) {
        b(pqVar.getWindow().getDecorView());
    }
}
