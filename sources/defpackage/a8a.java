package defpackage;
public final class a8a implements Runnable {
    public final byte a;
    public final int[] b;
    public final Runnable c;

    public a8a(int[] iArr, Runnable runnable, byte b) {
        this.a = b;
        this.b = iArr;
        this.c = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        int[] iArr = this.b;
        switch (b) {
            case 0:
                an.h3(new a8a(iArr, runnable, (byte) 1));
                return;
            default:
                int i = iArr[0] - 1;
                iArr[0] = i;
                if (i == 0 && runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
