package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class obb implements Runnable {
    public final byte a;
    public final meb b;
    public final String c;

    public obb(meb mebVar, String str, byte b) {
        this.a = b;
        this.b = mebVar;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                meb mebVar = this.b;
                String str = this.c;
                Context context = mebVar.getContext();
                m31.w(context, pq7.v1(mebVar.a).r4.V1.f + str, false);
                return;
            case 1:
                meb mebVar2 = this.b;
                String str2 = this.c;
                Context context2 = mebVar2.getContext();
                m31.w(context2, pq7.v1(mebVar2.a).r4.V1.f + str2, false);
                return;
            case 2:
                meb mebVar3 = this.b;
                String str3 = this.c;
                Context context3 = mebVar3.getContext();
                m31.w(context3, pq7.v1(mebVar3.a).r4.V1.f + str3, false);
                return;
            case 3:
                meb mebVar4 = this.b;
                String str4 = this.c;
                Context context4 = mebVar4.getContext();
                m31.w(context4, pq7.v1(mebVar4.a).r4.V1.f + str4, false);
                return;
            case 4:
                meb mebVar5 = this.b;
                String str5 = this.c;
                long j = mebVar5.R1;
                mebVar5.e2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    mebVar5.dismiss();
                    e R = LaunchActivity.R();
                    if (R != null) {
                        if (R instanceof yx1) {
                            yx1 yx1Var = (yx1) R;
                            if (yx1Var.a() == j) {
                                d61.b0(yx1Var).I(2131624048, xo6.M0(2131744546, null), cn.W2(xo6.a0(null, null, 2131744544, km3.s(j)))).k(true);
                                return;
                            }
                        }
                        j38 f = j38.f(mebVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        j38.f(mebVar5.a).k(5, Long.valueOf(j), bool);
                        yx1 na = yx1.na(j);
                        na.whenFullyVisible(new abb(mebVar5, na, (byte) 8));
                        R.presentFragment(na);
                        return;
                    }
                    return;
                }
                mebVar5.D2(0, true, null);
                return;
            case 5:
                meb mebVar6 = this.b;
                cn.g(this.c);
                w51 k = mebVar6.j().k(false);
                k.u = true;
                k.j();
                return;
            case 6:
                meb mebVar7 = this.b;
                String str6 = this.c;
                mebVar7.dismiss();
                Context context5 = mebVar7.getContext();
                m31.u(context5, "https://" + pq7.v1(mebVar7.a).S2 + "/" + str6);
                return;
            case 7:
                meb mebVar8 = this.b;
                String str7 = this.c;
                Context context6 = mebVar8.getContext();
                m31.w(context6, pq7.v1(mebVar8.a).r4.V1.f + str7, false);
                return;
            default:
                meb mebVar9 = this.b;
                String str8 = this.c;
                Context context7 = mebVar9.getContext();
                m31.w(context7, pq7.v1(mebVar9.a).r4.V1.f + str8, false);
                return;
        }
    }
}
