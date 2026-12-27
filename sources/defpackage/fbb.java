package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class fbb implements Runnable {
    public final byte a;
    public final geb b;
    public final String c;

    public fbb(geb gebVar, String str, byte b) {
        this.a = b;
        this.b = gebVar;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                geb gebVar = this.b;
                String str = this.c;
                Context context = gebVar.getContext();
                g31.w(context, kq7.w1(gebVar.a).r4.X1.f + str, false);
                return;
            case 1:
                geb gebVar2 = this.b;
                String str2 = this.c;
                Context context2 = gebVar2.getContext();
                g31.w(context2, kq7.w1(gebVar2.a).r4.X1.f + str2, false);
                return;
            case 2:
                geb gebVar3 = this.b;
                String str3 = this.c;
                Context context3 = gebVar3.getContext();
                g31.w(context3, kq7.w1(gebVar3.a).r4.X1.f + str3, false);
                return;
            case 3:
                geb gebVar4 = this.b;
                String str4 = this.c;
                Context context4 = gebVar4.getContext();
                g31.w(context4, kq7.w1(gebVar4.a).r4.X1.f + str4, false);
                return;
            case 4:
                geb gebVar5 = this.b;
                String str5 = this.c;
                long j = gebVar5.R1;
                gebVar5.e2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    gebVar5.dismiss();
                    e R = LaunchActivity.R();
                    if (R != null) {
                        if (R instanceof rx1) {
                            rx1 rx1Var = (rx1) R;
                            if (rx1Var.a() == j) {
                                x51.b0(rx1Var).I(2131624048, qo6.M0(2131744549, null), an.X2(qo6.a0(null, null, 2131744547, dm3.s(j)))).k(true);
                                return;
                            }
                        }
                        e38 f = e38.f(gebVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        e38.f(gebVar5.a).k(5, Long.valueOf(j), bool);
                        rx1 ra = rx1.ra(j);
                        ra.whenFullyVisible(new jbb(gebVar5, ra, (byte) 7));
                        R.presentFragment(ra);
                        return;
                    }
                    return;
                }
                gebVar5.D2(0, true, null);
                return;
            case 5:
                geb gebVar6 = this.b;
                an.g(this.c);
                q51 k = gebVar6.j().k(false);
                k.u = true;
                k.j();
                return;
            case 6:
                geb gebVar7 = this.b;
                String str6 = this.c;
                gebVar7.dismiss();
                Context context5 = gebVar7.getContext();
                g31.u(context5, "https://" + kq7.w1(gebVar7.a).S2 + "/" + str6);
                return;
            case 7:
                geb gebVar8 = this.b;
                String str7 = this.c;
                Context context6 = gebVar8.getContext();
                g31.w(context6, kq7.w1(gebVar8.a).r4.X1.f + str7, false);
                return;
            default:
                geb gebVar9 = this.b;
                String str8 = this.c;
                Context context7 = gebVar9.getContext();
                g31.w(context7, kq7.w1(gebVar9.a).r4.X1.f + str8, false);
                return;
        }
    }
}
