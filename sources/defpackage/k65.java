package defpackage;

import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;
public final class k65 implements rfc {
    public final byte a = 0;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public k65(s65 s65Var, o65 o65Var, i45 i45Var, boolean z, v45 v45Var) {
        this.c = s65Var;
        this.d = o65Var;
        this.e = i45Var;
        this.b = z;
        this.f = v45Var;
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
                s65 s65Var = (s65) obj5;
                o65 o65Var = (o65) obj4;
                i45 i45Var = (i45) obj3;
                v45 v45Var = (v45) obj2;
                byte[] bArr = (byte[]) obj;
                if (!s65Var.i(o65Var) && s65Var.A(o65Var)) {
                    TL_wallet.tonConnectClaimRequest tonconnectclaimrequest = new TL_wallet.tonConnectClaimRequest();
                    tonconnectclaimrequest.session_id = o65Var.a.id;
                    tonconnectclaimrequest.msg_id = o65Var.b;
                    tonconnectclaimrequest.app_request_id = o65Var.d;
                    boolean z = this.b;
                    tonconnectclaimrequest.declined = z;
                    tonconnectclaimrequest.challenge_answer = bArr;
                    s65Var.f.sendRequestTyped(tonconnectclaimrequest, new lc((byte) 0), new j65(s65Var, bArr, o65Var, i45Var, z, v45Var));
                    return;
                }
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                i45Var.a("Request expired or wallet changed");
                return;
            default:
                sxa sxaVar = (sxa) obj5;
                l11 l11Var = (l11) obj4;
                Runnable runnable = (Runnable) obj3;
                ie ieVar = (ie) obj2;
                if (((Boolean) obj).booleanValue()) {
                    aec h = aec.h(sxaVar.a);
                    h.y = null;
                    h.u(false);
                    sxaVar.a2(this.b, l11Var, runnable);
                    return;
                }
                l11Var.c(false);
                ieVar.dismiss();
                runnable.run();
                return;
        }
    }

    public k65(sxa sxaVar, boolean z, l11 l11Var, Runnable runnable, ie ieVar) {
        this.c = sxaVar;
        this.b = z;
        this.d = l11Var;
        this.e = runnable;
        this.f = ieVar;
    }
}
