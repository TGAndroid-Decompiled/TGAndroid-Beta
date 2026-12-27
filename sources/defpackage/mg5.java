package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class mg5 implements jhe {
    public final byte a;
    public final wg5 b;
    public final long c;
    public final int d;
    public final Object e;

    public mg5(wg5 wg5Var, Object obj, long j, int i, byte b) {
        this.a = b;
        this.b = wg5Var;
        this.e = obj;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        long j;
        int i;
        TL_wallet.tonConnectRequest tonconnectrequest;
        TL_wallet.tonConnectSession tonconnectsession;
        byte b = this.a;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                dg5 dg5Var = (dg5) obj3;
                arc arcVar = (arc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                wg5 wg5Var = this.b;
                c cVar = wg5Var.b;
                byte[] bArr = null;
                if (tL_error == null && arcVar != null) {
                    ArrayList<TL_wallet.tonConnectRequest> arrayList = arcVar.requests;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (true) {
                        j = this.c;
                        i = this.d;
                        if (i2 < size) {
                            TL_wallet.tonConnectRequest tonconnectrequest2 = arrayList.get(i2);
                            i2++;
                            TL_wallet.tonConnectRequest tonconnectrequest3 = tonconnectrequest2;
                            if (tonconnectrequest3.session_id == j && tonconnectrequest3.msg_id == i) {
                                tonconnectrequest = tonconnectrequest3;
                            }
                        } else {
                            tonconnectrequest = null;
                        }
                    }
                    if (tonconnectrequest != null && (tonconnectsession = arcVar.session) != null && tonconnectsession.id == j && tonconnectrequest.expires > wg5Var.f.getCurrentTime()) {
                        String A = cVar.A();
                        if (cVar.G() != null) {
                            bArr = (byte[]) cVar.G().clone();
                        }
                        cVar.H(true, false, false, new ng5(wg5Var, dg5Var, arcVar, tonconnectrequest, A, bArr, j, i));
                        return;
                    }
                    wg5Var.h = false;
                    dg5Var.a(null, "This request has expired or has already been answered");
                    return;
                }
                wg5Var.h = false;
                dg5Var.a(null, wg5.z(tL_error, "getPending"));
                return;
            default:
                qhe qheVar = (qhe) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 == null && (bool instanceof TLRPC.TL_boolTrue)) {
                    this.b.d(this.d, this.c, qheVar);
                    return;
                } else {
                    qheVar.a(wg5.z(tL_error2, "closeSession"));
                    return;
                }
        }
    }
}
