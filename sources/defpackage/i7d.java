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
public final class i7d implements c8 {
    public static final AccelerateInterpolator x = new AccelerateInterpolator();
    public static final DecelerateInterpolator y = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public fb3 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public h7d i;
    public h7d j;
    public ni2 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public eoc s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final g7d u = new g7d(this, (byte) 0);
    public final g7d v = new g7d(this, (byte) 1);
    public final wm8 w = new wm8(this, (byte) 26);

    public i7d(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (!z) {
            this.g = decorView.findViewById(16908290);
        }
    }

    public final void a(boolean z) {
        coc i;
        coc cocVar;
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
        WeakHashMap weakHashMap = lmc.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        fb3 fb3Var = this.e;
        if (isLaidOut) {
            if (z) {
                o2c o2cVar = (o2c) fb3Var;
                i = lmc.a(o2cVar.a);
                i.a(0.0f);
                i.c(100L);
                i.d(new n2c(o2cVar, 4));
                cocVar = this.f.i(0, 200L);
            } else {
                o2c o2cVar2 = (o2c) fb3Var;
                coc a = lmc.a(o2cVar2.a);
                a.a(1.0f);
                a.c(200L);
                a.d(new n2c(o2cVar2, 0));
                i = this.f.i(8, 100L);
                cocVar = a;
            }
            eoc eocVar = new eoc();
            ArrayList arrayList = (ArrayList) eocVar.c;
            arrayList.add(i);
            View view = (View) i.a.get();
            if (view != null) {
                j = view.animate().getDuration();
            } else {
                j = 0;
            }
            View view2 = (View) cocVar.a.get();
            if (view2 != null) {
                view2.animate().setStartDelay(j);
            }
            arrayList.add(cocVar);
            eocVar.b();
        } else if (z) {
            ((o2c) fb3Var).a.setVisibility(4);
            this.f.setVisibility(0);
        } else {
            ((o2c) fb3Var).a.setVisibility(0);
            this.f.setVisibility(8);
        }
    }

    public final void b(View view) {
        String str;
        fb3 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(2131296413);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        View findViewById = view.findViewById(2131296305);
        if (findViewById instanceof fb3) {
            wrapper = (fb3) findViewById;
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
        fb3 fb3Var = this.e;
        if (fb3Var != null && this.f != null && actionBarContainer != null) {
            Context context = ((o2c) fb3Var).a.getContext();
            this.a = context;
            if ((((o2c) this.e).b & 4) != 0) {
                this.h = true;
            }
            int i = context.getApplicationInfo().targetSdkVersion;
            this.e.getClass();
            if (!context.getResources().getBoolean(2131034112)) {
                ((o2c) this.e).getClass();
                this.d.setTabContainer(null);
            } else {
                this.d.setTabContainer(null);
                ((o2c) this.e).getClass();
            }
            this.e.getClass();
            ((o2c) this.e).a.setCollapsible(false);
            this.c.setHasNonEmbeddedTabs(false);
            TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, m69.a, 2130968581, 0);
            if (obtainStyledAttributes.getBoolean(14, false)) {
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
                if (actionBarOverlayLayout2.n) {
                    this.t = true;
                    actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
                } else {
                    qmb.g("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                    return;
                }
            }
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
            if (dimensionPixelSize != 0) {
                ActionBarContainer actionBarContainer2 = this.d;
                WeakHashMap weakHashMap = lmc.a;
                dmc.h(actionBarContainer2, dimensionPixelSize);
            }
            obtainStyledAttributes.recycle();
            return;
        }
        qmb.g(i7d.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
    }

    public final void c(boolean z) {
        int i;
        if (!this.h) {
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            o2c o2cVar = (o2c) this.e;
            int i2 = o2cVar.b;
            this.h = true;
            o2cVar.a((i & 4) | (i2 & (-5)));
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
        boc bocVar = null;
        wm8 wm8Var = this.w;
        View view = this.g;
        if (z2) {
            if (!z4) {
                this.r = true;
                eoc eocVar = this.s;
                if (eocVar != null) {
                    eocVar.a();
                }
                this.d.setVisibility(0);
                int i = this.n;
                g7d g7dVar = this.v;
                if (i == 0 && z) {
                    this.d.setTranslationY(0.0f);
                    float f = -this.d.getHeight();
                    if (z) {
                        this.d.getLocationInWindow(new int[]{0, 0});
                        f -= iArr2[1];
                    }
                    this.d.setTranslationY(f);
                    eoc eocVar2 = new eoc();
                    ArrayList arrayList = (ArrayList) eocVar2.c;
                    coc a = lmc.a(this.d);
                    a.e(0.0f);
                    View view2 = (View) a.a.get();
                    if (view2 != null) {
                        if (wm8Var != null) {
                            bocVar = new boc(wm8Var, view2, (byte) 0);
                        }
                        view2.animate().setUpdateListener(bocVar);
                    }
                    if (!eocVar2.b) {
                        arrayList.add(a);
                    }
                    if (this.o && view != null) {
                        view.setTranslationY(f);
                        coc a2 = lmc.a(view);
                        a2.e(0.0f);
                        if (!eocVar2.b) {
                            arrayList.add(a2);
                        }
                    }
                    boolean z5 = eocVar2.b;
                    if (!z5) {
                        eocVar2.d = y;
                    }
                    if (!z5) {
                        eocVar2.a = 250L;
                    }
                    if (!z5) {
                        eocVar2.e = g7dVar;
                    }
                    this.s = eocVar2;
                    eocVar2.b();
                } else {
                    this.d.setAlpha(1.0f);
                    this.d.setTranslationY(0.0f);
                    if (this.o && view != null) {
                        view.setTranslationY(0.0f);
                    }
                    g7dVar.c();
                }
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = lmc.a;
                    bmc.c(actionBarOverlayLayout);
                }
            }
        } else if (z4) {
            this.r = false;
            eoc eocVar3 = this.s;
            if (eocVar3 != null) {
                eocVar3.a();
            }
            int i2 = this.n;
            g7d g7dVar2 = this.u;
            if (i2 == 0 && z) {
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                eoc eocVar4 = new eoc();
                ArrayList arrayList2 = (ArrayList) eocVar4.c;
                float f2 = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f2 -= iArr[1];
                }
                coc a3 = lmc.a(this.d);
                a3.e(f2);
                View view3 = (View) a3.a.get();
                if (view3 != null) {
                    if (wm8Var != null) {
                        bocVar = new boc(wm8Var, view3, (byte) 0);
                    }
                    view3.animate().setUpdateListener(bocVar);
                }
                if (!eocVar4.b) {
                    arrayList2.add(a3);
                }
                if (this.o && view != null) {
                    coc a4 = lmc.a(view);
                    a4.e(f2);
                    if (!eocVar4.b) {
                        arrayList2.add(a4);
                    }
                }
                boolean z6 = eocVar4.b;
                if (!z6) {
                    eocVar4.d = x;
                }
                if (!z6) {
                    eocVar4.a = 250L;
                }
                if (!z6) {
                    eocVar4.e = g7dVar2;
                }
                this.s = eocVar4;
                eocVar4.b();
                return;
            }
            g7dVar2.c();
        }
    }

    public i7d(cp cpVar) {
        b(cpVar.getWindow().getDecorView());
    }
}
