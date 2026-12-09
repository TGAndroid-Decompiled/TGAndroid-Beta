package defpackage;
public final class rvb implements Runnable {
    public final byte a;
    public final tvb b;
    public final svb c;

    public rvb(tvb tvbVar, svb svbVar, byte b) {
        this.a = b;
        this.b = tvbVar;
        this.c = svbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        svb svbVar = this.c;
        tvb tvbVar = this.b;
        switch (b) {
            case 0:
                tvbVar.a(svbVar);
                return;
            case 1:
                tvbVar.a(svbVar);
                return;
            default:
                tvbVar.a(svbVar);
                return;
        }
    }
}
