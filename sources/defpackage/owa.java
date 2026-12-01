package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class owa implements Runnable {
    public final byte a;
    public final tza b;
    public final String c;

    public owa(tza tzaVar, String str, byte b) {
        this.a = b;
        this.b = tzaVar;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                tza tzaVar = this.b;
                String str = this.c;
                Context context = tzaVar.getContext();
                y01.w(context, fg7.s1(tzaVar.a).l4.P1.f + str, false);
                return;
            case 1:
                tza tzaVar2 = this.b;
                String str2 = this.c;
                Context context2 = tzaVar2.getContext();
                y01.w(context2, fg7.s1(tzaVar2.a).l4.P1.f + str2, false);
                return;
            case 2:
                tza tzaVar3 = this.b;
                String str3 = this.c;
                Context context3 = tzaVar3.getContext();
                y01.w(context3, fg7.s1(tzaVar3.a).l4.P1.f + str3, false);
                return;
            case 3:
                tza tzaVar4 = this.b;
                String str4 = this.c;
                Context context4 = tzaVar4.getContext();
                y01.w(context4, fg7.s1(tzaVar4.a).l4.P1.f + str4, false);
                return;
            case 4:
                tza tzaVar5 = this.b;
                String str5 = this.c;
                long j = tzaVar5.O1;
                tzaVar5.b2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    tzaVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof ov1) {
                            ov1 ov1Var = (ov1) Q;
                            if (ov1Var.a() == j) {
                                p31.b0(ov1Var).I(2131624034, ue6.M0(2131744745, null), gl.T2(ue6.a0(null, null, 2131744743, bh3.s(j)))).k(true);
                                return;
                            }
                        }
                        kr7 f = kr7.f(tzaVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        kr7.f(tzaVar5.a).k(5, Long.valueOf(j), bool);
                        ov1 fa = ov1.fa(j);
                        fa.whenFullyVisible(new yba(tzaVar5, fa, (byte) 21));
                        Q.presentFragment(fa);
                        return;
                    }
                    return;
                }
                tzaVar5.u2(0, true, null);
                return;
            case 5:
                tza tzaVar6 = this.b;
                gl.g(this.c);
                h31 k = tzaVar6.j().k(false);
                k.u = true;
                k.j();
                return;
            case 6:
                tza tzaVar7 = this.b;
                String str6 = this.c;
                tzaVar7.dismiss();
                Context context5 = tzaVar7.getContext();
                y01.u(context5, "https://" + fg7.s1(tzaVar7.a).N2 + "/" + str6);
                return;
            case 7:
                tza tzaVar8 = this.b;
                String str7 = this.c;
                Context context6 = tzaVar8.getContext();
                y01.w(context6, fg7.s1(tzaVar8.a).l4.P1.f + str7, false);
                return;
            default:
                tza tzaVar9 = this.b;
                String str8 = this.c;
                Context context7 = tzaVar9.getContext();
                y01.w(context7, fg7.s1(tzaVar9.a).l4.P1.f + str8, false);
                return;
        }
    }
}
