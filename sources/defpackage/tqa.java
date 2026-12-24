package defpackage;
public final class tqa implements Runnable {
    public final byte a;
    public final gta b;
    public final int c;

    public tqa(gta gtaVar, int i, byte b) {
        this.a = b;
        this.b = gtaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        gta gtaVar = this.b;
        switch (b) {
            case 0:
                gtaVar.h.scrollBy(0, i);
                return;
            case 1:
                gtaVar.h.scrollBy(0, i);
                return;
            default:
                gtaVar.h.scrollBy(0, i);
                return;
        }
    }
}
