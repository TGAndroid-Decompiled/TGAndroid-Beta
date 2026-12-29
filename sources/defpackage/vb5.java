package defpackage;

import j$.util.function.Predicate$CC;
import java.util.function.Predicate;
public final class vb5 implements Predicate {
    public final byte a;
    public final lvc b;

    public vb5(lvc lvcVar, byte b) {
        this.a = b;
        this.b = lvcVar;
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
        lvc lvcVar = (lvc) obj;
        switch (this.a) {
            case 0:
                if (lvcVar.id == this.b.id) {
                    return true;
                }
                return false;
            default:
                if (lvcVar.id == this.b.id) {
                    return true;
                }
                return false;
        }
    }
}
