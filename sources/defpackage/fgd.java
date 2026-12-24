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
public final class fgd implements e8 {
    public static final AccelerateInterpolator x = new AccelerateInterpolator();
    public static final DecelerateInterpolator y = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public pc3 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public egd i;
    public egd j;
    public vj2 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public uwc s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final cgd u = new cgd(this, (byte) 0);
    public final cgd v = new cgd(this, (byte) 1);
    public final dgd w = new dgd(this, (byte) 0);

    public fgd(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (!z) {
            this.g = decorView.findViewById(16908290);
        }
    }

    public final void a(boolean z) {
        swc i;
        swc swcVar;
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
        WeakHashMap weakHashMap = cvc.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        pc3 pc3Var = this.e;
        if (isLaidOut) {
            if (z) {
                lac lacVar = (lac) pc3Var;
                i = cvc.a(lacVar.a);
                i.a(0.0f);
                i.c(100L);
                i.d(new kac(lacVar, 4));
                swcVar = this.f.i(0, 200L);
            } else {
                lac lacVar2 = (lac) pc3Var;
                swc a = cvc.a(lacVar2.a);
                a.a(1.0f);
                a.c(200L);
                a.d(new kac(lacVar2, 0));
                i = this.f.i(8, 100L);
                swcVar = a;
            }
            uwc uwcVar = new uwc();
            ArrayList arrayList = (ArrayList) uwcVar.c;
            arrayList.add(i);
            View view = (View) i.a.get();
            if (view != null) {
                j = view.animate().getDuration();
            } else {
                j = 0;
            }
            View view2 = (View) swcVar.a.get();
            if (view2 != null) {
                view2.animate().setStartDelay(j);
            }
            arrayList.add(swcVar);
            uwcVar.b();
        } else if (z) {
            ((lac) pc3Var).a.setVisibility(4);
            this.f.setVisibility(0);
        } else {
            ((lac) pc3Var).a.setVisibility(0);
            this.f.setVisibility(8);
        }
    }

    public final void b(View view) {
        String str;
        pc3 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(2131296413);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        View findViewById = view.findViewById(2131296305);
        if (findViewById instanceof pc3) {
            wrapper = (pc3) findViewById;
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
        pc3 pc3Var = this.e;
        if (pc3Var != null && this.f != null && actionBarContainer != null) {
            Context context = ((lac) pc3Var).a.getContext();
            this.a = context;
            if ((((lac) this.e).b & 4) != 0) {
                this.h = true;
            }
            int i = context.getApplicationInfo().targetSdkVersion;
            this.e.getClass();
            if (!context.getResources().getBoolean(2131034112)) {
                ((lac) this.e).getClass();
                this.d.setTabContainer(null);
            } else {
                this.d.setTabContainer(null);
                ((lac) this.e).getClass();
            }
            this.e.getClass();
            ((lac) this.e).a.setCollapsible(false);
            this.c.setHasNonEmbeddedTabs(false);
            TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, wc9.a, 2130968581, 0);
            if (obtainStyledAttributes.getBoolean(14, false)) {
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
                if (actionBarOverlayLayout2.n) {
                    this.t = true;
                    actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
                } else {
                    cub.b("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                    return;
                }
            }
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
            if (dimensionPixelSize != 0) {
                ActionBarContainer actionBarContainer2 = this.d;
                WeakHashMap weakHashMap = cvc.a;
                uuc.h(actionBarContainer2, dimensionPixelSize);
            }
            obtainStyledAttributes.recycle();
            return;
        }
        cub.b(fgd.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
    }

    public final void c(boolean z) {
        int i;
        if (!this.h) {
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            lac lacVar = (lac) this.e;
            int i2 = lacVar.b;
            this.h = true;
            lacVar.a((i & 4) | (i2 & (-5)));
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
        wgb wgbVar = null;
        dgd dgdVar = this.w;
        View view = this.g;
        if (z2) {
            if (!z4) {
                this.r = true;
                uwc uwcVar = this.s;
                if (uwcVar != null) {
                    uwcVar.a();
                }
                this.d.setVisibility(0);
                int i = this.n;
                cgd cgdVar = this.v;
                if (i == 0 && z) {
                    this.d.setTranslationY(0.0f);
                    float f = -this.d.getHeight();
                    if (z) {
                        this.d.getLocationInWindow(new int[]{0, 0});
                        f -= iArr2[1];
                    }
                    this.d.setTranslationY(f);
                    uwc uwcVar2 = new uwc();
                    ArrayList arrayList = (ArrayList) uwcVar2.c;
                    swc a = cvc.a(this.d);
                    a.e(0.0f);
                    View view2 = (View) a.a.get();
                    if (view2 != null) {
                        if (dgdVar != null) {
                            wgbVar = new wgb(dgdVar, view2, (byte) 2);
                        }
                        view2.animate().setUpdateListener(wgbVar);
                    }
                    if (!uwcVar2.b) {
                        arrayList.add(a);
                    }
                    if (this.o && view != null) {
                        view.setTranslationY(f);
                        swc a2 = cvc.a(view);
                        a2.e(0.0f);
                        if (!uwcVar2.b) {
                            arrayList.add(a2);
                        }
                    }
                    boolean z5 = uwcVar2.b;
                    if (!z5) {
                        uwcVar2.d = y;
                    }
                    if (!z5) {
                        uwcVar2.a = 250L;
                    }
                    if (!z5) {
                        uwcVar2.e = cgdVar;
                    }
                    this.s = uwcVar2;
                    uwcVar2.b();
                } else {
                    this.d.setAlpha(1.0f);
                    this.d.setTranslationY(0.0f);
                    if (this.o && view != null) {
                        view.setTranslationY(0.0f);
                    }
                    cgdVar.c();
                }
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = cvc.a;
                    suc.c(actionBarOverlayLayout);
                }
            }
        } else if (z4) {
            this.r = false;
            uwc uwcVar3 = this.s;
            if (uwcVar3 != null) {
                uwcVar3.a();
            }
            int i2 = this.n;
            cgd cgdVar2 = this.u;
            if (i2 == 0 && z) {
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                uwc uwcVar4 = new uwc();
                ArrayList arrayList2 = (ArrayList) uwcVar4.c;
                float f2 = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f2 -= iArr[1];
                }
                swc a3 = cvc.a(this.d);
                a3.e(f2);
                View view3 = (View) a3.a.get();
                if (view3 != null) {
                    if (dgdVar != null) {
                        wgbVar = new wgb(dgdVar, view3, (byte) 2);
                    }
                    view3.animate().setUpdateListener(wgbVar);
                }
                if (!uwcVar4.b) {
                    arrayList2.add(a3);
                }
                if (this.o && view != null) {
                    swc a4 = cvc.a(view);
                    a4.e(f2);
                    if (!uwcVar4.b) {
                        arrayList2.add(a4);
                    }
                }
                boolean z6 = uwcVar4.b;
                if (!z6) {
                    uwcVar4.d = x;
                }
                if (!z6) {
                    uwcVar4.a = 250L;
                }
                if (!z6) {
                    uwcVar4.e = cgdVar2;
                }
                this.s = uwcVar4;
                uwcVar4.b();
                return;
            }
            cgdVar2.c();
        }
    }

    public fgd(dq dqVar) {
        b(dqVar.getWindow().getDecorView());
    }
}
