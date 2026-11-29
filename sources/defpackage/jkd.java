package defpackage;

import j$.util.Objects;
public final class jkd implements zr2, ymf {
    public static final CharSequence a(Object obj) {
        Objects.requireNonNull(obj);
        if (obj instanceof CharSequence) {
            return (CharSequence) obj;
        }
        return obj.toString();
    }

    @Override
    public final Object b0(hn2 hn2Var) {
        wj2 wj2Var = (wj2) hn2Var.a(wj2.class);
        return new yk2((byte) 0);
    }
}
