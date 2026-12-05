package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.widget.FrameLayout;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class pv0 extends e {
    public final byte a;
    public final Object b;

    public pv0(long j) {
        super(null);
        this.a = (byte) 6;
        this.b = new c57(this, this, getLayoutContainer(), j);
    }

    public static a Z(pv0 pv0Var) {
        return pv0Var.actionBar;
    }

    @Override
    public final View createView(Context context) {
        int i;
        switch (this.a) {
            case 6:
                this.actionBar.setAllowOverlayTitle(true);
                this.actionBar.setActionBarMenuOnItemClick(new hw5(this, (byte) 9));
                this.actionBar.setBackButtonImage(2131231246);
                a aVar = this.actionBar;
                c57 c57Var = (c57) this.b;
                if (c57Var.a) {
                    i = 2131744030;
                } else {
                    i = 2131748378;
                }
                aVar.setTitle(ag6.M0(i, null));
                s7 a = this.actionBar.w().a(0, 2131232510);
                a.N();
                a.I = new p20(this, (byte) 16);
                a.setSearchFieldHint(ag6.M0(2131745508, null));
                a.setVisibility(8);
                e eVar = c57Var.g;
                if (c57Var.m == null) {
                    FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
                    c57Var.m = frameLayout;
                    jwb.h(lvb.a7, eVar.getResourceProvider(), frameLayout);
                    vn4 b = c57Var.b();
                    c57Var.q = b;
                    c57Var.m.addView(b, -1, -1);
                    gab c = c57Var.c();
                    c57Var.o = c;
                    c57Var.m.addView(c, -1, -1);
                    gab a2 = c57Var.a();
                    c57Var.n = a2;
                    c57Var.m.addView(a2, j0f.c(-1.0f, -1));
                    eVar.getParentActivity();
                    g96 g96Var = new g96();
                    td9 td9Var = new td9(eVar.getParentActivity(), null);
                    c57Var.p = td9Var;
                    td9Var.setAdapter(c57Var.f);
                    c57Var.p.x1();
                    c57Var.p.setLayoutManager(g96Var);
                    c57Var.p.setOnItemClickListener(new fk4(c57Var, (byte) 11));
                    c57Var.p.setOnScrollListener(c57Var.D);
                    jwb.J(c57Var.p, lvb.i6, eVar.getResourceProvider());
                    c57Var.m.addView(c57Var.p, -1, -1);
                    yd3 yd3Var = new yd3();
                    yd3Var.n(350L);
                    yd3Var.o(j63.h);
                    yd3Var.C = false;
                    yd3Var.m = false;
                    c57Var.p.setItemAnimator(yd3Var);
                }
                FrameLayout frameLayout2 = c57Var.m;
                a aVar2 = this.actionBar;
                td9 td9Var2 = c57Var.p;
                aVar2.getClass();
                aVar2.I(td9Var2, lvb.a7, lvb.s8);
                c57Var.e();
                this.fragmentView = frameLayout2;
                return frameLayout2;
            case 7:
                this.hasOwnBackground = true;
                this.actionBar.setAddToContainer(false);
                View view = new View(context);
                view.setBackgroundColor(0);
                return view;
            default:
                return super.createView(context);
        }
    }

    @Override
    public final Context getContext() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                return ((mw3) obj).a.getContext();
            case 8:
                return ((j38) obj).getContext();
            case 11:
                return ((daa) obj).b.getContext();
            case 13:
                return ((d2b) obj).getContext();
            default:
                return super.getContext();
        }
    }

    @Override
    public final int getCurrentAccount() {
        switch (this.a) {
            case 2:
                return this.currentAccount;
            case 3:
            case 6:
            case 7:
            case 9:
            case 12:
            default:
                return super.getCurrentAccount();
            case 4:
                return this.currentAccount;
            case 5:
                return ((k34) this.b).H.d1;
            case 8:
                return this.currentAccount;
            case 10:
                return this.currentAccount;
            case 11:
                return this.currentAccount;
            case 13:
                return this.currentAccount;
        }
    }

    @Override
    public final View getFragmentView() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                p04 p04Var = ((l04) obj).y;
                Pattern pattern = p04.L1;
                return p04Var.b;
            case 5:
                return ((k34) obj).H.r;
            case 10:
                return ((zr8) obj).b;
            default:
                return super.getFragmentView();
        }
    }

    @Override
    public final FrameLayout getLayoutContainer() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                p04 p04Var = ((l04) obj).y;
                Pattern pattern = p04.L1;
                return (FrameLayout) p04Var.b;
            case 5:
                return ((k34) obj).H.r;
            case 10:
                return ((zr8) obj).D2;
            default:
                return super.getLayoutContainer();
        }
    }

    @Override
    public final Activity getParentActivity() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((pw0) obj).a0;
            case 1:
                return ((e) obj).getParentActivity();
            case 2:
                for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                    if (context instanceof Activity) {
                        return (Activity) context;
                    }
                }
                return null;
            case 3:
                return LaunchActivity.H1;
            case 4:
            case 5:
            case 6:
            case 7:
            case 11:
            default:
                return super.getParentActivity();
            case 8:
                return pl.X(((j38) obj).getContext());
            case 9:
                Activity X = pl.X(((wc8) obj).getContext());
                if (X == null) {
                    return LaunchActivity.H1;
                }
                return X;
            case 10:
                e eVar = ((zr8) obj).k2;
                if (eVar == null) {
                    return null;
                }
                return eVar.getParentActivity();
            case 12:
                tba tbaVar = (tba) obj;
                Activity ownerActivity = tbaVar.getOwnerActivity();
                if (ownerActivity == null) {
                    ownerActivity = LaunchActivity.H1;
                }
                if (ownerActivity == null) {
                    return pl.X(tbaVar.getContext());
                }
                return ownerActivity;
            case 13:
                for (Context context2 = ((d2b) obj).getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        return (Activity) context2;
                    }
                }
                return null;
        }
    }

    @Override
    public final hvb getResourceProvider() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return new ov0(((pw0) obj).e, (byte) 0);
            case 1:
                return new xo5((hvb) new w73());
            case 2:
            case 6:
            case 7:
            case 10:
            default:
                return super.getResourceProvider();
            case 3:
                return new ov0(((y28) obj).H0, (byte) 1);
            case 4:
                p04 p04Var = ((l04) obj).y;
                Pattern pattern = p04.L1;
                return p04Var.H0;
            case 5:
                return ((k34) obj).H.a2;
            case 8:
                return ((j38) obj).A1;
            case 9:
                return new ov0(((wc8) obj).v0, (byte) 3);
            case 11:
                return ((daa) obj).b.s;
            case 12:
                return ((tba) obj).H0;
        }
    }

    @Override
    public final Dialog getVisibleDialog() {
        switch (this.a) {
            case 2:
                return new lw3(this, ((mw3) this.b).a.getContext());
            default:
                return super.getVisibleDialog();
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        switch (this.a) {
            case 0:
            case 1:
            case 3:
            case 9:
                return false;
            default:
                return super.isLightStatusBar();
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        switch (this.a) {
            case 6:
                m57 m57Var = ((c57) this.b).s;
                if (m57Var != null) {
                    if (!z) {
                        return false;
                    }
                    m57Var.e(false);
                    return false;
                }
                return true;
            default:
                return super.onBackPressed(z);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        switch (this.a) {
            case 7:
                if (z && z2) {
                    ((r08) this.b).dismiss();
                    return;
                }
                return;
            default:
                super.onTransitionAnimationEnd(z, z2);
                return;
        }
    }

    @Override
    public final boolean presentFragment(e eVar) {
        switch (this.a) {
            case 1:
                return false;
            case 8:
                e Q = LaunchActivity.Q();
                if (Q == 0) {
                    return false;
                }
                ?? obj = new Object();
                obj.a = true;
                Q.showAsSheet(eVar, obj);
                return true;
            case 9:
                ujb ujbVar = ((wc8) this.b).D0;
                if (ujbVar != null) {
                    ujbVar.L(eVar);
                }
                return true;
            default:
                return super.presentFragment(eVar);
        }
    }

    @Override
    public final Dialog showDialog(Dialog dialog) {
        switch (this.a) {
            case 0:
                dialog.show();
                return dialog;
            case 3:
                dialog.show();
                return dialog;
            case 9:
                ujb ujbVar = ((wc8) this.b).D0;
                if (ujbVar != null) {
                    ujbVar.t(dialog);
                } else if (dialog != null) {
                    dialog.show();
                }
                return dialog;
            case 10:
                dialog.show();
                return dialog;
            case 13:
                dialog.show();
                return dialog;
            default:
                return super.showDialog(dialog);
        }
    }

    public pv0(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }

    public pv0(e eVar) {
        super(null);
        this.a = (byte) 1;
        this.b = eVar;
    }

    public pv0(y28 y28Var) {
        super(null);
        this.a = (byte) 3;
        this.b = y28Var;
        this.currentAccount = y28Var.a;
    }

    public pv0(pw0 pw0Var) {
        super(null);
        this.a = (byte) 0;
        this.b = pw0Var;
        this.currentAccount = pw0Var.N;
    }
}
