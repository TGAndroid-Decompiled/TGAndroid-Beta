package defpackage;

import j$.util.Objects;
public final class bvd implements kv2, c6g {
    public final byte a;

    public static final CharSequence a(Object obj) {
        Objects.requireNonNull(obj);
        if (obj instanceof CharSequence) {
            return (CharSequence) obj;
        }
        return obj.toString();
    }

    @Override
    public final Object w(pq2 pq2Var) {
        switch (this.a) {
            case 0:
                return new Object();
            default:
                dn2 dn2Var = (dn2) pq2Var.a(dn2.class);
                return new fo2((byte) 0);
        }
    }
}
