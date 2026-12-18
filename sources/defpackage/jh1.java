package defpackage;

import j$.util.function.Function$CC;
import java.util.List;
import java.util.function.Function;
import org.telegram.tgnet.TLRPC;
public final class jh1 implements Function {
    public final byte a;
    public final Object b;

    public jh1(Object obj, byte b) {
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
                ci1 ci1Var = (ci1) obj2;
                Long l = (Long) obj;
                if (l.longValue() < 0) {
                    TLRPC.Chat M0 = ci1Var.getMessagesController().M0(Long.valueOf(-l.longValue()));
                    if (M0 == null) {
                        return null;
                    }
                    return M0.title;
                }
                return muc.l(ci1Var.getMessagesController().X1(l));
            default:
                na0 na0Var = (na0) obj2;
                c33 c33Var = (c33) obj;
                ma0 a = na0Var.a();
                pa0 pa0Var = na0Var.c;
                oa0 a2 = pa0Var.a();
                qa0 qa0Var = pa0Var.a;
                List list = qa0Var.a;
                sa0 sa0Var = qa0Var.b;
                x23 x23Var = qa0Var.c;
                ta0 ta0Var = qa0Var.e;
                List list2 = qa0Var.f;
                if (list2 == null) {
                    StringBuilder sb = new StringBuilder();
                    if (list2 == null) {
                        sb.append(" binaries");
                    }
                    wzb.b(xv2.o("Missing required properties:", sb));
                    return null;
                }
                a2.a = new qa0(list, sa0Var, x23Var, c33Var, ta0Var, list2);
                a.d = a2.a();
                return a.a();
        }
    }

    public final Function compose(Function function) {
        byte b = this.a;
        return Function$CC.$default$compose(this, function);
    }
}
