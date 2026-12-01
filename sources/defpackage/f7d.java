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
public final class f7d implements c8 {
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
    public e7d i;
    public e7d j;
    public ni2 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public boc s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final d7d u = new d7d(this, (byte) 0);
    public final d7d v = new d7d(this, (byte) 1);
    public final tm8 w = new tm8(this, (byte) 26);

    public f7d(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (!z) {
            this.g = decorView.findViewById(16908290);
        }
    }

    public final void a(boolean z) {
        znc i;
        znc zncVar;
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
        WeakHashMap weakHashMap = imc.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        fb3 fb3Var = this.e;
        if (isLaidOut) {
            if (z) {
                l2c l2cVar = (l2c) fb3Var;
                i = imc.a(l2cVar.a);
                i.a(0.0f);
                i.c(100L);
                i.d(new k2c(l2cVar, 4));
                zncVar = this.f.i(0, 200L);
            } else {
                l2c l2cVar2 = (l2c) fb3Var;
                znc a = imc.a(l2cVar2.a);
                a.a(1.0f);
                a.c(200L);
                a.d(new k2c(l2cVar2, 0));
                i = this.f.i(8, 100L);
                zncVar = a;
            }
            boc bocVar = new boc();
            ArrayList arrayList = (ArrayList) bocVar.c;
            arrayList.add(i);
            View view = (View) i.a.get();
            if (view != null) {
                j = view.animate().getDuration();
            } else {
                j = 0;
            }
            View view2 = (View) zncVar.a.get();
            if (view2 != null) {
                view2.animate().setStartDelay(j);
            }
            arrayList.add(zncVar);
            bocVar.b();
        } else if (z) {
            ((l2c) fb3Var).a.setVisibility(4);
            this.f.setVisibility(0);
        } else {
            ((l2c) fb3Var).a.setVisibility(0);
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
            Context context = ((l2c) fb3Var).a.getContext();
            this.a = context;
            if ((((l2c) this.e).b & 4) != 0) {
                this.h = true;
            }
            int i = context.getApplicationInfo().targetSdkVersion;
            this.e.getClass();
            if (!context.getResources().getBoolean(2131034112)) {
                ((l2c) this.e).getClass();
                this.d.setTabContainer(null);
            } else {
                this.d.setTabContainer(null);
                ((l2c) this.e).getClass();
            }
            this.e.getClass();
            ((l2c) this.e).a.setCollapsible(false);
            this.c.setHasNonEmbeddedTabs(false);
            TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, j69.a, 2130968581, 0);
            if (obtainStyledAttributes.getBoolean(14, false)) {
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
                if (actionBarOverlayLayout2.n) {
                    this.t = true;
                    actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
                } else {
                    nmb.g("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                    return;
                }
            }
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
            if (dimensionPixelSize != 0) {
                ActionBarContainer actionBarContainer2 = this.d;
                WeakHashMap weakHashMap = imc.a;
                amc.h(actionBarContainer2, dimensionPixelSize);
            }
            obtainStyledAttributes.recycle();
            return;
        }
        nmb.g(f7d.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
    }

    public final void c(boolean z) {
        int i;
        if (!this.h) {
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            l2c l2cVar = (l2c) this.e;
            int i2 = l2cVar.b;
            this.h = true;
            l2cVar.a((i & 4) | (i2 & (-5)));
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
        ync yncVar = null;
        tm8 tm8Var = this.w;
        View view = this.g;
        if (z2) {
            if (!z4) {
                this.r = true;
                boc bocVar = this.s;
                if (bocVar != null) {
                    bocVar.a();
                }
                this.d.setVisibility(0);
                int i = this.n;
                d7d d7dVar = this.v;
                if (i == 0 && z) {
                    this.d.setTranslationY(0.0f);
                    float f = -this.d.getHeight();
                    if (z) {
                        this.d.getLocationInWindow(new int[]{0, 0});
                        f -= iArr2[1];
                    }
                    this.d.setTranslationY(f);
                    boc bocVar2 = new boc();
                    ArrayList arrayList = (ArrayList) bocVar2.c;
                    znc a = imc.a(this.d);
                    a.e(0.0f);
                    View view2 = (View) a.a.get();
                    if (view2 != null) {
                        if (tm8Var != null) {
                            yncVar = new ync(tm8Var, view2, (byte) 0);
                        }
                        view2.animate().setUpdateListener(yncVar);
                    }
                    if (!bocVar2.b) {
                        arrayList.add(a);
                    }
                    if (this.o && view != null) {
                        view.setTranslationY(f);
                        znc a2 = imc.a(view);
                        a2.e(0.0f);
                        if (!bocVar2.b) {
                            arrayList.add(a2);
                        }
                    }
                    boolean z5 = bocVar2.b;
                    if (!z5) {
                        bocVar2.d = y;
                    }
                    if (!z5) {
                        bocVar2.a = 250L;
                    }
                    if (!z5) {
                        bocVar2.e = d7dVar;
                    }
                    this.s = bocVar2;
                    bocVar2.b();
                } else {
                    this.d.setAlpha(1.0f);
                    this.d.setTranslationY(0.0f);
                    if (this.o && view != null) {
                        view.setTranslationY(0.0f);
                    }
                    d7dVar.c();
                }
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = imc.a;
                    ylc.c(actionBarOverlayLayout);
                }
            }
        } else if (z4) {
            this.r = false;
            boc bocVar3 = this.s;
            if (bocVar3 != null) {
                bocVar3.a();
            }
            int i2 = this.n;
            d7d d7dVar2 = this.u;
            if (i2 == 0 && z) {
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                boc bocVar4 = new boc();
                ArrayList arrayList2 = (ArrayList) bocVar4.c;
                float f2 = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f2 -= iArr[1];
                }
                znc a3 = imc.a(this.d);
                a3.e(f2);
                View view3 = (View) a3.a.get();
                if (view3 != null) {
                    if (tm8Var != null) {
                        yncVar = new ync(tm8Var, view3, (byte) 0);
                    }
                    view3.animate().setUpdateListener(yncVar);
                }
                if (!bocVar4.b) {
                    arrayList2.add(a3);
                }
                if (this.o && view != null) {
                    znc a4 = imc.a(view);
                    a4.e(f2);
                    if (!bocVar4.b) {
                        arrayList2.add(a4);
                    }
                }
                boolean z6 = bocVar4.b;
                if (!z6) {
                    bocVar4.d = x;
                }
                if (!z6) {
                    bocVar4.a = 250L;
                }
                if (!z6) {
                    bocVar4.e = d7dVar2;
                }
                this.s = bocVar4;
                bocVar4.b();
                return;
            }
            d7dVar2.c();
        }
    }

    public f7d(cp cpVar) {
        b(cpVar.getWindow().getDecorView());
    }
}
