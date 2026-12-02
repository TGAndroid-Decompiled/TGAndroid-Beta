package defpackage;

import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;
public final class k85 implements qic {
    public final byte a = 1;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public k85(s85 s85Var, o85 o85Var, u65 u65Var, boolean z, m65 m65Var) {
        this.c = s85Var;
        this.d = o85Var;
        this.e = u65Var;
        this.b = z;
        this.f = m65Var;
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
                s85 s85Var = (s85) obj5;
                o85 o85Var = (o85) obj4;
                u65 u65Var = (u65) obj3;
                m65 m65Var = (m65) obj2;
                byte[] bArr = (byte[]) obj;
                if (!s85Var.i(o85Var) && s85Var.A(o85Var)) {
                    TL_wallet.tonConnectClaimRequest tonconnectclaimrequest = new TL_wallet.tonConnectClaimRequest();
                    tonconnectclaimrequest.session_id = o85Var.a.id;
                    tonconnectclaimrequest.msg_id = o85Var.b;
                    tonconnectclaimrequest.app_request_id = o85Var.d;
                    boolean z = this.b;
                    tonconnectclaimrequest.declined = z;
                    tonconnectclaimrequest.challenge_answer = bArr;
                    s85Var.f.sendRequestTyped(tonconnectclaimrequest, new pc((byte) 0), new j85(s85Var, bArr, o85Var, u65Var, z, m65Var));
                    return;
                }
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                u65Var.a("Request expired or wallet changed");
                return;
            default:
                q0b q0bVar = (q0b) obj5;
                j11 j11Var = (j11) obj4;
                Runnable runnable = (Runnable) obj3;
                pd pdVar = (pd) obj2;
                if (((Boolean) obj).booleanValue()) {
                    ygc h = ygc.h(q0bVar.a);
                    h.y = null;
                    h.u(false);
                    q0bVar.U1(this.b, j11Var, runnable);
                    return;
                }
                j11Var.c(false);
                pdVar.dismiss();
                runnable.run();
                return;
        }
    }

    public k85(q0b q0bVar, boolean z, j11 j11Var, Runnable runnable, pd pdVar) {
        this.c = q0bVar;
        this.b = z;
        this.d = j11Var;
        this.e = runnable;
        this.f = pdVar;
    }
}
