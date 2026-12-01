package defpackage;

import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;
public final class p75 implements vhc {
    public final byte a = 0;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public p75(x75 x75Var, t75 t75Var, z55 z55Var, boolean z, r55 r55Var) {
        this.c = x75Var;
        this.d = t75Var;
        this.e = z55Var;
        this.b = z;
        this.f = r55Var;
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
                x75 x75Var = (x75) obj5;
                t75 t75Var = (t75) obj4;
                z55 z55Var = (z55) obj3;
                r55 r55Var = (r55) obj2;
                byte[] bArr = (byte[]) obj;
                if (!x75Var.i(t75Var) && x75Var.A(t75Var)) {
                    TL_wallet.tonConnectClaimRequest tonconnectclaimrequest = new TL_wallet.tonConnectClaimRequest();
                    tonconnectclaimrequest.session_id = t75Var.a.id;
                    tonconnectclaimrequest.msg_id = t75Var.b;
                    tonconnectclaimrequest.app_request_id = t75Var.d;
                    boolean z = this.b;
                    tonconnectclaimrequest.declined = z;
                    tonconnectclaimrequest.challenge_answer = bArr;
                    x75Var.f.sendRequestTyped(tonconnectclaimrequest, new hc((byte) 0), new o75(x75Var, bArr, t75Var, z55Var, z, r55Var));
                    return;
                }
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                z55Var.a("Request expired or wallet changed");
                return;
            default:
                xza xzaVar = (xza) obj5;
                x01 x01Var = (x01) obj4;
                Runnable runnable = (Runnable) obj3;
                hd hdVar = (hd) obj2;
                if (((Boolean) obj).booleanValue()) {
                    dgc h = dgc.h(xzaVar.a);
                    h.y = null;
                    h.u(false);
                    xzaVar.U1(this.b, x01Var, runnable);
                    return;
                }
                x01Var.c(false);
                hdVar.dismiss();
                runnable.run();
                return;
        }
    }

    public p75(xza xzaVar, boolean z, x01 x01Var, Runnable runnable, hd hdVar) {
        this.c = xzaVar;
        this.b = z;
        this.d = x01Var;
        this.e = runnable;
        this.f = hdVar;
    }
}
