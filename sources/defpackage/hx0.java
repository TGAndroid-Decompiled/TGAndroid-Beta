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
public final class hx0 extends e {
    public final byte a;
    public Object b;

    public hx0(long j) {
        super(null);
        this.a = (byte) 6;
        this.b = new wd7(this, this, getLayoutContainer(), j);
    }

    public static a h0(hx0 hx0Var) {
        return hx0Var.actionBar;
    }

    public static void i0(LinearLayout linearLayout, TextView textView, TextView textView2, float f) {
        int i;
        if (textView != null) {
            i = textView.getPaint().getFontMetricsInt().descent;
        } else {
            i = 0;
        }
        LinearLayout.LayoutParams r = tzg.r(-2, -2, 1);
        r.topMargin = (Math.round(an.O(f)) - i) - (-textView2.getPaint().getFontMetricsInt().ascent);
        linearLayout.addView(textView2, r);
    }

    public static e k0(e eVar) {
        if (!(eVar instanceof rx1)) {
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
                return new hx0((Bundle) null);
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
                this.actionBar.setActionBarMenuOnItemClick(new t46(this, (byte) 9));
                this.actionBar.setBackButtonImage(2131231249);
                a aVar = this.actionBar;
                wd7 wd7Var = (wd7) this.b;
                if (wd7Var.a) {
                    i = 2131743885;
                } else {
                    i = 2131748274;
                }
                aVar.setTitle(qo6.M0(i, null));
                t7 a = this.actionBar.y().a(0, 2131232517);
                a.N();
                a.L = new h40(this, (byte) 16);
                a.setSearchFieldHint(qo6.M0(2131745398, null));
                a.setVisibility(8);
                e eVar = wd7Var.g;
                if (wd7Var.m == null) {
                    FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
                    wd7Var.m = frameLayout;
                    qsd.h(ord.U6, eVar.getResourceProvider(), frameLayout);
                    it4 b = wd7Var.b();
                    wd7Var.q = b;
                    wd7Var.m.addView(b, -1, -1);
                    hmb c = wd7Var.c();
                    wd7Var.o = c;
                    wd7Var.m.addView(c, -1, -1);
                    hmb a2 = wd7Var.a();
                    wd7Var.n = a2;
                    wd7Var.m.addView(a2, tzg.c(-1.0f, -1));
                    eVar.getParentActivity();
                    xh6 xh6Var = new xh6();
                    oo9 oo9Var = new oo9(eVar.getParentActivity(), null);
                    wd7Var.p = oo9Var;
                    oo9Var.setAdapter(wd7Var.f);
                    wd7Var.p.z1();
                    wd7Var.p.setLayoutManager(xh6Var);
                    wd7Var.p.setOnItemClickListener(new uo4(wd7Var, (byte) 13));
                    wd7Var.p.setOnScrollListener(wd7Var.D);
                    qsd.J(wd7Var.p, ord.c6, eVar.getResourceProvider());
                    wd7Var.m.addView(wd7Var.p, -1, -1);
                    lh3 lh3Var = new lh3();
                    lh3Var.n(350L);
                    lh3Var.o(d93.h);
                    lh3Var.C = false;
                    lh3Var.m = false;
                    wd7Var.p.setItemAnimator(lh3Var);
                }
                FrameLayout frameLayout2 = wd7Var.m;
                a aVar2 = this.actionBar;
                oo9 oo9Var2 = wd7Var.p;
                aVar2.getClass();
                aVar2.J(oo9Var2, ord.U6, ord.m8);
                wd7Var.e();
                this.fragmentView = frameLayout2;
                return frameLayout2;
            case 7:
                this.hasOwnBackground = true;
                this.actionBar.setAddToContainer(false);
                View view = new View(context);
                view.setBackgroundColor(0);
                return view;
            case 11:
                this.b = new x94(getParentActivity().getWindow(), new oga((byte) 0));
                this.actionBar.setAddToContainer(false);
                this.hasOwnBackground = true;
                pga pgaVar = new pga(context);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(1);
                linearLayout.addView(new qga(context), tzg.r(72, 80, 1));
                TextView j0 = j0(20, context, true);
                j0.setText(qo6.M0(2131745240, null));
                i0(linearLayout, null, j0, 41.8f);
                TextView j02 = j0(14, context, false);
                j02.setText(qo6.M0(2131745241, null));
                i0(linearLayout, j0, j02, 36.0f);
                TextView j03 = j0(14, context, false);
                j03.setText(qo6.M0(2131745243, null));
                i0(linearLayout, j02, j03, 35.0f);
                TextView j04 = j0(14, context, false);
                j04.setText(qo6.M0(2131745239, null));
                i0(linearLayout, j03, j04, 35.0f);
                TextView j05 = j0(14, context, true);
                j05.setText(qo6.M0(2131745242, null));
                i0(linearLayout, j04, j05, 35.0f);
                FrameLayout frameLayout3 = new FrameLayout(context);
                frameLayout3.addView(linearLayout, tzg.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
                pgaVar.addView(frameLayout3, tzg.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 64.0f));
                z71 z71Var = new z71(getResourceProvider(), context, true);
                z71Var.f();
                z71Var.i(qo6.M0(2131745244, null), false, true);
                z71Var.setOnClickListener(new pz8(this, (byte) 26));
                pgaVar.addView(z71Var, tzg.d(-1, 48.0f, 80, 22.0f, 0.0f, 22.0f, 16.0f));
                ui9 ui9Var = new ui9(pgaVar, (byte) 29);
                WeakHashMap weakHashMap = sne.a;
                kne.i(pgaVar, ui9Var);
                this.fragmentView = pgaVar;
                return pgaVar;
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
                return ((y04) this.b).a.getContext();
            case 8:
                return ((sd8) this.b).getContext();
            case 12:
                return ((qla) this.b).b.getContext();
            case 14:
                return ((geb) this.b).getContext();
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
                return ((b84) this.b).K.g1;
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
    public final zz3 getEdgeToEdgeSupportMode() {
        switch (this.a) {
            case 11:
                return zz3.c;
            default:
                return super.getEdgeToEdgeSupportMode();
        }
    }

    @Override
    public final View getFragmentView() {
        switch (this.a) {
            case 4:
                i54 i54Var = ((e54) this.b).y;
                Pattern pattern = i54.O1;
                return i54Var.b;
            case 5:
                return ((b84) this.b).K.r;
            case 10:
                return ((j29) this.b).b;
            default:
                return super.getFragmentView();
        }
    }

    @Override
    public final FrameLayout getLayoutContainer() {
        switch (this.a) {
            case 4:
                i54 i54Var = ((e54) this.b).y;
                Pattern pattern = i54.O1;
                return (FrameLayout) i54Var.b;
            case 5:
                return ((b84) this.b).K.r;
            case 10:
                return ((j29) this.b).G2;
            default:
                return super.getLayoutContainer();
        }
    }

    @Override
    public final Activity getParentActivity() {
        switch (this.a) {
            case 0:
                return ((hy0) this.b).d0;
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
                return an.X(((sd8) this.b).getContext());
            case 9:
                Activity X = an.X(((fn8) this.b).getContext());
                if (X == null) {
                    return LaunchActivity.N1;
                }
                return X;
            case 10:
                e eVar = ((j29) this.b).n2;
                if (eVar == null) {
                    return null;
                }
                return eVar.getParentActivity();
            case 13:
                fna fnaVar = (fna) this.b;
                Activity ownerActivity = fnaVar.getOwnerActivity();
                if (ownerActivity == null) {
                    ownerActivity = LaunchActivity.N1;
                }
                if (ownerActivity == null) {
                    return an.X(fnaVar.getContext());
                }
                return ownerActivity;
            case 14:
                for (Context context2 = ((geb) this.b).getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        return (Activity) context2;
                    }
                }
                return null;
        }
    }

    @Override
    public final krd getResourceProvider() {
        switch (this.a) {
            case 0:
                return new gx0(((hy0) this.b).e, (byte) 0);
            case 1:
                return new ww5((krd) new ua3());
            case 2:
            case 6:
            case 7:
            case 10:
            case 11:
            default:
                return super.getResourceProvider();
            case 3:
                return new gx0(((id8) this.b).K0, (byte) 1);
            case 4:
                i54 i54Var = ((e54) this.b).y;
                Pattern pattern = i54.O1;
                return i54Var.K0;
            case 5:
                return ((b84) this.b).K.d2;
            case 8:
                return ((sd8) this.b).m1;
            case 9:
                return new gx0(((fn8) this.b).f0, (byte) 3);
            case 12:
                return ((qla) this.b).b.s;
            case 13:
                return ((fna) this.b).K0;
        }
    }

    @Override
    public final Dialog getVisibleDialog() {
        switch (this.a) {
            case 2:
                return new x04(this, ((y04) this.b).a.getContext());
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
                return !ord.I.o();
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
        textView.setTextColor(getThemedColor(ord.A6));
        if (z) {
            textView.setTypeface(an.o());
        }
        textView.setGravity(1);
        textView.setIncludeFontPadding(false);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        textView.setLineSpacing(an.M(19.0f) - (fontMetricsInt.descent - fontMetricsInt.ascent), 1.0f);
        return textView;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        switch (this.a) {
            case 6:
                he7 he7Var = ((wd7) this.b).s;
                if (he7Var != null) {
                    if (!z) {
                        return false;
                    }
                    he7Var.e(false);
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
                x94 x94Var = (x94) this.b;
                if (x94Var != null) {
                    x94Var.h();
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
                x94 x94Var = (x94) this.b;
                if (x94Var != null) {
                    x94Var.h();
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
                x94 x94Var = (x94) this.b;
                if (x94Var != null) {
                    x94Var.a();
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
                    ((xa8) this.b).dismiss();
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
                ewb ewbVar = ((fn8) this.b).n0;
                if (ewbVar != null) {
                    ewbVar.L(eVar);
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
                ewb ewbVar = ((fn8) this.b).n0;
                if (ewbVar != null) {
                    ewbVar.t(dialog);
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

    public hx0(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }

    public hx0(Bundle bundle) {
        super(bundle);
        this.a = (byte) 11;
    }

    public hx0(e eVar) {
        super(null);
        this.a = (byte) 1;
        this.b = eVar;
    }

    public hx0(id8 id8Var) {
        super(null);
        this.a = (byte) 3;
        this.b = id8Var;
        this.currentAccount = id8Var.a;
    }

    public hx0(hy0 hy0Var) {
        super(null);
        this.a = (byte) 0;
        this.b = hy0Var;
        this.currentAccount = hy0Var.Q;
    }
}
