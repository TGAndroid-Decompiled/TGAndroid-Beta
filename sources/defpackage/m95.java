package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class m95 implements w7f {
    public final byte a;
    public final c b;

    public m95(c cVar, byte b) {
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
                bjd bjdVar = (bjd) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                cVar.F = -1;
                if (bjdVar != null) {
                    cVar.i = Boolean.valueOf(bjdVar.has_balance);
                    cVar.j = bjdVar.url;
                }
                Boolean bool = cVar.i;
                if (bool != null && bool.booleanValue() && !TextUtils.isEmpty(cVar.j)) {
                    cVar.Z();
                    return;
                }
                return;
            case 1:
                a2d a2dVar = (a2d) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                cVar.D = -1;
                if (a2dVar == null) {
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
                if (a2dVar instanceof b2d) {
                    a2d a2dVar2 = cVar.e;
                    if ((a2dVar2 instanceof b2d) && cVar.l) {
                        b2d b2dVar = (b2d) a2dVar2;
                        b2d b2dVar2 = (b2d) a2dVar;
                        if (currentTimeMillis - cVar.k < 30000) {
                            b2dVar2.balance = b2dVar.balance;
                        } else {
                            cVar.l = false;
                        }
                        cVar.e = a2dVar;
                        cVar.b0();
                        cVar.Z();
                        cVar.s0();
                        return;
                    }
                }
                cVar.l = false;
                cVar.e = a2dVar;
                cVar.b0();
                cVar.Z();
                cVar.s0();
                return;
            default:
                ezc ezcVar = (ezc) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                cVar.E = -1;
                if (ezcVar == null) {
                    StringBuilder sb2 = new StringBuilder("requesting gasless info: ");
                    if (tL_error3 != null) {
                        str = tL_error3.text;
                    }
                    sb2.append(str);
                    c.o(sb2.toString());
                    return;
                }
                Utilities.d.b(new mj4(cVar, ezcVar, (byte) 27));
                return;
        }
    }
}
