package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class rwa implements Runnable {
    public final byte a;
    public final wza b;
    public final String c;

    public rwa(wza wzaVar, String str, byte b) {
        this.a = b;
        this.b = wzaVar;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                wza wzaVar = this.b;
                String str = this.c;
                Context context = wzaVar.getContext();
                y01.w(context, fg7.s1(wzaVar.a).l4.P1.f + str, false);
                return;
            case 1:
                wza wzaVar2 = this.b;
                String str2 = this.c;
                Context context2 = wzaVar2.getContext();
                y01.w(context2, fg7.s1(wzaVar2.a).l4.P1.f + str2, false);
                return;
            case 2:
                wza wzaVar3 = this.b;
                String str3 = this.c;
                Context context3 = wzaVar3.getContext();
                y01.w(context3, fg7.s1(wzaVar3.a).l4.P1.f + str3, false);
                return;
            case 3:
                wza wzaVar4 = this.b;
                String str4 = this.c;
                Context context4 = wzaVar4.getContext();
                y01.w(context4, fg7.s1(wzaVar4.a).l4.P1.f + str4, false);
                return;
            case 4:
                wza wzaVar5 = this.b;
                String str5 = this.c;
                long j = wzaVar5.O1;
                wzaVar5.b2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    wzaVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof ov1) {
                            ov1 ov1Var = (ov1) Q;
                            if (ov1Var.a() == j) {
                                p31.b0(ov1Var).I(2131624034, ve6.M0(2131744745, null), gl.T2(ve6.a0(null, null, 2131744743, bh3.s(j)))).k(true);
                                return;
                            }
                        }
                        nr7 f = nr7.f(wzaVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        nr7.f(wzaVar5.a).k(5, Long.valueOf(j), bool);
                        ov1 fa = ov1.fa(j);
                        fa.whenFullyVisible(new bca(wzaVar5, fa, (byte) 21));
                        Q.presentFragment(fa);
                        return;
                    }
                    return;
                }
                wzaVar5.u2(0, true, null);
                return;
            case 5:
                wza wzaVar6 = this.b;
                gl.g(this.c);
                h31 k = wzaVar6.j().k(false);
                k.u = true;
                k.j();
                return;
            case 6:
                wza wzaVar7 = this.b;
                String str6 = this.c;
                wzaVar7.dismiss();
                Context context5 = wzaVar7.getContext();
                y01.u(context5, "https://" + fg7.s1(wzaVar7.a).N2 + "/" + str6);
                return;
            case 7:
                wza wzaVar8 = this.b;
                String str7 = this.c;
                Context context6 = wzaVar8.getContext();
                y01.w(context6, fg7.s1(wzaVar8.a).l4.P1.f + str7, false);
                return;
            default:
                wza wzaVar9 = this.b;
                String str8 = this.c;
                Context context7 = wzaVar9.getContext();
                y01.w(context7, fg7.s1(wzaVar9.a).l4.P1.f + str8, false);
                return;
        }
    }
}
