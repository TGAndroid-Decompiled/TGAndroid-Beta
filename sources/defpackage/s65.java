package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Wallet.c;
public final class s65 implements rjf {
    public final byte a;
    public final c b;

    public s65(c cVar, byte b) {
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
                tud tudVar = (tud) obj;
                jxb jxbVar = (jxb) obj2;
                cVar.F = -1;
                if (tudVar != null) {
                    cVar.i = Boolean.valueOf(tudVar.has_balance);
                    cVar.j = tudVar.url;
                }
                Boolean bool = cVar.i;
                if (bool != null && bool.booleanValue() && !TextUtils.isEmpty(cVar.j)) {
                    cVar.Z();
                    return;
                }
                return;
            case 1:
                acd acdVar = (acd) obj;
                jxb jxbVar2 = (jxb) obj2;
                cVar.D = -1;
                if (acdVar == null) {
                    StringBuilder sb = new StringBuilder("requesting gasless info: ");
                    if (jxbVar2 != null) {
                        str = jxbVar2.text;
                    }
                    sb.append(str);
                    c.o(sb.toString());
                    cVar.s0();
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (acdVar instanceof bcd) {
                    acd acdVar2 = cVar.e;
                    if ((acdVar2 instanceof bcd) && cVar.l) {
                        bcd bcdVar = (bcd) acdVar2;
                        bcd bcdVar2 = (bcd) acdVar;
                        if (currentTimeMillis - cVar.k < 30000) {
                            bcdVar2.balance = bcdVar.balance;
                        } else {
                            cVar.l = false;
                        }
                        cVar.e = acdVar;
                        cVar.b0();
                        cVar.Z();
                        cVar.s0();
                        return;
                    }
                }
                cVar.l = false;
                cVar.e = acdVar;
                cVar.b0();
                cVar.Z();
                cVar.s0();
                return;
            default:
                g8d g8dVar = (g8d) obj;
                jxb jxbVar3 = (jxb) obj2;
                cVar.E = -1;
                if (g8dVar == null) {
                    StringBuilder sb2 = new StringBuilder("requesting gasless info: ");
                    if (jxbVar3 != null) {
                        str = jxbVar3.text;
                    }
                    sb2.append(str);
                    c.o(sb2.toString());
                    return;
                }
                Utilities.d.b(new hh4(cVar, g8dVar, (byte) 27));
                return;
        }
    }
}
