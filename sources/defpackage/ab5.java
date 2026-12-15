package defpackage;

import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;
public final class ab5 implements cnc {
    public final byte a = 0;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ab5(ib5 ib5Var, eb5 eb5Var, o85 o85Var, boolean z, b95 b95Var) {
        this.c = ib5Var;
        this.d = eb5Var;
        this.e = o85Var;
        this.b = z;
        this.f = b95Var;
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
                ib5 ib5Var = (ib5) obj5;
                eb5 eb5Var = (eb5) obj4;
                o85 o85Var = (o85) obj3;
                b95 b95Var = (b95) obj2;
                byte[] bArr = (byte[]) obj;
                if (!ib5Var.i(eb5Var) && ib5Var.A(eb5Var)) {
                    TL_wallet.tonConnectClaimRequest tonconnectclaimrequest = new TL_wallet.tonConnectClaimRequest();
                    tonconnectclaimrequest.session_id = eb5Var.a.id;
                    tonconnectclaimrequest.msg_id = eb5Var.b;
                    tonconnectclaimrequest.app_request_id = eb5Var.d;
                    boolean z = this.b;
                    tonconnectclaimrequest.declined = z;
                    tonconnectclaimrequest.challenge_answer = bArr;
                    ib5Var.f.sendRequestTyped(tonconnectclaimrequest, new tc((byte) 0), new za5(ib5Var, bArr, eb5Var, o85Var, z, b95Var));
                    return;
                }
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                o85Var.a("Request expired or wallet changed");
                return;
            default:
                v4b v4bVar = (v4b) obj5;
                u11 u11Var = (u11) obj4;
                Runnable runnable = (Runnable) obj3;
                de deVar = (de) obj2;
                if (((Boolean) obj).booleanValue()) {
                    ilc h = ilc.h(v4bVar.a);
                    h.y = null;
                    h.u(false);
                    v4bVar.W1(this.b, u11Var, runnable);
                    return;
                }
                u11Var.c(false);
                deVar.dismiss();
                runnable.run();
                return;
        }
    }

    public ab5(v4b v4bVar, boolean z, u11 u11Var, Runnable runnable, de deVar) {
        this.c = v4bVar;
        this.b = z;
        this.d = u11Var;
        this.e = runnable;
        this.f = deVar;
    }
}
