package defpackage;

import j$.util.function.BiConsumer$CC;
import java.util.List;
import java.util.function.BiConsumer;
public final class j33 implements BiConsumer {
    public final byte a;
    public final j11 b;

    public j33(j11 j11Var, byte b) {
        this.a = b;
        this.b = j11Var;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        j11 j11Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ((n33) j11Var).V1.addAll((List) obj2);
                return;
            default:
                String str2 = (String) obj;
                ((fka) j11Var).e2.addAll((List) obj2);
                return;
        }
    }

    public final BiConsumer andThen(BiConsumer biConsumer) {
        byte b = this.a;
        return BiConsumer$CC.$default$andThen(this, biConsumer);
    }
}
