package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class r3b implements Runnable {
    public final byte a;
    public final o6b b;
    public final String c;

    public r3b(o6b o6bVar, String str, byte b) {
        this.a = b;
        this.b = o6bVar;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                o6b o6bVar = this.b;
                String str = this.c;
                Context context = o6bVar.getContext();
                s11.w(context, pk7.u1(o6bVar.a).n4.V1.f + str, false);
                return;
            case 1:
                o6b o6bVar2 = this.b;
                String str2 = this.c;
                Context context2 = o6bVar2.getContext();
                s11.w(context2, pk7.u1(o6bVar2.a).n4.V1.f + str2, false);
                return;
            case 2:
                o6b o6bVar3 = this.b;
                String str3 = this.c;
                Context context3 = o6bVar3.getContext();
                s11.w(context3, pk7.u1(o6bVar3.a).n4.V1.f + str3, false);
                return;
            case 3:
                o6b o6bVar4 = this.b;
                String str4 = this.c;
                Context context4 = o6bVar4.getContext();
                s11.w(context4, pk7.u1(o6bVar4.a).n4.V1.f + str4, false);
                return;
            case 4:
                o6b o6bVar5 = this.b;
                String str5 = this.c;
                long j = o6bVar5.O1;
                o6bVar5.b2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    o6bVar5.dismiss();
                    e R = LaunchActivity.R();
                    if (R != null) {
                        if (R instanceof zv1) {
                            zv1 zv1Var = (zv1) R;
                            if (zv1Var.a() == j) {
                                j41.b0(zv1Var).I(2131624034, wi6.M0(2131744577, null), bm.W2(wi6.a0(null, null, 2131744575, qi3.s(j)))).k(true);
                                return;
                            }
                        }
                        xw7 f = xw7.f(o6bVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        xw7.f(o6bVar5.a).k(5, Long.valueOf(j), bool);
                        zv1 fa = zv1.fa(j);
                        fa.whenFullyVisible(new qma(o6bVar5, fa, (byte) 24));
                        R.presentFragment(fa);
                        return;
                    }
                    return;
                }
                o6bVar5.D2(0, true, null);
                return;
            case 5:
                o6b o6bVar6 = this.b;
                bm.g(this.c);
                b41 k = o6bVar6.j().k(false);
                k.u = true;
                k.j();
                return;
            case 6:
                o6b o6bVar7 = this.b;
                String str6 = this.c;
                o6bVar7.dismiss();
                Context context5 = o6bVar7.getContext();
                s11.u(context5, "https://" + pk7.u1(o6bVar7.a).P2 + "/" + str6);
                return;
            case 7:
                o6b o6bVar8 = this.b;
                String str7 = this.c;
                Context context6 = o6bVar8.getContext();
                s11.w(context6, pk7.u1(o6bVar8.a).n4.V1.f + str7, false);
                return;
            default:
                o6b o6bVar9 = this.b;
                String str8 = this.c;
                Context context7 = o6bVar9.getContext();
                s11.w(context7, pk7.u1(o6bVar9.a).n4.V1.f + str8, false);
                return;
        }
    }
}
