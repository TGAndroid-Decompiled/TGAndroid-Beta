package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class c1b implements Runnable {
    public final byte a;
    public final v4b b;
    public final String c;

    public c1b(v4b v4bVar, String str, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                v4b v4bVar = this.b;
                String str = this.c;
                Context context = v4bVar.getContext();
                f21.w(context, ((String) mk7.w1(v4bVar.a).r4.Y1.g) + str, false);
                return;
            case 1:
                v4b v4bVar2 = this.b;
                String str2 = this.c;
                Context context2 = v4bVar2.getContext();
                f21.w(context2, ((String) mk7.w1(v4bVar2.a).r4.Y1.g) + str2, false);
                return;
            case 2:
                v4b v4bVar3 = this.b;
                String str3 = this.c;
                v4bVar3.dismiss();
                Context context3 = v4bVar3.getContext();
                f21.u(context3, "https://" + mk7.w1(v4bVar3.a).S2 + "/" + str3);
                return;
            case 3:
                v4b v4bVar4 = this.b;
                String str4 = this.c;
                Context context4 = v4bVar4.getContext();
                f21.w(context4, ((String) mk7.w1(v4bVar4.a).r4.Y1.g) + str4, false);
                return;
            case 4:
                v4b v4bVar5 = this.b;
                String str5 = this.c;
                Context context5 = v4bVar5.getContext();
                f21.w(context5, ((String) mk7.w1(v4bVar5.a).r4.Y1.g) + str5, false);
                return;
            case 5:
                v4b v4bVar6 = this.b;
                String str6 = this.c;
                Context context6 = v4bVar6.getContext();
                f21.w(context6, ((String) mk7.w1(v4bVar6.a).r4.Y1.g) + str6, false);
                return;
            case 6:
                v4b v4bVar7 = this.b;
                String str7 = this.c;
                Context context7 = v4bVar7.getContext();
                f21.w(context7, ((String) mk7.w1(v4bVar7.a).r4.Y1.g) + str7, false);
                return;
            case 7:
                v4b v4bVar8 = this.b;
                String str8 = this.c;
                long j = v4bVar8.R1;
                v4bVar8.e2.setLoading(false);
                if (!TextUtils.isEmpty(str8)) {
                    v4bVar8.dismiss();
                    e R = LaunchActivity.R();
                    if (R != null) {
                        if (R instanceof yv1) {
                            yv1 yv1Var = (yv1) R;
                            if (yv1Var.a() == j) {
                                v41.b0(yv1Var).I(2131624048, fj6.M0(2131744516, null), nm.X2(fj6.a0(null, null, 2131744514, gj3.s(j)))).k(true);
                                return;
                            }
                        }
                        ex7 f = ex7.f(v4bVar8.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        ex7.f(v4bVar8.a).k(5, Long.valueOf(j), bool);
                        yv1 ra = yv1.ra(j);
                        ra.whenFullyVisible(new o1b(v4bVar8, ra, (byte) 8));
                        R.presentFragment(ra);
                        return;
                    }
                    return;
                }
                v4bVar8.D2(0, true, null);
                return;
            default:
                v4b v4bVar9 = this.b;
                nm.g(this.c);
                o41 k = v4bVar9.i().k(false);
                k.u = true;
                k.j();
                return;
        }
    }
}
