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
public final class a9f implements e8 {
    public static final AccelerateInterpolator x = new AccelerateInterpolator();
    public static final DecelerateInterpolator y = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public af3 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public z8f i;
    public z8f j;
    public sa7 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public lpe s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final y8f u = new y8f(this, (byte) 0);
    public final y8f v = new y8f(this, (byte) 1);
    public final qs8 w = new qs8(this, (byte) 26);

    public a9f(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (!z) {
            this.g = decorView.findViewById(16908290);
        }
    }

    public final void a(boolean z) {
        jpe i;
        jpe jpeVar;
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
        WeakHashMap weakHashMap = sne.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        af3 af3Var = this.e;
        if (isLaidOut) {
            if (z) {
                m1e m1eVar = (m1e) af3Var;
                i = sne.a(m1eVar.a);
                i.a(0.0f);
                i.c(100L);
                i.d(new l1e(m1eVar, 4));
                jpeVar = this.f.i(0, 200L);
            } else {
                m1e m1eVar2 = (m1e) af3Var;
                jpe a = sne.a(m1eVar2.a);
                a.a(1.0f);
                a.c(200L);
                a.d(new l1e(m1eVar2, 0));
                i = this.f.i(8, 100L);
                jpeVar = a;
            }
            lpe lpeVar = new lpe();
            ArrayList arrayList = (ArrayList) lpeVar.c;
            arrayList.add(i);
            View view = (View) i.a.get();
            if (view != null) {
                j = view.animate().getDuration();
            } else {
                j = 0;
            }
            View view2 = (View) jpeVar.a.get();
            if (view2 != null) {
                view2.animate().setStartDelay(j);
            }
            arrayList.add(jpeVar);
            lpeVar.b();
        } else if (z) {
            ((m1e) af3Var).a.setVisibility(4);
            this.f.setVisibility(0);
        } else {
            ((m1e) af3Var).a.setVisibility(0);
            this.f.setVisibility(8);
        }
    }

    public final void b(View view) {
        String str;
        af3 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(2131296413);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        View findViewById = view.findViewById(2131296305);
        if (findViewById instanceof af3) {
            wrapper = (af3) findViewById;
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
        af3 af3Var = this.e;
        if (af3Var != null && this.f != null && actionBarContainer != null) {
            Context context = ((m1e) af3Var).a.getContext();
            this.a = context;
            if ((((m1e) this.e).b & 4) != 0) {
                this.h = true;
            }
            int i = context.getApplicationInfo().targetSdkVersion;
            this.e.getClass();
            if (!context.getResources().getBoolean(2131034112)) {
                ((m1e) this.e).getClass();
                this.d.setTabContainer(null);
            } else {
                this.d.setTabContainer(null);
                ((m1e) this.e).getClass();
            }
            this.e.getClass();
            ((m1e) this.e).a.setCollapsible(false);
            this.c.setHasNonEmbeddedTabs(false);
            TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, lj9.a, 2130968581, 0);
            if (obtainStyledAttributes.getBoolean(14, false)) {
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
                if (actionBarOverlayLayout2.n) {
                    this.t = true;
                    actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
                } else {
                    dld.b("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                    return;
                }
            }
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
            if (dimensionPixelSize != 0) {
                ActionBarContainer actionBarContainer2 = this.d;
                WeakHashMap weakHashMap = sne.a;
                kne.h(actionBarContainer2, dimensionPixelSize);
            }
            obtainStyledAttributes.recycle();
            return;
        }
        dld.b(a9f.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
    }

    public final void c(boolean z) {
        int i;
        if (!this.h) {
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            m1e m1eVar = (m1e) this.e;
            int i2 = m1eVar.b;
            this.h = true;
            m1eVar.a((i & 4) | (i2 & (-5)));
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
        kob kobVar = null;
        qs8 qs8Var = this.w;
        View view = this.g;
        if (z2) {
            if (!z4) {
                this.r = true;
                lpe lpeVar = this.s;
                if (lpeVar != null) {
                    lpeVar.a();
                }
                this.d.setVisibility(0);
                int i = this.n;
                y8f y8fVar = this.v;
                if (i == 0 && z) {
                    this.d.setTranslationY(0.0f);
                    float f = -this.d.getHeight();
                    if (z) {
                        this.d.getLocationInWindow(new int[]{0, 0});
                        f -= iArr2[1];
                    }
                    this.d.setTranslationY(f);
                    lpe lpeVar2 = new lpe();
                    ArrayList arrayList = (ArrayList) lpeVar2.c;
                    jpe a = sne.a(this.d);
                    a.e(0.0f);
                    View view2 = (View) a.a.get();
                    if (view2 != null) {
                        if (qs8Var != null) {
                            kobVar = new kob(qs8Var, view2, (byte) 2);
                        }
                        view2.animate().setUpdateListener(kobVar);
                    }
                    if (!lpeVar2.b) {
                        arrayList.add(a);
                    }
                    if (this.o && view != null) {
                        view.setTranslationY(f);
                        jpe a2 = sne.a(view);
                        a2.e(0.0f);
                        if (!lpeVar2.b) {
                            arrayList.add(a2);
                        }
                    }
                    boolean z5 = lpeVar2.b;
                    if (!z5) {
                        lpeVar2.d = y;
                    }
                    if (!z5) {
                        lpeVar2.a = 250L;
                    }
                    if (!z5) {
                        lpeVar2.e = y8fVar;
                    }
                    this.s = lpeVar2;
                    lpeVar2.b();
                } else {
                    this.d.setAlpha(1.0f);
                    this.d.setTranslationY(0.0f);
                    if (this.o && view != null) {
                        view.setTranslationY(0.0f);
                    }
                    y8fVar.c();
                }
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = sne.a;
                    ine.c(actionBarOverlayLayout);
                }
            }
        } else if (z4) {
            this.r = false;
            lpe lpeVar3 = this.s;
            if (lpeVar3 != null) {
                lpeVar3.a();
            }
            int i2 = this.n;
            y8f y8fVar2 = this.u;
            if (i2 == 0 && z) {
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                lpe lpeVar4 = new lpe();
                ArrayList arrayList2 = (ArrayList) lpeVar4.c;
                float f2 = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f2 -= iArr[1];
                }
                jpe a3 = sne.a(this.d);
                a3.e(f2);
                View view3 = (View) a3.a.get();
                if (view3 != null) {
                    if (qs8Var != null) {
                        kobVar = new kob(qs8Var, view3, (byte) 2);
                    }
                    view3.animate().setUpdateListener(kobVar);
                }
                if (!lpeVar4.b) {
                    arrayList2.add(a3);
                }
                if (this.o && view != null) {
                    jpe a4 = sne.a(view);
                    a4.e(f2);
                    if (!lpeVar4.b) {
                        arrayList2.add(a4);
                    }
                }
                boolean z6 = lpeVar4.b;
                if (!z6) {
                    lpeVar4.d = x;
                }
                if (!z6) {
                    lpeVar4.a = 250L;
                }
                if (!z6) {
                    lpeVar4.e = y8fVar2;
                }
                this.s = lpeVar4;
                lpeVar4.b();
                return;
            }
            y8fVar2.c();
        }
    }

    public a9f(cr crVar) {
        b(crVar.getWindow().getDecorView());
    }
}
