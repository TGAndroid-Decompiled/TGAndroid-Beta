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
public final class lod implements e8 {
    public static final AccelerateInterpolator x = new AccelerateInterpolator();
    public static final DecelerateInterpolator y = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public gf3 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public kod i;
    public kod j;
    public la7 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public u4d s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final jod u = new jod(this, (byte) 0);
    public final jod v = new jod(this, (byte) 1);
    public final r29 w = new r29(this, (byte) 25);

    public lod(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (!z) {
            this.g = decorView.findViewById(16908290);
        }
    }

    public final void a(boolean z) {
        s4d i;
        s4d s4dVar;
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
        WeakHashMap weakHashMap = b3d.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        gf3 gf3Var = this.e;
        if (isLaidOut) {
            if (z) {
                zgc zgcVar = (zgc) gf3Var;
                i = b3d.a(zgcVar.a);
                i.a(0.0f);
                i.c(100L);
                i.d(new ygc(zgcVar, 4));
                s4dVar = this.f.i(0, 200L);
            } else {
                zgc zgcVar2 = (zgc) gf3Var;
                s4d a = b3d.a(zgcVar2.a);
                a.a(1.0f);
                a.c(200L);
                a.d(new ygc(zgcVar2, 0));
                i = this.f.i(8, 100L);
                s4dVar = a;
            }
            u4d u4dVar = new u4d();
            ArrayList arrayList = (ArrayList) u4dVar.c;
            arrayList.add(i);
            View view = (View) i.a.get();
            if (view != null) {
                j = view.animate().getDuration();
            } else {
                j = 0;
            }
            View view2 = (View) s4dVar.a.get();
            if (view2 != null) {
                view2.animate().setStartDelay(j);
            }
            arrayList.add(s4dVar);
            u4dVar.b();
        } else if (z) {
            ((zgc) gf3Var).a.setVisibility(4);
            this.f.setVisibility(0);
        } else {
            ((zgc) gf3Var).a.setVisibility(0);
            this.f.setVisibility(8);
        }
    }

    public final void b(View view) {
        String str;
        gf3 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(2131296413);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        View findViewById = view.findViewById(2131296305);
        if (findViewById instanceof gf3) {
            wrapper = (gf3) findViewById;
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
        gf3 gf3Var = this.e;
        if (gf3Var != null && this.f != null && actionBarContainer != null) {
            Context context = ((zgc) gf3Var).a.getContext();
            this.a = context;
            if ((((zgc) this.e).b & 4) != 0) {
                this.h = true;
            }
            int i = context.getApplicationInfo().targetSdkVersion;
            this.e.getClass();
            if (!context.getResources().getBoolean(2131034112)) {
                ((zgc) this.e).getClass();
                this.d.setTabContainer(null);
            } else {
                this.d.setTabContainer(null);
                ((zgc) this.e).getClass();
            }
            this.e.getClass();
            ((zgc) this.e).a.setCollapsible(false);
            this.c.setHasNonEmbeddedTabs(false);
            TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, qi9.a, 2130968581, 0);
            if (obtainStyledAttributes.getBoolean(14, false)) {
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
                if (actionBarOverlayLayout2.n) {
                    this.t = true;
                    actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
                } else {
                    qac.g("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                    return;
                }
            }
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
            if (dimensionPixelSize != 0) {
                ActionBarContainer actionBarContainer2 = this.d;
                WeakHashMap weakHashMap = b3d.a;
                t2d.h(actionBarContainer2, dimensionPixelSize);
            }
            obtainStyledAttributes.recycle();
            return;
        }
        qac.g(lod.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
    }

    public final void c(boolean z) {
        int i;
        if (!this.h) {
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            zgc zgcVar = (zgc) this.e;
            int i2 = zgcVar.b;
            this.h = true;
            zgcVar.a((i & 4) | (i2 & (-5)));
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
        snb snbVar = null;
        r29 r29Var = this.w;
        View view = this.g;
        if (z2) {
            if (!z4) {
                this.r = true;
                u4d u4dVar = this.s;
                if (u4dVar != null) {
                    u4dVar.a();
                }
                this.d.setVisibility(0);
                int i = this.n;
                jod jodVar = this.v;
                if (i == 0 && z) {
                    this.d.setTranslationY(0.0f);
                    float f = -this.d.getHeight();
                    if (z) {
                        this.d.getLocationInWindow(new int[]{0, 0});
                        f -= iArr2[1];
                    }
                    this.d.setTranslationY(f);
                    u4d u4dVar2 = new u4d();
                    ArrayList arrayList = (ArrayList) u4dVar2.c;
                    s4d a = b3d.a(this.d);
                    a.e(0.0f);
                    View view2 = (View) a.a.get();
                    if (view2 != null) {
                        if (r29Var != null) {
                            snbVar = new snb(r29Var, view2, (byte) 2);
                        }
                        view2.animate().setUpdateListener(snbVar);
                    }
                    if (!u4dVar2.b) {
                        arrayList.add(a);
                    }
                    if (this.o && view != null) {
                        view.setTranslationY(f);
                        s4d a2 = b3d.a(view);
                        a2.e(0.0f);
                        if (!u4dVar2.b) {
                            arrayList.add(a2);
                        }
                    }
                    boolean z5 = u4dVar2.b;
                    if (!z5) {
                        u4dVar2.d = y;
                    }
                    if (!z5) {
                        u4dVar2.a = 250L;
                    }
                    if (!z5) {
                        u4dVar2.e = jodVar;
                    }
                    this.s = u4dVar2;
                    u4dVar2.b();
                } else {
                    this.d.setAlpha(1.0f);
                    this.d.setTranslationY(0.0f);
                    if (this.o && view != null) {
                        view.setTranslationY(0.0f);
                    }
                    jodVar.c();
                }
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = b3d.a;
                    r2d.c(actionBarOverlayLayout);
                }
            }
        } else if (z4) {
            this.r = false;
            u4d u4dVar3 = this.s;
            if (u4dVar3 != null) {
                u4dVar3.a();
            }
            int i2 = this.n;
            jod jodVar2 = this.u;
            if (i2 == 0 && z) {
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                u4d u4dVar4 = new u4d();
                ArrayList arrayList2 = (ArrayList) u4dVar4.c;
                float f2 = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f2 -= iArr[1];
                }
                s4d a3 = b3d.a(this.d);
                a3.e(f2);
                View view3 = (View) a3.a.get();
                if (view3 != null) {
                    if (r29Var != null) {
                        snbVar = new snb(r29Var, view3, (byte) 2);
                    }
                    view3.animate().setUpdateListener(snbVar);
                }
                if (!u4dVar4.b) {
                    arrayList2.add(a3);
                }
                if (this.o && view != null) {
                    s4d a4 = b3d.a(view);
                    a4.e(f2);
                    if (!u4dVar4.b) {
                        arrayList2.add(a4);
                    }
                }
                boolean z6 = u4dVar4.b;
                if (!z6) {
                    u4dVar4.d = x;
                }
                if (!z6) {
                    u4dVar4.a = 250L;
                }
                if (!z6) {
                    u4dVar4.e = jodVar2;
                }
                this.s = u4dVar4;
                u4dVar4.b();
                return;
            }
            jodVar2.c();
        }
    }

    public lod(er erVar) {
        b(erVar.getWindow().getDecorView());
    }
}
