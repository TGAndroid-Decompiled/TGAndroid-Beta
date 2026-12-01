package defpackage;
public final class rua implements Runnable {
    public final byte a;
    public final sua b;
    public final int c;

    public rua(sua suaVar, int i, byte b) {
        this.a = b;
        this.b = suaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        sua suaVar = this.b;
        switch (b) {
            case 0:
                suaVar.post(new rua(suaVar, i, (byte) 1));
                return;
            default:
                if (i == suaVar.h) {
                    suaVar.f = false;
                    suaVar.d = true;
                    suaVar.b();
                    return;
                }
                return;
        }
    }
}
