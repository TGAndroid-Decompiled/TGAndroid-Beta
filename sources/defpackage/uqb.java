package defpackage;
public final class uqb implements Runnable {
    public final byte a;
    public final vqb b;

    public uqb(vqb vqbVar, byte b) {
        this.a = b;
        this.b = vqbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vqb vqbVar = this.b;
        switch (b) {
            case 0:
                wqb wqbVar = vqbVar.v;
                wqbVar.s = 0;
                wqbVar.requestLayout();
                xqb xqbVar = wqbVar.O;
                xqbVar.L(xqbVar.getWidth(), xqbVar.getHeight());
                xqbVar.requestLayout();
                return;
            case 1:
                wqb wqbVar2 = vqbVar.v;
                wqbVar2.s = 0;
                wqbVar2.requestLayout();
                xqb xqbVar2 = wqbVar2.O;
                xqbVar2.L(xqbVar2.getWidth(), xqbVar2.getHeight());
                xqbVar2.requestLayout();
                return;
            case 2:
                vqbVar.v.post(new uqb(vqbVar, (byte) 3));
                return;
            default:
                vqbVar.v.y = true;
                return;
        }
    }
}
