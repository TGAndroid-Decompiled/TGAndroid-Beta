package defpackage;

import android.text.SpannableStringBuilder;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
public abstract class q65 {
    public static final boolean[] a = new boolean[4];
    public static final p65[] b = new p65[4];
    public static final HashSet[] c = new HashSet[4];

    public static void a(int i, long j, long j2, int i2, hp2 hp2Var) {
        c F = c.F(i);
        if (F.C() >= j) {
            hp2Var.a(Boolean.TRUE);
        } else if (System.currentTimeMillis() > j2) {
            hp2Var.a(Boolean.FALSE);
        } else {
            if (i2 % 5 == 0) {
                F.O();
            }
            pm.i3(new zb7(i, j, j2, i2, hp2Var), 2000L);
        }
    }

    public static void b(e eVar, long j, t0c t0cVar, TwoStepVerificationActivity twoStepVerificationActivity, xt0 xt0Var, t00 t00Var) {
        t0c t0cVar2;
        int currentAccount = eVar.getCurrentAccount();
        ?? connectionsManager = ConnectionsManager.getInstance(currentAccount);
        ?? tLMethod = new TLMethod();
        if (t0cVar != null) {
            t0cVar2 = t0cVar;
        } else {
            t0cVar2 = new TLObject();
        }
        tLMethod.password = t0cVar2;
        tLMethod.period = 60;
        connectionsManager.sendRequest(tLMethod, new j65((ConnectionsManager) connectionsManager, twoStepVerificationActivity, eVar, j, xt0Var, t00Var, currentAccount, t0cVar));
    }

    public static boolean c(int i) {
        return gg7.w1(i).r4.D0.f;
    }

    public static void d(p65 p65Var) {
        int i = p65Var.a;
        p65[] p65VarArr = b;
        if (p65VarArr[i] == p65Var && !p65Var.h) {
            if (System.currentTimeMillis() - p65Var.e > 600000) {
                p65VarArr[i] = null;
                ws7.f(i).k(ws7.F3, new Object[0]);
                return;
            }
            ?? tLMethod = new TLMethod();
            tLMethod.ton = true;
            tLMethod.peer = new TLObject();
            tLMethod.offset = "";
            tLMethod.limit = 10;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new hg(p65Var, (byte) 27));
        }
    }

    public static HashSet e(int i) {
        HashSet[] hashSetArr = c;
        if (hashSetArr[i] == null) {
            hashSetArr[i] = new HashSet(gg7.w1(i).d4.getStringSet("gram_earnings_wallet_withdraws", Collections.EMPTY_SET));
        }
        return hashSetArr[i];
    }

    public static void f(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        while (true) {
            int indexOf = spannableStringBuilder.toString().indexOf(str);
            if (indexOf >= 0) {
                fn2 fn2Var = new fn2(i, 0);
                fn2Var.c(pm.M(16.0f));
                if (i2 >= 0) {
                    fn2Var.a(i2);
                }
                spannableStringBuilder.replace(indexOf, str.length() + indexOf, "x");
                spannableStringBuilder.setSpan(fn2Var, indexOf, indexOf + 1, 33);
            } else {
                return;
            }
        }
    }

    public static void g(e eVar, long j, xt0 xt0Var) {
        if (eVar.getContext() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getContext());
        String a0 = rf6.a0(null, null, 2131749156, c.y(j, false));
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = a0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131749157, null));
        f(spannableStringBuilder, "⚙", 2131232375, -1);
        f(spannableStringBuilder, "💎", 2131231969, ave.p6);
        bfVar.X = spannableStringBuilder;
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        alertDialog$Builder.j(rf6.M0(2131749164, null), new wt0(eVar, j, xt0Var, (byte) 3));
        alertDialog$Builder.o();
    }

    public static boolean h(jxb jxbVar, TwoStepVerificationActivity twoStepVerificationActivity) {
        String str;
        if (jxbVar == null || (str = jxbVar.text) == null || (!str.startsWith("PASSWORD_TOO_FRESH_") && !jxbVar.text.startsWith("SESSION_TOO_FRESH_"))) {
            return false;
        }
        if (twoStepVerificationActivity.getParentActivity() == null) {
            return true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) rf6.M0(2131742173, null));
        spannableStringBuilder.append((CharSequence) "\n\n• ").append((CharSequence) pm.X2(rf6.M0(2131751223, null)));
        spannableStringBuilder.append((CharSequence) "\n• ").append((CharSequence) pm.X2(rf6.M0(2131751222, null)));
        spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) rf6.M0(2131751221, null));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity.getResourceProvider(), twoStepVerificationActivity.getParentActivity());
        String M0 = rf6.M0(2131751220, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = spannableStringBuilder;
        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
        twoStepVerificationActivity.showDialog(bfVar);
        return true;
    }
}
