package defpackage;

import j$.util.Objects;
public final class kwd implements mv2, l7g {
    public final byte a;

    public static final CharSequence a(Object obj) {
        Objects.requireNonNull(obj);
        if (obj instanceof CharSequence) {
            return (CharSequence) obj;
        }
        return obj.toString();
    }

    @Override
    public final Object w(rq2 rq2Var) {
        switch (this.a) {
            case 0:
                return new Object();
            default:
                fn2 fn2Var = (fn2) rq2Var.a(fn2.class);
                return new ho2((byte) 0);
        }
    }
}
