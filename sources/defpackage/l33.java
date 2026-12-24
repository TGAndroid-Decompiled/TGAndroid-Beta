package defpackage;

import j$.util.function.BiConsumer$CC;
import java.util.List;
import java.util.function.BiConsumer;
public final class l33 implements BiConsumer {
    public final byte a;
    public final k11 b;

    public l33(k11 k11Var, byte b) {
        this.a = b;
        this.b = k11Var;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        k11 k11Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ((p33) k11Var).V1.addAll((List) obj2);
                return;
            default:
                String str2 = (String) obj;
                ((gla) k11Var).e2.addAll((List) obj2);
                return;
        }
    }

    public final BiConsumer andThen(BiConsumer biConsumer) {
        byte b = this.a;
        return BiConsumer$CC.$default$andThen(this, biConsumer);
    }
}
