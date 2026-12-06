package defpackage;
public final class sr2 implements bz2 {
    public static final sr2 b = new sr2((byte) 0);
    public static final sr2 c = new sr2((byte) 1);
    public final byte a;

    public sr2(byte b2) {
        this.a = b2;
    }

    @Override
    public final oz2 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return c54.a;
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
