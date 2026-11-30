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
public abstract class r35 {
    public static final boolean[] a = new boolean[4];
    public static final q35[] b = new q35[4];
    public static final HashSet[] c = new HashSet[4];

    public static void a(int i, long j, long j2, int i2, jp2 jp2Var) {
        c D = c.D(i);
        if (D.A() >= j) {
            jp2Var.a(Boolean.TRUE);
        } else if (System.currentTimeMillis() > j2) {
            jp2Var.a(Boolean.FALSE);
        } else {
            if (i2 % 5 == 0) {
                D.M();
            }
            hl.e3(new p35(i, j, j2, i2, jp2Var), 2000L);
        }
    }

    public static void b(e eVar, long j, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, qs0 qs0Var, vy vyVar) {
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
        connectionsManager.sendRequest(gettmppassword, new i35(connectionsManager, twoStepVerificationActivity, eVar, j, qs0Var, vyVar, currentAccount, tL_inputCheckPasswordSRP));
    }

    public static boolean c(int i) {
        return ef7.s1(i).l4.v0.f;
    }

    public static void d(q35 q35Var) {
        int i = q35Var.a;
        q35[] q35VarArr = b;
        if (q35VarArr[i] == q35Var && !q35Var.h) {
            if (System.currentTimeMillis() - q35Var.e > 600000) {
                q35VarArr[i] = null;
                lq7.f(i).k(lq7.A3, new Object[0]);
                return;
            }
            TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
            tL_payments_getStarsTransactions.ton = true;
            tL_payments_getStarsTransactions.peer = new TLRPC.TL_inputPeerSelf();
            tL_payments_getStarsTransactions.offset = "";
            tL_payments_getStarsTransactions.limit = 10;
            ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsTransactions, new o35(q35Var, (byte) 0));
        }
    }

    public static HashSet e(int i) {
        HashSet[] hashSetArr = c;
        if (hashSetArr[i] == null) {
            hashSetArr[i] = new HashSet(ef7.s1(i).Y3.getStringSet("gram_earnings_wallet_withdraws", Collections.EMPTY_SET));
        }
        return hashSetArr[i];
    }

    public static void f(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        while (true) {
            int indexOf = spannableStringBuilder.toString().indexOf(str);
            if (indexOf >= 0) {
                gn2 gn2Var = new gn2(i, 0);
                gn2Var.c(hl.M(16.0f));
                if (i2 >= 0) {
                    gn2Var.a(i2);
                }
                spannableStringBuilder.replace(indexOf, str.length() + indexOf, "x");
                spannableStringBuilder.setSpan(gn2Var, indexOf, indexOf + 1, 33);
            } else {
                return;
            }
        }
    }

    public static void g(e eVar, long j, qs0 qs0Var) {
        if (eVar.getContext() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getContext());
        String a0 = xd6.a0(null, null, 2131749260, c.w(j, false));
        id idVar = alertDialog$Builder.a;
        idVar.S = a0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xd6.M0(2131749261, null));
        f(spannableStringBuilder, "⚙", 2131232368, -1);
        f(spannableStringBuilder, "💎", 2131231962, xrb.v6);
        idVar.U = spannableStringBuilder;
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        alertDialog$Builder.j(xd6.M0(2131749268, null), new ps0(eVar, j, qs0Var, (byte) 3));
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
        spannableStringBuilder.append((CharSequence) xd6.M0(2131742414, null));
        spannableStringBuilder.append((CharSequence) "\n\n• ").append((CharSequence) hl.T2(xd6.M0(2131751257, null)));
        spannableStringBuilder.append((CharSequence) "\n• ").append((CharSequence) hl.T2(xd6.M0(2131751256, null)));
        spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) xd6.M0(2131751255, null));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity.getResourceProvider(), twoStepVerificationActivity.getParentActivity());
        String M0 = xd6.M0(2131751254, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = spannableStringBuilder;
        alertDialog$Builder.j(xd6.M0(2131747550, null), null);
        twoStepVerificationActivity.showDialog(idVar);
        return true;
    }
}
