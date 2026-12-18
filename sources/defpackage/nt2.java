package defpackage;
public final class nt2 implements v03 {
    public static final nt2 b = new nt2((byte) 0);
    public static final nt2 c = new nt2((byte) 1);
    public final byte a;

    public nt2(byte b2) {
        this.a = b2;
    }

    @Override
    public final i13 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return o84.a;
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
