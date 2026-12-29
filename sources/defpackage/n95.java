package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class n95 implements nbf {
    public final byte a;
    public final c b;

    public n95(c cVar, byte b) {
        this.a = b;
        this.b = cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "NULL_ERROR";
        c cVar = this.b;
        switch (b) {
            case 0:
                vld vldVar = (vld) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                cVar.F = -1;
                if (vldVar != null) {
                    cVar.i = Boolean.valueOf(vldVar.has_balance);
                    cVar.j = vldVar.url;
                }
                Boolean bool = cVar.i;
                if (bool != null && bool.booleanValue() && !TextUtils.isEmpty(cVar.j)) {
                    cVar.Z();
                    return;
                }
                return;
            case 1:
                u4d u4dVar = (u4d) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                cVar.D = -1;
                if (u4dVar == null) {
                    StringBuilder sb = new StringBuilder("requesting gasless info: ");
                    if (tL_error2 != null) {
                        str = tL_error2.text;
                    }
                    sb.append(str);
                    c.o(sb.toString());
                    cVar.s0();
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (u4dVar instanceof v4d) {
                    u4d u4dVar2 = cVar.e;
                    if ((u4dVar2 instanceof v4d) && cVar.l) {
                        v4d v4dVar = (v4d) u4dVar2;
                        v4d v4dVar2 = (v4d) u4dVar;
                        if (currentTimeMillis - cVar.k < 30000) {
                            v4dVar2.balance = v4dVar.balance;
                        } else {
                            cVar.l = false;
                        }
                        cVar.e = u4dVar;
                        cVar.b0();
                        cVar.Z();
                        cVar.s0();
                        return;
                    }
                }
                cVar.l = false;
                cVar.e = u4dVar;
                cVar.b0();
                cVar.Z();
                cVar.s0();
                return;
            default:
                y1d y1dVar = (y1d) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                cVar.E = -1;
                if (y1dVar == null) {
                    StringBuilder sb2 = new StringBuilder("requesting gasless info: ");
                    if (tL_error3 != null) {
                        str = tL_error3.text;
                    }
                    sb2.append(str);
                    c.o(sb2.toString());
                    return;
                }
                Utilities.d.b(new nj4(cVar, y1dVar, (byte) 27));
                return;
        }
    }
}
