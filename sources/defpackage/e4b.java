package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.SmsReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_requestSimBind;
import org.telegram.tlgen.TLMethod_account_requestSimBindNative;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class e4b extends e implements f38 {
    public yj9 a;
    public TextView b;
    public TextView c;
    public f81 d;
    public f81 e;
    public f81 f;
    public boolean h;

    public static f81 g0(LinearLayout linearLayout, String str, Runnable runnable) {
        f81 f81Var = new f81(null, linearLayout.getContext(), false);
        f81Var.setRoundRadius(24);
        f81Var.i(str, false, true);
        f81Var.setOnClickListener(new qr3(runnable, (byte) 9));
        linearLayout.addView(f81Var, mgf.o(-1, 48));
        return f81Var;
    }

    public static Dialog j0(e eVar) {
        String str;
        if (eVar.getParentActivity() == null) {
            return null;
        }
        k4b n = k4b.n(eVar.getCurrentAccount());
        TLRPC.User f = hwc.h(eVar.getCurrentAccount()).f();
        if (f != null && !TextUtils.isEmpty(f.phone)) {
            str = xyb.j(new StringBuilder("+"), f.phone, ao8.g());
        } else {
            str = "";
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        alertDialog$Builder.a.V = xo6.M0(2131744867, null);
        alertDialog$Builder.a.X = cn.W2(xo6.a0(null, null, 2131744868, str));
        alertDialog$Builder.j(xo6.M0(2131744849, null), new i6(eVar, (byte) 6));
        alertDialog$Builder.g(xo6.M0(2131744869, null), null);
        Dialog showDialog = eVar.showDialog(alertDialog$Builder.a);
        if (showDialog != null) {
            Utilities.d.b(new g4b(n, (byte) 12));
        }
        return showDialog;
    }

    public static void l0(e eVar, Runnable runnable) {
        TL_account.inputSimStatus inputsimstatus;
        int i;
        k4b n = k4b.n(eVar.getCurrentAccount());
        if (n.getMessagesController().r4.D.f && p4b.b(a.b)) {
            o4b d = p4b.d(n.d, a.b, n.a());
            if (!d.b && (inputsimstatus = d.a) != null && (inputsimstatus.status instanceof TL_account.simMatchStatusMatched) && !inputsimstatus.ambiguous) {
                if (inputsimstatus != null && (inputsimstatus.flags & 2) != 0) {
                    i = inputsimstatus.matched_subscription_id;
                } else {
                    i = -1;
                }
                if (i > 0) {
                    n.getConnectionsManager().sendRequest(new TLMethod_account_requestSimBindNative(), new f4b(n, new fz9(new vh9(runnable, eVar, (byte) 14), (byte) 9), (byte) 1), 2);
                    return;
                }
            }
        }
        m0(eVar, runnable, false);
    }

    public static void m0(final e eVar, final Runnable runnable, final boolean z) {
        final int currentAccount = eVar.getCurrentAccount();
        final TLRPC.User f = hwc.h(currentAccount).f();
        if (f != null && !TextUtils.isEmpty(f.phone)) {
            final TLMethod_account_requestSimBind tLMethod_account_requestSimBind = new TLMethod_account_requestSimBind();
            TLRPC.TL_codeSettings tL_codeSettings = new TLRPC.TL_codeSettings();
            tLMethod_account_requestSimBind.settings = tL_codeSettings;
            tL_codeSettings.allow_app_hash = b.b.hasServices();
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
            if (tLMethod_account_requestSimBind.settings.allow_app_hash) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                boolean z2 = g41.a;
                a.t();
                edit.putString("sms_hash", "O2P2z+/jBpJ").apply();
            } else {
                sharedPreferences.edit().remove("sms_hash").apply();
            }
            SmsReceiver.a = -1;
            SmsReceiver.d = false;
            final Bundle bundle = new Bundle();
            bundle.putString("phone", "+" + f.phone);
            bundle.putString("phoneFormated", f.phone);
            ConnectionsManager.getInstance(currentAccount).sendRequest(tLMethod_account_requestSimBind, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    cn.g3(new os7(runnable, tLObject, f, bundle, eVar, z, tL_error, currentAccount, tLMethod_account_requestSimBind));
                }
            }, 2);
            return;
        }
        runnable.run();
    }

    public static void o0(e eVar) {
        k4b n = k4b.n(eVar.getCurrentAccount());
        if (!n.r()) {
            l0(eVar, new wd((byte) 10));
            return;
        }
        Utilities.d.b(new aha(n, new k85(eVar, (byte) 2), (byte) 21));
    }

    @Override
    public final org.telegram.ui.ActionBar.a createActionBar(Context context) {
        org.telegram.ui.ActionBar.a createActionBar = super.createActionBar(context);
        createActionBar.setAddToContainer(false);
        createActionBar.setCastShadows(false);
        return createActionBar;
    }

    @Override
    public final View createView(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(l8c.v0(null, l8c.X5, false));
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        frameLayout.addView(scrollView, mgf.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(cn.M(32.0f), cn.M(32.0f) + cn.m, cn.M(32.0f), cn.M(16.0f));
        scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(17);
        linearLayout.addView(linearLayout2, mgf.l(1.0f, -1, -2));
        LinearLayout j = dg9.j(context, 1);
        linearLayout.addView(j, mgf.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setAutoRepeat(true);
        this.a.f(2131624330, 160, 160, null);
        this.a.d();
        linearLayout2.addView(this.a, mgf.t(160, 160, 1, 0, 0, 0, 20));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(l8c.v0(null, l8c.A6, false));
        this.b.setTextSize(1, 22.0f);
        this.b.setTypeface(cn.o());
        this.b.setGravity(17);
        TextView l = dg9.l(linearLayout2, this.b, mgf.t(-2, -2, 1, 0, 0, 0, 12), context);
        this.c = l;
        l.setTextColor(l8c.v0(null, l8c.x6, false));
        this.c.setTextSize(1, 15.0f);
        this.c.setGravity(17);
        this.c.setLineSpacing(cn.M(2.0f), 1.0f);
        linearLayout2.addView(this.c, mgf.t(-2, -2, 1, 0, 0, 0, 28));
        f81 g = xyb.g(24, null, context, true);
        this.d = g;
        g.i(xo6.M0(2131744849, null), false, true);
        this.d.setOnClickListener(new rxa(this, (byte) 4));
        linearLayout2.addView(this.d, mgf.o(-1, 48));
        this.e = g0(j, xo6.M0(2131744870, null), new d4b(this, (byte) 0));
        g0(j, xo6.M0(2131751378, null), new d4b(this, (byte) 1));
        this.f = g0(j, xo6.M0(2131744852, null), new d4b(this, (byte) 2));
        g0(j, xo6.M0(2131748379, null), new d4b(this, (byte) 3)).setTextColor(l8c.v0(null, l8c.j7, false));
        this.fragmentView = frameLayout;
        n0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.h3) {
            n0();
        }
    }

    public final void h0() {
        if (this.h) {
            return;
        }
        k4b n = k4b.n(this.currentAccount);
        if (!n.r()) {
            k0();
            return;
        }
        this.h = true;
        this.d.setLoading(true);
        Utilities.d.b(new aha(n, new fz9(this, (byte) 8), (byte) 21));
    }

    public final ArrayList i0() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 4; i++) {
            if (i != this.currentAccount && hwc.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        return arrayList;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final void k0() {
        TLRPC.User f;
        if (!this.h && getParentActivity() != null && (f = getUserConfig().f()) != null && !TextUtils.isEmpty(f.phone)) {
            this.h = true;
            this.d.setLoading(true);
            l0(this, new d4b(this, (byte) 4));
        }
    }

    public final void n0() {
        boolean z;
        String str;
        int i;
        if (this.fragmentView == null) {
            return;
        }
        k4b n = k4b.n(this.currentAccount);
        int i2 = 0;
        if (n4b.e(a.b).b == 1) {
            z = true;
        } else {
            z = false;
        }
        TLRPC.User f = getUserConfig().f();
        if (f != null && !TextUtils.isEmpty(f.phone)) {
            str = xyb.j(new StringBuilder("+"), f.phone, ao8.g());
        } else {
            str = "";
        }
        boolean s = n.s();
        TextView textView = this.b;
        if (s) {
            textView.setText(xo6.M0(2131744859, null));
            dg9.r(null, null, 2131744860, new Object[]{str}, this.c);
            this.d.setVisibility(8);
            f81 f81Var = this.e;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            f81Var.setVisibility(i);
        } else if (z) {
            textView.setText(xo6.M0(2131744850, null));
            dg9.r(null, null, 2131744851, new Object[]{str}, this.c);
            this.d.setVisibility(0);
            this.e.setVisibility(8);
        } else {
            textView.setText(xo6.M0(2131744850, null));
            dg9.r(null, null, 2131744866, new Object[]{str}, this.c);
            this.d.setVisibility(8);
            this.e.setVisibility(8);
        }
        f81 f81Var2 = this.f;
        if (i0().isEmpty()) {
            i2 = 8;
        }
        f81Var2.setVisibility(i2);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, j38.h3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, j38.h3);
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        super.onResume();
        n0();
        Utilities.d.b(new g4b(k4b.n(this.currentAccount), (byte) 12));
    }
}
