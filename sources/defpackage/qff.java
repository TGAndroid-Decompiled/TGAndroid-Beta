package defpackage;

import j$.util.Objects;
public final class qff implements ev2, sqh {
    public final byte a;

    public static final CharSequence a(Object obj) {
        Objects.requireNonNull(obj);
        if (obj instanceof CharSequence) {
            return (CharSequence) obj;
        }
        return obj.toString();
    }

    @Override
    public final Object x(jq2 jq2Var) {
        switch (this.a) {
            case 0:
                return new Object();
            default:
                xm2 xm2Var = (xm2) jq2Var.a(xm2.class);
                return new zn2((byte) 0);
        }
    }
}
