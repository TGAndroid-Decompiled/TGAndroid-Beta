package defpackage;

import j$.util.Objects;
public final class nvd implements ct2, byf {
    public static final CharSequence a(Object obj) {
        Objects.requireNonNull(obj);
        if (obj instanceof CharSequence) {
            return (CharSequence) obj;
        }
        return obj.toString();
    }

    @Override
    public final Object K(ko2 ko2Var) {
        zk2 zk2Var = (zk2) ko2Var.b(zk2.class);
        return new bm2((byte) 0);
    }
}
