package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class f9b implements Runnable {
    public final byte a;
    public final pcb b;
    public final String c;

    public f9b(pcb pcbVar, String str, byte b) {
        this.a = b;
        this.b = pcbVar;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                pcb pcbVar = this.b;
                String str = this.c;
                Context context = pcbVar.getContext();
                l21.w(context, ep7.s1(pcbVar.a).q4.Q1.f + str, false);
                return;
            case 1:
                pcb pcbVar2 = this.b;
                String str2 = this.c;
                Context context2 = pcbVar2.getContext();
                l21.w(context2, ep7.s1(pcbVar2.a).q4.Q1.f + str2, false);
                return;
            case 2:
                pcb pcbVar3 = this.b;
                String str3 = this.c;
                Context context3 = pcbVar3.getContext();
                l21.w(context3, ep7.s1(pcbVar3.a).q4.Q1.f + str3, false);
                return;
            case 3:
                pcb pcbVar4 = this.b;
                String str4 = this.c;
                Context context4 = pcbVar4.getContext();
                l21.w(context4, ep7.s1(pcbVar4.a).q4.Q1.f + str4, false);
                return;
            case 4:
                pcb pcbVar5 = this.b;
                String str5 = this.c;
                long j = pcbVar5.R1;
                pcbVar5.e2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    pcbVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof zw1) {
                            zw1 zw1Var = (zw1) Q;
                            if (zw1Var.a() == j) {
                                d51.b0(zw1Var).I(2131624048, on6.M0(2131744620, null), cm.V2(on6.a0(null, null, 2131744618, gl3.s(j)))).k(true);
                                return;
                            }
                        }
                        v18 f = v18.f(pcbVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        v18.f(pcbVar5.a).k(5, Long.valueOf(j), bool);
                        zw1 ka = zw1.ka(j);
                        ka.whenFullyVisible(new gab(pcbVar5, ka, (byte) 0));
                        Q.presentFragment(ka);
                        return;
                    }
                    return;
                }
                pcbVar5.z2(0, true, null);
                return;
            case 5:
                pcb pcbVar6 = this.b;
                cm.g(this.c);
                w41 k = pcbVar6.j().k(false);
                k.u = true;
                k.j();
                return;
            case 6:
                pcb pcbVar7 = this.b;
                String str6 = this.c;
                pcbVar7.dismiss();
                Context context5 = pcbVar7.getContext();
                l21.u(context5, "https://" + ep7.s1(pcbVar7.a).S2 + "/" + str6);
                return;
            case 7:
                pcb pcbVar8 = this.b;
                String str7 = this.c;
                Context context6 = pcbVar8.getContext();
                l21.w(context6, ep7.s1(pcbVar8.a).q4.Q1.f + str7, false);
                return;
            default:
                pcb pcbVar9 = this.b;
                String str8 = this.c;
                Context context7 = pcbVar9.getContext();
                l21.w(context7, ep7.s1(pcbVar9.a).q4.Q1.f + str8, false);
                return;
        }
    }
}
