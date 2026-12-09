package defpackage;

import j$.util.function.Function$CC;
import java.util.List;
import java.util.function.Function;
import org.telegram.tgnet.TLRPC;
public final class ng1 implements Function {
    public final byte a;
    public final Object b;

    public ng1(Object obj, byte b) {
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
                hh1 hh1Var = (hh1) obj2;
                Long l = (Long) obj;
                if (l.longValue() < 0) {
                    TLRPC.Chat M0 = hh1Var.getMessagesController().M0(Long.valueOf(-l.longValue()));
                    if (M0 == null) {
                        return null;
                    }
                    return M0.title;
                }
                return bkc.l(hh1Var.getMessagesController().X1(l));
            default:
                ba0 ba0Var = (ba0) obj2;
                n13 n13Var = (n13) obj;
                aa0 a = ba0Var.a();
                da0 da0Var = ba0Var.c;
                ca0 a2 = da0Var.a();
                ea0 ea0Var = da0Var.a;
                List list = ea0Var.a;
                ga0 ga0Var = ea0Var.b;
                i13 i13Var = ea0Var.c;
                ha0 ha0Var = ea0Var.e;
                List list2 = ea0Var.f;
                if (list2 == null) {
                    StringBuilder sb = new StringBuilder();
                    if (list2 == null) {
                        sb.append(" binaries");
                    }
                    bqb.d(lu2.n("Missing required properties:", sb));
                    return null;
                }
                a2.a = new ea0(list, ga0Var, i13Var, n13Var, ha0Var, list2);
                a.c = a2.a();
                return a.a();
        }
    }

    public final Function compose(Function function) {
        byte b = this.a;
        return Function$CC.$default$compose(this, function);
    }
}
