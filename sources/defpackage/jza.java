package defpackage;
public final class jza implements Runnable {
    public final byte a;
    public final lza b;
    public final int c;

    public jza(lza lzaVar, int i, byte b) {
        this.a = b;
        this.b = lzaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        lza lzaVar = this.b;
        switch (b) {
            case 0:
                lzaVar.post(new jza(lzaVar, i, (byte) 1));
                return;
            default:
                if (i == lzaVar.h) {
                    lzaVar.f = false;
                    lzaVar.d = true;
                    lzaVar.b();
                    return;
                }
                return;
        }
    }
}
