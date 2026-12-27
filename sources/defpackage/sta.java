package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
public final class sta extends vta {
    public final byte b;
    public final f16 c;
    public final f16 d;

    public sta(f16 f16Var, f16 f16Var2, byte b) {
        super((byte) 1);
        this.b = b;
        this.c = f16Var;
        this.d = f16Var2;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.b;
        f16 f16Var = this.d;
        f16 f16Var2 = this.c;
        switch (b) {
            case 0:
                if (!f16Var2.contains(obj) || !f16Var.contains(obj)) {
                    return false;
                }
                return true;
            default:
                if (!f16Var2.contains(obj) || ((t5b) f16Var).d.equals(obj)) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final boolean containsAll(Collection collection) {
        switch (this.b) {
            case 0:
                if (this.c.containsAll(collection) && this.d.containsAll(collection)) {
                    return true;
                }
                return false;
            default:
                return super.containsAll(collection);
        }
    }

    @Override
    public final boolean isEmpty() {
        byte b = this.b;
        f16 f16Var = this.c;
        f16 f16Var2 = this.d;
        switch (b) {
            case 0:
                return Collections.disjoint(f16Var2, f16Var);
            default:
                return ((t5b) f16Var2).containsAll(f16Var);
        }
    }

    @Override
    public final Iterator iterator() {
        switch (this.b) {
            case 0:
                return new g76(this);
            default:
                return new g76(this, (byte) 0);
        }
    }

    @Override
    public final int size() {
        byte b = this.b;
        f16 f16Var = this.d;
        f16<Object> f16Var2 = this.c;
        int i = 0;
        switch (b) {
            case 0:
                for (Object obj : f16Var2) {
                    if (f16Var.contains(obj)) {
                        i++;
                    }
                }
                return i;
            default:
                for (Object obj2 : f16Var2) {
                    if (!((t5b) f16Var).d.equals(obj2)) {
                        i++;
                    }
                }
                return i;
        }
    }
}
