package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class c0b implements Runnable {
    public final byte a;
    public final h3b b;
    public final String c;

    public c0b(h3b h3bVar, String str, byte b) {
        this.a = b;
        this.b = h3bVar;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                h3b h3bVar = this.b;
                String str = this.c;
                Context context = h3bVar.getContext();
                v11.w(context, xi7.s1(h3bVar.a).n4.R1.f + str, false);
                return;
            case 1:
                h3b h3bVar2 = this.b;
                String str2 = this.c;
                Context context2 = h3bVar2.getContext();
                v11.w(context2, xi7.s1(h3bVar2.a).n4.R1.f + str2, false);
                return;
            case 2:
                h3b h3bVar3 = this.b;
                String str3 = this.c;
                Context context3 = h3bVar3.getContext();
                v11.w(context3, xi7.s1(h3bVar3.a).n4.R1.f + str3, false);
                return;
            case 3:
                h3b h3bVar4 = this.b;
                String str4 = this.c;
                Context context4 = h3bVar4.getContext();
                v11.w(context4, xi7.s1(h3bVar4.a).n4.R1.f + str4, false);
                return;
            case 4:
                h3b h3bVar5 = this.b;
                String str5 = this.c;
                long j = h3bVar5.O1;
                h3bVar5.b2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    h3bVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof kw1) {
                            kw1 kw1Var = (kw1) Q;
                            if (kw1Var.a() == j) {
                                m41.b0(kw1Var).I(2131624034, kh6.M0(2131744686, null), bm.V2(kh6.a0(null, null, 2131744684, gi3.s(j)))).k(true);
                                return;
                            }
                        }
                        dv7 f = dv7.f(h3bVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        dv7.f(h3bVar5.a).k(5, Long.valueOf(j), bool);
                        kw1 ga = kw1.ga(j);
                        ga.whenFullyVisible(new fqa(h3bVar5, ga, (byte) 14));
                        Q.presentFragment(ga);
                        return;
                    }
                    return;
                }
                h3bVar5.v2(0, true, null);
                return;
            case 5:
                h3b h3bVar6 = this.b;
                bm.g(this.c);
                e41 k = h3bVar6.j().k(false);
                k.u = true;
                k.j();
                return;
            case 6:
                h3b h3bVar7 = this.b;
                String str6 = this.c;
                h3bVar7.dismiss();
                Context context5 = h3bVar7.getContext();
                v11.u(context5, "https://" + xi7.s1(h3bVar7.a).P2 + "/" + str6);
                return;
            case 7:
                h3b h3bVar8 = this.b;
                String str7 = this.c;
                Context context6 = h3bVar8.getContext();
                v11.w(context6, xi7.s1(h3bVar8.a).n4.R1.f + str7, false);
                return;
            default:
                h3b h3bVar9 = this.b;
                String str8 = this.c;
                Context context7 = h3bVar9.getContext();
                v11.w(context7, xi7.s1(h3bVar9.a).n4.R1.f + str8, false);
                return;
        }
    }
}
