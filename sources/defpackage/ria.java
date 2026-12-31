package defpackage;
public final class ria implements Runnable {
    public final byte a;
    public final tia b;

    public ria(tia tiaVar, byte b) {
        this.a = b;
        this.b = tiaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tia tiaVar = this.b;
        switch (b) {
            case 0:
                tiaVar.post(new ria(tiaVar, (byte) 1));
                return;
            default:
                tiaVar.f0.N0 = true;
                tiaVar.L.clear();
                tiaVar.M.clear();
                tiaVar.N.clear();
                tiaVar.invalidate();
                return;
        }
    }
}
