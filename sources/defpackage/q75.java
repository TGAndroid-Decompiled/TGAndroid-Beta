package defpackage;

import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;
public final class q75 implements shc {
    public final byte a = 1;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public q75(y75 y75Var, u75 u75Var, a65 a65Var, boolean z, s55 s55Var) {
        this.c = y75Var;
        this.d = u75Var;
        this.e = a65Var;
        this.b = z;
        this.f = s55Var;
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
                y75 y75Var = (y75) obj5;
                u75 u75Var = (u75) obj4;
                a65 a65Var = (a65) obj3;
                s55 s55Var = (s55) obj2;
                byte[] bArr = (byte[]) obj;
                if (!y75Var.i(u75Var) && y75Var.A(u75Var)) {
                    TL_wallet.tonConnectClaimRequest tonconnectclaimrequest = new TL_wallet.tonConnectClaimRequest();
                    tonconnectclaimrequest.session_id = u75Var.a.id;
                    tonconnectclaimrequest.msg_id = u75Var.b;
                    tonconnectclaimrequest.app_request_id = u75Var.d;
                    boolean z = this.b;
                    tonconnectclaimrequest.declined = z;
                    tonconnectclaimrequest.challenge_answer = bArr;
                    y75Var.f.sendRequestTyped(tonconnectclaimrequest, new hc((byte) 0), new p75(y75Var, bArr, u75Var, a65Var, z, s55Var));
                    return;
                }
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                a65Var.a("Request expired or wallet changed");
                return;
            default:
                wza wzaVar = (wza) obj5;
                x01 x01Var = (x01) obj4;
                Runnable runnable = (Runnable) obj3;
                hd hdVar = (hd) obj2;
                if (((Boolean) obj).booleanValue()) {
                    bgc h = bgc.h(wzaVar.a);
                    h.y = null;
                    h.u(false);
                    wzaVar.U1(this.b, x01Var, runnable);
                    return;
                }
                x01Var.c(false);
                hdVar.dismiss();
                runnable.run();
                return;
        }
    }

    public q75(wza wzaVar, boolean z, x01 x01Var, Runnable runnable, hd hdVar) {
        this.c = wzaVar;
        this.b = z;
        this.d = x01Var;
        this.e = runnable;
        this.f = hdVar;
    }
}
