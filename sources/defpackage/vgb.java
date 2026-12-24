package defpackage;
public final class vgb implements Runnable {
    public final byte a;
    public final wgb b;
    public final long c;

    public vgb(wgb wgbVar, long j, byte b) {
        this.a = b;
        this.b = wgbVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wgb wgbVar = this.b;
        switch (b) {
            case 0:
                wgbVar.q.c0(wgbVar.b, wgbVar.c, this.c, true, true, wgbVar.n);
                return;
            default:
                wgbVar.q.c0(wgbVar.b, wgbVar.c, this.c, true, true, wgbVar.n);
                return;
        }
    }
}
