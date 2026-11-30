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
public final class e6d implements c8 {
    public static final AccelerateInterpolator x = new AccelerateInterpolator();
    public static final DecelerateInterpolator y = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public la3 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public d6d i;
    public d6d j;
    public uh2 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public anc s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final c6d u = new c6d(this, (byte) 0);
    public final c6d v = new c6d(this, (byte) 1);
    public final du8 w = new du8(this, (byte) 24);

    public e6d(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (!z) {
            this.g = decorView.findViewById(16908290);
        }
    }

    public final void a(boolean z) {
        ymc i;
        ymc ymcVar;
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
        WeakHashMap weakHashMap = hlc.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        la3 la3Var = this.e;
        if (isLaidOut) {
            if (z) {
                h1c h1cVar = (h1c) la3Var;
                i = hlc.a(h1cVar.a);
                i.a(0.0f);
                i.c(100L);
                i.d(new g1c(h1cVar, 4));
                ymcVar = this.f.i(0, 200L);
            } else {
                h1c h1cVar2 = (h1c) la3Var;
                ymc a = hlc.a(h1cVar2.a);
                a.a(1.0f);
                a.c(200L);
                a.d(new g1c(h1cVar2, 0));
                i = this.f.i(8, 100L);
                ymcVar = a;
            }
            anc ancVar = new anc();
            ArrayList arrayList = (ArrayList) ancVar.c;
            arrayList.add(i);
            View view = (View) i.a.get();
            if (view != null) {
                j = view.animate().getDuration();
            } else {
                j = 0;
            }
            View view2 = (View) ymcVar.a.get();
            if (view2 != null) {
                view2.animate().setStartDelay(j);
            }
            arrayList.add(ymcVar);
            ancVar.b();
        } else if (z) {
            ((h1c) la3Var).a.setVisibility(4);
            this.f.setVisibility(0);
        } else {
            ((h1c) la3Var).a.setVisibility(0);
            this.f.setVisibility(8);
        }
    }

    public final void b(View view) {
        String str;
        la3 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(2131296413);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        View findViewById = view.findViewById(2131296305);
        if (findViewById instanceof la3) {
            wrapper = (la3) findViewById;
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
        la3 la3Var = this.e;
        if (la3Var != null && this.f != null && actionBarContainer != null) {
            Context context = ((h1c) la3Var).a.getContext();
            this.a = context;
            if ((((h1c) this.e).b & 4) != 0) {
                this.h = true;
            }
            int i = context.getApplicationInfo().targetSdkVersion;
            this.e.getClass();
            if (!context.getResources().getBoolean(2131034112)) {
                ((h1c) this.e).getClass();
                this.d.setTabContainer(null);
            } else {
                this.d.setTabContainer(null);
                ((h1c) this.e).getClass();
            }
            this.e.getClass();
            ((h1c) this.e).a.setCollapsible(false);
            this.c.setHasNonEmbeddedTabs(false);
            TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, k59.a, 2130968581, 0);
            if (obtainStyledAttributes.getBoolean(14, false)) {
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
                if (actionBarOverlayLayout2.n) {
                    this.t = true;
                    actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
                } else {
                    llb.g("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                    return;
                }
            }
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
            if (dimensionPixelSize != 0) {
                ActionBarContainer actionBarContainer2 = this.d;
                WeakHashMap weakHashMap = hlc.a;
                zkc.h(actionBarContainer2, dimensionPixelSize);
            }
            obtainStyledAttributes.recycle();
            return;
        }
        llb.g(e6d.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
    }

    public final void c(boolean z) {
        int i;
        if (!this.h) {
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            h1c h1cVar = (h1c) this.e;
            int i2 = h1cVar.b;
            this.h = true;
            h1cVar.a((i & 4) | (i2 & (-5)));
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
        lk lkVar = null;
        du8 du8Var = this.w;
        View view = this.g;
        if (z2) {
            if (!z4) {
                this.r = true;
                anc ancVar = this.s;
                if (ancVar != null) {
                    ancVar.a();
                }
                this.d.setVisibility(0);
                int i = this.n;
                c6d c6dVar = this.v;
                if (i == 0 && z) {
                    this.d.setTranslationY(0.0f);
                    float f = -this.d.getHeight();
                    if (z) {
                        this.d.getLocationInWindow(new int[]{0, 0});
                        f -= iArr2[1];
                    }
                    this.d.setTranslationY(f);
                    anc ancVar2 = new anc();
                    ArrayList arrayList = (ArrayList) ancVar2.c;
                    ymc a = hlc.a(this.d);
                    a.e(0.0f);
                    View view2 = (View) a.a.get();
                    if (view2 != null) {
                        if (du8Var != null) {
                            lkVar = new lk(du8Var, view2, (byte) 29);
                        }
                        view2.animate().setUpdateListener(lkVar);
                    }
                    if (!ancVar2.b) {
                        arrayList.add(a);
                    }
                    if (this.o && view != null) {
                        view.setTranslationY(f);
                        ymc a2 = hlc.a(view);
                        a2.e(0.0f);
                        if (!ancVar2.b) {
                            arrayList.add(a2);
                        }
                    }
                    boolean z5 = ancVar2.b;
                    if (!z5) {
                        ancVar2.d = y;
                    }
                    if (!z5) {
                        ancVar2.a = 250L;
                    }
                    if (!z5) {
                        ancVar2.e = c6dVar;
                    }
                    this.s = ancVar2;
                    ancVar2.b();
                } else {
                    this.d.setAlpha(1.0f);
                    this.d.setTranslationY(0.0f);
                    if (this.o && view != null) {
                        view.setTranslationY(0.0f);
                    }
                    c6dVar.c();
                }
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = hlc.a;
                    xkc.c(actionBarOverlayLayout);
                }
            }
        } else if (z4) {
            this.r = false;
            anc ancVar3 = this.s;
            if (ancVar3 != null) {
                ancVar3.a();
            }
            int i2 = this.n;
            c6d c6dVar2 = this.u;
            if (i2 == 0 && z) {
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                anc ancVar4 = new anc();
                ArrayList arrayList2 = (ArrayList) ancVar4.c;
                float f2 = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f2 -= iArr[1];
                }
                ymc a3 = hlc.a(this.d);
                a3.e(f2);
                View view3 = (View) a3.a.get();
                if (view3 != null) {
                    if (du8Var != null) {
                        lkVar = new lk(du8Var, view3, (byte) 29);
                    }
                    view3.animate().setUpdateListener(lkVar);
                }
                if (!ancVar4.b) {
                    arrayList2.add(a3);
                }
                if (this.o && view != null) {
                    ymc a4 = hlc.a(view);
                    a4.e(f2);
                    if (!ancVar4.b) {
                        arrayList2.add(a4);
                    }
                }
                boolean z6 = ancVar4.b;
                if (!z6) {
                    ancVar4.d = x;
                }
                if (!z6) {
                    ancVar4.a = 250L;
                }
                if (!z6) {
                    ancVar4.e = c6dVar2;
                }
                this.s = ancVar4;
                ancVar4.b();
                return;
            }
            c6dVar2.c();
        }
    }

    public e6d(dp dpVar) {
        b(dpVar.getWindow().getDecorView());
    }
}
