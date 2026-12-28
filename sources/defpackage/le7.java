package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class le7 implements w7f {
    public final byte a;
    public final gj7 b;

    public le7(gj7 gj7Var, byte b) {
        this.a = b;
        this.b = gj7Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                nm.h3(new re7(gj7Var, (v4d) obj2, (byte) 0));
                return;
            case 1:
                u4d u4dVar = (u4d) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (u4dVar instanceof v4d) {
                    gj7Var.l5((v4d) u4dVar);
                    return;
                }
                return;
            case 2:
                ezc ezcVar = (ezc) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (ezcVar != null) {
                    gj7Var.f4(ezcVar, false);
                }
                nm.h3(new sd7(gj7Var, (byte) 29));
                return;
            case 3:
                ezc ezcVar2 = (ezc) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (ezcVar2 != null) {
                    gj7Var.f4(ezcVar2, false);
                }
                nm.h3(new yg7(gj7Var, (byte) 1));
                return;
            case 4:
                u4d u4dVar2 = (u4d) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (u4dVar2 instanceof v4d) {
                    gj7Var.l5((v4d) u4dVar2);
                    return;
                }
                return;
            case 5:
                jbd jbdVar = (jbd) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (jbdVar != null) {
                    gj7Var.u5 = jbdVar;
                }
                ArrayList arrayList = gj7Var.t5;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((d8f) obj3).a(Boolean.valueOf(gj7Var.u5 instanceof kbd));
                }
                gj7Var.t5 = null;
                return;
            default:
                ezc ezcVar3 = (ezc) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (ezcVar3 != null) {
                    gj7Var.f4(ezcVar3, false);
                    return;
                }
                return;
        }
    }
}
