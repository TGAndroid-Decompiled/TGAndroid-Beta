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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class rua extends e implements ax7 {
    public lc9 a;
    public TextView b;
    public TextView c;
    public w61 d;
    public w61 e;
    public w61 f;
    public boolean h;

    public static w61 h0(LinearLayout linearLayout, String str, Runnable runnable) {
        w61 w61Var = new w61(null, linearLayout.getContext(), false);
        w61Var.setRoundRadius(24);
        w61Var.i(str, false, true);
        w61Var.setOnClickListener(new ko3(runnable, (byte) 9));
        linearLayout.addView(w61Var, euh.o(-1, 48));
        return w61Var;
    }

    public static Dialog k0(e eVar) {
        String str;
        if (eVar.getParentActivity() == null) {
            return null;
        }
        yua n = yua.n(eVar.getCurrentAccount());
        k2d f = t9f.h(eVar.getCurrentAccount()).f();
        if (f != null && !TextUtils.isEmpty(f.phone)) {
            str = mob.l(new StringBuilder("+"), f.phone, kh8.g());
        } else {
            str = "";
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        alertDialog$Builder.a.V = fj6.M0(2131744837, null);
        alertDialog$Builder.a.X = nm.X2(fj6.a0(null, null, 2131744838, str));
        alertDialog$Builder.j(fj6.M0(2131744819, null), new h6(eVar, (byte) 6));
        alertDialog$Builder.g(fj6.M0(2131744839, null), null);
        Dialog showDialog = eVar.showDialog(alertDialog$Builder.a);
        if (showDialog != null) {
            Utilities.d.b(new tua(n, (byte) 12));
        }
        return showDialog;
    }

    public static void m0(e eVar, Runnable runnable) {
        jac jacVar;
        int i;
        yua n = yua.n(eVar.getCurrentAccount());
        if (n.getMessagesController().r4.D.f && t4.j(a.b)) {
            f51 m = t4.m(n.d, a.b, n.a());
            if (!m.b && (jacVar = (jac) m.c) != null && jacVar.status == src.simMatchStatusMatched && !jacVar.ambiguous) {
                if (jacVar != null && (jacVar.flags & 2) != 0) {
                    i = jacVar.matched_subscription_id;
                } else {
                    i = -1;
                }
                if (i > 0) {
                    n.getConnectionsManager().sendRequest(new cnd((byte) 13), new sua(n, new fq9(new yn9(runnable, eVar, (byte) 12), (byte) 9), (byte) 1), 2);
                    return;
                }
            }
        }
        n0(eVar, runnable, false);
    }

    public static void n0(final e eVar, final Runnable runnable, final boolean z) {
        final int currentAccount = eVar.getCurrentAccount();
        final k2d f = t9f.h(currentAccount).f();
        if (f != null && !TextUtils.isEmpty(f.phone)) {
            final ?? tLMethod = new TLMethod();
            tzb tzbVar = new tzb();
            tLMethod.settings = tzbVar;
            tzbVar.allow_app_hash = b.b.hasServices();
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
            if (tLMethod.settings.allow_app_hash) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                boolean z2 = z21.a;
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
            ConnectionsManager.getInstance(currentAccount).sendRequest(tLMethod, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    nm.h3(new jm7(runnable, tLObject, f, bundle, eVar, z, tL_error, currentAccount, tLMethod));
                }
            }, 2);
            return;
        }
        runnable.run();
    }

    public static void p0(e eVar) {
        yua n = yua.n(eVar.getCurrentAccount());
        if (!n.r()) {
            m0(eVar, new sd((byte) 10));
            return;
        }
        Utilities.d.b(new t8a(n, new e45(eVar, (byte) 2), (byte) 22));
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
        frameLayout.setBackgroundColor(yle.v0(null, yle.X5, false));
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        frameLayout.addView(scrollView, euh.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(nm.M(32.0f), nm.M(32.0f) + nm.m, nm.M(32.0f), nm.M(16.0f));
        scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(17);
        linearLayout.addView(linearLayout2, euh.l(1.0f, -1, -2));
        LinearLayout j = y69.j(context, 1);
        linearLayout.addView(j, euh.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setAutoRepeat(true);
        this.a.f(2131624330, 160, 160, null);
        this.a.d();
        linearLayout2.addView(this.a, euh.t(160, 160, 1, 0, 0, 0, 20));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(yle.v0(null, yle.A6, false));
        this.b.setTextSize(1, 22.0f);
        this.b.setTypeface(nm.o());
        this.b.setGravity(17);
        TextView l = y69.l(linearLayout2, this.b, euh.t(-2, -2, 1, 0, 0, 0, 12), context);
        this.c = l;
        l.setTextColor(yle.v0(null, yle.x6, false));
        this.c.setTextSize(1, 15.0f);
        this.c.setGravity(17);
        this.c.setLineSpacing(nm.M(2.0f), 1.0f);
        linearLayout2.addView(this.c, euh.t(-2, -2, 1, 0, 0, 0, 28));
        w61 h = mob.h(24, null, context, true);
        this.d = h;
        h.i(fj6.M0(2131744819, null), false, true);
        this.d.setOnClickListener(new yka(this, (byte) 5));
        linearLayout2.addView(this.d, euh.o(-1, 48));
        this.e = h0(j, fj6.M0(2131744840, null), new qua(this, (byte) 0));
        h0(j, fj6.M0(2131751378, null), new qua(this, (byte) 1));
        this.f = h0(j, fj6.M0(2131744822, null), new qua(this, (byte) 2));
        h0(j, fj6.M0(2131748349, null), new qua(this, (byte) 3)).setTextColor(yle.v0(null, yle.j7, false));
        this.fragmentView = frameLayout;
        o0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.h3) {
            o0();
        }
    }

    public final void i0() {
        if (this.h) {
            return;
        }
        yua n = yua.n(this.currentAccount);
        if (!n.r()) {
            l0();
            return;
        }
        this.h = true;
        this.d.setLoading(true);
        Utilities.d.b(new t8a(n, new fq9(this, (byte) 8), (byte) 22));
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final ArrayList j0() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 4; i++) {
            if (i != this.currentAccount && t9f.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        return arrayList;
    }

    public final void l0() {
        k2d f;
        if (!this.h && getParentActivity() != null && (f = getUserConfig().f()) != null && !TextUtils.isEmpty(f.phone)) {
            this.h = true;
            this.d.setLoading(true);
            m0(this, new qua(this, (byte) 4));
        }
    }

    public final void o0() {
        boolean z;
        String str;
        int i;
        if (this.fragmentView == null) {
            return;
        }
        yua n = yua.n(this.currentAccount);
        int i2 = 0;
        if (u4.q(a.b).b == 1) {
            z = true;
        } else {
            z = false;
        }
        k2d f = getUserConfig().f();
        if (f != null && !TextUtils.isEmpty(f.phone)) {
            str = mob.l(new StringBuilder("+"), f.phone, kh8.g());
        } else {
            str = "";
        }
        boolean s = n.s();
        TextView textView = this.b;
        if (s) {
            textView.setText(fj6.M0(2131744829, null));
            y69.q(null, null, 2131744830, new Object[]{str}, this.c);
            this.d.setVisibility(8);
            w61 w61Var = this.e;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            w61Var.setVisibility(i);
        } else if (z) {
            textView.setText(fj6.M0(2131744820, null));
            y69.q(null, null, 2131744821, new Object[]{str}, this.c);
            this.d.setVisibility(0);
            this.e.setVisibility(8);
        } else {
            textView.setText(fj6.M0(2131744820, null));
            y69.q(null, null, 2131744836, new Object[]{str}, this.c);
            this.d.setVisibility(8);
            this.e.setVisibility(8);
        }
        w61 w61Var2 = this.f;
        if (j0().isEmpty()) {
            i2 = 8;
        }
        w61Var2.setVisibility(i2);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, ex7.h3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ex7.h3);
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        super.onResume();
        o0();
        Utilities.d.b(new tua(yua.n(this.currentAccount), (byte) 12));
    }
}
