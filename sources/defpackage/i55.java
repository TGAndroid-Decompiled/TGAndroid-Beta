package defpackage;

import android.text.SpannableStringBuilder;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
public abstract class i55 {
    public static final boolean[] a = new boolean[4];
    public static final h55[] b = new h55[4];
    public static final HashSet[] c = new HashSet[4];

    public static void a(int i, long j, long j2, int i2, pq2 pq2Var) {
        c D = c.D(i);
        if (D.A() >= j) {
            pq2Var.a(Boolean.TRUE);
        } else if (System.currentTimeMillis() > j2) {
            pq2Var.a(Boolean.FALSE);
        } else {
            if (i2 % 5 == 0) {
                D.M();
            }
            ol.e3(new g55(i, j, j2, i2, pq2Var), 2000L);
        }
    }

    public static void b(e eVar, long j, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, ot0 ot0Var, uz uzVar) {
        TLRPC.InputCheckPasswordSRP tL_inputCheckPasswordEmpty;
        int currentAccount = eVar.getCurrentAccount();
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(currentAccount);
        TL_account.getTmpPassword gettmppassword = new TL_account.getTmpPassword();
        if (tL_inputCheckPasswordSRP != null) {
            tL_inputCheckPasswordEmpty = tL_inputCheckPasswordSRP;
        } else {
            tL_inputCheckPasswordEmpty = new TLRPC.TL_inputCheckPasswordEmpty();
        }
        gettmppassword.password = tL_inputCheckPasswordEmpty;
        gettmppassword.period = 60;
        connectionsManager.sendRequest(gettmppassword, new z45(connectionsManager, twoStepVerificationActivity, eVar, j, ot0Var, uzVar, currentAccount, tL_inputCheckPasswordSRP));
    }

    public static boolean c(int i) {
        return yg7.s1(i).l4.w0.f;
    }

    public static void d(h55 h55Var) {
        int i = h55Var.a;
        h55[] h55VarArr = b;
        if (h55VarArr[i] == h55Var && !h55Var.h) {
            if (System.currentTimeMillis() - h55Var.e > 600000) {
                h55VarArr[i] = null;
                ds7.f(i).k(ds7.A3, new Object[0]);
                return;
            }
            TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
            tL_payments_getStarsTransactions.ton = true;
            tL_payments_getStarsTransactions.peer = new TLRPC.TL_inputPeerSelf();
            tL_payments_getStarsTransactions.offset = "";
            tL_payments_getStarsTransactions.limit = 10;
            ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsTransactions, new f55(h55Var, (byte) 0));
        }
    }

    public static HashSet e(int i) {
        HashSet[] hashSetArr = c;
        if (hashSetArr[i] == null) {
            hashSetArr[i] = new HashSet(yg7.s1(i).Y3.getStringSet("gram_earnings_wallet_withdraws", Collections.EMPTY_SET));
        }
        return hashSetArr[i];
    }

    public static void f(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        while (true) {
            int indexOf = spannableStringBuilder.toString().indexOf(str);
            if (indexOf >= 0) {
                mo2 mo2Var = new mo2(i, 0);
                mo2Var.c(ol.M(16.0f));
                if (i2 >= 0) {
                    mo2Var.a(i2);
                }
                spannableStringBuilder.replace(indexOf, str.length() + indexOf, "x");
                spannableStringBuilder.setSpan(mo2Var, indexOf, indexOf + 1, 33);
            } else {
                return;
            }
        }
    }

    public static void g(e eVar, long j, ot0 ot0Var) {
        if (eVar.getContext() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getContext());
        String a0 = of6.a0(null, null, 2131749260, c.w(j, false));
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = a0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(of6.M0(2131749261, null));
        f(spannableStringBuilder, "⚙", 2131232368, -1);
        f(spannableStringBuilder, "💎", 2131231962, wtb.v6);
        pdVar.U = spannableStringBuilder;
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        alertDialog$Builder.j(of6.M0(2131749268, null), new nt0(eVar, j, ot0Var, (byte) 3));
        alertDialog$Builder.o();
    }

    public static boolean h(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity) {
        String str;
        if (tL_error == null || (str = tL_error.text) == null || (!str.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_"))) {
            return false;
        }
        if (twoStepVerificationActivity.getParentActivity() == null) {
            return true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) of6.M0(2131742408, null));
        spannableStringBuilder.append((CharSequence) "\n\n• ").append((CharSequence) ol.T2(of6.M0(2131751257, null)));
        spannableStringBuilder.append((CharSequence) "\n• ").append((CharSequence) ol.T2(of6.M0(2131751256, null)));
        spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) of6.M0(2131751255, null));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity.getResourceProvider(), twoStepVerificationActivity.getParentActivity());
        String M0 = of6.M0(2131751254, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = spannableStringBuilder;
        alertDialog$Builder.j(of6.M0(2131747545, null), null);
        twoStepVerificationActivity.showDialog(pdVar);
        return true;
    }
}
