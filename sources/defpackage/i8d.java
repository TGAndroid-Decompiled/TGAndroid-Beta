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
public final class i8d implements c8 {
    public static final AccelerateInterpolator x = new AccelerateInterpolator();
    public static final DecelerateInterpolator y = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public yb3 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public h8d i;
    public h8d j;
    public aj2 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public dpc s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final g8d u = new g8d(this, (byte) 0);
    public final g8d v = new g8d(this, (byte) 1);
    public final yc9 w = new yc9(this, (byte) 19);

    public i8d(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (!z) {
            this.g = decorView.findViewById(16908290);
        }
    }

    public final void a(boolean z) {
        bpc i;
        bpc bpcVar;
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
        WeakHashMap weakHashMap = knc.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        yb3 yb3Var = this.e;
        if (isLaidOut) {
            if (z) {
                j3c j3cVar = (j3c) yb3Var;
                i = knc.a(j3cVar.a);
                i.a(0.0f);
                i.c(100L);
                i.d(new i3c(j3cVar, 4));
                bpcVar = this.f.i(0, 200L);
            } else {
                j3c j3cVar2 = (j3c) yb3Var;
                bpc a = knc.a(j3cVar2.a);
                a.a(1.0f);
                a.c(200L);
                a.d(new i3c(j3cVar2, 0));
                i = this.f.i(8, 100L);
                bpcVar = a;
            }
            dpc dpcVar = new dpc();
            ArrayList arrayList = (ArrayList) dpcVar.c;
            arrayList.add(i);
            View view = (View) i.a.get();
            if (view != null) {
                j = view.animate().getDuration();
            } else {
                j = 0;
            }
            View view2 = (View) bpcVar.a.get();
            if (view2 != null) {
                view2.animate().setStartDelay(j);
            }
            arrayList.add(bpcVar);
            dpcVar.b();
        } else if (z) {
            ((j3c) yb3Var).a.setVisibility(4);
            this.f.setVisibility(0);
        } else {
            ((j3c) yb3Var).a.setVisibility(0);
            this.f.setVisibility(8);
        }
    }

    public final void b(View view) {
        String str;
        yb3 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(2131296413);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        View findViewById = view.findViewById(2131296305);
        if (findViewById instanceof yb3) {
            wrapper = (yb3) findViewById;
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
        yb3 yb3Var = this.e;
        if (yb3Var != null && this.f != null && actionBarContainer != null) {
            Context context = ((j3c) yb3Var).a.getContext();
            this.a = context;
            if ((((j3c) this.e).b & 4) != 0) {
                this.h = true;
            }
            int i = context.getApplicationInfo().targetSdkVersion;
            this.e.getClass();
            if (!context.getResources().getBoolean(2131034112)) {
                ((j3c) this.e).getClass();
                this.d.setTabContainer(null);
            } else {
                this.d.setTabContainer(null);
                ((j3c) this.e).getClass();
            }
            this.e.getClass();
            ((j3c) this.e).a.setCollapsible(false);
            this.c.setHasNonEmbeddedTabs(false);
            TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, g79.a, 2130968581, 0);
            if (obtainStyledAttributes.getBoolean(14, false)) {
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
                if (actionBarOverlayLayout2.n) {
                    this.t = true;
                    actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
                } else {
                    knb.g("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                    return;
                }
            }
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
            if (dimensionPixelSize != 0) {
                ActionBarContainer actionBarContainer2 = this.d;
                WeakHashMap weakHashMap = knc.a;
                cnc.h(actionBarContainer2, dimensionPixelSize);
            }
            obtainStyledAttributes.recycle();
            return;
        }
        knb.g(i8d.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
    }

    public final void c(boolean z) {
        int i;
        if (!this.h) {
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            j3c j3cVar = (j3c) this.e;
            int i2 = j3cVar.b;
            this.h = true;
            j3cVar.a((i & 4) | (i2 & (-5)));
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
        apc apcVar = null;
        yc9 yc9Var = this.w;
        View view = this.g;
        if (z2) {
            if (!z4) {
                this.r = true;
                dpc dpcVar = this.s;
                if (dpcVar != null) {
                    dpcVar.a();
                }
                this.d.setVisibility(0);
                int i = this.n;
                g8d g8dVar = this.v;
                if (i == 0 && z) {
                    this.d.setTranslationY(0.0f);
                    float f = -this.d.getHeight();
                    if (z) {
                        this.d.getLocationInWindow(new int[]{0, 0});
                        f -= iArr2[1];
                    }
                    this.d.setTranslationY(f);
                    dpc dpcVar2 = new dpc();
                    ArrayList arrayList = (ArrayList) dpcVar2.c;
                    bpc a = knc.a(this.d);
                    a.e(0.0f);
                    View view2 = (View) a.a.get();
                    if (view2 != null) {
                        if (yc9Var != null) {
                            apcVar = new apc(yc9Var, view2, (byte) 0);
                        }
                        view2.animate().setUpdateListener(apcVar);
                    }
                    if (!dpcVar2.b) {
                        arrayList.add(a);
                    }
                    if (this.o && view != null) {
                        view.setTranslationY(f);
                        bpc a2 = knc.a(view);
                        a2.e(0.0f);
                        if (!dpcVar2.b) {
                            arrayList.add(a2);
                        }
                    }
                    boolean z5 = dpcVar2.b;
                    if (!z5) {
                        dpcVar2.d = y;
                    }
                    if (!z5) {
                        dpcVar2.a = 250L;
                    }
                    if (!z5) {
                        dpcVar2.e = g8dVar;
                    }
                    this.s = dpcVar2;
                    dpcVar2.b();
                } else {
                    this.d.setAlpha(1.0f);
                    this.d.setTranslationY(0.0f);
                    if (this.o && view != null) {
                        view.setTranslationY(0.0f);
                    }
                    g8dVar.c();
                }
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = knc.a;
                    anc.c(actionBarOverlayLayout);
                }
            }
        } else if (z4) {
            this.r = false;
            dpc dpcVar3 = this.s;
            if (dpcVar3 != null) {
                dpcVar3.a();
            }
            int i2 = this.n;
            g8d g8dVar2 = this.u;
            if (i2 == 0 && z) {
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                dpc dpcVar4 = new dpc();
                ArrayList arrayList2 = (ArrayList) dpcVar4.c;
                float f2 = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f2 -= iArr[1];
                }
                bpc a3 = knc.a(this.d);
                a3.e(f2);
                View view3 = (View) a3.a.get();
                if (view3 != null) {
                    if (yc9Var != null) {
                        apcVar = new apc(yc9Var, view3, (byte) 0);
                    }
                    view3.animate().setUpdateListener(apcVar);
                }
                if (!dpcVar4.b) {
                    arrayList2.add(a3);
                }
                if (this.o && view != null) {
                    bpc a4 = knc.a(view);
                    a4.e(f2);
                    if (!dpcVar4.b) {
                        arrayList2.add(a4);
                    }
                }
                boolean z6 = dpcVar4.b;
                if (!z6) {
                    dpcVar4.d = x;
                }
                if (!z6) {
                    dpcVar4.a = 250L;
                }
                if (!z6) {
                    dpcVar4.e = g8dVar2;
                }
                this.s = dpcVar4;
                dpcVar4.b();
                return;
            }
            g8dVar2.c();
        }
    }

    public i8d(pp ppVar) {
        b(ppVar.getWindow().getDecorView());
    }
}
