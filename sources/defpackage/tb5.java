package defpackage;

import j$.util.function.Predicate$CC;
import java.util.function.Predicate;
public final class tb5 implements Predicate {
    public final byte a;
    public final ssc b;

    public tb5(ssc sscVar, byte b) {
        this.a = b;
        this.b = sscVar;
    }

    public final Predicate and(Predicate predicate) {
        byte b = this.a;
        return Predicate$CC.$default$and(this, predicate);
    }

    public final Predicate negate() {
        byte b = this.a;
        return Predicate$CC.$default$negate(this);
    }

    public final Predicate or(Predicate predicate) {
        byte b = this.a;
        return Predicate$CC.$default$or(this, predicate);
    }

    @Override
    public final boolean test(Object obj) {
        ssc sscVar = (ssc) obj;
        switch (this.a) {
            case 0:
                if (sscVar.id == this.b.id) {
                    return true;
                }
                return false;
            default:
                if (sscVar.id == this.b.id) {
                    return true;
                }
                return false;
        }
    }
}
