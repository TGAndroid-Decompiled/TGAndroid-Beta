package defpackage;
public final class ou2 implements v13 {
    public static final ou2 b = new ou2((byte) 0);
    public static final ou2 c = new ou2((byte) 1);
    public final byte a;

    public ou2(byte b2) {
        this.a = b2;
    }

    @Override
    public final i23 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return t94.a;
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
