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
public final class mx0 extends e {
    public final byte a;
    public Object b;

    public mx0(long j) {
        super(null);
        this.a = (byte) 6;
        this.b = new ee7(this, this, getLayoutContainer(), j);
    }

    public static a g0(mx0 mx0Var) {
        return mx0Var.actionBar;
    }

    public static void h0(LinearLayout linearLayout, TextView textView, TextView textView2, float f) {
        int i;
        if (textView != null) {
            i = textView.getPaint().getFontMetricsInt().descent;
        } else {
            i = 0;
        }
        LinearLayout.LayoutParams r = mgf.r(-2, -2, 1);
        r.topMargin = (Math.round(cn.O(f)) - i) - (-textView2.getPaint().getFontMetricsInt().ascent);
        linearLayout.addView(textView2, r);
    }

    public static e j0(e eVar) {
        if (!(eVar instanceof yx1)) {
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
                return new mx0((Bundle) null);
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
                this.actionBar.setActionBarMenuOnItemClick(new b56(this, (byte) 9));
                this.actionBar.setBackButtonImage(2131231249);
                a aVar = this.actionBar;
                ee7 ee7Var = (ee7) this.b;
                if (ee7Var.a) {
                    i = 2131743882;
                } else {
                    i = 2131748271;
                }
                aVar.setTitle(xo6.M0(i, null));
                t7 a = this.actionBar.y().a(0, 2131232517);
                a.N();
                a.L = new j40(this, (byte) 16);
                a.setSearchFieldHint(xo6.M0(2131745395, null));
                a.setVisibility(8);
                e eVar = ee7Var.g;
                if (ee7Var.m == null) {
                    FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
                    ee7Var.m = frameLayout;
                    n9c.h(l8c.U6, eVar.getResourceProvider(), frameLayout);
                    pt4 b = ee7Var.b();
                    ee7Var.q = b;
                    ee7Var.m.addView(b, -1, -1);
                    omb c = ee7Var.c();
                    ee7Var.o = c;
                    ee7Var.m.addView(c, -1, -1);
                    omb a2 = ee7Var.a();
                    ee7Var.n = a2;
                    ee7Var.m.addView(a2, mgf.c(-1.0f, -1));
                    eVar.getParentActivity();
                    di6 di6Var = new di6();
                    uo9 uo9Var = new uo9(eVar.getParentActivity(), null);
                    ee7Var.p = uo9Var;
                    uo9Var.setAdapter(ee7Var.f);
                    ee7Var.p.z1();
                    ee7Var.p.setLayoutManager(di6Var);
                    ee7Var.p.setOnItemClickListener(new ep4(ee7Var, (byte) 13));
                    ee7Var.p.setOnScrollListener(ee7Var.D);
                    n9c.J(ee7Var.p, l8c.c6, eVar.getResourceProvider());
                    ee7Var.m.addView(ee7Var.p, -1, -1);
                    th3 th3Var = new th3();
                    th3Var.n(350L);
                    th3Var.o(m93.h);
                    th3Var.C = false;
                    th3Var.m = false;
                    ee7Var.p.setItemAnimator(th3Var);
                }
                FrameLayout frameLayout2 = ee7Var.m;
                a aVar2 = this.actionBar;
                uo9 uo9Var2 = ee7Var.p;
                aVar2.getClass();
                aVar2.J(uo9Var2, l8c.U6, l8c.m8);
                ee7Var.e();
                this.fragmentView = frameLayout2;
                return frameLayout2;
            case 7:
                this.hasOwnBackground = true;
                this.actionBar.setAddToContainer(false);
                View view = new View(context);
                view.setBackgroundColor(0);
                return view;
            case 11:
                this.b = new da4(getParentActivity().getWindow(), new vga((byte) 0));
                this.actionBar.setAddToContainer(false);
                this.hasOwnBackground = true;
                wga wgaVar = new wga(context);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(1);
                linearLayout.addView(new xga(context), mgf.r(72, 80, 1));
                TextView i0 = i0(20, context, true);
                i0.setText(xo6.M0(2131745237, null));
                h0(linearLayout, null, i0, 41.8f);
                TextView i02 = i0(14, context, false);
                i02.setText(xo6.M0(2131745238, null));
                h0(linearLayout, i0, i02, 36.0f);
                TextView i03 = i0(14, context, false);
                i03.setText(xo6.M0(2131745240, null));
                h0(linearLayout, i02, i03, 35.0f);
                TextView i04 = i0(14, context, false);
                i04.setText(xo6.M0(2131745236, null));
                h0(linearLayout, i03, i04, 35.0f);
                TextView i05 = i0(14, context, true);
                i05.setText(xo6.M0(2131745239, null));
                h0(linearLayout, i04, i05, 35.0f);
                FrameLayout frameLayout3 = new FrameLayout(context);
                frameLayout3.addView(linearLayout, mgf.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
                wgaVar.addView(frameLayout3, mgf.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 64.0f));
                f81 f81Var = new f81(getResourceProvider(), context, true);
                f81Var.f();
                f81Var.i(xo6.M0(2131745241, null), false, true);
                f81Var.setOnClickListener(new h29(this, (byte) 25));
                wgaVar.addView(f81Var, mgf.d(-1, 48.0f, 80, 22.0f, 0.0f, 22.0f, 16.0f));
                jk9 jk9Var = new jk9(wgaVar, (byte) 28);
                WeakHashMap weakHashMap = m4d.a;
                e4d.i(wgaVar, jk9Var);
                this.fragmentView = wgaVar;
                return wgaVar;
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
                return ((d14) this.b).a.getContext();
            case 8:
                return ((xd8) this.b).getContext();
            case 12:
                return ((yla) this.b).b.getContext();
            case 14:
                return ((meb) this.b).getContext();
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
                return ((h84) this.b).K.g1;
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
    public final f04 getEdgeToEdgeSupportMode() {
        switch (this.a) {
            case 11:
                return f04.c;
            default:
                return super.getEdgeToEdgeSupportMode();
        }
    }

    @Override
    public final View getFragmentView() {
        switch (this.a) {
            case 4:
                o54 o54Var = ((k54) this.b).y;
                Pattern pattern = o54.O1;
                return o54Var.b;
            case 5:
                return ((h84) this.b).K.r;
            case 10:
                return ((n29) this.b).b;
            default:
                return super.getFragmentView();
        }
    }

    @Override
    public final FrameLayout getLayoutContainer() {
        switch (this.a) {
            case 4:
                o54 o54Var = ((k54) this.b).y;
                Pattern pattern = o54.O1;
                return (FrameLayout) o54Var.b;
            case 5:
                return ((h84) this.b).K.r;
            case 10:
                return ((n29) this.b).G2;
            default:
                return super.getLayoutContainer();
        }
    }

    @Override
    public final Activity getParentActivity() {
        switch (this.a) {
            case 0:
                return ((my0) this.b).d0;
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
                return LaunchActivity.O1;
            case 4:
            case 5:
            case 6:
            case 7:
            case 11:
            case 12:
            default:
                return super.getParentActivity();
            case 8:
                return cn.X(((xd8) this.b).getContext());
            case 9:
                Activity X = cn.X(((jn8) this.b).getContext());
                if (X == null) {
                    return LaunchActivity.O1;
                }
                return X;
            case 10:
                e eVar = ((n29) this.b).n2;
                if (eVar == null) {
                    return null;
                }
                return eVar.getParentActivity();
            case 13:
                nna nnaVar = (nna) this.b;
                Activity ownerActivity = nnaVar.getOwnerActivity();
                if (ownerActivity == null) {
                    ownerActivity = LaunchActivity.O1;
                }
                if (ownerActivity == null) {
                    return cn.X(nnaVar.getContext());
                }
                return ownerActivity;
            case 14:
                for (Context context2 = ((meb) this.b).getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        return (Activity) context2;
                    }
                }
                return null;
        }
    }

    @Override
    public final h8c getResourceProvider() {
        switch (this.a) {
            case 0:
                return new lx0(((my0) this.b).e, (byte) 0);
            case 1:
                return new fx5((h8c) new cb3());
            case 2:
            case 6:
            case 7:
            case 10:
            case 11:
            default:
                return super.getResourceProvider();
            case 3:
                return new lx0(((nd8) this.b).K0, (byte) 1);
            case 4:
                o54 o54Var = ((k54) this.b).y;
                Pattern pattern = o54.O1;
                return o54Var.K0;
            case 5:
                return ((h84) this.b).K.d2;
            case 8:
                return ((xd8) this.b).m1;
            case 9:
                return new lx0(((jn8) this.b).f0, (byte) 3);
            case 12:
                return ((yla) this.b).b.s;
            case 13:
                return ((nna) this.b).K0;
        }
    }

    @Override
    public final Dialog getVisibleDialog() {
        switch (this.a) {
            case 2:
                return new c14(this, ((d14) this.b).a.getContext());
            default:
                return super.getVisibleDialog();
        }
    }

    public final TextView i0(int i, Context context, boolean z) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, i);
        textView.setTextColor(getThemedColor(l8c.A6));
        if (z) {
            textView.setTypeface(cn.o());
        }
        textView.setGravity(1);
        textView.setIncludeFontPadding(false);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        textView.setLineSpacing(cn.M(19.0f) - (fontMetricsInt.descent - fontMetricsInt.ascent), 1.0f);
        return textView;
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
                return !l8c.I.o();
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

    @Override
    public final boolean onBackPressed(boolean z) {
        switch (this.a) {
            case 6:
                pe7 pe7Var = ((ee7) this.b).s;
                if (pe7Var != null) {
                    if (!z) {
                        return false;
                    }
                    pe7Var.e(false);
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
                da4 da4Var = (da4) this.b;
                if (da4Var != null) {
                    da4Var.h();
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
                da4 da4Var = (da4) this.b;
                if (da4Var != null) {
                    da4Var.h();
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
                da4 da4Var = (da4) this.b;
                if (da4Var != null) {
                    da4Var.a();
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
                    ((bb8) this.b).dismiss();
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
                lwb lwbVar = ((jn8) this.b).n0;
                if (lwbVar != null) {
                    lwbVar.L(eVar);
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
                lwb lwbVar = ((jn8) this.b).n0;
                if (lwbVar != null) {
                    lwbVar.t(dialog);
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

    public mx0(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }

    public mx0(Bundle bundle) {
        super(bundle);
        this.a = (byte) 11;
    }

    public mx0(e eVar) {
        super(null);
        this.a = (byte) 1;
        this.b = eVar;
    }

    public mx0(nd8 nd8Var) {
        super(null);
        this.a = (byte) 3;
        this.b = nd8Var;
        this.currentAccount = nd8Var.a;
    }

    public mx0(my0 my0Var) {
        super(null);
        this.a = (byte) 0;
        this.b = my0Var;
        this.currentAccount = my0Var.Q;
    }
}
