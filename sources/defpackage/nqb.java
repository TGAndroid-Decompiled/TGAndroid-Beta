package defpackage;
public final class nqb implements Runnable {
    public final byte a;
    public final oqb b;

    public nqb(oqb oqbVar, byte b) {
        this.a = b;
        this.b = oqbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oqb oqbVar = this.b;
        switch (b) {
            case 0:
                pqb pqbVar = oqbVar.v;
                pqbVar.s = 0;
                pqbVar.requestLayout();
                qqb qqbVar = pqbVar.O;
                qqbVar.L(qqbVar.getWidth(), qqbVar.getHeight());
                qqbVar.requestLayout();
                return;
            case 1:
                pqb pqbVar2 = oqbVar.v;
                pqbVar2.s = 0;
                pqbVar2.requestLayout();
                qqb qqbVar2 = pqbVar2.O;
                qqbVar2.L(qqbVar2.getWidth(), qqbVar2.getHeight());
                qqbVar2.requestLayout();
                return;
            case 2:
                oqbVar.v.post(new nqb(oqbVar, (byte) 3));
                return;
            default:
                oqbVar.v.y = true;
                return;
        }
    }
}
