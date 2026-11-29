package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class oua implements Runnable {
    public final byte a;
    public final sxa b;
    public final String c;

    public oua(sxa sxaVar, String str, byte b) {
        this.a = b;
        this.b = sxaVar;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                sxa sxaVar = this.b;
                String str = this.c;
                Context context = sxaVar.getContext();
                m11.w(context, ye7.t1(sxaVar.a).m4.O1.f + str, false);
                return;
            case 1:
                sxa sxaVar2 = this.b;
                String str2 = this.c;
                Context context2 = sxaVar2.getContext();
                m11.w(context2, ye7.t1(sxaVar2.a).m4.O1.f + str2, false);
                return;
            case 2:
                sxa sxaVar3 = this.b;
                String str3 = this.c;
                Context context3 = sxaVar3.getContext();
                m11.w(context3, ye7.t1(sxaVar3.a).m4.O1.f + str3, false);
                return;
            case 3:
                sxa sxaVar4 = this.b;
                String str4 = this.c;
                Context context4 = sxaVar4.getContext();
                m11.w(context4, ye7.t1(sxaVar4.a).m4.O1.f + str4, false);
                return;
            case 4:
                sxa sxaVar5 = this.b;
                String str5 = this.c;
                long j = sxaVar5.S1;
                sxaVar5.f2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    sxaVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof zv1) {
                            zv1 zv1Var = (zv1) Q;
                            if (zv1Var.a() == j) {
                                d41.b0(zv1Var).I(2131624034, nd6.M0(2131744721, null), hm.S2(nd6.a0(null, null, 2131744719, fh3.s(j)))).k(true);
                                return;
                            }
                        }
                        op7 f = op7.f(sxaVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        op7.f(sxaVar5.a).k(5, Long.valueOf(j), bool);
                        zv1 ha = zv1.ha(j);
                        ha.whenFullyVisible(new naa(sxaVar5, ha, (byte) 18));
                        Q.presentFragment(ha);
                        return;
                    }
                    return;
                }
                sxaVar5.A2(0, true, null);
                return;
            case 5:
                sxa sxaVar6 = this.b;
                hm.g(this.c);
                v31 k = sxaVar6.j().k(false);
                k.u = true;
                k.j();
                return;
            case 6:
                sxa sxaVar7 = this.b;
                String str6 = this.c;
                sxaVar7.dismiss();
                Context context5 = sxaVar7.getContext();
                m11.u(context5, "https://" + ye7.t1(sxaVar7.a).N2 + "/" + str6);
                return;
            case 7:
                sxa sxaVar8 = this.b;
                String str7 = this.c;
                Context context6 = sxaVar8.getContext();
                m11.w(context6, ye7.t1(sxaVar8.a).m4.O1.f + str7, false);
                return;
            default:
                sxa sxaVar9 = this.b;
                String str8 = this.c;
                Context context7 = sxaVar9.getContext();
                m11.w(context7, ye7.t1(sxaVar9.a).m4.O1.f + str8, false);
                return;
        }
    }
}
