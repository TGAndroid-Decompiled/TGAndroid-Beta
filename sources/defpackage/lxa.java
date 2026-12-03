package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class lxa implements Runnable {
    public final byte a;
    public final q0b b;
    public final String c;

    public lxa(q0b q0bVar, String str, byte b) {
        this.a = b;
        this.b = q0bVar;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                q0b q0bVar = this.b;
                String str = this.c;
                Context context = q0bVar.getContext();
                l11.w(context, ah7.s1(q0bVar.a).n4.Q1.f + str, false);
                return;
            case 1:
                q0b q0bVar2 = this.b;
                String str2 = this.c;
                Context context2 = q0bVar2.getContext();
                l11.w(context2, ah7.s1(q0bVar2.a).n4.Q1.f + str2, false);
                return;
            case 2:
                q0b q0bVar3 = this.b;
                String str3 = this.c;
                Context context3 = q0bVar3.getContext();
                l11.w(context3, ah7.s1(q0bVar3.a).n4.Q1.f + str3, false);
                return;
            case 3:
                q0b q0bVar4 = this.b;
                String str4 = this.c;
                Context context4 = q0bVar4.getContext();
                l11.w(context4, ah7.s1(q0bVar4.a).n4.Q1.f + str4, false);
                return;
            case 4:
                q0b q0bVar5 = this.b;
                String str5 = this.c;
                long j = q0bVar5.O1;
                q0bVar5.b2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    q0bVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof cw1) {
                            cw1 cw1Var = (cw1) Q;
                            if (cw1Var.a() == j) {
                                c41.b0(cw1Var).I(2131624034, qf6.M0(2131744736, null), pl.U2(qf6.a0(null, null, 2131744734, vh3.s(j)))).k(true);
                                return;
                            }
                        }
                        es7 f = es7.f(q0bVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        es7.f(q0bVar5.a).k(5, Long.valueOf(j), bool);
                        cw1 ga = cw1.ga(j);
                        ga.whenFullyVisible(new kca(q0bVar5, ga, (byte) 22));
                        Q.presentFragment(ga);
                        return;
                    }
                    return;
                }
                q0bVar5.u2(0, true, null);
                return;
            case 5:
                q0b q0bVar6 = this.b;
                pl.g(this.c);
                u31 k = q0bVar6.j().k(false);
                k.u = true;
                k.j();
                return;
            case 6:
                q0b q0bVar7 = this.b;
                String str6 = this.c;
                q0bVar7.dismiss();
                Context context5 = q0bVar7.getContext();
                l11.u(context5, "https://" + ah7.s1(q0bVar7.a).P2 + "/" + str6);
                return;
            case 7:
                q0b q0bVar8 = this.b;
                String str7 = this.c;
                Context context6 = q0bVar8.getContext();
                l11.w(context6, ah7.s1(q0bVar8.a).n4.Q1.f + str7, false);
                return;
            default:
                q0b q0bVar9 = this.b;
                String str8 = this.c;
                Context context7 = q0bVar9.getContext();
                l11.w(context7, ah7.s1(q0bVar9.a).n4.Q1.f + str8, false);
                return;
        }
    }
}
