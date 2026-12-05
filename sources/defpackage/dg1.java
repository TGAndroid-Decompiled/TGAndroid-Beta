package defpackage;

import j$.util.function.Function$CC;
import java.util.List;
import java.util.function.Function;
import org.telegram.tgnet.TLRPC;
public final class dg1 implements Function {
    public final byte a;
    public final Object b;

    public dg1(Object obj, byte b) {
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
                xg1 xg1Var = (xg1) obj2;
                Long l = (Long) obj;
                if (l.longValue() < 0) {
                    TLRPC.Chat M0 = xg1Var.getMessagesController().M0(Long.valueOf(-l.longValue()));
                    if (M0 == null) {
                        return null;
                    }
                    return M0.title;
                }
                return bjc.l(xg1Var.getMessagesController().X1(l));
            default:
                r90 r90Var = (r90) obj2;
                d13 d13Var = (d13) obj;
                q90 a = r90Var.a();
                t90 t90Var = r90Var.c;
                s90 a2 = t90Var.a();
                u90 u90Var = t90Var.a;
                List list = u90Var.a;
                w90 w90Var = u90Var.b;
                y03 y03Var = u90Var.c;
                x90 x90Var = u90Var.e;
                List list2 = u90Var.f;
                if (list2 == null) {
                    StringBuilder sb = new StringBuilder();
                    if (list2 == null) {
                        sb.append(" binaries");
                    }
                    xob.c(zt2.n("Missing required properties:", sb));
                    return null;
                }
                a2.a = new u90(list, w90Var, y03Var, d13Var, x90Var, list2);
                a.c = a2.a();
                return a.a();
        }
    }

    public final Function compose(Function function) {
        byte b = this.a;
        return Function$CC.$default$compose(this, function);
    }
}
