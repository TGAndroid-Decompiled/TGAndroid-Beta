package defpackage;
public final class k9b implements Runnable {
    public final byte a;
    public final aab b;

    public k9b(aab aabVar, byte b) {
        this.a = b;
        this.b = aabVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        aab aabVar = this.b;
        switch (b) {
            case 0:
                aabVar.J1 = true;
                aabVar.z0(null);
                bm.g3(new k9b(aabVar, (byte) 1), 240L);
                return;
            case 1:
                aabVar.dismiss();
                return;
            default:
                p9b p9bVar = aabVar.o1;
                p9bVar.G = false;
                p9bVar.invalidate();
                return;
        }
    }
}
