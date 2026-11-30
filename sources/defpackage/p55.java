package defpackage;

import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;
public final class p55 implements gfc {
    public final byte a = 1;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public p55(x55 x55Var, t55 t55Var, s45 s45Var, boolean z, z35 z35Var) {
        this.c = x55Var;
        this.d = t55Var;
        this.e = s45Var;
        this.b = z;
        this.f = z35Var;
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
                x55 x55Var = (x55) obj5;
                t55 t55Var = (t55) obj4;
                s45 s45Var = (s45) obj3;
                z35 z35Var = (z35) obj2;
                byte[] bArr = (byte[]) obj;
                if (!x55Var.i(t55Var) && x55Var.A(t55Var)) {
                    TL_wallet.tonConnectClaimRequest tonconnectclaimrequest = new TL_wallet.tonConnectClaimRequest();
                    tonconnectclaimrequest.session_id = t55Var.a.id;
                    tonconnectclaimrequest.msg_id = t55Var.b;
                    tonconnectclaimrequest.app_request_id = t55Var.d;
                    boolean z = this.b;
                    tonconnectclaimrequest.declined = z;
                    tonconnectclaimrequest.challenge_answer = bArr;
                    x55Var.f.sendRequestTyped(tonconnectclaimrequest, new hc((byte) 0), new o55(x55Var, bArr, t55Var, s45Var, z, z35Var));
                    return;
                }
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                s45Var.a("Request expired or wallet changed");
                return;
            default:
                kxa kxaVar = (kxa) obj5;
                m01 m01Var = (m01) obj4;
                Runnable runnable = (Runnable) obj3;
                hd hdVar = (hd) obj2;
                if (((Boolean) obj).booleanValue()) {
                    pdc h = pdc.h(kxaVar.a);
                    h.y = null;
                    h.u(false);
                    kxaVar.a2(this.b, m01Var, runnable);
                    return;
                }
                m01Var.c(false);
                hdVar.dismiss();
                runnable.run();
                return;
        }
    }

    public p55(kxa kxaVar, boolean z, m01 m01Var, Runnable runnable, hd hdVar) {
        this.c = kxaVar;
        this.b = z;
        this.d = m01Var;
        this.e = runnable;
        this.f = hdVar;
    }
}
