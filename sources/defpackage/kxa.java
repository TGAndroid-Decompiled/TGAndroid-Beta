package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class kxa implements Runnable {
    public final byte a;
    public final p0b b;
    public final String c;

    public kxa(p0b p0bVar, String str, byte b) {
        this.a = b;
        this.b = p0bVar;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                p0b p0bVar = this.b;
                String str = this.c;
                Context context = p0bVar.getContext();
                k11.w(context, yg7.s1(p0bVar.a).l4.Q1.f + str, false);
                return;
            case 1:
                p0b p0bVar2 = this.b;
                String str2 = this.c;
                Context context2 = p0bVar2.getContext();
                k11.w(context2, yg7.s1(p0bVar2.a).l4.Q1.f + str2, false);
                return;
            case 2:
                p0b p0bVar3 = this.b;
                String str3 = this.c;
                Context context3 = p0bVar3.getContext();
                k11.w(context3, yg7.s1(p0bVar3.a).l4.Q1.f + str3, false);
                return;
            case 3:
                p0b p0bVar4 = this.b;
                String str4 = this.c;
                Context context4 = p0bVar4.getContext();
                k11.w(context4, yg7.s1(p0bVar4.a).l4.Q1.f + str4, false);
                return;
            case 4:
                p0b p0bVar5 = this.b;
                String str5 = this.c;
                long j = p0bVar5.O1;
                p0bVar5.b2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    p0bVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof bw1) {
                            bw1 bw1Var = (bw1) Q;
                            if (bw1Var.a() == j) {
                                b41.b0(bw1Var).I(2131624034, of6.M0(2131744739, null), ol.T2(of6.a0(null, null, 2131744737, uh3.s(j)))).k(true);
                                return;
                            }
                        }
                        ds7 f = ds7.f(p0bVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        ds7.f(p0bVar5.a).k(5, Long.valueOf(j), bool);
                        bw1 ga = bw1.ga(j);
                        ga.whenFullyVisible(new jca(p0bVar5, ga, (byte) 22));
                        Q.presentFragment(ga);
                        return;
                    }
                    return;
                }
                p0bVar5.u2(0, true, null);
                return;
            case 5:
                p0b p0bVar6 = this.b;
                ol.g(this.c);
                t31 k = p0bVar6.j().k(false);
                k.u = true;
                k.j();
                return;
            case 6:
                p0b p0bVar7 = this.b;
                String str6 = this.c;
                p0bVar7.dismiss();
                Context context5 = p0bVar7.getContext();
                k11.u(context5, "https://" + yg7.s1(p0bVar7.a).N2 + "/" + str6);
                return;
            case 7:
                p0b p0bVar8 = this.b;
                String str7 = this.c;
                Context context6 = p0bVar8.getContext();
                k11.w(context6, yg7.s1(p0bVar8.a).l4.Q1.f + str7, false);
                return;
            default:
                p0b p0bVar9 = this.b;
                String str8 = this.c;
                Context context7 = p0bVar9.getContext();
                k11.w(context7, yg7.s1(p0bVar9.a).l4.Q1.f + str8, false);
                return;
        }
    }
}
