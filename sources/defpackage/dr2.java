package defpackage;
public final class dr2 implements fy2 {
    public static final dr2 b = new dr2((byte) 0);
    public static final dr2 c = new dr2((byte) 1);
    public final byte a;

    public dr2(byte b2) {
        this.a = b2;
    }

    @Override
    public final sy2 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return z34.a;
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
