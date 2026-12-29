package defpackage;
public final class ur2 implements wy2 {
    public static final ur2 b = new ur2((byte) 0);
    public static final ur2 c = new ur2((byte) 1);
    public final byte a;

    public ur2(byte b2) {
        this.a = b2;
    }

    @Override
    public final jz2 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return a64.a;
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
