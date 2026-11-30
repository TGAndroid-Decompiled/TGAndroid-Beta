package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class nva implements Runnable {
    public final byte a;
    public final sya b;
    public final String c;

    public nva(sya syaVar, String str, byte b) {
        this.a = b;
        this.b = syaVar;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                sya syaVar = this.b;
                String str = this.c;
                Context context = syaVar.getContext();
                n01.w(context, ef7.s1(syaVar.a).l4.P1.f + str, false);
                return;
            case 1:
                sya syaVar2 = this.b;
                String str2 = this.c;
                Context context2 = syaVar2.getContext();
                n01.w(context2, ef7.s1(syaVar2.a).l4.P1.f + str2, false);
                return;
            case 2:
                sya syaVar3 = this.b;
                String str3 = this.c;
                Context context3 = syaVar3.getContext();
                n01.w(context3, ef7.s1(syaVar3.a).l4.P1.f + str3, false);
                return;
            case 3:
                sya syaVar4 = this.b;
                String str4 = this.c;
                Context context4 = syaVar4.getContext();
                n01.w(context4, ef7.s1(syaVar4.a).l4.P1.f + str4, false);
                return;
            case 4:
                sya syaVar5 = this.b;
                String str5 = this.c;
                long j = syaVar5.S1;
                syaVar5.f2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    syaVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof cv1) {
                            cv1 cv1Var = (cv1) Q;
                            if (cv1Var.a() == j) {
                                e31.b0(cv1Var).I(2131624034, xd6.M0(2131744745, null), hl.T2(xd6.a0(null, null, 2131744743, ig3.s(j)))).k(true);
                                return;
                            }
                        }
                        lq7 f = lq7.f(syaVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        lq7.f(syaVar5.a).k(5, Long.valueOf(j), bool);
                        cv1 fa = cv1.fa(j);
                        fa.whenFullyVisible(new yaa(syaVar5, fa, (byte) 21));
                        Q.presentFragment(fa);
                        return;
                    }
                    return;
                }
                syaVar5.A2(0, true, null);
                return;
            case 5:
                sya syaVar6 = this.b;
                hl.g(this.c);
                w21 k = syaVar6.j().k(false);
                k.u = true;
                k.j();
                return;
            case 6:
                sya syaVar7 = this.b;
                String str6 = this.c;
                syaVar7.dismiss();
                Context context5 = syaVar7.getContext();
                n01.u(context5, "https://" + ef7.s1(syaVar7.a).N2 + "/" + str6);
                return;
            case 7:
                sya syaVar8 = this.b;
                String str7 = this.c;
                Context context6 = syaVar8.getContext();
                n01.w(context6, ef7.s1(syaVar8.a).l4.P1.f + str7, false);
                return;
            default:
                sya syaVar9 = this.b;
                String str8 = this.c;
                Context context7 = syaVar9.getContext();
                n01.w(context7, ef7.s1(syaVar9.a).l4.P1.f + str8, false);
                return;
        }
    }
}
