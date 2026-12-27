package defpackage;

import j$.util.function.BiConsumer$CC;
import java.util.List;
import java.util.function.BiConsumer;
public final class d33 implements BiConsumer {
    public final byte a;
    public final e11 b;

    public d33(e11 e11Var, byte b) {
        this.a = b;
        this.b = e11Var;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        e11 e11Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ((h33) e11Var).V1.addAll((List) obj2);
                return;
            default:
                String str2 = (String) obj;
                ((yka) e11Var).e2.addAll((List) obj2);
                return;
        }
    }

    public final BiConsumer andThen(BiConsumer biConsumer) {
        byte b = this.a;
        return BiConsumer$CC.$default$andThen(this, biConsumer);
    }
}
