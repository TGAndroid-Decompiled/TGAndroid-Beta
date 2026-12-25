package defpackage;

import android.text.SpannableStringBuilder;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_getTmpPassword;
import org.telegram.tlgen.TLMethod_payments_getStarsTransactions;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
public abstract class qd5 {
    public static final boolean[] a = new boolean[4];
    public static final pd5[] b = new pd5[4];
    public static final HashSet[] c = new HashSet[4];

    public static void a(int i, long j, long j2, int i2, qt2 qt2Var) {
        c F = c.F(i);
        if (F.C() >= j) {
            qt2Var.a(Boolean.TRUE);
        } else if (System.currentTimeMillis() > j2) {
            qt2Var.a(Boolean.FALSE);
        } else {
            if (i2 % 5 == 0) {
                F.O();
            }
            cn.h3(new pl7(i, j, j2, i2, qt2Var), 2000L);
        }
    }

    public static void b(e eVar, long j, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, mv0 mv0Var, m10 m10Var) {
        TLRPC.InputCheckPasswordSRP tL_inputCheckPasswordEmpty;
        int currentAccount = eVar.getCurrentAccount();
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(currentAccount);
        TLMethod_account_getTmpPassword tLMethod_account_getTmpPassword = new TLMethod_account_getTmpPassword();
        if (tL_inputCheckPasswordSRP != null) {
            tL_inputCheckPasswordEmpty = tL_inputCheckPasswordSRP;
        } else {
            tL_inputCheckPasswordEmpty = new TLRPC.TL_inputCheckPasswordEmpty();
        }
        tLMethod_account_getTmpPassword.password = tL_inputCheckPasswordEmpty;
        tLMethod_account_getTmpPassword.period = 60;
        connectionsManager.sendRequest(tLMethod_account_getTmpPassword, new jd5(connectionsManager, twoStepVerificationActivity, eVar, j, mv0Var, m10Var, currentAccount, tL_inputCheckPasswordSRP));
    }

    public static boolean c(int i) {
        return cq7.w1(i).r4.B0.f;
    }

    public static void d(pd5 pd5Var) {
        int i = pd5Var.a;
        pd5[] pd5VarArr = b;
        if (pd5VarArr[i] == pd5Var && !pd5Var.h) {
            if (System.currentTimeMillis() - pd5Var.e > 600000) {
                pd5VarArr[i] = null;
                v28.f(i).k(v28.F3, new Object[0]);
                return;
            }
            TLMethod_payments_getStarsTransactions tLMethod_payments_getStarsTransactions = new TLMethod_payments_getStarsTransactions();
            tLMethod_payments_getStarsTransactions.ton = true;
            tLMethod_payments_getStarsTransactions.peer = new TLRPC.TL_inputPeerSelf();
            tLMethod_payments_getStarsTransactions.offset = "";
            tLMethod_payments_getStarsTransactions.limit = 10;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getStarsTransactions, new ug(pd5Var, (byte) 28));
        }
    }

    public static HashSet e(int i) {
        HashSet[] hashSetArr = c;
        if (hashSetArr[i] == null) {
            hashSetArr[i] = new HashSet(cq7.w1(i).d4.getStringSet("gram_earnings_wallet_withdraws", Collections.EMPTY_SET));
        }
        return hashSetArr[i];
    }

    public static void f(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        while (true) {
            int indexOf = spannableStringBuilder.toString().indexOf(str);
            if (indexOf >= 0) {
                nr2 nr2Var = new nr2(i, 0);
                nr2Var.c(cn.M(16.0f));
                if (i2 >= 0) {
                    nr2Var.a(i2);
                }
                spannableStringBuilder.replace(indexOf, str.length() + indexOf, "x");
                spannableStringBuilder.setSpan(nr2Var, indexOf, indexOf + 1, 33);
            } else {
                return;
            }
        }
    }

    public static void g(e eVar, long j, mv0 mv0Var) {
        if (eVar.getContext() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getContext());
        String a0 = uo6.a0(null, null, 2131749156, c.y(j, false));
        ef efVar = alertDialog$Builder.a;
        efVar.V = a0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.M0(2131749157, null));
        f(spannableStringBuilder, "⚙", 2131232375, -1);
        f(spannableStringBuilder, "💎", 2131231969, d7c.p6);
        efVar.X = spannableStringBuilder;
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        alertDialog$Builder.j(uo6.M0(2131749164, null), new lv0(eVar, j, mv0Var, (byte) 3));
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
        spannableStringBuilder.append((CharSequence) uo6.M0(2131742210, null));
        spannableStringBuilder.append((CharSequence) "\n\n• ").append((CharSequence) cn.W2(uo6.M0(2131751223, null)));
        spannableStringBuilder.append((CharSequence) "\n• ").append((CharSequence) cn.W2(uo6.M0(2131751222, null)));
        spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) uo6.M0(2131751221, null));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity.getResourceProvider(), twoStepVerificationActivity.getParentActivity());
        String M0 = uo6.M0(2131751220, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = spannableStringBuilder;
        alertDialog$Builder.j(uo6.M0(2131747396, null), null);
        twoStepVerificationActivity.showDialog(efVar);
        return true;
    }
}
