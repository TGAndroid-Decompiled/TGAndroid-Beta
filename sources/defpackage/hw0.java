package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.WeakHashMap;
import java.util.regex.Pattern;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class hw0 extends e {
    public final byte a;
    public Object b;

    public hw0(long j) {
        super(null);
        this.a = (byte) 6;
        this.b = new g87(this, this, getLayoutContainer(), j);
    }

    public static a h0(hw0 hw0Var) {
        return hw0Var.actionBar;
    }

    public static void i0(LinearLayout linearLayout, TextView textView, TextView textView2, float f) {
        int i;
        if (textView != null) {
            i = textView.getPaint().getFontMetricsInt().descent;
        } else {
            i = 0;
        }
        LinearLayout.LayoutParams r = euh.r(-2, -2, 1);
        r.topMargin = (Math.round(nm.O(f)) - i) - (-textView2.getPaint().getFontMetricsInt().ascent);
        linearLayout.addView(textView2, r);
    }

    public static e k0(e eVar) {
        if (!(eVar instanceof yv1)) {
            return eVar;
        }
        Bundle arguments = eVar.getArguments();
        if (arguments != null) {
            long j = arguments.getLong("user_id", 0L);
            if (j != 777000 && j != 489000) {
                return eVar;
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && !sharedInstance.isHangingUp() && sharedInstance.getCallState() != 15) {
                return new hw0((Bundle) null);
            }
            return eVar;
        }
        return eVar;
    }

    @Override
    public final View createView(Context context) {
        int i;
        switch (this.a) {
            case 6:
                this.actionBar.setAllowOverlayTitle(true);
                this.actionBar.setActionBarMenuOnItemClick(new gz5(this, (byte) 9));
                this.actionBar.setBackButtonImage(2131231249);
                a aVar = this.actionBar;
                g87 g87Var = (g87) this.b;
                if (g87Var.a) {
                    i = 2131743851;
                } else {
                    i = 2131748241;
                }
                aVar.setTitle(fj6.M0(i, null));
                r7 a = this.actionBar.y().a(0, 2131232517);
                a.O();
                a.L = new s30(this, (byte) 16);
                a.setSearchFieldHint(fj6.M0(2131745365, null));
                a.setVisibility(8);
                e eVar = g87Var.g;
                if (g87Var.m == null) {
                    FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
                    g87Var.m = frameLayout;
                    ane.h(yle.U6, eVar.getResourceProvider(), frameLayout);
                    lp4 b = g87Var.b();
                    g87Var.q = b;
                    g87Var.m.addView(b, -1, -1);
                    scb c = g87Var.c();
                    g87Var.o = c;
                    g87Var.m.addView(c, -1, -1);
                    scb a2 = g87Var.a();
                    g87Var.n = a2;
                    g87Var.m.addView(a2, euh.c(-1.0f, -1));
                    eVar.getParentActivity();
                    xb6 xb6Var = new xb6();
                    ch9 ch9Var = new ch9(eVar.getParentActivity(), null);
                    g87Var.p = ch9Var;
                    ch9Var.setAdapter(g87Var.f);
                    g87Var.p.z1();
                    g87Var.p.setLayoutManager(xb6Var);
                    g87Var.p.setOnItemClickListener(new el4(g87Var, (byte) 13));
                    g87Var.p.setOnScrollListener(g87Var.D);
                    ane.J(g87Var.p, yle.c6, eVar.getResourceProvider());
                    g87Var.m.addView(g87Var.p, -1, -1);
                    re3 re3Var = new re3();
                    re3Var.n(350L);
                    re3Var.o(i63.h);
                    re3Var.C = false;
                    re3Var.m = false;
                    g87Var.p.setItemAnimator(re3Var);
                }
                FrameLayout frameLayout2 = g87Var.m;
                a aVar2 = this.actionBar;
                ch9 ch9Var2 = g87Var.p;
                aVar2.getClass();
                aVar2.K(ch9Var2, yle.U6, yle.m8);
                g87Var.e();
                this.fragmentView = frameLayout2;
                return frameLayout2;
            case 7:
                this.hasOwnBackground = true;
                this.actionBar.setAddToContainer(false);
                View view = new View(context);
                view.setBackgroundColor(0);
                return view;
            case 11:
                this.b = new i64(getParentActivity().getWindow(), new yu9((byte) 29));
                this.actionBar.setAddToContainer(false);
                this.hasOwnBackground = true;
                p8a p8aVar = new p8a(context, (byte) 0);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(1);
                linearLayout.addView(new q8a(context), euh.r(72, 80, 1));
                TextView j0 = j0(20, context, true);
                j0.setText(fj6.M0(2131745207, null));
                i0(linearLayout, null, j0, 41.8f);
                TextView j02 = j0(14, context, false);
                j02.setText(fj6.M0(2131745208, null));
                i0(linearLayout, j0, j02, 36.0f);
                TextView j03 = j0(14, context, false);
                j03.setText(fj6.M0(2131745210, null));
                i0(linearLayout, j02, j03, 35.0f);
                TextView j04 = j0(14, context, false);
                j04.setText(fj6.M0(2131745206, null));
                i0(linearLayout, j03, j04, 35.0f);
                TextView j05 = j0(14, context, true);
                j05.setText(fj6.M0(2131745209, null));
                i0(linearLayout, j04, j05, 35.0f);
                FrameLayout frameLayout3 = new FrameLayout(context);
                frameLayout3.addView(linearLayout, euh.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
                p8aVar.addView(frameLayout3, euh.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 64.0f));
                w61 w61Var = new w61(getResourceProvider(), context, true);
                w61Var.f();
                w61Var.i(fj6.M0(2131745211, null), false, true);
                w61Var.setOnClickListener(new xs8(this, (byte) 26));
                p8aVar.addView(w61Var, euh.d(-1, 48.0f, 80, 22.0f, 0.0f, 22.0f, 16.0f));
                w6a w6aVar = new w6a(p8aVar, (byte) 1);
                WeakHashMap weakHashMap = cif.a;
                uhf.i(p8aVar, w6aVar);
                this.fragmentView = p8aVar;
                return p8aVar;
            default:
                return super.createView(context);
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        switch (this.a) {
            case 11:
                return false;
            default:
                return super.drawEdgeNavigationBar();
        }
    }

    @Override
    public final Context getContext() {
        switch (this.a) {
            case 2:
                return ((xx3) this.b).a.getContext();
            case 8:
                return ((q78) this.b).getContext();
            case 12:
                return ((ida) this.b).b.getContext();
            case 14:
                return ((v4b) this.b).getContext();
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
            case 11:
            case 13:
            default:
                return super.getCurrentAccount();
            case 4:
                return this.currentAccount;
            case 5:
                return ((n44) this.b).K.g1;
            case 8:
                return this.currentAccount;
            case 10:
                return this.currentAccount;
            case 12:
                return this.currentAccount;
            case 14:
                return this.currentAccount;
        }
    }

    @Override
    public final zw3 getEdgeToEdgeSupportMode() {
        switch (this.a) {
            case 11:
                return zw3.c;
            default:
                return super.getEdgeToEdgeSupportMode();
        }
    }

    @Override
    public final View getFragmentView() {
        switch (this.a) {
            case 4:
                f24 f24Var = ((b24) this.b).y;
                Pattern pattern = f24.O1;
                return f24Var.b;
            case 5:
                return ((n44) this.b).K.r;
            case 10:
                return ((pv8) this.b).b;
            default:
                return super.getFragmentView();
        }
    }

    @Override
    public final FrameLayout getLayoutContainer() {
        switch (this.a) {
            case 4:
                f24 f24Var = ((b24) this.b).y;
                Pattern pattern = f24.O1;
                return (FrameLayout) f24Var.b;
            case 5:
                return ((n44) this.b).K.r;
            case 10:
                return ((pv8) this.b).G2;
            default:
                return super.getLayoutContainer();
        }
    }

    @Override
    public final Activity getParentActivity() {
        switch (this.a) {
            case 0:
                return ((hx0) this.b).d0;
            case 1:
                return ((e) this.b).getParentActivity();
            case 2:
                for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                    if (context instanceof Activity) {
                        return (Activity) context;
                    }
                }
                return null;
            case 3:
                return LaunchActivity.N1;
            case 4:
            case 5:
            case 6:
            case 7:
            case 11:
            case 12:
            default:
                return super.getParentActivity();
            case 8:
                return nm.X(((q78) this.b).getContext());
            case 9:
                Activity X = nm.X(((tg8) this.b).getContext());
                if (X == null) {
                    return LaunchActivity.N1;
                }
                return X;
            case 10:
                e eVar = ((pv8) this.b).n2;
                if (eVar == null) {
                    return null;
                }
                return eVar.getParentActivity();
            case 13:
                xea xeaVar = (xea) this.b;
                Activity ownerActivity = xeaVar.getOwnerActivity();
                if (ownerActivity == null) {
                    ownerActivity = LaunchActivity.N1;
                }
                if (ownerActivity == null) {
                    return nm.X(xeaVar.getContext());
                }
                return ownerActivity;
            case 14:
                for (Context context2 = ((v4b) this.b).getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        return (Activity) context2;
                    }
                }
                return null;
        }
    }

    @Override
    public final ule getResourceProvider() {
        switch (this.a) {
            case 0:
                return new gw0(((hx0) this.b).e, (byte) 0);
            case 1:
                return new jr5((ule) new y73());
            case 2:
            case 6:
            case 7:
            case 10:
            case 11:
            default:
                return super.getResourceProvider();
            case 3:
                return new gw0(((g78) this.b).K0, (byte) 1);
            case 4:
                f24 f24Var = ((b24) this.b).y;
                Pattern pattern = f24.O1;
                return f24Var.K0;
            case 5:
                return ((n44) this.b).K.d2;
            case 8:
                return ((q78) this.b).m1;
            case 9:
                return new gw0(((tg8) this.b).f0, (byte) 3);
            case 12:
                return ((ida) this.b).b.s;
            case 13:
                return ((xea) this.b).K0;
        }
    }

    @Override
    public final Dialog getVisibleDialog() {
        switch (this.a) {
            case 2:
                return new wx3(this, ((xx3) this.b).a.getContext());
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
            case 11:
                return !yle.I.o();
            default:
                return super.isLightStatusBar();
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        switch (this.a) {
            case 11:
                return true;
            default:
                return super.isSupportEdgeToEdge();
        }
    }

    public final TextView j0(int i, Context context, boolean z) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, i);
        textView.setTextColor(getThemedColor(yle.A6));
        if (z) {
            textView.setTypeface(nm.o());
        }
        textView.setGravity(1);
        textView.setIncludeFontPadding(false);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        textView.setLineSpacing(nm.M(19.0f) - (fontMetricsInt.descent - fontMetricsInt.ascent), 1.0f);
        return textView;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        switch (this.a) {
            case 6:
                p87 p87Var = ((g87) this.b).s;
                if (p87Var != null) {
                    if (!z) {
                        return false;
                    }
                    p87Var.e(false);
                    return false;
                }
                return true;
            default:
                return super.onBackPressed(z);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        switch (this.a) {
            case 11:
                super.onFragmentDestroy();
                i64 i64Var = (i64) this.b;
                if (i64Var != null) {
                    i64Var.g();
                    return;
                }
                return;
            default:
                super.onFragmentDestroy();
                return;
        }
    }

    @Override
    public final void onPause() {
        switch (this.a) {
            case 11:
                super.onPause();
                i64 i64Var = (i64) this.b;
                if (i64Var != null) {
                    i64Var.g();
                    return;
                }
                return;
            default:
                super.onPause();
                return;
        }
    }

    @Override
    public final void onResume() {
        switch (this.a) {
            case 11:
                super.onResume();
                i64 i64Var = (i64) this.b;
                if (i64Var != null) {
                    i64Var.a();
                    return;
                }
                return;
            default:
                super.onResume();
                return;
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        switch (this.a) {
            case 7:
                if (z && z2) {
                    ((x48) this.b).dismiss();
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
                e R = LaunchActivity.R();
                if (R == 0) {
                    return false;
                }
                ?? obj = new Object();
                obj.a = true;
                R.showAsSheet(eVar, obj);
                return true;
            case 9:
                lmb lmbVar = ((tg8) this.b).n0;
                if (lmbVar != null) {
                    lmbVar.L(eVar);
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
                lmb lmbVar = ((tg8) this.b).n0;
                if (lmbVar != null) {
                    lmbVar.t(dialog);
                } else if (dialog != null) {
                    dialog.show();
                }
                return dialog;
            case 10:
                dialog.show();
                return dialog;
            case 14:
                dialog.show();
                return dialog;
            default:
                return super.showDialog(dialog);
        }
    }

    public hw0(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }

    public hw0(Bundle bundle) {
        super(bundle);
        this.a = (byte) 11;
    }

    public hw0(e eVar) {
        super(null);
        this.a = (byte) 1;
        this.b = eVar;
    }

    public hw0(g78 g78Var) {
        super(null);
        this.a = (byte) 3;
        this.b = g78Var;
        this.currentAccount = g78Var.a;
    }

    public hw0(hx0 hx0Var) {
        super(null);
        this.a = (byte) 0;
        this.b = hx0Var;
        this.currentAccount = hx0Var.Q;
    }
}
