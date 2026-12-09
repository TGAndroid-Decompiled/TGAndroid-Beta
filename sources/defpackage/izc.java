package defpackage;
public final class izc implements Runnable {
    public final byte a;
    public final jzc b;

    public izc(jzc jzcVar, byte b) {
        this.a = b;
        this.b = jzcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jzc jzcVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new izc(jzcVar, (byte) 1));
                return;
            default:
                jzcVar.a();
                return;
        }
    }
}
