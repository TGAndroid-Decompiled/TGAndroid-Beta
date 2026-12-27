package defpackage;

import java.util.Arrays;
import org.telegram.tgnet.TLMethod;
public final class pg5 implements qhe {
    public final byte a = 1;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public pg5(wg5 wg5Var, tg5 tg5Var, ee5 ee5Var, boolean z, re5 re5Var) {
        this.c = wg5Var;
        this.d = tg5Var;
        this.e = ee5Var;
        this.b = z;
        this.f = re5Var;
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
                wg5 wg5Var = (wg5) obj5;
                tg5 tg5Var = (tg5) obj4;
                ee5 ee5Var = (ee5) obj3;
                re5 re5Var = (re5) obj2;
                byte[] bArr = (byte[]) obj;
                if (!wg5Var.i(tg5Var) && wg5Var.A(tg5Var)) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.session_id = tg5Var.a.id;
                    tLMethod.msg_id = tg5Var.b;
                    tLMethod.app_request_id = tg5Var.d;
                    boolean z = this.b;
                    tLMethod.declined = z;
                    tLMethod.challenge_answer = bArr;
                    wg5Var.f.sendRequestTyped(tLMethod, new oc((byte) 0), new og5(wg5Var, bArr, tg5Var, ee5Var, z, re5Var));
                    return;
                }
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                ee5Var.a("Request expired or wallet changed");
                return;
            default:
                geb gebVar = (geb) obj5;
                f31 f31Var = (f31) obj4;
                Runnable runnable = (Runnable) obj3;
                df dfVar = (df) obj2;
                if (((Boolean) obj).booleanValue()) {
                    mfe h = mfe.h(gebVar.a);
                    h.y = null;
                    h.u(false);
                    gebVar.Z1(this.b, f31Var, runnable);
                    return;
                }
                f31Var.c(false);
                dfVar.dismiss();
                runnable.run();
                return;
        }
    }

    public pg5(geb gebVar, boolean z, f31 f31Var, Runnable runnable, df dfVar) {
        this.c = gebVar;
        this.b = z;
        this.d = f31Var;
        this.e = runnable;
        this.f = dfVar;
    }
}
