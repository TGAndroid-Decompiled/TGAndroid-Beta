package defpackage;
public final class eq2 implements hx2 {
    public static final eq2 b = new eq2((byte) 0);
    public static final eq2 c = new eq2((byte) 1);
    public final byte a;

    public eq2(byte b2) {
        this.a = b2;
    }

    @Override
    public final ux2 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return c44.a;
        }
    }

    @Override
    public final void resumeWith(Object obj) {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "This continuation is already complete";
            default:
                return super.toString();
        }
    }

    private final void a(Object obj) {
    }
}
