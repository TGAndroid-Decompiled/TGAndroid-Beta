package defpackage;
public final class is2 implements qz2 {
    public static final is2 b = new is2((byte) 0);
    public static final is2 c = new is2((byte) 1);
    public final byte a;

    public is2(byte b2) {
        this.a = b2;
    }

    @Override
    public final d03 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return s54.a;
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
