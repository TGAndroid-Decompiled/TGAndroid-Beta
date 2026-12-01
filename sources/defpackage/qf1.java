package defpackage;

import j$.util.function.Function$CC;
import java.util.List;
import java.util.function.Function;
import org.telegram.tgnet.TLRPC;
public final class qf1 implements Function {
    public final byte a;
    public final Object b;

    public qf1(Object obj, byte b) {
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
                kg1 kg1Var = (kg1) obj2;
                Long l = (Long) obj;
                if (l.longValue() < 0) {
                    TLRPC.Chat M0 = kg1Var.getMessagesController().M0(Long.valueOf(-l.longValue()));
                    if (M0 == null) {
                        return null;
                    }
                    return M0.title;
                }
                return lgc.l(kg1Var.getMessagesController().X1(l));
            default:
                d90 d90Var = (d90) obj2;
                k03 k03Var = (k03) obj;
                c90 a = d90Var.a();
                f90 f90Var = d90Var.c;
                e90 a2 = f90Var.a();
                g90 g90Var = f90Var.a;
                List list = g90Var.a;
                i90 i90Var = g90Var.b;
                f03 f03Var = g90Var.c;
                j90 j90Var = g90Var.e;
                List list2 = g90Var.f;
                if (list2 == null) {
                    StringBuilder sb = new StringBuilder();
                    if (list2 == null) {
                        sb.append(" binaries");
                    }
                    nmb.g(et2.n("Missing required properties:", sb));
                    return null;
                }
                a2.a = new g90(list, i90Var, f03Var, k03Var, j90Var, list2);
                a.c = a2.a();
                return a.a();
        }
    }

    public final Function compose(Function function) {
        byte b = this.a;
        return Function$CC.$default$compose(this, function);
    }
}
