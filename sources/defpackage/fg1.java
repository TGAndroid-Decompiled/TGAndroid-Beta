package defpackage;

import j$.util.function.Function$CC;
import java.util.List;
import java.util.function.Function;
public final class fg1 implements Function {
    public final byte a;
    public final Object b;

    public fg1(Object obj, byte b) {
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
                vg1 vg1Var = (vg1) obj2;
                Long l = (Long) obj;
                if (l.longValue() < 0) {
                    iqb O0 = vg1Var.getMessagesController().O0(Long.valueOf(-l.longValue()));
                    if (O0 == null) {
                        return null;
                    }
                    return O0.title;
                }
                return iif.l(vg1Var.getMessagesController().b2(l));
            default:
                qa0 qa0Var = (qa0) obj2;
                oz2 oz2Var = (oz2) obj;
                pa0 a = qa0Var.a();
                sa0 sa0Var = qa0Var.c;
                ra0 a2 = sa0Var.a();
                ta0 ta0Var = sa0Var.a;
                List list = ta0Var.a;
                va0 va0Var = ta0Var.b;
                jz2 jz2Var = ta0Var.c;
                wa0 wa0Var = ta0Var.e;
                List list2 = ta0Var.f;
                if (list2 == null) {
                    StringBuilder sb = new StringBuilder();
                    if (list2 == null) {
                        sb.append(" binaries");
                    }
                    une.b(os2.o("Missing required properties:", sb));
                    return null;
                }
                a2.a = new ta0(list, va0Var, jz2Var, oz2Var, wa0Var, list2);
                a.d = a2.a();
                return a.a();
        }
    }

    public final Function compose(Function function) {
        byte b = this.a;
        return Function$CC.$default$compose(this, function);
    }
}
