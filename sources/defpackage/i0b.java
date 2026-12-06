package defpackage;
public final class i0b implements Runnable {
    public final byte a;
    public final m2b b;

    public i0b(m2b m2bVar, byte b) {
        this.a = b;
        this.b = m2bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m2b m2bVar = this.b;
        switch (b) {
            case 0:
                m2bVar.V1();
                return;
            case 1:
                m2bVar.onBackPressed();
                return;
            default:
                new gi5(m2bVar.getContext()).show();
                return;
        }
    }
}
