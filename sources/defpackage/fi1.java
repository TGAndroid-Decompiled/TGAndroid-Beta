package defpackage;

import j$.util.function.Function$CC;
import java.util.List;
import java.util.function.Function;
import org.telegram.tgnet.TLRPC;
public final class fi1 implements Function {
    public final byte a;
    public final Object b;

    public fi1(Object obj, byte b) {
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
                yi1 yi1Var = (yi1) obj2;
                Long l = (Long) obj;
                if (l.longValue() < 0) {
                    TLRPC.Chat O0 = yi1Var.getMessagesController().O0(Long.valueOf(-l.longValue()));
                    if (O0 == null) {
                        return null;
                    }
                    return O0.title;
                }
                return lvc.l(yi1Var.getMessagesController().b2(l));
            default:
                nb0 nb0Var = (nb0) obj2;
                d43 d43Var = (d43) obj;
                mb0 a = nb0Var.a();
                pb0 pb0Var = nb0Var.c;
                ob0 a2 = pb0Var.a();
                qb0 qb0Var = pb0Var.a;
                List list = qb0Var.a;
                sb0 sb0Var = qb0Var.b;
                y33 y33Var = qb0Var.c;
                tb0 tb0Var = qb0Var.e;
                List list2 = qb0Var.f;
                if (list2 == null) {
                    StringBuilder sb = new StringBuilder();
                    if (list2 == null) {
                        sb.append(" binaries");
                    }
                    qac.g(yw2.o("Missing required properties:", sb));
                    return null;
                }
                a2.a = new qb0(list, sb0Var, y33Var, d43Var, tb0Var, list2);
                a.d = a2.a();
                return a.a();
        }
    }

    public final Function compose(Function function) {
        byte b = this.a;
        return Function$CC.$default$compose(this, function);
    }
}
