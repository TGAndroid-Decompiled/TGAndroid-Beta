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
public abstract class u75 {
    public static final boolean[] a = new boolean[4];
    public static final t75[] b = new t75[4];
    public static final HashSet[] c = new HashSet[4];

    public static void a(int i, long j, long j2, int i2, kr2 kr2Var) {
        c D = c.D(i);
        if (D.A() >= j) {
            kr2Var.a(Boolean.TRUE);
        } else if (System.currentTimeMillis() > j2) {
            kr2Var.a(Boolean.FALSE);
        } else {
            if (i2 % 5 == 0) {
                D.M();
            }
            bm.g3(new s75(i, j, j2, i2, kr2Var), 2000L);
        }
    }

    public static void b(e eVar, long j, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, zt0 zt0Var, g00 g00Var) {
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
        connectionsManager.sendRequest(gettmppassword, new l75(connectionsManager, twoStepVerificationActivity, eVar, j, zt0Var, g00Var, currentAccount, tL_inputCheckPasswordSRP));
    }

    public static boolean c(int i) {
        return lj7.s1(i).n4.w0.f;
    }

    public static void d(t75 t75Var) {
        int i = t75Var.a;
        t75[] t75VarArr = b;
        if (t75VarArr[i] == t75Var && !t75Var.h) {
            if (System.currentTimeMillis() - t75Var.e > 600000) {
                t75VarArr[i] = null;
                rv7.f(i).k(rv7.C3, new Object[0]);
                return;
            }
            TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
            tL_payments_getStarsTransactions.ton = true;
            tL_payments_getStarsTransactions.peer = new TLRPC.TL_inputPeerSelf();
            tL_payments_getStarsTransactions.offset = "";
            tL_payments_getStarsTransactions.limit = 10;
            ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsTransactions, new r75(t75Var, (byte) 0));
        }
    }

    public static HashSet e(int i) {
        HashSet[] hashSetArr = c;
        if (hashSetArr[i] == null) {
            hashSetArr[i] = new HashSet(lj7.s1(i).a4.getStringSet("gram_earnings_wallet_withdraws", Collections.EMPTY_SET));
        }
        return hashSetArr[i];
    }

    public static void f(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        while (true) {
            int indexOf = spannableStringBuilder.toString().indexOf(str);
            if (indexOf >= 0) {
                ip2 ip2Var = new ip2(i, 0);
                ip2Var.c(bm.M(16.0f));
                if (i2 >= 0) {
                    ip2Var.a(i2);
                }
                spannableStringBuilder.replace(indexOf, str.length() + indexOf, "x");
                spannableStringBuilder.setSpan(ip2Var, indexOf, indexOf + 1, 33);
            } else {
                return;
            }
        }
    }

    public static void g(e eVar, long j, zt0 zt0Var) {
        if (eVar.getContext() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getContext());
        String a0 = hi6.a0(null, null, 2131749235, c.w(j, false));
        de deVar = alertDialog$Builder.a;
        deVar.S = a0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hi6.M0(2131749236, null));
        f(spannableStringBuilder, "⚙", 2131232370, -1);
        f(spannableStringBuilder, "💎", 2131231964, cyb.p6);
        deVar.U = spannableStringBuilder;
        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
        alertDialog$Builder.j(hi6.M0(2131749243, null), new yt0(eVar, j, zt0Var, (byte) 3));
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
        spannableStringBuilder.append((CharSequence) hi6.M0(2131742321, null));
        spannableStringBuilder.append((CharSequence) "\n\n• ").append((CharSequence) bm.V2(hi6.M0(2131751259, null)));
        spannableStringBuilder.append((CharSequence) "\n• ").append((CharSequence) bm.V2(hi6.M0(2131751258, null)));
        spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) hi6.M0(2131751257, null));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity.getResourceProvider(), twoStepVerificationActivity.getParentActivity());
        String M0 = hi6.M0(2131751256, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = spannableStringBuilder;
        alertDialog$Builder.j(hi6.M0(2131747473, null), null);
        twoStepVerificationActivity.showDialog(deVar);
        return true;
    }
}
