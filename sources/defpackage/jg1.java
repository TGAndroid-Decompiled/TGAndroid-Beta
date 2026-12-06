package defpackage;

import j$.util.function.Function$CC;
import java.util.List;
import java.util.function.Function;
import org.telegram.tgnet.TLRPC;
public final class jg1 implements Function {
    public final byte a;
    public final Object b;

    public jg1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final Function andThen(Function function) {
        byte b = this.a;
        return Function$CC.$default$andThen(this, function);
    }

    @Override
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                dh1 dh1Var = (dh1) obj2;
                Long l = (Long) obj;
                if (l.longValue() < 0) {
                    TLRPC.Chat M0 = dh1Var.getMessagesController().M0(Long.valueOf(-l.longValue()));
                    if (M0 == null) {
                        return null;
                    }
                    return M0.title;
                }
                return ijc.l(dh1Var.getMessagesController().X1(l));
            default:
                w90 w90Var = (w90) obj2;
                i13 i13Var = (i13) obj;
                v90 a = w90Var.a();
                y90 y90Var = w90Var.c;
                x90 a2 = y90Var.a();
                z90 z90Var = y90Var.a;
                List list = z90Var.a;
                ba0 ba0Var = z90Var.b;
                d13 d13Var = z90Var.c;
                ca0 ca0Var = z90Var.e;
                List list2 = z90Var.f;
                if (list2 == null) {
                    StringBuilder sb = new StringBuilder();
                    if (list2 == null) {
                        sb.append(" binaries");
                    }
                    fpb.c(gu2.n("Missing required properties:", sb));
                    return null;
                }
                a2.a = new z90(list, ba0Var, d13Var, i13Var, ca0Var, list2);
                a.c = a2.a();
                return a.a();
        }
    }

    public final Function compose(Function function) {
        byte b = this.a;
        return Function$CC.$default$compose(this, function);
    }
}
