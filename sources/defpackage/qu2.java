package defpackage;
public final class qu2 implements x13 {
    public static final qu2 b = new qu2((byte) 0);
    public static final qu2 c = new qu2((byte) 1);
    public final byte a;

    public qu2(byte b2) {
        this.a = b2;
    }

    @Override
    public final k23 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return v94.a;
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
