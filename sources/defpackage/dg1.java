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
                return lhc.l(xg1Var.getMessagesController().X1(l));
            default:
                q90 q90Var = (q90) obj2;
                d13 d13Var = (d13) obj;
                p90 a = q90Var.a();
                s90 s90Var = q90Var.c;
                r90 a2 = s90Var.a();
                t90 t90Var = s90Var.a;
                List list = t90Var.a;
                v90 v90Var = t90Var.b;
                y03 y03Var = t90Var.c;
                w90 w90Var = t90Var.e;
                List list2 = t90Var.f;
                if (list2 == null) {
                    StringBuilder sb = new StringBuilder();
                    if (list2 == null) {
                        sb.append(" binaries");
                    }
                    jnb.g(wt2.o("Missing required properties:", sb));
                    return null;
                }
                a2.a = new t90(list, v90Var, y03Var, d13Var, w90Var, list2);
                a.c = a2.a();
                return a.a();
        }
    }

    public final Function compose(Function function) {
        byte b = this.a;
        return Function$CC.$default$compose(this, function);
    }
}
