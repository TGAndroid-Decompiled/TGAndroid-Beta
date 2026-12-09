package defpackage;

import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;
public final class ea5 implements glc {
    public final byte a = 1;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ea5(ma5 ma5Var, ia5 ia5Var, u75 u75Var, boolean z, h85 h85Var) {
        this.c = ma5Var;
        this.d = ia5Var;
        this.e = u75Var;
        this.b = z;
        this.f = h85Var;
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
                ma5 ma5Var = (ma5) obj5;
                ia5 ia5Var = (ia5) obj4;
                u75 u75Var = (u75) obj3;
                h85 h85Var = (h85) obj2;
                byte[] bArr = (byte[]) obj;
                if (!ma5Var.i(ia5Var) && ma5Var.A(ia5Var)) {
                    TL_wallet.tonConnectClaimRequest tonconnectclaimrequest = new TL_wallet.tonConnectClaimRequest();
                    tonconnectclaimrequest.session_id = ia5Var.a.id;
                    tonconnectclaimrequest.msg_id = ia5Var.b;
                    tonconnectclaimrequest.app_request_id = ia5Var.d;
                    boolean z = this.b;
                    tonconnectclaimrequest.declined = z;
                    tonconnectclaimrequest.challenge_answer = bArr;
                    ma5Var.f.sendRequestTyped(tonconnectclaimrequest, new tc((byte) 0), new da5(ma5Var, bArr, ia5Var, u75Var, z, h85Var));
                    return;
                }
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                u75Var.a("Request expired or wallet changed");
                return;
            default:
                h3b h3bVar = (h3b) obj5;
                u11 u11Var = (u11) obj4;
                Runnable runnable = (Runnable) obj3;
                de deVar = (de) obj2;
                if (((Boolean) obj).booleanValue()) {
                    njc h = njc.h(h3bVar.a);
                    h.y = null;
                    h.u(false);
                    h3bVar.U1(this.b, u11Var, runnable);
                    return;
                }
                u11Var.c(false);
                deVar.dismiss();
                runnable.run();
                return;
        }
    }

    public ea5(h3b h3bVar, boolean z, u11 u11Var, Runnable runnable, de deVar) {
        this.c = h3bVar;
        this.b = z;
        this.d = u11Var;
        this.e = runnable;
        this.f = deVar;
    }
}
