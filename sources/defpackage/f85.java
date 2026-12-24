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
public abstract class f85 {
    public static final boolean[] a = new boolean[4];
    public static final e85[] b = new e85[4];
    public static final HashSet[] c = new HashSet[4];

    public static void a(int i, long j, long j2, int i2, ir2 ir2Var) {
        c F = c.F(i);
        if (F.C() >= j) {
            ir2Var.a(Boolean.TRUE);
        } else if (System.currentTimeMillis() > j2) {
            ir2Var.a(Boolean.FALSE);
        } else {
            if (i2 % 5 == 0) {
                F.O();
            }
            bm.h3(new d85(i, j, j2, i2, ir2Var), 2000L);
        }
    }

    public static void b(e eVar, long j, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, vt0 vt0Var, h00 h00Var) {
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
        connectionsManager.sendRequest(tLMethod_account_getTmpPassword, new x75(connectionsManager, twoStepVerificationActivity, eVar, j, vt0Var, h00Var, currentAccount, tL_inputCheckPasswordSRP));
    }

    public static boolean c(int i) {
        return pk7.u1(i).n4.B0.f;
    }

    public static void d(e85 e85Var) {
        int i = e85Var.a;
        e85[] e85VarArr = b;
        if (e85VarArr[i] == e85Var && !e85Var.h) {
            if (System.currentTimeMillis() - e85Var.e > 600000) {
                e85VarArr[i] = null;
                xw7.f(i).k(xw7.F3, new Object[0]);
                return;
            }
            TLMethod_payments_getStarsTransactions tLMethod_payments_getStarsTransactions = new TLMethod_payments_getStarsTransactions();
            tLMethod_payments_getStarsTransactions.ton = true;
            tLMethod_payments_getStarsTransactions.peer = new TLRPC.TL_inputPeerSelf();
            tLMethod_payments_getStarsTransactions.offset = "";
            tLMethod_payments_getStarsTransactions.limit = 10;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getStarsTransactions, new tf(e85Var, (byte) 28));
        }
    }

    public static HashSet e(int i) {
        HashSet[] hashSetArr = c;
        if (hashSetArr[i] == null) {
            hashSetArr[i] = new HashSet(pk7.u1(i).a4.getStringSet("gram_earnings_wallet_withdraws", Collections.EMPTY_SET));
        }
        return hashSetArr[i];
    }

    public static void f(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        while (true) {
            int indexOf = spannableStringBuilder.toString().indexOf(str);
            if (indexOf >= 0) {
                gp2 gp2Var = new gp2(i, 0);
                gp2Var.c(bm.M(16.0f));
                if (i2 >= 0) {
                    gp2Var.a(i2);
                }
                spannableStringBuilder.replace(indexOf, str.length() + indexOf, "x");
                spannableStringBuilder.setSpan(gp2Var, indexOf, indexOf + 1, 33);
            } else {
                return;
            }
        }
    }

    public static void g(e eVar, long j, vt0 vt0Var) {
        if (eVar.getContext() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getContext());
        String a0 = wi6.a0(null, null, 2131749186, c.y(j, false));
        de deVar = alertDialog$Builder.a;
        deVar.S = a0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131749187, null));
        f(spannableStringBuilder, "⚙", 2131232374, -1);
        f(spannableStringBuilder, "💎", 2131231968, p0c.p6);
        deVar.U = spannableStringBuilder;
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        alertDialog$Builder.j(wi6.M0(2131749194, null), new ut0(eVar, j, vt0Var, (byte) 3));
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
        spannableStringBuilder.append((CharSequence) wi6.M0(2131742238, null));
        spannableStringBuilder.append((CharSequence) "\n\n• ").append((CharSequence) bm.W2(wi6.M0(2131751256, null)));
        spannableStringBuilder.append((CharSequence) "\n• ").append((CharSequence) bm.W2(wi6.M0(2131751255, null)));
        spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) wi6.M0(2131751254, null));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity.getResourceProvider(), twoStepVerificationActivity.getParentActivity());
        String M0 = wi6.M0(2131751253, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = spannableStringBuilder;
        alertDialog$Builder.j(wi6.M0(2131747424, null), null);
        twoStepVerificationActivity.showDialog(deVar);
        return true;
    }
}
