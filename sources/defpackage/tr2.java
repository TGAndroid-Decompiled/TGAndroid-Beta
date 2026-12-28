package defpackage;
public final class tr2 implements uy2 {
    public static final tr2 b = new tr2((byte) 0);
    public static final tr2 c = new tr2((byte) 1);
    public final byte a;

    public tr2(byte b2) {
        this.a = b2;
    }

    @Override
    public final hz2 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return z54.a;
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
