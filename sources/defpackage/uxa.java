package defpackage;
public final class uxa implements Runnable {
    public final byte a;
    public final vxa b;
    public final int c;

    public uxa(vxa vxaVar, int i, byte b) {
        this.a = b;
        this.b = vxaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        vxa vxaVar = this.b;
        switch (b) {
            case 0:
                vxaVar.post(new uxa(vxaVar, i, (byte) 1));
                return;
            default:
                if (i == vxaVar.h) {
                    vxaVar.f = false;
                    vxaVar.d = true;
                    vxaVar.b();
                    return;
                }
                return;
        }
    }
}
