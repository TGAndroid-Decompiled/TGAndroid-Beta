package defpackage;
public final class rsb {
    public final byte a;

    public rsb(byte b) {
        this.a = b;
    }

    public final int a(ysb ysbVar, int i) {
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

    public final int b(ysb ysbVar, int i) {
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
