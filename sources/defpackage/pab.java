package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class pab implements Runnable {
    public final byte a;
    public final ndb b;
    public final String c;

    public pab(ndb ndbVar, String str, byte b) {
        this.a = b;
        this.b = ndbVar;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ndb ndbVar = this.b;
                String str = this.c;
                Context context = ndbVar.getContext();
                k31.w(context, cq7.w1(ndbVar.a).r4.V1.f + str, false);
                return;
            case 1:
                ndb ndbVar2 = this.b;
                String str2 = this.c;
                Context context2 = ndbVar2.getContext();
                k31.w(context2, cq7.w1(ndbVar2.a).r4.V1.f + str2, false);
                return;
            case 2:
                ndb ndbVar3 = this.b;
                String str3 = this.c;
                Context context3 = ndbVar3.getContext();
                k31.w(context3, cq7.w1(ndbVar3.a).r4.V1.f + str3, false);
                return;
            case 3:
                ndb ndbVar4 = this.b;
                String str4 = this.c;
                Context context4 = ndbVar4.getContext();
                k31.w(context4, cq7.w1(ndbVar4.a).r4.V1.f + str4, false);
                return;
            case 4:
                ndb ndbVar5 = this.b;
                String str5 = this.c;
                long j = ndbVar5.R1;
                ndbVar5.e2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    ndbVar5.dismiss();
                    e R = LaunchActivity.R();
                    if (R != null) {
                        if (R instanceof wx1) {
                            wx1 wx1Var = (wx1) R;
                            if (wx1Var.a() == j) {
                                b61.b0(wx1Var).I(2131624048, uo6.M0(2131744549, null), cn.W2(uo6.a0(null, null, 2131744547, im3.s(j)))).k(true);
                                return;
                            }
                        }
                        v28 f = v28.f(ndbVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        v28.f(ndbVar5.a).k(5, Long.valueOf(j), bool);
                        wx1 oa = wx1.oa(j);
                        oa.whenFullyVisible(new xab(ndbVar5, oa, (byte) 5));
                        R.presentFragment(oa);
                        return;
                    }
                    return;
                }
                ndbVar5.D2(0, true, null);
                return;
            case 5:
                ndb ndbVar6 = this.b;
                cn.g(this.c);
                u51 k = ndbVar6.j().k(false);
                k.u = true;
                k.j();
                return;
            case 6:
                ndb ndbVar7 = this.b;
                String str6 = this.c;
                ndbVar7.dismiss();
                Context context5 = ndbVar7.getContext();
                k31.u(context5, "https://" + cq7.w1(ndbVar7.a).S2 + "/" + str6);
                return;
            case 7:
                ndb ndbVar8 = this.b;
                String str7 = this.c;
                Context context6 = ndbVar8.getContext();
                k31.w(context6, cq7.w1(ndbVar8.a).r4.V1.f + str7, false);
                return;
            default:
                ndb ndbVar9 = this.b;
                String str8 = this.c;
                Context context7 = ndbVar9.getContext();
                k31.w(context7, cq7.w1(ndbVar9.a).r4.V1.f + str8, false);
                return;
        }
    }
}
