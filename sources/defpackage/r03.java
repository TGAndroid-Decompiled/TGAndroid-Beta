package defpackage;

import j$.util.function.BiConsumer$CC;
import java.util.List;
import java.util.function.BiConsumer;
public final class r03 implements BiConsumer {
    public final byte a;
    public final wz0 b;

    public r03(wz0 wz0Var, byte b) {
        this.a = b;
        this.b = wz0Var;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        wz0 wz0Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ((v03) wz0Var).S1.addAll((List) obj2);
                return;
            default:
                String str2 = (String) obj;
                ((jaa) wz0Var).b2.addAll((List) obj2);
                return;
        }
    }

    public final BiConsumer andThen(BiConsumer biConsumer) {
        byte b = this.a;
        return BiConsumer$CC.$default$andThen(this, biConsumer);
    }
}
