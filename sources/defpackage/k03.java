package defpackage;

import j$.util.function.BiConsumer$CC;
import java.util.List;
import java.util.function.BiConsumer;
public final class k03 implements BiConsumer {
    public final byte a;
    public final lz0 b;

    public k03(lz0 lz0Var, byte b) {
        this.a = b;
        this.b = lz0Var;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        lz0 lz0Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ((o03) lz0Var).S1.addAll((List) obj2);
                return;
            default:
                String str2 = (String) obj;
                ((e8a) lz0Var).b2.addAll((List) obj2);
                return;
        }
    }

    public final BiConsumer andThen(BiConsumer biConsumer) {
        byte b = this.a;
        return BiConsumer$CC.$default$andThen(this, biConsumer);
    }
}
