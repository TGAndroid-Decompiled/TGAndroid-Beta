package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class qg5 implements vwc {
    public final byte a;
    public final bh5 b;
    public final long c;
    public final int d;
    public final Object e;

    public qg5(bh5 bh5Var, Object obj, long j, int i, byte b) {
        this.a = b;
        this.b = bh5Var;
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
                hg5 hg5Var = (hg5) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                bh5 bh5Var = this.b;
                c cVar = bh5Var.b;
                byte[] bArr = null;
                if (tL_error == null && tonconnectpending != null) {
                    ArrayList<TL_wallet.tonConnectRequest> arrayList = tonconnectpending.requests;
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
                    if (tonconnectrequest != null && (tonconnectsession = tonconnectpending.session) != null && tonconnectsession.id == j && tonconnectrequest.expires > bh5Var.f.getCurrentTime()) {
                        String A = cVar.A();
                        if (cVar.G() != null) {
                            bArr = (byte[]) cVar.G().clone();
                        }
                        cVar.H(true, false, false, new rg5(bh5Var, hg5Var, tonconnectpending, tonconnectrequest, A, bArr, j, i));
                        return;
                    }
                    bh5Var.h = false;
                    hg5Var.a(null, "This request has expired or has already been answered");
                    return;
                }
                bh5Var.h = false;
                hg5Var.a(null, bh5.z(tL_error, "getPending"));
                return;
            default:
                cxc cxcVar = (cxc) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 == null && (bool instanceof TLRPC.TL_boolTrue)) {
                    this.b.d(this.d, this.c, cxcVar);
                    return;
                } else {
                    cxcVar.a(bh5.z(tL_error2, "closeSession"));
                    return;
                }
        }
    }
}
