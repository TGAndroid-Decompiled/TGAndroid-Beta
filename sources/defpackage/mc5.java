package defpackage;

import java.util.Arrays;
import org.telegram.tgnet.TLMethod;
public final class mc5 implements ubf {
    public final byte a = 0;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public mc5(uc5 uc5Var, rc5 rc5Var, ca5 ca5Var, boolean z, pa5 pa5Var) {
        this.c = uc5Var;
        this.d = rc5Var;
        this.e = ca5Var;
        this.b = z;
        this.f = pa5Var;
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
                uc5 uc5Var = (uc5) obj5;
                rc5 rc5Var = (rc5) obj4;
                ca5 ca5Var = (ca5) obj3;
                pa5 pa5Var = (pa5) obj2;
                byte[] bArr = (byte[]) obj;
                if (!uc5Var.i(rc5Var) && uc5Var.A(rc5Var)) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.session_id = rc5Var.a.id;
                    tLMethod.msg_id = rc5Var.b;
                    tLMethod.app_request_id = rc5Var.d;
                    boolean z = this.b;
                    tLMethod.declined = z;
                    tLMethod.challenge_answer = bArr;
                    uc5Var.f.sendRequestTyped(tLMethod, new lc((byte) 0), new lc5(uc5Var, bArr, rc5Var, ca5Var, z, pa5Var));
                    return;
                }
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                ca5Var.a("Request expired or wallet changed");
                return;
            default:
                v4b v4bVar = (v4b) obj5;
                e21 e21Var = (e21) obj4;
                Runnable runnable = (Runnable) obj3;
                ze zeVar = (ze) obj2;
                if (((Boolean) obj).booleanValue()) {
                    t9f h = t9f.h(v4bVar.a);
                    h.y = null;
                    h.u(false);
                    v4bVar.Z1(this.b, e21Var, runnable);
                    return;
                }
                e21Var.c(false);
                zeVar.dismiss();
                runnable.run();
                return;
        }
    }

    public mc5(v4b v4bVar, boolean z, e21 e21Var, Runnable runnable, ze zeVar) {
        this.c = v4bVar;
        this.b = z;
        this.d = e21Var;
        this.e = runnable;
        this.f = zeVar;
    }
}
