package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class ua5 implements smc {
    public final byte a;
    public final fb5 b;
    public final long c;
    public final int d;
    public final Object e;

    public ua5(fb5 fb5Var, Object obj, long j, int i, byte b) {
        this.a = b;
        this.b = fb5Var;
        this.e = obj;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        final long j;
        final int i;
        final TL_wallet.tonConnectRequest tonconnectrequest;
        TL_wallet.tonConnectSession tonconnectsession;
        byte b = this.a;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                final la5 la5Var = (la5) obj3;
                final TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                final fb5 fb5Var = this.b;
                c cVar = fb5Var.b;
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
                    if (tonconnectrequest != null && (tonconnectsession = tonconnectpending.session) != null && tonconnectsession.id == j && tonconnectrequest.expires > fb5Var.f.getCurrentTime()) {
                        final String y = cVar.y();
                        if (cVar.E() != null) {
                            bArr = (byte[]) cVar.E().clone();
                        }
                        final byte[] bArr2 = bArr;
                        cVar.F(true, false, false, new smc() {
                            @Override
                            public final void a(Object obj4, Object obj5) {
                                fb5 fb5Var2 = fb5.this;
                                la5 la5Var2 = la5Var;
                                TL_wallet.tonConnectPending tonconnectpending2 = tonconnectpending;
                                TL_wallet.tonConnectRequest tonconnectrequest4 = tonconnectrequest;
                                String str = y;
                                byte[] bArr3 = bArr2;
                                long j2 = j;
                                int i3 = i;
                                z85 z85Var = (z85) obj4;
                                String str2 = (String) obj5;
                                fb5Var2.getClass();
                                if (z85Var != null && str2 == null) {
                                    z85 b2 = z85Var.b();
                                    Utilities.e.b(new mt0(fb5Var2, tonconnectpending2, tonconnectrequest4, b2, str, bArr3, new xg2(b2, la5Var2, (byte) 23), j2, i3));
                                    return;
                                }
                                fb5Var2.h = false;
                                if (str2 == null) {
                                    str2 = "Recovery phrase is unavailable";
                                }
                                la5Var2.a(null, str2);
                            }
                        });
                        return;
                    }
                    fb5Var.h = false;
                    la5Var.a(null, "This request has expired or has already been answered");
                    return;
                }
                fb5Var.h = false;
                la5Var.a(null, fb5.z(tL_error, "getPending"));
                return;
            default:
                zmc zmcVar = (zmc) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 == null && (bool instanceof TLRPC.TL_boolTrue)) {
                    this.b.d(this.d, this.c, zmcVar);
                    return;
                } else {
                    zmcVar.a(fb5.z(tL_error2, "closeSession"));
                    return;
                }
        }
    }
}
