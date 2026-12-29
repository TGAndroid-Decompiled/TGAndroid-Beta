package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class sf7 implements nbf {
    public final byte a;
    public final mk7 b;

    public sf7(mk7 mk7Var, byte b) {
        this.a = b;
        this.b = mk7Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                nm.h3(new yf7(mk7Var, (p7d) obj2, (byte) 0));
                return;
            case 1:
                o7d o7dVar = (o7d) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (o7dVar instanceof p7d) {
                    mk7Var.j5((p7d) o7dVar);
                    return;
                }
                return;
            case 2:
                y1d y1dVar = (y1d) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (y1dVar != null) {
                    mk7Var.d4(y1dVar, false);
                }
                nm.h3(new ze7(mk7Var, (byte) 29));
                return;
            case 3:
                y1d y1dVar2 = (y1d) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (y1dVar2 != null) {
                    mk7Var.d4(y1dVar2, false);
                }
                nm.h3(new ei7(mk7Var, (byte) 1));
                return;
            case 4:
                o7d o7dVar2 = (o7d) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (o7dVar2 instanceof p7d) {
                    mk7Var.j5((p7d) o7dVar2);
                    return;
                }
                return;
            case 5:
                ded dedVar = (ded) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (dedVar != null) {
                    mk7Var.u5 = dedVar;
                }
                ArrayList arrayList = mk7Var.t5;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((ubf) obj3).a(Boolean.valueOf(mk7Var.u5 instanceof eed));
                }
                mk7Var.t5 = null;
                return;
            default:
                y1d y1dVar3 = (y1d) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (y1dVar3 != null) {
                    mk7Var.d4(y1dVar3, false);
                    return;
                }
                return;
        }
    }
}
