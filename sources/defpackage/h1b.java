package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class h1b implements Runnable {
    public final byte a;
    public final p4b b;
    public final String c;

    public h1b(p4b p4bVar, String str, byte b) {
        this.a = b;
        this.b = p4bVar;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                p4b p4bVar = this.b;
                String str = this.c;
                Context context = p4bVar.getContext();
                v11.w(context, ij7.s1(p4bVar.a).n4.P1.f + str, false);
                return;
            case 1:
                p4b p4bVar2 = this.b;
                String str2 = this.c;
                Context context2 = p4bVar2.getContext();
                v11.w(context2, ij7.s1(p4bVar2.a).n4.P1.f + str2, false);
                return;
            case 2:
                p4b p4bVar3 = this.b;
                String str3 = this.c;
                Context context3 = p4bVar3.getContext();
                v11.w(context3, ij7.s1(p4bVar3.a).n4.P1.f + str3, false);
                return;
            case 3:
                p4b p4bVar4 = this.b;
                String str4 = this.c;
                Context context4 = p4bVar4.getContext();
                v11.w(context4, ij7.s1(p4bVar4.a).n4.P1.f + str4, false);
                return;
            case 4:
                p4b p4bVar5 = this.b;
                String str5 = this.c;
                long j = p4bVar5.O1;
                p4bVar5.b2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    p4bVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof gw1) {
                            gw1 gw1Var = (gw1) Q;
                            if (gw1Var.a() == j) {
                                m41.b0(gw1Var).I(2131624034, fi6.M0(2131744656, null), bm.V2(fi6.a0(null, null, 2131744654, ri3.s(j)))).k(true);
                                return;
                            }
                        }
                        ov7 f = ov7.f(p4bVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        ov7.f(p4bVar5.a).k(5, Long.valueOf(j), bool);
                        gw1 da = gw1.da(j);
                        da.whenFullyVisible(new hra(p4bVar5, da, (byte) 16));
                        Q.presentFragment(da);
                        return;
                    }
                    return;
                }
                p4bVar5.w2(0, true, null);
                return;
            case 5:
                p4b p4bVar6 = this.b;
                bm.g(this.c);
                e41 k = p4bVar6.j().k(false);
                k.u = true;
                k.j();
                return;
            case 6:
                p4b p4bVar7 = this.b;
                String str6 = this.c;
                p4bVar7.dismiss();
                Context context5 = p4bVar7.getContext();
                v11.u(context5, "https://" + ij7.s1(p4bVar7.a).P2 + "/" + str6);
                return;
            case 7:
                p4b p4bVar8 = this.b;
                String str7 = this.c;
                Context context6 = p4bVar8.getContext();
                v11.w(context6, ij7.s1(p4bVar8.a).n4.P1.f + str7, false);
                return;
            default:
                p4b p4bVar9 = this.b;
                String str8 = this.c;
                Context context7 = p4bVar9.getContext();
                v11.w(context7, ij7.s1(p4bVar9.a).n4.P1.f + str8, false);
                return;
        }
    }
}
