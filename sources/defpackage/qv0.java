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
public final class qv0 extends e {
    public final byte a;
    public final Object b;

    public qv0(long j) {
        super(null);
        this.a = (byte) 6;
        this.b = new r27(this, this, getLayoutContainer(), j);
    }

    public static a Z(qv0 qv0Var) {
        return qv0Var.actionBar;
    }

    @Override
    public final View createView(Context context) {
        int i;
        switch (this.a) {
            case 6:
                this.actionBar.setAllowOverlayTitle(true);
                this.actionBar.setActionBarMenuOnItemClick(new tn5(this, (byte) 10));
                this.actionBar.setBackButtonImage(2131231244);
                a aVar = this.actionBar;
                r27 r27Var = (r27) this.b;
                if (r27Var.a) {
                    i = 2131744057;
                } else {
                    i = 2131748357;
                }
                aVar.setTitle(nd6.M0(i, null));
                r7 a = this.actionBar.u().a(0, 2131232503);
                a.N();
                a.I = new q20(this, (byte) 16);
                a.setSearchFieldHint(nd6.M0(2131745532, null));
                a.setVisibility(8);
                e eVar = r27Var.g;
                if (r27Var.m == null) {
                    FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
                    r27Var.m = frameLayout;
                    asb.h(brb.a7, eVar.getResourceProvider(), frameLayout);
                    xl4 b = r27Var.b();
                    r27Var.q = b;
                    r27Var.m.addView(b, -1, -1);
                    v5b c = r27Var.c();
                    r27Var.o = c;
                    r27Var.m.addView(c, -1, -1);
                    v5b a2 = r27Var.a();
                    r27Var.n = a2;
                    r27Var.m.addView(a2, dve.c(-1.0f, -1));
                    eVar.getParentActivity();
                    v66 v66Var = new v66();
                    u99 u99Var = new u99(eVar.getParentActivity(), null);
                    r27Var.p = u99Var;
                    u99Var.setAdapter(r27Var.f);
                    r27Var.p.t1();
                    r27Var.p.setLayoutManager(v66Var);
                    r27Var.p.setOnItemClickListener(new mh4(r27Var, (byte) 12));
                    r27Var.p.setOnScrollListener(r27Var.D);
                    asb.J(r27Var.p, brb.i6, eVar.getResourceProvider());
                    r27Var.m.addView(r27Var.p, -1, -1);
                    hd3 hd3Var = new hd3();
                    hd3Var.n(350L);
                    hd3Var.o(r53.h);
                    hd3Var.C = false;
                    hd3Var.m = false;
                    r27Var.p.setItemAnimator(hd3Var);
                }
                FrameLayout frameLayout2 = r27Var.m;
                a aVar2 = this.actionBar;
                u99 u99Var2 = r27Var.p;
                aVar2.getClass();
                aVar2.G(u99Var2, brb.a7, brb.s8);
                r27Var.e();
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
                return ((ov3) obj).a.getContext();
            case 8:
                return ((mz7) obj).getContext();
            case 11:
                return ((d6a) obj).b.getContext();
            case 13:
                return ((sxa) obj).getContext();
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
                return ((l24) this.b).H.d1;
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
                qz3 qz3Var = ((mz3) obj).y;
                Pattern pattern = qz3.P1;
                return qz3Var.b;
            case 5:
                return ((l24) obj).H.r;
            case 10:
                return ((wn8) obj).b;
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
                qz3 qz3Var = ((mz3) obj).y;
                Pattern pattern = qz3.P1;
                return (FrameLayout) qz3Var.b;
            case 5:
                return ((l24) obj).H.r;
            case 10:
                return ((wn8) obj).H2;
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
                return ((qw0) obj).a0;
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
                return hm.W(((mz7) obj).getContext());
            case 9:
                Activity W = hm.W(((x88) obj).getContext());
                if (W == null) {
                    return LaunchActivity.H1;
                }
                return W;
            case 10:
                e eVar = ((wn8) obj).o2;
                if (eVar == null) {
                    return null;
                }
                return eVar.getParentActivity();
            case 12:
                s7a s7aVar = (s7a) obj;
                Activity ownerActivity = s7aVar.getOwnerActivity();
                if (ownerActivity == null) {
                    ownerActivity = LaunchActivity.H1;
                }
                if (ownerActivity == null) {
                    return hm.W(s7aVar.getContext());
                }
                return ownerActivity;
            case 13:
                for (Context context2 = ((sxa) obj).getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        return (Activity) context2;
                    }
                }
                return null;
        }
    }

    @Override
    public final wqb getResourceProvider() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return new pv0(((qw0) obj).e, (byte) 0);
            case 1:
                return new om5((wqb) new f73());
            case 2:
            case 6:
            case 7:
            case 10:
            default:
                return super.getResourceProvider();
            case 3:
                return new pv0(((az7) obj).J0, (byte) 1);
            case 4:
                qz3 qz3Var = ((mz3) obj).y;
                Pattern pattern = qz3.P1;
                return qz3Var.J0;
            case 5:
                return ((l24) obj).H.a2;
            case 8:
                return ((mz7) obj).w1;
            case 9:
                return new pv0(((x88) obj).r0, (byte) 3);
            case 11:
                return ((d6a) obj).b.s;
            case 12:
                return ((s7a) obj).J0;
        }
    }

    @Override
    public final Dialog getVisibleDialog() {
        switch (this.a) {
            case 2:
                return new nv3(this, ((ov3) this.b).a.getContext());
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
                b37 b37Var = ((r27) this.b).s;
                if (b37Var != null) {
                    if (!z) {
                        return false;
                    }
                    b37Var.e(false);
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
                    ((rw7) this.b).dismiss();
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
                lfb lfbVar = ((x88) this.b).z0;
                if (lfbVar != null) {
                    lfbVar.L(eVar);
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
                lfb lfbVar = ((x88) this.b).z0;
                if (lfbVar != null) {
                    lfbVar.t(dialog);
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

    public qv0(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }

    public qv0(e eVar) {
        super(null);
        this.a = (byte) 1;
        this.b = eVar;
    }

    public qv0(az7 az7Var) {
        super(null);
        this.a = (byte) 3;
        this.b = az7Var;
        this.currentAccount = az7Var.a;
    }

    public qv0(qw0 qw0Var) {
        super(null);
        this.a = (byte) 0;
        this.b = qw0Var;
        this.currentAccount = qw0Var.N;
    }
}
