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
public final class mwa extends e implements tw7 {
    public fd9 a;
    public TextView b;
    public TextView c;
    public l61 d;
    public l61 e;
    public l61 f;
    public boolean h;

    public static l61 Z(LinearLayout linearLayout, String str, Runnable runnable) {
        l61 l61Var = new l61(null, linearLayout.getContext(), false);
        l61Var.setRoundRadius(24);
        l61Var.i(str, false, true);
        l61Var.setOnClickListener(new xn3(runnable, (byte) 9));
        linearLayout.addView(l61Var, o6f.o(-1, 48));
        return l61Var;
    }

    public static Dialog c0(e eVar) {
        String str;
        if (eVar.getParentActivity() == null) {
            return null;
        }
        swa n = swa.n(eVar.getCurrentAccount());
        TLRPC.User f = znc.h(eVar.getCurrentAccount()).f();
        if (f != null && !TextUtils.isEmpty(f.phone)) {
            str = m0c.k(new StringBuilder("+"), f.phone, mh8.g());
        } else {
            str = "";
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        alertDialog$Builder.a.S = wi6.M0(2131744898, null);
        alertDialog$Builder.a.U = bm.W2(wi6.a0(null, null, 2131744899, str));
        alertDialog$Builder.j(wi6.M0(2131744880, null), new i6(eVar, (byte) 6));
        alertDialog$Builder.g(wi6.M0(2131744900, null), null);
        Dialog showDialog = eVar.showDialog(alertDialog$Builder.a);
        if (showDialog != null) {
            Utilities.d.b(new owa(n, (byte) 12));
        }
        return showDialog;
    }

    public static void e0(e eVar, Runnable runnable) {
        TL_account.inputSimStatus inputsimstatus;
        int i;
        swa n = swa.n(eVar.getCurrentAccount());
        if (n.getMessagesController().n4.D.f && xwa.b(a.b)) {
            wwa d = xwa.d(n.d, a.b, n.a());
            if (!d.b && (inputsimstatus = d.a) != null && (inputsimstatus.status instanceof TL_account.simMatchStatusMatched) && !inputsimstatus.ambiguous) {
                if (inputsimstatus != null && (inputsimstatus.flags & 2) != 0) {
                    i = inputsimstatus.matched_subscription_id;
                } else {
                    i = -1;
                }
                if (i > 0) {
                    n.getConnectionsManager().sendRequest(new TLMethod_account_requestSimBindNative(), new nwa(n, new gr9(new co9(runnable, eVar, (byte) 13), (byte) 10), (byte) 1), 2);
                    return;
                }
            }
        }
        f0(eVar, runnable, false);
    }

    public static void f0(final e eVar, final Runnable runnable, final boolean z) {
        final int currentAccount = eVar.getCurrentAccount();
        final TLRPC.User f = znc.h(currentAccount).f();
        if (f != null && !TextUtils.isEmpty(f.phone)) {
            final TLMethod_account_requestSimBind tLMethod_account_requestSimBind = new TLMethod_account_requestSimBind();
            TLRPC.TL_codeSettings tL_codeSettings = new TLRPC.TL_codeSettings();
            tLMethod_account_requestSimBind.settings = tL_codeSettings;
            tL_codeSettings.allow_app_hash = b.b.hasServices();
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
            if (tLMethod_account_requestSimBind.settings.allow_app_hash) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                boolean z2 = l21.a;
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
                    bm.g3(new om7(runnable, tLObject, f, bundle, eVar, z, tL_error, currentAccount, tLMethod_account_requestSimBind));
                }
            }, 2);
            return;
        }
        runnable.run();
    }

    public static void h0(e eVar) {
        swa n = swa.n(eVar.getCurrentAccount());
        if (!n.r()) {
            e0(eVar, new vc((byte) 10));
            return;
        }
        Utilities.d.b(new qma(n, new i35(eVar, (byte) 2), (byte) 8));
    }

    public final void a0() {
        if (this.h) {
            return;
        }
        swa n = swa.n(this.currentAccount);
        if (!n.r()) {
            d0();
            return;
        }
        this.h = true;
        this.d.setLoading(true);
        Utilities.d.b(new qma(n, new gr9(this, (byte) 9), (byte) 8));
    }

    public final ArrayList b0() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 4; i++) {
            if (i != this.currentAccount && znc.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        return arrayList;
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
        frameLayout.setBackgroundColor(p0c.v0(null, p0c.X5, false));
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        frameLayout.addView(scrollView, o6f.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(bm.M(32.0f), bm.M(32.0f) + bm.m, bm.M(32.0f), bm.M(16.0f));
        scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(17);
        linearLayout.addView(linearLayout2, o6f.l(1.0f, -1, -2));
        LinearLayout i = nu9.i(context, 1);
        linearLayout.addView(i, o6f.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setAutoRepeat(true);
        this.a.f(2131624317, 160, 160, null);
        this.a.d();
        linearLayout2.addView(this.a, o6f.t(160, 160, 1, 0, 0, 0, 20));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(p0c.v0(null, p0c.A6, false));
        this.b.setTextSize(1, 22.0f);
        this.b.setTypeface(bm.o());
        this.b.setGravity(17);
        TextView j = nu9.j(linearLayout2, this.b, o6f.t(-2, -2, 1, 0, 0, 0, 12), context);
        this.c = j;
        j.setTextColor(p0c.v0(null, p0c.x6, false));
        this.c.setTextSize(1, 15.0f);
        this.c.setGravity(17);
        this.c.setLineSpacing(bm.M(2.0f), 1.0f);
        linearLayout2.addView(this.c, o6f.t(-2, -2, 1, 0, 0, 0, 28));
        l61 i2 = m0c.i(24, null, context, true);
        this.d = i2;
        i2.i(wi6.M0(2131744880, null), false, true);
        this.d.setOnClickListener(new wsa(this, (byte) 3));
        linearLayout2.addView(this.d, o6f.o(-1, 48));
        this.e = Z(i, wi6.M0(2131744901, null), new lwa(this, (byte) 0));
        Z(i, wi6.M0(2131751411, null), new lwa(this, (byte) 1));
        this.f = Z(i, wi6.M0(2131744883, null), new lwa(this, (byte) 2));
        Z(i, wi6.M0(2131748412, null), new lwa(this, (byte) 3)).setTextColor(p0c.v0(null, p0c.j7, false));
        this.fragmentView = frameLayout;
        g0();
        return this.fragmentView;
    }

    public final void d0() {
        TLRPC.User f;
        if (!this.h && getParentActivity() != null && (f = getUserConfig().f()) != null && !TextUtils.isEmpty(f.phone)) {
            this.h = true;
            this.d.setLoading(true);
            e0(this, new lwa(this, (byte) 4));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.h3) {
            g0();
        }
    }

    public final void g0() {
        boolean z;
        String str;
        int i;
        if (this.fragmentView == null) {
            return;
        }
        swa n = swa.n(this.currentAccount);
        int i2 = 0;
        if (vwa.e(a.b).b == 1) {
            z = true;
        } else {
            z = false;
        }
        TLRPC.User f = getUserConfig().f();
        if (f != null && !TextUtils.isEmpty(f.phone)) {
            str = m0c.k(new StringBuilder("+"), f.phone, mh8.g());
        } else {
            str = "";
        }
        boolean s = n.s();
        TextView textView = this.b;
        if (s) {
            textView.setText(wi6.M0(2131744890, null));
            nu9.r(null, null, 2131744891, new Object[]{str}, this.c);
            this.d.setVisibility(8);
            l61 l61Var = this.e;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            l61Var.setVisibility(i);
        } else if (z) {
            textView.setText(wi6.M0(2131744881, null));
            nu9.r(null, null, 2131744882, new Object[]{str}, this.c);
            this.d.setVisibility(0);
            this.e.setVisibility(8);
        } else {
            textView.setText(wi6.M0(2131744881, null));
            nu9.r(null, null, 2131744897, new Object[]{str}, this.c);
            this.d.setVisibility(8);
            this.e.setVisibility(8);
        }
        l61 l61Var2 = this.f;
        if (b0().isEmpty()) {
            i2 = 8;
        }
        l61Var2.setVisibility(i2);
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, xw7.h3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, xw7.h3);
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        super.onResume();
        g0();
        Utilities.d.b(new owa(swa.n(this.currentAccount), (byte) 12));
    }
}
