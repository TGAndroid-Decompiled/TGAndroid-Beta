package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class iza implements Runnable {
    public final byte a;
    public final c3b b;
    public final String c;

    public iza(c3b c3bVar, String str, byte b) {
        this.a = b;
        this.b = c3bVar;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c3b c3bVar = this.b;
                String str = this.c;
                Context context = c3bVar.getContext();
                e21.w(context, ((String) gj7.w1(c3bVar.a).r4.W1.g) + str, false);
                return;
            case 1:
                c3b c3bVar2 = this.b;
                String str2 = this.c;
                Context context2 = c3bVar2.getContext();
                e21.w(context2, ((String) gj7.w1(c3bVar2.a).r4.W1.g) + str2, false);
                return;
            case 2:
                c3b c3bVar3 = this.b;
                String str3 = this.c;
                c3bVar3.dismiss();
                Context context3 = c3bVar3.getContext();
                e21.u(context3, "https://" + gj7.w1(c3bVar3.a).S2 + "/" + str3);
                return;
            case 3:
                c3b c3bVar4 = this.b;
                String str4 = this.c;
                Context context4 = c3bVar4.getContext();
                e21.w(context4, ((String) gj7.w1(c3bVar4.a).r4.W1.g) + str4, false);
                return;
            case 4:
                c3b c3bVar5 = this.b;
                String str5 = this.c;
                Context context5 = c3bVar5.getContext();
                e21.w(context5, ((String) gj7.w1(c3bVar5.a).r4.W1.g) + str5, false);
                return;
            case 5:
                c3b c3bVar6 = this.b;
                String str6 = this.c;
                Context context6 = c3bVar6.getContext();
                e21.w(context6, ((String) gj7.w1(c3bVar6.a).r4.W1.g) + str6, false);
                return;
            case 6:
                c3b c3bVar7 = this.b;
                String str7 = this.c;
                Context context7 = c3bVar7.getContext();
                e21.w(context7, ((String) gj7.w1(c3bVar7.a).r4.W1.g) + str7, false);
                return;
            case 7:
                c3b c3bVar8 = this.b;
                String str8 = this.c;
                long j = c3bVar8.R1;
                c3bVar8.e2.setLoading(false);
                if (!TextUtils.isEmpty(str8)) {
                    c3bVar8.dismiss();
                    e R = LaunchActivity.R();
                    if (R != null) {
                        if (R instanceof yv1) {
                            yv1 yv1Var = (yv1) R;
                            if (yv1Var.a() == j) {
                                u41.b0(yv1Var).I(2131624048, ki6.M0(2131744549, null), nm.X2(ki6.a0(null, null, 2131744547, fj3.s(j)))).k(true);
                                return;
                            }
                        }
                        yv7 f = yv7.f(c3bVar8.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        yv7.f(c3bVar8.a).k(5, Long.valueOf(j), bool);
                        yv1 ra = yv1.ra(j);
                        ra.whenFullyVisible(new r0b(c3bVar8, ra, (byte) 3));
                        R.presentFragment(ra);
                        return;
                    }
                    return;
                }
                c3bVar8.D2(0, true, null);
                return;
            default:
                c3b c3bVar9 = this.b;
                nm.g(this.c);
                n41 k = c3bVar9.i().k(false);
                k.u = true;
                k.j();
                return;
        }
    }
}
