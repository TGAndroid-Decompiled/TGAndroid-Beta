package defpackage;

import j$.util.function.BiConsumer$CC;
import java.util.List;
import java.util.function.BiConsumer;
public final class k03 implements BiConsumer {
    public final byte a;
    public final mz0 b;

    public k03(mz0 mz0Var, byte b) {
        this.a = b;
        this.b = mz0Var;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        mz0 mz0Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ((o03) mz0Var).S1.addAll((List) obj2);
                return;
            default:
                String str2 = (String) obj;
                ((l9a) mz0Var).b2.addAll((List) obj2);
                return;
        }
    }

    public final BiConsumer andThen(BiConsumer biConsumer) {
        byte b = this.a;
        return BiConsumer$CC.$default$andThen(this, biConsumer);
    }
}
