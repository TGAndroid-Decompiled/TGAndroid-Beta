package defpackage;
public final class or2 implements xy2 {
    public static final or2 b = new or2((byte) 0);
    public static final or2 c = new or2((byte) 1);
    public final byte a;

    public or2(byte b2) {
        this.a = b2;
    }

    @Override
    public final kz2 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return y44.a;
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
