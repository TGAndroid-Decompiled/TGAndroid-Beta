package defpackage;
public final class tde {
    public final byte a;

    public tde(byte b) {
        this.a = b;
    }

    public final int a(aee aeeVar, int i) {
        switch (this.a) {
            case 0:
            case 3:
            default:
                return Integer.MIN_VALUE;
            case 1:
                return 0;
            case 2:
                return i;
        }
    }

    public final int b(aee aeeVar, int i) {
        switch (this.a) {
            case 0:
                return Integer.MIN_VALUE;
            case 1:
            case 3:
            default:
                return 0;
            case 2:
                return i;
        }
    }

    public final int c(int i, int i2) {
        switch (this.a) {
            case 4:
                return i2;
            default:
                return i;
        }
    }
}
