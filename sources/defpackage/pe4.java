package defpackage;
public final class pe4 implements Runnable {
    public final byte a;
    public final int[] b;
    public final int c;

    public pe4(int[] iArr, int i) {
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
                ue4.k.d(i, iArr[0], 0, false);
                return;
            case 1:
                nm.h3(new pe4((byte) 2, i, iArr));
                return;
            default:
                int i2 = iArr[0];
                if (i2 != 0) {
                    ue4.a(ue4.k.d(i, i2, 0, false));
                    return;
                }
                return;
        }
    }

    public pe4(byte b, int i, int[] iArr) {
        this.a = b;
        this.b = iArr;
        this.c = i;
    }
}
