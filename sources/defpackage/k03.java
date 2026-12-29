package defpackage;

import j$.util.function.BiConsumer$CC;
import java.util.List;
import java.util.function.BiConsumer;
public final class k03 implements BiConsumer {
    public final byte a;
    public final d01 b;

    public k03(d01 d01Var, byte b) {
        this.a = b;
        this.b = d01Var;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        d01 d01Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ((o03) d01Var).V1.addAll((List) obj2);
                return;
            default:
                String str2 = (String) obj;
                ((qca) d01Var).e2.addAll((List) obj2);
                return;
        }
    }

    public final BiConsumer andThen(BiConsumer biConsumer) {
        byte b = this.a;
        return BiConsumer$CC.$default$andThen(this, biConsumer);
    }
}
