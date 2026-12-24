package defpackage;
public final class gs2 implements nz2 {
    public static final gs2 b = new gs2((byte) 0);
    public static final gs2 c = new gs2((byte) 1);
    public final byte a;

    public gs2(byte b2) {
        this.a = b2;
    }

    @Override
    public final a03 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return t54.a;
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
