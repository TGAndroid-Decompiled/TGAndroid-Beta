package defpackage;

import j$.util.function.Function$CC;
import java.util.List;
import java.util.function.Function;
import org.telegram.tgnet.TLRPC;
public final class bi1 implements Function {
    public final byte a;
    public final Object b;

    public bi1(Object obj, byte b) {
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
                ui1 ui1Var = (ui1) obj2;
                Long l = (Long) obj;
                if (l.longValue() < 0) {
                    TLRPC.Chat O0 = ui1Var.getMessagesController().O0(Long.valueOf(-l.longValue()));
                    if (O0 == null) {
                        return null;
                    }
                    return O0.title;
                }
                return zfe.l(ui1Var.getMessagesController().b2(l));
            default:
                lb0 lb0Var = (lb0) obj2;
                x33 x33Var = (x33) obj;
                kb0 a = lb0Var.a();
                nb0 nb0Var = lb0Var.c;
                mb0 a2 = nb0Var.a();
                ob0 ob0Var = nb0Var.a;
                List list = ob0Var.a;
                qb0 qb0Var = ob0Var.b;
                s33 s33Var = ob0Var.c;
                rb0 rb0Var = ob0Var.e;
                List list2 = ob0Var.f;
                if (list2 == null) {
                    StringBuilder sb = new StringBuilder();
                    if (list2 == null) {
                        sb.append(" binaries");
                    }
                    dld.b(sw2.o("Missing required properties:", sb));
                    return null;
                }
                a2.a = new ob0(list, qb0Var, s33Var, x33Var, rb0Var, list2);
                a.d = a2.a();
                return a.a();
        }
    }

    public final Function compose(Function function) {
        byte b = this.a;
        return Function$CC.$default$compose(this, function);
    }
}
