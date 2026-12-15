package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class k1b implements Runnable {
    public final byte a;
    public final s4b b;
    public final String c;

    public k1b(s4b s4bVar, String str, byte b) {
        this.a = b;
        this.b = s4bVar;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                s4b s4bVar = this.b;
                String str = this.c;
                Context context = s4bVar.getContext();
                v11.w(context, lj7.s1(s4bVar.a).n4.P1.f + str, false);
                return;
            case 1:
                s4b s4bVar2 = this.b;
                String str2 = this.c;
                Context context2 = s4bVar2.getContext();
                v11.w(context2, lj7.s1(s4bVar2.a).n4.P1.f + str2, false);
                return;
            case 2:
                s4b s4bVar3 = this.b;
                String str3 = this.c;
                Context context3 = s4bVar3.getContext();
                v11.w(context3, lj7.s1(s4bVar3.a).n4.P1.f + str3, false);
                return;
            case 3:
                s4b s4bVar4 = this.b;
                String str4 = this.c;
                Context context4 = s4bVar4.getContext();
                v11.w(context4, lj7.s1(s4bVar4.a).n4.P1.f + str4, false);
                return;
            case 4:
                s4b s4bVar5 = this.b;
                String str5 = this.c;
                long j = s4bVar5.O1;
                s4bVar5.b2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    s4bVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof gw1) {
                            gw1 gw1Var = (gw1) Q;
                            if (gw1Var.a() == j) {
                                m41.b0(gw1Var).I(2131624034, hi6.M0(2131744656, null), bm.V2(hi6.a0(null, null, 2131744654, si3.s(j)))).k(true);
                                return;
                            }
                        }
                        rv7 f = rv7.f(s4bVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        rv7.f(s4bVar5.a).k(5, Long.valueOf(j), bool);
                        gw1 da = gw1.da(j);
                        da.whenFullyVisible(new ara(s4bVar5, da, (byte) 17));
                        Q.presentFragment(da);
                        return;
                    }
                    return;
                }
                s4bVar5.w2(0, true, null);
                return;
            case 5:
                s4b s4bVar6 = this.b;
                bm.g(this.c);
                e41 k = s4bVar6.j().k(false);
                k.u = true;
                k.j();
                return;
            case 6:
                s4b s4bVar7 = this.b;
                String str6 = this.c;
                s4bVar7.dismiss();
                Context context5 = s4bVar7.getContext();
                v11.u(context5, "https://" + lj7.s1(s4bVar7.a).P2 + "/" + str6);
                return;
            case 7:
                s4b s4bVar8 = this.b;
                String str7 = this.c;
                Context context6 = s4bVar8.getContext();
                v11.w(context6, lj7.s1(s4bVar8.a).n4.P1.f + str7, false);
                return;
            default:
                s4b s4bVar9 = this.b;
                String str8 = this.c;
                Context context7 = s4bVar9.getContext();
                v11.w(context7, lj7.s1(s4bVar9.a).n4.P1.f + str8, false);
                return;
        }
    }
}
