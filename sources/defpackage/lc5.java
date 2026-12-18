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
public abstract class lc5 {
    public static final boolean[] a = new boolean[4];
    public static final kc5[] b = new kc5[4];
    public static final HashSet[] c = new HashSet[4];

    public static void a(int i, long j, long j2, int i2, ps2 ps2Var) {
        c D = c.D(i);
        if (D.A() >= j) {
            ps2Var.a(Boolean.TRUE);
        } else if (System.currentTimeMillis() > j2) {
            ps2Var.a(Boolean.FALSE);
        } else {
            if (i2 % 5 == 0) {
                D.M();
            }
            cm.g3(new jc5(i, j, j2, i2, ps2Var), 2000L);
        }
    }

    public static void b(e eVar, long j, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, nu0 nu0Var, m00 m00Var) {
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
        connectionsManager.sendRequest(gettmppassword, new cc5(connectionsManager, twoStepVerificationActivity, eVar, j, nu0Var, m00Var, currentAccount, tL_inputCheckPasswordSRP));
    }

    public static boolean c(int i) {
        return ep7.s1(i).q4.x0.f;
    }

    public static void d(kc5 kc5Var) {
        int i = kc5Var.a;
        kc5[] kc5VarArr = b;
        if (kc5VarArr[i] == kc5Var && !kc5Var.h) {
            if (System.currentTimeMillis() - kc5Var.e > 600000) {
                kc5VarArr[i] = null;
                v18.f(i).k(v18.C3, new Object[0]);
                return;
            }
            TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
            tL_payments_getStarsTransactions.ton = true;
            tL_payments_getStarsTransactions.peer = new TLRPC.TL_inputPeerSelf();
            tL_payments_getStarsTransactions.offset = "";
            tL_payments_getStarsTransactions.limit = 10;
            ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsTransactions, new ic5(kc5Var, (byte) 0));
        }
    }

    public static HashSet e(int i) {
        HashSet[] hashSetArr = c;
        if (hashSetArr[i] == null) {
            hashSetArr[i] = new HashSet(ep7.s1(i).d4.getStringSet("gram_earnings_wallet_withdraws", Collections.EMPTY_SET));
        }
        return hashSetArr[i];
    }

    public static void f(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        while (true) {
            int indexOf = spannableStringBuilder.toString().indexOf(str);
            if (indexOf >= 0) {
                mq2 mq2Var = new mq2(i, 0);
                mq2Var.c(cm.M(16.0f));
                if (i2 >= 0) {
                    mq2Var.a(i2);
                }
                spannableStringBuilder.replace(indexOf, str.length() + indexOf, "x");
                spannableStringBuilder.setSpan(mq2Var, indexOf, indexOf + 1, 33);
            } else {
                return;
            }
        }
    }

    public static void g(e eVar, long j, nu0 nu0Var) {
        if (eVar.getContext() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getContext());
        String a0 = on6.a0(null, null, 2131749199, c.w(j, false));
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = a0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131749200, null));
        f(spannableStringBuilder, "⚙", 2131232374, -1);
        f(spannableStringBuilder, "💎", 2131231968, j6c.p6);
        eeVar.X = spannableStringBuilder;
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        alertDialog$Builder.j(on6.M0(2131749207, null), new mu0(eVar, j, nu0Var, (byte) 3));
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
        spannableStringBuilder.append((CharSequence) on6.M0(2131742283, null));
        spannableStringBuilder.append((CharSequence) "\n\n• ").append((CharSequence) cm.V2(on6.M0(2131751259, null)));
        spannableStringBuilder.append((CharSequence) "\n• ").append((CharSequence) cm.V2(on6.M0(2131751258, null)));
        spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) on6.M0(2131751257, null));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity.getResourceProvider(), twoStepVerificationActivity.getParentActivity());
        String M0 = on6.M0(2131751256, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = spannableStringBuilder;
        alertDialog$Builder.j(on6.M0(2131747437, null), null);
        twoStepVerificationActivity.showDialog(eeVar);
        return true;
    }
}
