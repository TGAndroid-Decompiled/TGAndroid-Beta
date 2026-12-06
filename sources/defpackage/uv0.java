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
public final class uv0 extends e {
    public final byte a;
    public final Object b;

    public uv0(long j) {
        super(null);
        this.a = (byte) 6;
        this.b = new i57(this, this, getLayoutContainer(), j);
    }

    public static a Z(uv0 uv0Var) {
        return uv0Var.actionBar;
    }

    @Override
    public final View createView(Context context) {
        int i;
        switch (this.a) {
            case 6:
                this.actionBar.setAllowOverlayTitle(true);
                this.actionBar.setActionBarMenuOnItemClick(new mw5(this, (byte) 9));
                this.actionBar.setBackButtonImage(2131231246);
                a aVar = this.actionBar;
                i57 i57Var = (i57) this.b;
                if (i57Var.a) {
                    i = 2131744031;
                } else {
                    i = 2131748379;
                }
                aVar.setTitle(fg6.M0(i, null));
                t7 a = this.actionBar.x().a(0, 2131232510);
                a.N();
                a.I = new u20(this, (byte) 16);
                a.setSearchFieldHint(fg6.M0(2131745509, null));
                a.setVisibility(8);
                e eVar = i57Var.g;
                if (i57Var.m == null) {
                    FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
                    i57Var.m = frameLayout;
                    qwb.h(svb.a7, eVar.getResourceProvider(), frameLayout);
                    wn4 b = i57Var.b();
                    i57Var.q = b;
                    i57Var.m.addView(b, -1, -1);
                    pab c = i57Var.c();
                    i57Var.o = c;
                    i57Var.m.addView(c, -1, -1);
                    pab a2 = i57Var.a();
                    i57Var.n = a2;
                    i57Var.m.addView(a2, n0f.c(-1.0f, -1));
                    eVar.getParentActivity();
                    l96 l96Var = new l96();
                    ce9 ce9Var = new ce9(eVar.getParentActivity(), null);
                    i57Var.p = ce9Var;
                    ce9Var.setAdapter(i57Var.f);
                    i57Var.p.y1();
                    i57Var.p.setLayoutManager(l96Var);
                    i57Var.p.setOnItemClickListener(new hk4(i57Var, (byte) 11));
                    i57Var.p.setOnScrollListener(i57Var.D);
                    qwb.J(i57Var.p, svb.i6, eVar.getResourceProvider());
                    i57Var.m.addView(i57Var.p, -1, -1);
                    ee3 ee3Var = new ee3();
                    ee3Var.n(350L);
                    ee3Var.o(n63.h);
                    ee3Var.C = false;
                    ee3Var.m = false;
                    i57Var.p.setItemAnimator(ee3Var);
                }
                FrameLayout frameLayout2 = i57Var.m;
                a aVar2 = this.actionBar;
                ce9 ce9Var2 = i57Var.p;
                aVar2.getClass();
                aVar2.I(ce9Var2, svb.a7, svb.s8);
                i57Var.e();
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
                return ((qw3) obj).a.getContext();
            case 8:
                return ((q38) obj).getContext();
            case 11:
                return ((oaa) obj).b.getContext();
            case 13:
                return ((m2b) obj).getContext();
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
                return ((o34) this.b).H.d1;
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
                t04 t04Var = ((p04) obj).y;
                Pattern pattern = t04.L1;
                return t04Var.b;
            case 5:
                return ((o34) obj).H.r;
            case 10:
                return ((gs8) obj).b;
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
                t04 t04Var = ((p04) obj).y;
                Pattern pattern = t04.L1;
                return (FrameLayout) t04Var.b;
            case 5:
                return ((o34) obj).H.r;
            case 10:
                return ((gs8) obj).D2;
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
                return ((uw0) obj).a0;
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
                return ul.X(((q38) obj).getContext());
            case 9:
                Activity X = ul.X(((dd8) obj).getContext());
                if (X == null) {
                    return LaunchActivity.H1;
                }
                return X;
            case 10:
                e eVar = ((gs8) obj).k2;
                if (eVar == null) {
                    return null;
                }
                return eVar.getParentActivity();
            case 12:
                eca ecaVar = (eca) obj;
                Activity ownerActivity = ecaVar.getOwnerActivity();
                if (ownerActivity == null) {
                    ownerActivity = LaunchActivity.H1;
                }
                if (ownerActivity == null) {
                    return ul.X(ecaVar.getContext());
                }
                return ownerActivity;
            case 13:
                for (Context context2 = ((m2b) obj).getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        return (Activity) context2;
                    }
                }
                return null;
        }
    }

    @Override
    public final nvb getResourceProvider() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return new tv0(((uw0) obj).e, (byte) 0);
            case 1:
                return new dp5((nvb) new b83());
            case 2:
            case 6:
            case 7:
            case 10:
            default:
                return super.getResourceProvider();
            case 3:
                return new tv0(((f38) obj).H0, (byte) 1);
            case 4:
                t04 t04Var = ((p04) obj).y;
                Pattern pattern = t04.L1;
                return t04Var.H0;
            case 5:
                return ((o34) obj).H.a2;
            case 8:
                return ((q38) obj).g1;
            case 9:
                return new tv0(((dd8) obj).b0, (byte) 3);
            case 11:
                return ((oaa) obj).b.s;
            case 12:
                return ((eca) obj).H0;
        }
    }

    @Override
    public final Dialog getVisibleDialog() {
        switch (this.a) {
            case 2:
                return new pw3(this, ((qw3) this.b).a.getContext());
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
                s57 s57Var = ((i57) this.b).s;
                if (s57Var != null) {
                    if (!z) {
                        return false;
                    }
                    s57Var.e(false);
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
                    ((y08) this.b).dismiss();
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
                dkb dkbVar = ((dd8) this.b).j0;
                if (dkbVar != null) {
                    dkbVar.L(eVar);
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
                dkb dkbVar = ((dd8) this.b).j0;
                if (dkbVar != null) {
                    dkbVar.u(dialog);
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

    public uv0(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }

    public uv0(e eVar) {
        super(null);
        this.a = (byte) 1;
        this.b = eVar;
    }

    public uv0(f38 f38Var) {
        super(null);
        this.a = (byte) 3;
        this.b = f38Var;
        this.currentAccount = f38Var.a;
    }

    public uv0(uw0 uw0Var) {
        super(null);
        this.a = (byte) 0;
        this.b = uw0Var;
        this.currentAccount = uw0Var.N;
    }
}
