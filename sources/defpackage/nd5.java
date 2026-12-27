package defpackage;

import android.text.SpannableStringBuilder;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
public abstract class nd5 {
    public static final boolean[] a = new boolean[4];
    public static final md5[] b = new md5[4];
    public static final HashSet[] c = new HashSet[4];

    public static void a(int i, long j, long j2, int i2, kt2 kt2Var) {
        c F = c.F(i);
        if (F.C() >= j) {
            kt2Var.a(Boolean.TRUE);
        } else if (System.currentTimeMillis() > j2) {
            kt2Var.a(Boolean.FALSE);
        } else {
            if (i2 % 5 == 0) {
                F.O();
            }
            an.i3(new xl7(i, j, j2, i2, kt2Var), 2000L);
        }
    }

    public static void b(e eVar, long j, d4c d4cVar, TwoStepVerificationActivity twoStepVerificationActivity, iv0 iv0Var, k10 k10Var) {
        d4c d4cVar2;
        int currentAccount = eVar.getCurrentAccount();
        ?? connectionsManager = ConnectionsManager.getInstance(currentAccount);
        ?? tLMethod = new TLMethod();
        if (d4cVar != null) {
            d4cVar2 = d4cVar;
        } else {
            d4cVar2 = new TLObject();
        }
        tLMethod.password = d4cVar2;
        tLMethod.period = 60;
        connectionsManager.sendRequest(tLMethod, new gd5((ConnectionsManager) connectionsManager, twoStepVerificationActivity, eVar, j, iv0Var, k10Var, currentAccount, d4cVar));
    }

    public static boolean c(int i) {
        return kq7.w1(i).r4.D0.f;
    }

    public static void d(md5 md5Var) {
        int i = md5Var.a;
        md5[] md5VarArr = b;
        if (md5VarArr[i] == md5Var && !md5Var.h) {
            if (System.currentTimeMillis() - md5Var.e > 600000) {
                md5VarArr[i] = null;
                e38.f(i).k(e38.F3, new Object[0]);
                return;
            }
            ?? tLMethod = new TLMethod();
            tLMethod.ton = true;
            tLMethod.peer = new TLRPC.TL_inputPeerSelf();
            tLMethod.offset = "";
            tLMethod.limit = 10;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new sg(md5Var, (byte) 28));
        }
    }

    public static HashSet e(int i) {
        HashSet[] hashSetArr = c;
        if (hashSetArr[i] == null) {
            hashSetArr[i] = new HashSet(kq7.w1(i).d4.getStringSet("gram_earnings_wallet_withdraws", Collections.EMPTY_SET));
        }
        return hashSetArr[i];
    }

    public static void f(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        while (true) {
            int indexOf = spannableStringBuilder.toString().indexOf(str);
            if (indexOf >= 0) {
                hr2 hr2Var = new hr2(i, 0);
                hr2Var.c(an.M(16.0f));
                if (i2 >= 0) {
                    hr2Var.a(i2);
                }
                spannableStringBuilder.replace(indexOf, str.length() + indexOf, "x");
                spannableStringBuilder.setSpan(hr2Var, indexOf, indexOf + 1, 33);
            } else {
                return;
            }
        }
    }

    public static void g(e eVar, long j, iv0 iv0Var) {
        if (eVar.getContext() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getContext());
        String a0 = qo6.a0(null, null, 2131749156, c.y(j, false));
        df dfVar = alertDialog$Builder.a;
        dfVar.V = a0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131749157, null));
        f(spannableStringBuilder, "⚙", 2131232375, -1);
        f(spannableStringBuilder, "💎", 2131231969, ord.p6);
        dfVar.X = spannableStringBuilder;
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        alertDialog$Builder.j(qo6.M0(2131749164, null), new hv0(eVar, j, iv0Var, (byte) 3));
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
        spannableStringBuilder.append((CharSequence) qo6.M0(2131742210, null));
        spannableStringBuilder.append((CharSequence) "\n\n• ").append((CharSequence) an.X2(qo6.M0(2131751223, null)));
        spannableStringBuilder.append((CharSequence) "\n• ").append((CharSequence) an.X2(qo6.M0(2131751222, null)));
        spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) qo6.M0(2131751221, null));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity.getResourceProvider(), twoStepVerificationActivity.getParentActivity());
        String M0 = qo6.M0(2131751220, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = spannableStringBuilder;
        alertDialog$Builder.j(qo6.M0(2131747396, null), null);
        twoStepVerificationActivity.showDialog(dfVar);
        return true;
    }
}
