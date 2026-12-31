package defpackage;
public final class uif implements Runnable {
    public final byte a;
    public final ajf b;

    public uif(ajf ajfVar, byte b) {
        this.a = b;
        this.b = ajfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ajf ajfVar = this.b;
        switch (b) {
            case 0:
                ajfVar.S1.O(true);
                return;
            default:
                ajfVar.S1.O(false);
                return;
        }
    }
}
