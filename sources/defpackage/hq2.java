package defpackage;
public final class hq2 implements kx2 {
    public static final hq2 b = new hq2((byte) 0);
    public static final hq2 c = new hq2((byte) 1);
    public final byte a;

    public hq2(byte b2) {
        this.a = b2;
    }

    @Override
    public final xx2 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return g34.a;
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
