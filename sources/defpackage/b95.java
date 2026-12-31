package defpackage;

import j$.util.function.Predicate$CC;
import java.util.function.Predicate;
public final class b95 implements Predicate {
    public final byte a;
    public final u1d b;

    public b95(u1d u1dVar, byte b) {
        this.a = b;
        this.b = u1dVar;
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
        u1d u1dVar = (u1d) obj;
        switch (this.a) {
            case 0:
                if (u1dVar.id == this.b.id) {
                    return true;
                }
                return false;
            default:
                if (u1dVar.id == this.b.id) {
                    return true;
                }
                return false;
        }
    }
}
