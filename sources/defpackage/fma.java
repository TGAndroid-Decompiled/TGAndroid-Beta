package defpackage;
public final class fma implements Runnable {
    public final byte a;
    public final xoa b;
    public final int c;

    public fma(xoa xoaVar, int i, byte b) {
        this.a = b;
        this.b = xoaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        xoa xoaVar = this.b;
        switch (b) {
            case 0:
                xoaVar.h.scrollBy(0, i);
                return;
            case 1:
                xoaVar.h.scrollBy(0, i);
                return;
            default:
                xoaVar.h.scrollBy(0, i);
                return;
        }
    }
}
