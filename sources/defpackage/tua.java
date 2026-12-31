package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class tua implements Runnable {
    public final byte a;
    public final zxa b;
    public final String c;

    public tua(zxa zxaVar, String str, byte b) {
        this.a = b;
        this.b = zxaVar;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                zxa zxaVar = this.b;
                String str = this.c;
                Context context = zxaVar.getContext();
                j4h.w(context, ((String) gg7.w1(zxaVar.a).r4.Y1.g) + str, false);
                return;
            case 1:
                zxa zxaVar2 = this.b;
                String str2 = this.c;
                Context context2 = zxaVar2.getContext();
                j4h.w(context2, ((String) gg7.w1(zxaVar2.a).r4.Y1.g) + str2, false);
                return;
            case 2:
                zxa zxaVar3 = this.b;
                String str3 = this.c;
                zxaVar3.dismiss();
                Context context3 = zxaVar3.getContext();
                j4h.u(context3, "https://" + gg7.w1(zxaVar3.a).S2 + "/" + str3);
                return;
            case 3:
                zxa zxaVar4 = this.b;
                String str4 = this.c;
                Context context4 = zxaVar4.getContext();
                j4h.w(context4, ((String) gg7.w1(zxaVar4.a).r4.Y1.g) + str4, false);
                return;
            case 4:
                zxa zxaVar5 = this.b;
                String str5 = this.c;
                Context context5 = zxaVar5.getContext();
                j4h.w(context5, ((String) gg7.w1(zxaVar5.a).r4.Y1.g) + str5, false);
                return;
            case 5:
                zxa zxaVar6 = this.b;
                String str6 = this.c;
                Context context6 = zxaVar6.getContext();
                j4h.w(context6, ((String) gg7.w1(zxaVar6.a).r4.Y1.g) + str6, false);
                return;
            case 6:
                zxa zxaVar7 = this.b;
                String str7 = this.c;
                Context context7 = zxaVar7.getContext();
                j4h.w(context7, ((String) gg7.w1(zxaVar7.a).r4.Y1.g) + str7, false);
                return;
            case 7:
                zxa zxaVar8 = this.b;
                String str8 = this.c;
                long j = zxaVar8.R1;
                zxaVar8.e2.setLoading(false);
                if (!TextUtils.isEmpty(str8)) {
                    zxaVar8.dismiss();
                    e R = LaunchActivity.R();
                    if (R != null) {
                        if (R instanceof wu1) {
                            wu1 wu1Var = (wu1) R;
                            if (wu1Var.a() == j) {
                                j41.b0(wu1Var).I(2131624048, rf6.M0(2131744514, null), pm.X2(rf6.a0(null, null, 2131744512, nth.s(j)))).k(true);
                                return;
                            }
                        }
                        ws7 f = ws7.f(zxaVar8.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        ws7.f(zxaVar8.a).k(5, Long.valueOf(j), bool);
                        wu1 ra = wu1.ra(j);
                        ra.whenFullyVisible(new jua(zxaVar8, ra, (byte) 10));
                        R.presentFragment(ra);
                        return;
                    }
                    return;
                }
                zxaVar8.E2(0, true, null);
                return;
            default:
                zxa zxaVar9 = this.b;
                pm.g(this.c);
                c41 k = zxaVar9.j().k(false);
                k.u = true;
                k.j();
                return;
        }
    }
}
