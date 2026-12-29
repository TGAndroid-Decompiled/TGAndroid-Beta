package defpackage;

import j$.util.function.Function$CC;
import java.util.List;
import java.util.function.Function;
public final class ug1 implements Function {
    public final byte a;
    public final Object b;

    public ug1(Object obj, byte b) {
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
                kh1 kh1Var = (kh1) obj2;
                Long l = (Long) obj;
                if (l.longValue() < 0) {
                    bxb O0 = kh1Var.getMessagesController().O0(Long.valueOf(-l.longValue()));
                    if (O0 == null) {
                        return null;
                    }
                    return O0.title;
                }
                return faf.l(kh1Var.getMessagesController().b2(l));
            default:
                va0 va0Var = (va0) obj2;
                d13 d13Var = (d13) obj;
                ua0 a = va0Var.a();
                xa0 xa0Var = va0Var.c;
                wa0 a2 = xa0Var.a();
                ya0 ya0Var = xa0Var.a;
                List list = ya0Var.a;
                ab0 ab0Var = ya0Var.b;
                y03 y03Var = ya0Var.c;
                bb0 bb0Var = ya0Var.e;
                List list2 = ya0Var.f;
                if (list2 == null) {
                    StringBuilder sb = new StringBuilder();
                    if (list2 == null) {
                        sb.append(" binaries");
                    }
                    rfe.b(eu2.o("Missing required properties:", sb));
                    return null;
                }
                a2.a = new ya0(list, ab0Var, y03Var, d13Var, bb0Var, list2);
                a.d = a2.a();
                return a.a();
        }
    }

    public final Function compose(Function function) {
        byte b = this.a;
        return Function$CC.$default$compose(this, function);
    }
}
