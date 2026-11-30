package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class fua implements Runnable {
    public final byte a;
    public final kxa b;
    public final String c;

    public fua(kxa kxaVar, String str, byte b) {
        this.a = b;
        this.b = kxaVar;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                kxa kxaVar = this.b;
                String str = this.c;
                Context context = kxaVar.getContext();
                n01.w(context, ce7.s1(kxaVar.a).l4.O1.f + str, false);
                return;
            case 1:
                kxa kxaVar2 = this.b;
                String str2 = this.c;
                Context context2 = kxaVar2.getContext();
                n01.w(context2, ce7.s1(kxaVar2.a).l4.O1.f + str2, false);
                return;
            case 2:
                kxa kxaVar3 = this.b;
                String str3 = this.c;
                Context context3 = kxaVar3.getContext();
                n01.w(context3, ce7.s1(kxaVar3.a).l4.O1.f + str3, false);
                return;
            case 3:
                kxa kxaVar4 = this.b;
                String str4 = this.c;
                Context context4 = kxaVar4.getContext();
                n01.w(context4, ce7.s1(kxaVar4.a).l4.O1.f + str4, false);
                return;
            case 4:
                kxa kxaVar5 = this.b;
                String str5 = this.c;
                long j = kxaVar5.S1;
                kxaVar5.f2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    kxaVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof cv1) {
                            cv1 cv1Var = (cv1) Q;
                            if (cv1Var.a() == j) {
                                e31.b0(cv1Var).I(2131624034, sc6.M0(2131744745, null), gl.T2(sc6.a0(null, null, 2131744743, fg3.s(j)))).k(true);
                                return;
                            }
                        }
                        ep7 f = ep7.f(kxaVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        ep7.f(kxaVar5.a).k(5, Long.valueOf(j), bool);
                        cv1 ga = cv1.ga(j);
                        ga.whenFullyVisible(new x9a(kxaVar5, ga, (byte) 20));
                        Q.presentFragment(ga);
                        return;
                    }
                    return;
                }
                kxaVar5.A2(0, true, null);
                return;
            case 5:
                kxa kxaVar6 = this.b;
                gl.g(this.c);
                w21 k = kxaVar6.j().k(false);
                k.u = true;
                k.j();
                return;
            case 6:
                kxa kxaVar7 = this.b;
                String str6 = this.c;
                kxaVar7.dismiss();
                Context context5 = kxaVar7.getContext();
                n01.u(context5, "https://" + ce7.s1(kxaVar7.a).N2 + "/" + str6);
                return;
            case 7:
                kxa kxaVar8 = this.b;
                String str7 = this.c;
                Context context6 = kxaVar8.getContext();
                n01.w(context6, ce7.s1(kxaVar8.a).l4.O1.f + str7, false);
                return;
            default:
                kxa kxaVar9 = this.b;
                String str8 = this.c;
                Context context7 = kxaVar9.getContext();
                n01.w(context7, ce7.s1(kxaVar9.a).l4.O1.f + str8, false);
                return;
        }
    }
}
