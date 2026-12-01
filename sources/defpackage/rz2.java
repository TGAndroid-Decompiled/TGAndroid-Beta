package defpackage;

import j$.util.function.BiConsumer$CC;
import java.util.List;
import java.util.function.BiConsumer;
public final class rz2 implements BiConsumer {
    public final byte a;
    public final zy0 b;

    public rz2(zy0 zy0Var, byte b) {
        this.a = b;
        this.b = zy0Var;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        zy0 zy0Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ((vz2) zy0Var).S1.addAll((List) obj2);
                return;
            default:
                String str2 = (String) obj;
                ((o7a) zy0Var).b2.addAll((List) obj2);
                return;
        }
    }

    public final BiConsumer andThen(BiConsumer biConsumer) {
        byte b = this.a;
        return BiConsumer$CC.$default$andThen(this, biConsumer);
    }
}
