package defpackage;

import j$.util.Objects;
public final class vgf implements wgf, qs2, tki {
    public final byte a;

    public vgf(byte b) {
        this.a = b;
    }

    public static final CharSequence a(Object obj) {
        Objects.requireNonNull(obj);
        if (obj instanceof CharSequence) {
            return (CharSequence) obj;
        }
        return obj.toString();
    }

    @Override
    public final Object q0(vn2 vn2Var) {
        switch (this.a) {
            case 1:
                return new Object();
            default:
                kk2 kk2Var = (kk2) vn2Var.b(kk2.class);
                return new ll2((byte) 0);
        }
    }

    @Override
    public final void E0() {
    }

    @Override
    public final void onFirstFrameRendered() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void A0(ygf ygfVar) {
    }

    @Override
    public final void e(ahf ahfVar) {
    }
}
