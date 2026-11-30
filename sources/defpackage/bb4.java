package defpackage;
public final class bb4 implements Runnable {
    public final byte a;
    public final int[] b;
    public final int c;

    public bb4(int[] iArr, int i) {
        this.a = (byte) 0;
        this.c = i;
        this.b = iArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        int[] iArr = this.b;
        switch (b) {
            case 0:
                gb4.j.d(i, iArr[0], 0, false);
                return;
            case 1:
                hl.d3(new bb4((byte) 2, i, iArr));
                return;
            default:
                int i2 = iArr[0];
                if (i2 != 0) {
                    gb4.a(gb4.j.d(i, i2, 0, false));
                    return;
                }
                return;
        }
    }

    public bb4(byte b, int i, int[] iArr) {
        this.a = b;
        this.b = iArr;
        this.c = i;
    }
}
