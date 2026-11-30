package defpackage;

import j$.util.Objects;
public final class pld implements dr2, eof {
    public static final CharSequence a(Object obj) {
        Objects.requireNonNull(obj);
        if (obj instanceof CharSequence) {
            return (CharSequence) obj;
        }
        return obj.toString();
    }

    @Override
    public final Object b0(km2 km2Var) {
        yi2 yi2Var = (yi2) km2Var.a(yi2.class);
        return new ak2((byte) 0);
    }
}
