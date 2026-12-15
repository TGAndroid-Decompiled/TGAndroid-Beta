package defpackage;
public final class n9b implements Runnable {
    public final byte a;
    public final dab b;

    public n9b(dab dabVar, byte b) {
        this.a = b;
        this.b = dabVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dab dabVar = this.b;
        switch (b) {
            case 0:
                dabVar.J1 = true;
                dabVar.z0(null);
                bm.g3(new n9b(dabVar, (byte) 1), 240L);
                return;
            case 1:
                dabVar.dismiss();
                return;
            default:
                s9b s9bVar = dabVar.o1;
                s9bVar.G = false;
                s9bVar.invalidate();
                return;
        }
    }
}
