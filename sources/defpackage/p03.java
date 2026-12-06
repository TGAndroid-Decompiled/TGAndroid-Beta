package defpackage;

import j$.util.function.BiConsumer$CC;
import java.util.List;
import java.util.function.BiConsumer;
public final class p03 implements BiConsumer {
    public final byte a;
    public final rz0 b;

    public p03(rz0 rz0Var, byte b) {
        this.a = b;
        this.b = rz0Var;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        rz0 rz0Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ((t03) rz0Var).S1.addAll((List) obj2);
                return;
            default:
                String str2 = (String) obj;
                ((w9a) rz0Var).b2.addAll((List) obj2);
                return;
        }
    }

    public final BiConsumer andThen(BiConsumer biConsumer) {
        byte b = this.a;
        return BiConsumer$CC.$default$andThen(this, biConsumer);
    }
}
