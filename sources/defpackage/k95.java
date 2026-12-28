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
public abstract class k95 {
    public static final boolean[] a = new boolean[4];
    public static final j95[] b = new j95[4];
    public static final HashSet[] c = new HashSet[4];

    public static void a(int i, long j, long j2, int i2, vq2 vq2Var) {
        c F = c.F(i);
        if (F.C() >= j) {
            vq2Var.a(Boolean.TRUE);
        } else if (System.currentTimeMillis() > j2) {
            vq2Var.a(Boolean.FALSE);
        } else {
            if (i2 % 5 == 0) {
                F.O();
            }
            nm.i3(new te7(i, j, j2, i2, vq2Var), 2000L);
        }
    }

    public static void b(e eVar, long j, y2c y2cVar, TwoStepVerificationActivity twoStepVerificationActivity, iu0 iu0Var, v00 v00Var) {
        y2c y2cVar2;
        int currentAccount = eVar.getCurrentAccount();
        ?? connectionsManager = ConnectionsManager.getInstance(currentAccount);
        ?? tLMethod = new TLMethod();
        if (y2cVar != null) {
            y2cVar2 = y2cVar;
        } else {
            y2cVar2 = new TLObject();
        }
        tLMethod.password = y2cVar2;
        tLMethod.period = 60;
        connectionsManager.sendRequest(tLMethod, new d95((ConnectionsManager) connectionsManager, twoStepVerificationActivity, eVar, j, iu0Var, v00Var, currentAccount, y2cVar));
    }

    public static boolean c(int i) {
        return gj7.w1(i).r4.C0.f;
    }

    public static void d(j95 j95Var) {
        int i = j95Var.a;
        j95[] j95VarArr = b;
        if (j95VarArr[i] == j95Var && !j95Var.h) {
            if (System.currentTimeMillis() - j95Var.e > 600000) {
                j95VarArr[i] = null;
                yv7.f(i).k(yv7.F3, new Object[0]);
                return;
            }
            ?? tLMethod = new TLMethod();
            tLMethod.ton = true;
            tLMethod.peer = new TLObject();
            tLMethod.offset = "";
            tLMethod.limit = 10;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new fg(j95Var, (byte) 27));
        }
    }

    public static HashSet e(int i) {
        HashSet[] hashSetArr = c;
        if (hashSetArr[i] == null) {
            hashSetArr[i] = new HashSet(gj7.w1(i).d4.getStringSet("gram_earnings_wallet_withdraws", Collections.EMPTY_SET));
        }
        return hashSetArr[i];
    }

    public static void f(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        while (true) {
            int indexOf = spannableStringBuilder.toString().indexOf(str);
            if (indexOf >= 0) {
                so2 so2Var = new so2(i, 0);
                so2Var.c(nm.M(16.0f));
                if (i2 >= 0) {
                    so2Var.a(i2);
                }
                spannableStringBuilder.replace(indexOf, str.length() + indexOf, "x");
                spannableStringBuilder.setSpan(so2Var, indexOf, indexOf + 1, 33);
            } else {
                return;
            }
        }
    }

    public static void g(e eVar, long j, iu0 iu0Var) {
        if (eVar.getContext() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getContext());
        String a0 = ki6.a0(null, null, 2131749156, c.y(j, false));
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = a0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131749157, null));
        f(spannableStringBuilder, "⚙", 2131232375, -1);
        f(spannableStringBuilder, "💎", 2131231969, aje.p6);
        zeVar.X = spannableStringBuilder;
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        alertDialog$Builder.j(ki6.M0(2131749164, null), new hu0(eVar, j, iu0Var, (byte) 3));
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
        spannableStringBuilder.append((CharSequence) ki6.M0(2131742210, null));
        spannableStringBuilder.append((CharSequence) "\n\n• ").append((CharSequence) nm.X2(ki6.M0(2131751223, null)));
        spannableStringBuilder.append((CharSequence) "\n• ").append((CharSequence) nm.X2(ki6.M0(2131751222, null)));
        spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) ki6.M0(2131751221, null));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity.getResourceProvider(), twoStepVerificationActivity.getParentActivity());
        String M0 = ki6.M0(2131751220, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = spannableStringBuilder;
        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
        twoStepVerificationActivity.showDialog(zeVar);
        return true;
    }
}
