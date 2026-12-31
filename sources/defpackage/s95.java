package defpackage;

import java.util.Arrays;
import org.telegram.tgnet.TLMethod;
public final class s95 implements yjf {
    public final byte a = 0;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public s95(aa5 aa5Var, x95 x95Var, i75 i75Var, boolean z, v75 v75Var) {
        this.c = aa5Var;
        this.d = x95Var;
        this.e = i75Var;
        this.b = z;
        this.f = v75Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                aa5 aa5Var = (aa5) obj5;
                x95 x95Var = (x95) obj4;
                i75 i75Var = (i75) obj3;
                v75 v75Var = (v75) obj2;
                byte[] bArr = (byte[]) obj;
                if (!aa5Var.i(x95Var) && aa5Var.A(x95Var)) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.session_id = x95Var.a.id;
                    tLMethod.msg_id = x95Var.b;
                    tLMethod.app_request_id = x95Var.d;
                    boolean z = this.b;
                    tLMethod.declined = z;
                    tLMethod.challenge_answer = bArr;
                    aa5Var.f.sendRequestTyped(tLMethod, new mc((byte) 0), new r95(aa5Var, bArr, x95Var, i75Var, z, v75Var));
                    return;
                }
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                i75Var.a("Request expired or wallet changed");
                return;
            default:
                zxa zxaVar = (zxa) obj5;
                t11 t11Var = (t11) obj4;
                Runnable runnable = (Runnable) obj3;
                bf bfVar = (bf) obj2;
                if (((Boolean) obj).booleanValue()) {
                    zhf h = zhf.h(zxaVar.a);
                    h.y = null;
                    h.u(false);
                    zxaVar.a2(this.b, t11Var, runnable);
                    return;
                }
                t11Var.c(false);
                bfVar.dismiss();
                runnable.run();
                return;
        }
    }

    public s95(zxa zxaVar, boolean z, t11 t11Var, Runnable runnable, bf bfVar) {
        this.c = zxaVar;
        this.b = z;
        this.d = t11Var;
        this.e = runnable;
        this.f = bfVar;
    }
}
