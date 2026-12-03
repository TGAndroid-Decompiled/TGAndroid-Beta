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
        this.b = new s47(this, this, getLayoutContainer(), j);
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
                this.actionBar.setActionBarMenuOnItemClick(new zv5(this, (byte) 9));
                this.actionBar.setBackButtonImage(2131231246);
                a aVar = this.actionBar;
                s47 s47Var = (s47) this.b;
                if (s47Var.a) {
                    i = 2131744073;
                } else {
                    i = 2131748378;
                }
                aVar.setTitle(qf6.M0(i, null));
                r7 a = this.actionBar.w().a(0, 2131232506);
                a.N();
                a.I = new p20(this, (byte) 16);
                a.setSearchFieldHint(qf6.M0(2131745549, null));
                a.setVisibility(8);
                e eVar = s47Var.g;
                if (s47Var.m == null) {
                    FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
                    s47Var.m = frameLayout;
                    uub.h(wtb.a7, eVar.getResourceProvider(), frameLayout);
                    mn4 b = s47Var.b();
                    s47Var.q = b;
                    s47Var.m.addView(b, -1, -1);
                    t8b c = s47Var.c();
                    s47Var.o = c;
                    s47Var.m.addView(c, -1, -1);
                    t8b a2 = s47Var.a();
                    s47Var.n = a2;
                    s47Var.m.addView(a2, sye.c(-1.0f, -1));
                    eVar.getParentActivity();
                    w86 w86Var = new w86();
                    mc9 mc9Var = new mc9(eVar.getParentActivity(), null);
                    s47Var.p = mc9Var;
                    mc9Var.setAdapter(s47Var.f);
                    s47Var.p.y1();
                    s47Var.p.setLayoutManager(w86Var);
                    s47Var.p.setOnItemClickListener(new vj4(s47Var, (byte) 11));
                    s47Var.p.setOnScrollListener(s47Var.D);
                    uub.J(s47Var.p, wtb.i6, eVar.getResourceProvider());
                    s47Var.m.addView(s47Var.p, -1, -1);
                    zd3 zd3Var = new zd3();
                    zd3Var.n(350L);
                    zd3Var.o(k63.h);
                    zd3Var.C = false;
                    zd3Var.m = false;
                    s47Var.p.setItemAnimator(zd3Var);
                }
                FrameLayout frameLayout2 = s47Var.m;
                a aVar2 = this.actionBar;
                mc9 mc9Var2 = s47Var.p;
                aVar2.getClass();
                aVar2.J(mc9Var2, wtb.a7, wtb.s8);
                s47Var.e();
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
                return ((lw3) obj).a.getContext();
            case 8:
                return ((c28) obj).getContext();
            case 11:
                return ((w8a) obj).b.getContext();
            case 13:
                return ((q0b) obj).getContext();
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
                return ((qq8) obj).b;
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
                return ((qq8) obj).D2;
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
                return pl.X(((c28) obj).getContext());
            case 9:
                Activity X = pl.X(((ob8) obj).getContext());
                if (X == null) {
                    return LaunchActivity.H1;
                }
                return X;
            case 10:
                e eVar = ((qq8) obj).k2;
                if (eVar == null) {
                    return null;
                }
                return eVar.getParentActivity();
            case 12:
                laa laaVar = (laa) obj;
                Activity ownerActivity = laaVar.getOwnerActivity();
                if (ownerActivity == null) {
                    ownerActivity = LaunchActivity.H1;
                }
                if (ownerActivity == null) {
                    return pl.X(laaVar.getContext());
                }
                return ownerActivity;
            case 13:
                for (Context context2 = ((q0b) obj).getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        return (Activity) context2;
                    }
                }
                return null;
        }
    }

    @Override
    public final stb getResourceProvider() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return new ov0(((pw0) obj).e, (byte) 0);
            case 1:
                return new qo5((stb) new x73());
            case 2:
            case 6:
            case 7:
            case 10:
            default:
                return super.getResourceProvider();
            case 3:
                return new ov0(((r18) obj).H0, (byte) 1);
            case 4:
                p04 p04Var = ((l04) obj).y;
                Pattern pattern = p04.L1;
                return p04Var.H0;
            case 5:
                return ((k34) obj).H.a2;
            case 8:
                return ((c28) obj).A1;
            case 9:
                return new ov0(((ob8) obj).v0, (byte) 3);
            case 11:
                return ((w8a) obj).b.s;
            case 12:
                return ((laa) obj).H0;
        }
    }

    @Override
    public final Dialog getVisibleDialog() {
        switch (this.a) {
            case 2:
                return new kw3(this, ((lw3) this.b).a.getContext());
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
                c57 c57Var = ((s47) this.b).s;
                if (c57Var != null) {
                    if (!z) {
                        return false;
                    }
                    c57Var.e(false);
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
                    ((jz7) this.b).dismiss();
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
                hib hibVar = ((ob8) this.b).D0;
                if (hibVar != null) {
                    hibVar.L(eVar);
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
                hib hibVar = ((ob8) this.b).D0;
                if (hibVar != null) {
                    hibVar.t(dialog);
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

    public pv0(r18 r18Var) {
        super(null);
        this.a = (byte) 3;
        this.b = r18Var;
        this.currentAccount = r18Var.a;
    }

    public pv0(pw0 pw0Var) {
        super(null);
        this.a = (byte) 0;
        this.b = pw0Var;
        this.currentAccount = pw0Var.N;
    }
}
