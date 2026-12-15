package defpackage;
public final class l9b implements Runnable {
    public final byte a;
    public final bab b;

    public l9b(bab babVar, byte b) {
        this.a = b;
        this.b = babVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bab babVar = this.b;
        switch (b) {
            case 0:
                babVar.J1 = true;
                babVar.z0(null);
                bm.g3(new l9b(babVar, (byte) 1), 240L);
                return;
            case 1:
                babVar.dismiss();
                return;
            default:
                q9b q9bVar = babVar.o1;
                q9bVar.G = false;
                q9bVar.invalidate();
                return;
        }
    }
}
