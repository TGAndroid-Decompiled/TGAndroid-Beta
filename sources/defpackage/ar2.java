package defpackage;
public final class ar2 implements dy2 {
    public static final ar2 b = new ar2((byte) 0);
    public static final ar2 c = new ar2((byte) 1);
    public final byte a;

    public ar2(byte b2) {
        this.a = b2;
    }

    @Override
    public final qy2 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return d44.a;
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
