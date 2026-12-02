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
public final class ov0 extends e {
    public final byte a;
    public final Object b;

    public ov0(long j) {
        super(null);
        this.a = (byte) 6;
        this.b = new r47(this, this, getLayoutContainer(), j);
    }

    public static a Z(ov0 ov0Var) {
        return ov0Var.actionBar;
    }

    @Override
    public final View createView(Context context) {
        int i;
        switch (this.a) {
            case 6:
                this.actionBar.setAllowOverlayTitle(true);
                this.actionBar.setActionBarMenuOnItemClick(new yv5(this, (byte) 9));
                this.actionBar.setBackButtonImage(2131231246);
                a aVar = this.actionBar;
                r47 r47Var = (r47) this.b;
                if (r47Var.a) {
                    i = 2131744075;
                } else {
                    i = 2131748378;
                }
                aVar.setTitle(pf6.M0(i, null));
                r7 a = this.actionBar.w().a(0, 2131232506);
                a.N();
                a.I = new o20(this, (byte) 16);
                a.setSearchFieldHint(pf6.M0(2131745551, null));
                a.setVisibility(8);
                e eVar = r47Var.g;
                if (r47Var.m == null) {
                    FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
                    r47Var.m = frameLayout;
                    vub.h(xtb.a7, eVar.getResourceProvider(), frameLayout);
                    ln4 b = r47Var.b();
                    r47Var.q = b;
                    r47Var.m.addView(b, -1, -1);
                    t8b c = r47Var.c();
                    r47Var.o = c;
                    r47Var.m.addView(c, -1, -1);
                    t8b a2 = r47Var.a();
                    r47Var.n = a2;
                    r47Var.m.addView(a2, tye.c(-1.0f, -1));
                    eVar.getParentActivity();
                    v86 v86Var = new v86();
                    mc9 mc9Var = new mc9(eVar.getParentActivity(), null);
                    r47Var.p = mc9Var;
                    mc9Var.setAdapter(r47Var.f);
                    r47Var.p.y1();
                    r47Var.p.setLayoutManager(v86Var);
                    r47Var.p.setOnItemClickListener(new vj4(r47Var, (byte) 11));
                    r47Var.p.setOnScrollListener(r47Var.D);
                    vub.J(r47Var.p, xtb.i6, eVar.getResourceProvider());
                    r47Var.m.addView(r47Var.p, -1, -1);
                    yd3 yd3Var = new yd3();
                    yd3Var.n(350L);
                    yd3Var.o(j63.h);
                    yd3Var.C = false;
                    yd3Var.m = false;
                    r47Var.p.setItemAnimator(yd3Var);
                }
                FrameLayout frameLayout2 = r47Var.m;
                a aVar2 = this.actionBar;
                mc9 mc9Var2 = r47Var.p;
                aVar2.getClass();
                aVar2.J(mc9Var2, xtb.a7, xtb.s8);
                r47Var.e();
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
                return ((kw3) obj).a.getContext();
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
                return ((j34) this.b).H.d1;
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
                o04 o04Var = ((k04) obj).y;
                Pattern pattern = o04.L1;
                return o04Var.b;
            case 5:
                return ((j34) obj).H.r;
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
                o04 o04Var = ((k04) obj).y;
                Pattern pattern = o04.L1;
                return (FrameLayout) o04Var.b;
            case 5:
                return ((j34) obj).H.r;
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
                return ((ow0) obj).a0;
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
                return ol.X(((c28) obj).getContext());
            case 9:
                Activity X = ol.X(((ob8) obj).getContext());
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
                    return ol.X(laaVar.getContext());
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
                return new nv0(((ow0) obj).e, (byte) 0);
            case 1:
                return new po5((stb) new w73());
            case 2:
            case 6:
            case 7:
            case 10:
            default:
                return super.getResourceProvider();
            case 3:
                return new nv0(((r18) obj).H0, (byte) 1);
            case 4:
                o04 o04Var = ((k04) obj).y;
                Pattern pattern = o04.L1;
                return o04Var.H0;
            case 5:
                return ((j34) obj).H.a2;
            case 8:
                return ((c28) obj).A1;
            case 9:
                return new nv0(((ob8) obj).v0, (byte) 3);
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
                return new jw3(this, ((kw3) this.b).a.getContext());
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
                b57 b57Var = ((r47) this.b).s;
                if (b57Var != null) {
                    if (!z) {
                        return false;
                    }
                    b57Var.e(false);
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

    public ov0(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }

    public ov0(e eVar) {
        super(null);
        this.a = (byte) 1;
        this.b = eVar;
    }

    public ov0(r18 r18Var) {
        super(null);
        this.a = (byte) 3;
        this.b = r18Var;
        this.currentAccount = r18Var.a;
    }

    public ov0(ow0 ow0Var) {
        super(null);
        this.a = (byte) 0;
        this.b = ow0Var;
        this.currentAccount = ow0Var.N;
    }
}
