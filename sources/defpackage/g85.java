package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class g85 implements iic {
    public final byte a;
    public final r85 b;
    public final long c;
    public final int d;
    public final Object e;

    public g85(r85 r85Var, Object obj, long j, int i, byte b) {
        this.a = b;
        this.b = r85Var;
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
                final x75 x75Var = (x75) obj3;
                final TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                final r85 r85Var = this.b;
                c cVar = r85Var.b;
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
                    if (tonconnectrequest != null && (tonconnectsession = tonconnectpending.session) != null && tonconnectsession.id == j && tonconnectrequest.expires > r85Var.f.getCurrentTime()) {
                        final String y = cVar.y();
                        if (cVar.E() != null) {
                            bArr = (byte[]) cVar.E().clone();
                        }
                        final byte[] bArr2 = bArr;
                        cVar.F(true, false, false, new iic() {
                            @Override
                            public final void a(Object obj4, Object obj5) {
                                r85 r85Var2 = r85.this;
                                x75 x75Var2 = x75Var;
                                TL_wallet.tonConnectPending tonconnectpending2 = tonconnectpending;
                                TL_wallet.tonConnectRequest tonconnectrequest4 = tonconnectrequest;
                                String str = y;
                                byte[] bArr3 = bArr2;
                                long j2 = j;
                                int i3 = i;
                                l65 l65Var = (l65) obj4;
                                String str2 = (String) obj5;
                                r85Var2.getClass();
                                if (l65Var != null && str2 == null) {
                                    l65 b2 = l65Var.b();
                                    Utilities.e.c(new bt0(r85Var2, tonconnectpending2, tonconnectrequest4, b2, str, bArr3, new gg2(b2, x75Var2, (byte) 24), j2, i3));
                                    return;
                                }
                                r85Var2.h = false;
                                if (str2 == null) {
                                    str2 = "Recovery phrase is unavailable";
                                }
                                x75Var2.a(null, str2);
                            }
                        });
                        return;
                    }
                    r85Var.h = false;
                    x75Var.a(null, "This request has expired or has already been answered");
                    return;
                }
                r85Var.h = false;
                x75Var.a(null, r85.z(tL_error, "getPending"));
                return;
            default:
                pic picVar = (pic) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 == null && (bool instanceof TLRPC.TL_boolTrue)) {
                    this.b.d(this.d, this.c, picVar);
                    return;
                } else {
                    picVar.a(r85.z(tL_error2, "closeSession"));
                    return;
                }
        }
    }
}
