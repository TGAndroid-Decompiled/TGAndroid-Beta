package defpackage;

import j$.util.function.BiConsumer$CC;
import java.util.List;
import java.util.function.BiConsumer;
public final class j23 implements BiConsumer {
    public final byte a;
    public final k01 b;

    public j23(k01 k01Var, byte b) {
        this.a = b;
        this.b = k01Var;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        k01 k01Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ((n23) k01Var).V1.addAll((List) obj2);
                return;
            default:
                String str2 = (String) obj;
                ((nja) k01Var).e2.addAll((List) obj2);
                return;
        }
    }

    public final BiConsumer andThen(BiConsumer biConsumer) {
        byte b = this.a;
        return BiConsumer$CC.$default$andThen(this, biConsumer);
    }
}
