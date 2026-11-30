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
public final class qu0 extends e {
    public final byte a;
    public final Object b;

    public qu0(long j) {
        super(null);
        this.a = (byte) 6;
        this.b = new z27(this, this, getLayoutContainer(), j);
    }

    public static a Y(qu0 qu0Var) {
        return qu0Var.actionBar;
    }

    @Override
    public final View createView(Context context) {
        int i;
        switch (this.a) {
            case 6:
                this.actionBar.setAllowOverlayTitle(true);
                this.actionBar.setActionBarMenuOnItemClick(new co5(this, (byte) 10));
                this.actionBar.setBackButtonImage(2131231246);
                a aVar = this.actionBar;
                z27 z27Var = (z27) this.b;
                if (z27Var.a) {
                    i = 2131744081;
                } else {
                    i = 2131748381;
                }
                aVar.setTitle(xd6.M0(i, null));
                r7 a = this.actionBar.t().a(0, 2131232505);
                a.N();
                a.I = new q10(this, (byte) 16);
                a.setSearchFieldHint(xd6.M0(2131745556, null));
                a.setVisibility(8);
                e eVar = z27Var.g;
                if (z27Var.m == null) {
                    FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
                    z27Var.m = frameLayout;
                    vsb.h(xrb.a7, eVar.getResourceProvider(), frameLayout);
                    ul4 b = z27Var.b();
                    z27Var.q = b;
                    z27Var.m.addView(b, -1, -1);
                    u6b c = z27Var.c();
                    z27Var.o = c;
                    z27Var.m.addView(c, -1, -1);
                    u6b a2 = z27Var.a();
                    z27Var.n = a2;
                    z27Var.m.addView(a2, rwe.c(-1.0f, -1));
                    eVar.getParentActivity();
                    e76 e76Var = new e76();
                    ra9 ra9Var = new ra9(eVar.getParentActivity(), null);
                    z27Var.p = ra9Var;
                    ra9Var.setAdapter(z27Var.f);
                    z27Var.p.u1();
                    z27Var.p.setLayoutManager(e76Var);
                    z27Var.p.setOnItemClickListener(new di4(z27Var, (byte) 11));
                    z27Var.p.setOnScrollListener(z27Var.D);
                    vsb.J(z27Var.p, xrb.i6, eVar.getResourceProvider());
                    z27Var.m.addView(z27Var.p, -1, -1);
                    lc3 lc3Var = new lc3();
                    lc3Var.n(350L);
                    lc3Var.o(v43.h);
                    lc3Var.C = false;
                    lc3Var.m = false;
                    z27Var.p.setItemAnimator(lc3Var);
                }
                FrameLayout frameLayout2 = z27Var.m;
                a aVar2 = this.actionBar;
                ra9 ra9Var2 = z27Var.p;
                aVar2.getClass();
                aVar2.F(ra9Var2, xrb.a7, xrb.s8);
                z27Var.e();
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
                return ((tu3) obj).a.getContext();
            case 8:
                return ((h08) obj).getContext();
            case 11:
                return ((d7a) obj).b.getContext();
            case 13:
                return ((sya) obj).getContext();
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
                return ((s14) this.b).H.d1;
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
                xy3 xy3Var = ((ty3) obj).y;
                Pattern pattern = xy3.P1;
                return xy3Var.b;
            case 5:
                return ((s14) obj).H.r;
            case 10:
                return ((wo8) obj).b;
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
                xy3 xy3Var = ((ty3) obj).y;
                Pattern pattern = xy3.P1;
                return (FrameLayout) xy3Var.b;
            case 5:
                return ((s14) obj).H.r;
            case 10:
                return ((wo8) obj).H2;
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
                return ((rv0) obj).a0;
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
                return hl.X(((h08) obj).getContext());
            case 9:
                Activity X = hl.X(((t98) obj).getContext());
                if (X == null) {
                    return LaunchActivity.H1;
                }
                return X;
            case 10:
                e eVar = ((wo8) obj).o2;
                if (eVar == null) {
                    return null;
                }
                return eVar.getParentActivity();
            case 12:
                s8a s8aVar = (s8a) obj;
                Activity ownerActivity = s8aVar.getOwnerActivity();
                if (ownerActivity == null) {
                    ownerActivity = LaunchActivity.H1;
                }
                if (ownerActivity == null) {
                    return hl.X(s8aVar.getContext());
                }
                return ownerActivity;
            case 13:
                for (Context context2 = ((sya) obj).getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        return (Activity) context2;
                    }
                }
                return null;
        }
    }

    @Override
    public final trb getResourceProvider() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return new pu0(((rv0) obj).e, (byte) 0);
            case 1:
                return new xm5((trb) new j63());
            case 2:
            case 6:
            case 7:
            case 10:
            default:
                return super.getResourceProvider();
            case 3:
                return new pu0(((wz7) obj).J0, (byte) 1);
            case 4:
                xy3 xy3Var = ((ty3) obj).y;
                Pattern pattern = xy3.P1;
                return xy3Var.J0;
            case 5:
                return ((s14) obj).H.a2;
            case 8:
                return ((h08) obj).w1;
            case 9:
                return new pu0(((t98) obj).r0, (byte) 3);
            case 11:
                return ((d7a) obj).b.s;
            case 12:
                return ((s8a) obj).J0;
        }
    }

    @Override
    public final Dialog getVisibleDialog() {
        switch (this.a) {
            case 2:
                return new su3(this, ((tu3) this.b).a.getContext());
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
                j37 j37Var = ((z27) this.b).s;
                if (j37Var != null) {
                    if (!z) {
                        return false;
                    }
                    j37Var.e(false);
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
                    ((ox7) this.b).dismiss();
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
                jgb jgbVar = ((t98) this.b).z0;
                if (jgbVar != null) {
                    jgbVar.L(eVar);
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
                jgb jgbVar = ((t98) this.b).z0;
                if (jgbVar != null) {
                    jgbVar.t(dialog);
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

    public qu0(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }

    public qu0(e eVar) {
        super(null);
        this.a = (byte) 1;
        this.b = eVar;
    }

    public qu0(wz7 wz7Var) {
        super(null);
        this.a = (byte) 3;
        this.b = wz7Var;
        this.currentAccount = wz7Var.a;
    }

    public qu0(rv0 rv0Var) {
        super(null);
        this.a = (byte) 0;
        this.b = rv0Var;
        this.currentAccount = rv0Var.N;
    }
}
