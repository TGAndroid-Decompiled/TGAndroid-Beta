package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class n1b implements Runnable {
    public final byte a;
    public final v4b b;
    public final String c;

    public n1b(v4b v4bVar, String str, byte b) {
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
                v11.w(context, oj7.s1(v4bVar.a).n4.P1.f + str, false);
                return;
            case 1:
                v4b v4bVar2 = this.b;
                String str2 = this.c;
                Context context2 = v4bVar2.getContext();
                v11.w(context2, oj7.s1(v4bVar2.a).n4.P1.f + str2, false);
                return;
            case 2:
                v4b v4bVar3 = this.b;
                String str3 = this.c;
                Context context3 = v4bVar3.getContext();
                v11.w(context3, oj7.s1(v4bVar3.a).n4.P1.f + str3, false);
                return;
            case 3:
                v4b v4bVar4 = this.b;
                String str4 = this.c;
                Context context4 = v4bVar4.getContext();
                v11.w(context4, oj7.s1(v4bVar4.a).n4.P1.f + str4, false);
                return;
            case 4:
                v4b v4bVar5 = this.b;
                String str5 = this.c;
                long j = v4bVar5.O1;
                v4bVar5.b2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    v4bVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof gw1) {
                            gw1 gw1Var = (gw1) Q;
                            if (gw1Var.a() == j) {
                                m41.b0(gw1Var).I(2131624034, ki6.M0(2131744656, null), bm.V2(ki6.a0(null, null, 2131744654, si3.s(j)))).k(true);
                                return;
                            }
                        }
                        uv7 f = uv7.f(v4bVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        uv7.f(v4bVar5.a).k(5, Long.valueOf(j), bool);
                        gw1 da = gw1.da(j);
                        da.whenFullyVisible(new dra(v4bVar5, da, (byte) 17));
                        Q.presentFragment(da);
                        return;
                    }
                    return;
                }
                v4bVar5.w2(0, true, null);
                return;
            case 5:
                v4b v4bVar6 = this.b;
                bm.g(this.c);
                e41 k = v4bVar6.j().k(false);
                k.u = true;
                k.j();
                return;
            case 6:
                v4b v4bVar7 = this.b;
                String str6 = this.c;
                v4bVar7.dismiss();
                Context context5 = v4bVar7.getContext();
                v11.u(context5, "https://" + oj7.s1(v4bVar7.a).P2 + "/" + str6);
                return;
            case 7:
                v4b v4bVar8 = this.b;
                String str7 = this.c;
                Context context6 = v4bVar8.getContext();
                v11.w(context6, oj7.s1(v4bVar8.a).n4.P1.f + str7, false);
                return;
            default:
                v4b v4bVar9 = this.b;
                String str8 = this.c;
                Context context7 = v4bVar9.getContext();
                v11.w(context7, oj7.s1(v4bVar9.a).n4.P1.f + str8, false);
                return;
        }
    }
}
