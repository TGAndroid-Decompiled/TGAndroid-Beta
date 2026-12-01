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
public abstract class p45 {
    public static final boolean[] a = new boolean[4];
    public static final o45[] b = new o45[4];
    public static final HashSet[] c = new HashSet[4];

    public static void a(int i, long j, long j2, int i2, cq2 cq2Var) {
        c D = c.D(i);
        if (D.A() >= j) {
            cq2Var.a(Boolean.TRUE);
        } else if (System.currentTimeMillis() > j2) {
            cq2Var.a(Boolean.FALSE);
        } else {
            if (i2 % 5 == 0) {
                D.M();
            }
            gl.e3(new n45(i, j, j2, i2, cq2Var), 2000L);
        }
    }

    public static void b(e eVar, long j, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, ct0 ct0Var, hz hzVar) {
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
        connectionsManager.sendRequest(gettmppassword, new g45(connectionsManager, twoStepVerificationActivity, eVar, j, ct0Var, hzVar, currentAccount, tL_inputCheckPasswordSRP));
    }

    public static boolean c(int i) {
        return fg7.s1(i).l4.v0.f;
    }

    public static void d(o45 o45Var) {
        int i = o45Var.a;
        o45[] o45VarArr = b;
        if (o45VarArr[i] == o45Var && !o45Var.h) {
            if (System.currentTimeMillis() - o45Var.e > 600000) {
                o45VarArr[i] = null;
                nr7.f(i).k(nr7.A3, new Object[0]);
                return;
            }
            TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
            tL_payments_getStarsTransactions.ton = true;
            tL_payments_getStarsTransactions.peer = new TLRPC.TL_inputPeerSelf();
            tL_payments_getStarsTransactions.offset = "";
            tL_payments_getStarsTransactions.limit = 10;
            ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsTransactions, new m45(o45Var, (byte) 0));
        }
    }

    public static HashSet e(int i) {
        HashSet[] hashSetArr = c;
        if (hashSetArr[i] == null) {
            hashSetArr[i] = new HashSet(fg7.s1(i).Y3.getStringSet("gram_earnings_wallet_withdraws", Collections.EMPTY_SET));
        }
        return hashSetArr[i];
    }

    public static void f(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        while (true) {
            int indexOf = spannableStringBuilder.toString().indexOf(str);
            if (indexOf >= 0) {
                zn2 zn2Var = new zn2(i, 0);
                zn2Var.c(gl.M(16.0f));
                if (i2 >= 0) {
                    zn2Var.a(i2);
                }
                spannableStringBuilder.replace(indexOf, str.length() + indexOf, "x");
                spannableStringBuilder.setSpan(zn2Var, indexOf, indexOf + 1, 33);
            } else {
                return;
            }
        }
    }

    public static void g(e eVar, long j, ct0 ct0Var) {
        if (eVar.getContext() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getContext());
        String a0 = ve6.a0(null, null, 2131749260, c.w(j, false));
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = a0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ve6.M0(2131749261, null));
        f(spannableStringBuilder, "⚙", 2131232368, -1);
        f(spannableStringBuilder, "💎", 2131231962, ctb.v6);
        hdVar.U = spannableStringBuilder;
        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
        alertDialog$Builder.j(ve6.M0(2131749268, null), new bt0(eVar, j, ct0Var, (byte) 3));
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
        spannableStringBuilder.append((CharSequence) ve6.M0(2131742414, null));
        spannableStringBuilder.append((CharSequence) "\n\n• ").append((CharSequence) gl.T2(ve6.M0(2131751257, null)));
        spannableStringBuilder.append((CharSequence) "\n• ").append((CharSequence) gl.T2(ve6.M0(2131751256, null)));
        spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) ve6.M0(2131751255, null));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity.getResourceProvider(), twoStepVerificationActivity.getParentActivity());
        String M0 = ve6.M0(2131751254, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = spannableStringBuilder;
        alertDialog$Builder.j(ve6.M0(2131747550, null), null);
        twoStepVerificationActivity.showDialog(hdVar);
        return true;
    }
}
