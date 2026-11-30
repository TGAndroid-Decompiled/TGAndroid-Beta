package defpackage;
public final class gq2 implements ix2 {
    public static final gq2 b = new gq2((byte) 0);
    public static final gq2 c = new gq2((byte) 1);
    public final byte a;

    public gq2(byte b2) {
        this.a = b2;
    }

    @Override
    public final vx2 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return d34.a;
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
