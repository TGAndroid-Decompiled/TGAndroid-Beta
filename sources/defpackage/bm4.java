package defpackage;
public final class bm4 implements Runnable {
    public final byte a;
    public final oqb b;

    public bm4(oqb oqbVar, byte b) {
        this.a = b;
        this.b = oqbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oqb oqbVar = this.b;
        switch (b) {
            case 0:
                ep7.e().k(274, oqbVar, Boolean.TRUE, null, -1);
                return;
            default:
                oqbVar.r();
                return;
        }
    }
}
