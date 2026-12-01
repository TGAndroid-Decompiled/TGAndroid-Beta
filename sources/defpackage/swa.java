package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class swa implements Runnable {
    public final byte a;
    public final xza b;
    public final String c;

    public swa(xza xzaVar, String str, byte b) {
        this.a = b;
        this.b = xzaVar;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                xza xzaVar = this.b;
                String str = this.c;
                Context context = xzaVar.getContext();
                y01.w(context, fg7.s1(xzaVar.a).l4.P1.f + str, false);
                return;
            case 1:
                xza xzaVar2 = this.b;
                String str2 = this.c;
                Context context2 = xzaVar2.getContext();
                y01.w(context2, fg7.s1(xzaVar2.a).l4.P1.f + str2, false);
                return;
            case 2:
                xza xzaVar3 = this.b;
                String str3 = this.c;
                Context context3 = xzaVar3.getContext();
                y01.w(context3, fg7.s1(xzaVar3.a).l4.P1.f + str3, false);
                return;
            case 3:
                xza xzaVar4 = this.b;
                String str4 = this.c;
                Context context4 = xzaVar4.getContext();
                y01.w(context4, fg7.s1(xzaVar4.a).l4.P1.f + str4, false);
                return;
            case 4:
                xza xzaVar5 = this.b;
                String str5 = this.c;
                long j = xzaVar5.O1;
                xzaVar5.b2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    xzaVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof ov1) {
                            ov1 ov1Var = (ov1) Q;
                            if (ov1Var.a() == j) {
                                p31.b0(ov1Var).I(2131624034, ue6.M0(2131744743, null), gl.T2(ue6.a0(null, null, 2131744741, bh3.s(j)))).k(true);
                                return;
                            }
                        }
                        or7 f = or7.f(xzaVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        or7.f(xzaVar5.a).k(5, Long.valueOf(j), bool);
                        ov1 ga = ov1.ga(j);
                        ga.whenFullyVisible(new vba(xzaVar5, ga, (byte) 22));
                        Q.presentFragment(ga);
                        return;
                    }
                    return;
                }
                xzaVar5.u2(0, true, null);
                return;
            case 5:
                xza xzaVar6 = this.b;
                gl.g(this.c);
                h31 k = xzaVar6.j().k(false);
                k.u = true;
                k.j();
                return;
            case 6:
                xza xzaVar7 = this.b;
                String str6 = this.c;
                xzaVar7.dismiss();
                Context context5 = xzaVar7.getContext();
                y01.u(context5, "https://" + fg7.s1(xzaVar7.a).N2 + "/" + str6);
                return;
            case 7:
                xza xzaVar8 = this.b;
                String str7 = this.c;
                Context context6 = xzaVar8.getContext();
                y01.w(context6, fg7.s1(xzaVar8.a).l4.P1.f + str7, false);
                return;
            default:
                xza xzaVar9 = this.b;
                String str8 = this.c;
                Context context7 = xzaVar9.getContext();
                y01.w(context7, fg7.s1(xzaVar9.a).l4.P1.f + str8, false);
                return;
        }
    }
}
