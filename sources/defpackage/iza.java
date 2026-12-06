package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class iza implements Runnable {
    public final byte a;
    public final m2b b;
    public final String c;

    public iza(m2b m2bVar, String str, byte b) {
        this.a = b;
        this.b = m2bVar;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                m2b m2bVar = this.b;
                String str = this.c;
                Context context = m2bVar.getContext();
                q11.w(context, qh7.s1(m2bVar.a).n4.R1.f + str, false);
                return;
            case 1:
                m2b m2bVar2 = this.b;
                String str2 = this.c;
                Context context2 = m2bVar2.getContext();
                q11.w(context2, qh7.s1(m2bVar2.a).n4.R1.f + str2, false);
                return;
            case 2:
                m2b m2bVar3 = this.b;
                String str3 = this.c;
                Context context3 = m2bVar3.getContext();
                q11.w(context3, qh7.s1(m2bVar3.a).n4.R1.f + str3, false);
                return;
            case 3:
                m2b m2bVar4 = this.b;
                String str4 = this.c;
                Context context4 = m2bVar4.getContext();
                q11.w(context4, qh7.s1(m2bVar4.a).n4.R1.f + str4, false);
                return;
            case 4:
                m2b m2bVar5 = this.b;
                String str5 = this.c;
                long j = m2bVar5.O1;
                m2bVar5.b2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    m2bVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof gw1) {
                            gw1 gw1Var = (gw1) Q;
                            if (gw1Var.a() == j) {
                                h41.b0(gw1Var).I(2131624034, fg6.M0(2131744695, null), ul.U2(fg6.a0(null, null, 2131744693, ai3.s(j)))).k(true);
                                return;
                            }
                        }
                        yt7 f = yt7.f(m2bVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        yt7.f(m2bVar5.a).k(5, Long.valueOf(j), bool);
                        gw1 ga = gw1.ga(j);
                        ga.whenFullyVisible(new yza(m2bVar5, ga, (byte) 3));
                        Q.presentFragment(ga);
                        return;
                    }
                    return;
                }
                m2bVar5.u2(0, true, null);
                return;
            case 5:
                m2b m2bVar6 = this.b;
                ul.g(this.c);
                z31 k = m2bVar6.j().k(false);
                k.u = true;
                k.j();
                return;
            case 6:
                m2b m2bVar7 = this.b;
                String str6 = this.c;
                m2bVar7.dismiss();
                Context context5 = m2bVar7.getContext();
                q11.u(context5, "https://" + qh7.s1(m2bVar7.a).P2 + "/" + str6);
                return;
            case 7:
                m2b m2bVar8 = this.b;
                String str7 = this.c;
                Context context6 = m2bVar8.getContext();
                q11.w(context6, qh7.s1(m2bVar8.a).n4.R1.f + str7, false);
                return;
            default:
                m2b m2bVar9 = this.b;
                String str8 = this.c;
                Context context7 = m2bVar9.getContext();
                q11.w(context7, qh7.s1(m2bVar9.a).n4.R1.f + str8, false);
                return;
        }
    }
}
