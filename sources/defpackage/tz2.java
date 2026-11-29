package defpackage;

import j$.util.function.BiConsumer$CC;
import java.util.List;
import java.util.function.BiConsumer;
public final class tz2 implements BiConsumer {
    public final byte a;
    public final nz0 b;

    public tz2(nz0 nz0Var, byte b) {
        this.a = b;
        this.b = nz0Var;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        nz0 nz0Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ((xz2) nz0Var).W1.addAll((List) obj2);
                return;
            default:
                String str2 = (String) obj;
                ((l5a) nz0Var).f2.addAll((List) obj2);
                return;
        }
    }

    public final BiConsumer andThen(BiConsumer biConsumer) {
        byte b = this.a;
        return BiConsumer$CC.$default$andThen(this, biConsumer);
    }
}
