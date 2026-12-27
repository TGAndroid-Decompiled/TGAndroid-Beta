package defpackage;
public final class kge implements Runnable {
    public final byte a;
    public final sge b;

    public kge(sge sgeVar, byte b) {
        this.a = b;
        this.b = sgeVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sge sgeVar = this.b;
        switch (b) {
            case 0:
                sgeVar.S1.O(true);
                return;
            default:
                sgeVar.S1.O(false);
                return;
        }
    }
}
