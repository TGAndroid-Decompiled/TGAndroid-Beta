package defpackage;

import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;
public final class j85 implements pic {
    public final byte a = 1;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public j85(r85 r85Var, n85 n85Var, t65 t65Var, boolean z, l65 l65Var) {
        this.c = r85Var;
        this.d = n85Var;
        this.e = t65Var;
        this.b = z;
        this.f = l65Var;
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
                r85 r85Var = (r85) obj5;
                n85 n85Var = (n85) obj4;
                t65 t65Var = (t65) obj3;
                l65 l65Var = (l65) obj2;
                byte[] bArr = (byte[]) obj;
                if (!r85Var.i(n85Var) && r85Var.A(n85Var)) {
                    TL_wallet.tonConnectClaimRequest tonconnectclaimrequest = new TL_wallet.tonConnectClaimRequest();
                    tonconnectclaimrequest.session_id = n85Var.a.id;
                    tonconnectclaimrequest.msg_id = n85Var.b;
                    tonconnectclaimrequest.app_request_id = n85Var.d;
                    boolean z = this.b;
                    tonconnectclaimrequest.declined = z;
                    tonconnectclaimrequest.challenge_answer = bArr;
                    r85Var.f.sendRequestTyped(tonconnectclaimrequest, new pc((byte) 0), new i85(r85Var, bArr, n85Var, t65Var, z, l65Var));
                    return;
                }
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                t65Var.a("Request expired or wallet changed");
                return;
            default:
                p0b p0bVar = (p0b) obj5;
                j11 j11Var = (j11) obj4;
                Runnable runnable = (Runnable) obj3;
                pd pdVar = (pd) obj2;
                if (((Boolean) obj).booleanValue()) {
                    xgc h = xgc.h(p0bVar.a);
                    h.y = null;
                    h.u(false);
                    p0bVar.U1(this.b, j11Var, runnable);
                    return;
                }
                j11Var.c(false);
                pdVar.dismiss();
                runnable.run();
                return;
        }
    }

    public j85(p0b p0bVar, boolean z, j11 j11Var, Runnable runnable, pd pdVar) {
        this.c = p0bVar;
        this.b = z;
        this.d = j11Var;
        this.e = runnable;
        this.f = pdVar;
    }
}
