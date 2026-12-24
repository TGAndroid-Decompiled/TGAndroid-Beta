package defpackage;

import j$.util.function.Function$CC;
import java.util.List;
import java.util.function.Function;
import org.telegram.tgnet.TLRPC;
public final class mg1 implements Function {
    public final byte a;
    public final Object b;

    public mg1(Object obj, byte b) {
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
                fh1 fh1Var = (fh1) obj2;
                Long l = (Long) obj;
                if (l.longValue() < 0) {
                    TLRPC.Chat M0 = fh1Var.getMessagesController().M0(Long.valueOf(-l.longValue()));
                    if (M0 == null) {
                        return null;
                    }
                    return M0.title;
                }
                return moc.l(fh1Var.getMessagesController().Z1(l));
            default:
                ca0 ca0Var = (ca0) obj2;
                v13 v13Var = (v13) obj;
                ba0 a = ca0Var.a();
                ea0 ea0Var = ca0Var.c;
                da0 a2 = ea0Var.a();
                fa0 fa0Var = ea0Var.a;
                List list = fa0Var.a;
                ha0 ha0Var = fa0Var.b;
                q13 q13Var = fa0Var.c;
                ia0 ia0Var = fa0Var.e;
                List list2 = fa0Var.f;
                if (list2 == null) {
                    StringBuilder sb = new StringBuilder();
                    if (list2 == null) {
                        sb.append(" binaries");
                    }
                    cub.b(xu2.m("Missing required properties:", sb));
                    return null;
                }
                a2.a = new fa0(list, ha0Var, q13Var, v13Var, ia0Var, list2);
                a.c = a2.a();
                return a.a();
        }
    }

    public final Function compose(Function function) {
        byte b = this.a;
        return Function$CC.$default$compose(this, function);
    }
}
