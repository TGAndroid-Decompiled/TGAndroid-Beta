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
public final class dad implements e8 {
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
    public cad i;
    public cad j;
    public fj2 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public zqc s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final bad u = new bad(this, (byte) 0);
    public final bad v = new bad(this, (byte) 1);
    public final sg9 w = new sg9(this, (byte) 19);

    public dad(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (!z) {
            this.g = decorView.findViewById(16908290);
        }
    }

    public final void a(boolean z) {
        xqc i;
        xqc xqcVar;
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
        WeakHashMap weakHashMap = gpc.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        dc3 dc3Var = this.e;
        if (isLaidOut) {
            if (z) {
                e5c e5cVar = (e5c) dc3Var;
                i = gpc.a(e5cVar.a);
                i.a(0.0f);
                i.c(100L);
                i.d(new d5c(e5cVar, 4));
                xqcVar = this.f.i(0, 200L);
            } else {
                e5c e5cVar2 = (e5c) dc3Var;
                xqc a = gpc.a(e5cVar2.a);
                a.a(1.0f);
                a.c(200L);
                a.d(new d5c(e5cVar2, 0));
                i = this.f.i(8, 100L);
                xqcVar = a;
            }
            zqc zqcVar = new zqc();
            ArrayList arrayList = (ArrayList) zqcVar.c;
            arrayList.add(i);
            View view = (View) i.a.get();
            if (view != null) {
                j = view.animate().getDuration();
            } else {
                j = 0;
            }
            View view2 = (View) xqcVar.a.get();
            if (view2 != null) {
                view2.animate().setStartDelay(j);
            }
            arrayList.add(xqcVar);
            zqcVar.b();
        } else if (z) {
            ((e5c) dc3Var).a.setVisibility(4);
            this.f.setVisibility(0);
        } else {
            ((e5c) dc3Var).a.setVisibility(0);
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
            Context context = ((e5c) dc3Var).a.getContext();
            this.a = context;
            if ((((e5c) this.e).b & 4) != 0) {
                this.h = true;
            }
            int i = context.getApplicationInfo().targetSdkVersion;
            this.e.getClass();
            if (!context.getResources().getBoolean(2131034112)) {
                ((e5c) this.e).getClass();
                this.d.setTabContainer(null);
            } else {
                this.d.setTabContainer(null);
                ((e5c) this.e).getClass();
            }
            this.e.getClass();
            ((e5c) this.e).a.setCollapsible(false);
            this.c.setHasNonEmbeddedTabs(false);
            TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, y89.a, 2130968581, 0);
            if (obtainStyledAttributes.getBoolean(14, false)) {
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
                if (actionBarOverlayLayout2.n) {
                    this.t = true;
                    actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
                } else {
                    fpb.c("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                    return;
                }
            }
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
            if (dimensionPixelSize != 0) {
                ActionBarContainer actionBarContainer2 = this.d;
                WeakHashMap weakHashMap = gpc.a;
                yoc.h(actionBarContainer2, dimensionPixelSize);
            }
            obtainStyledAttributes.recycle();
            return;
        }
        fpb.c(dad.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
    }

    public final void c(boolean z) {
        int i;
        if (!this.h) {
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            e5c e5cVar = (e5c) this.e;
            int i2 = e5cVar.b;
            this.h = true;
            e5cVar.a((i & 4) | (i2 & (-5)));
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
        scb scbVar = null;
        sg9 sg9Var = this.w;
        View view = this.g;
        if (z2) {
            if (!z4) {
                this.r = true;
                zqc zqcVar = this.s;
                if (zqcVar != null) {
                    zqcVar.a();
                }
                this.d.setVisibility(0);
                int i = this.n;
                bad badVar = this.v;
                if (i == 0 && z) {
                    this.d.setTranslationY(0.0f);
                    float f = -this.d.getHeight();
                    if (z) {
                        this.d.getLocationInWindow(new int[]{0, 0});
                        f -= iArr2[1];
                    }
                    this.d.setTranslationY(f);
                    zqc zqcVar2 = new zqc();
                    ArrayList arrayList = (ArrayList) zqcVar2.c;
                    xqc a = gpc.a(this.d);
                    a.e(0.0f);
                    View view2 = (View) a.a.get();
                    if (view2 != null) {
                        if (sg9Var != null) {
                            scbVar = new scb(sg9Var, view2, (byte) 2);
                        }
                        view2.animate().setUpdateListener(scbVar);
                    }
                    if (!zqcVar2.b) {
                        arrayList.add(a);
                    }
                    if (this.o && view != null) {
                        view.setTranslationY(f);
                        xqc a2 = gpc.a(view);
                        a2.e(0.0f);
                        if (!zqcVar2.b) {
                            arrayList.add(a2);
                        }
                    }
                    boolean z5 = zqcVar2.b;
                    if (!z5) {
                        zqcVar2.d = y;
                    }
                    if (!z5) {
                        zqcVar2.a = 250L;
                    }
                    if (!z5) {
                        zqcVar2.e = badVar;
                    }
                    this.s = zqcVar2;
                    zqcVar2.b();
                } else {
                    this.d.setAlpha(1.0f);
                    this.d.setTranslationY(0.0f);
                    if (this.o && view != null) {
                        view.setTranslationY(0.0f);
                    }
                    badVar.c();
                }
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = gpc.a;
                    woc.c(actionBarOverlayLayout);
                }
            }
        } else if (z4) {
            this.r = false;
            zqc zqcVar3 = this.s;
            if (zqcVar3 != null) {
                zqcVar3.a();
            }
            int i2 = this.n;
            bad badVar2 = this.u;
            if (i2 == 0 && z) {
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                zqc zqcVar4 = new zqc();
                ArrayList arrayList2 = (ArrayList) zqcVar4.c;
                float f2 = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f2 -= iArr[1];
                }
                xqc a3 = gpc.a(this.d);
                a3.e(f2);
                View view3 = (View) a3.a.get();
                if (view3 != null) {
                    if (sg9Var != null) {
                        scbVar = new scb(sg9Var, view3, (byte) 2);
                    }
                    view3.animate().setUpdateListener(scbVar);
                }
                if (!zqcVar4.b) {
                    arrayList2.add(a3);
                }
                if (this.o && view != null) {
                    xqc a4 = gpc.a(view);
                    a4.e(f2);
                    if (!zqcVar4.b) {
                        arrayList2.add(a4);
                    }
                }
                boolean z6 = zqcVar4.b;
                if (!z6) {
                    zqcVar4.d = x;
                }
                if (!z6) {
                    zqcVar4.a = 250L;
                }
                if (!z6) {
                    zqcVar4.e = badVar2;
                }
                this.s = zqcVar4;
                zqcVar4.b();
                return;
            }
            badVar2.c();
        }
    }

    public dad(vp vpVar) {
        b(vpVar.getWindow().getDecorView());
    }
}
