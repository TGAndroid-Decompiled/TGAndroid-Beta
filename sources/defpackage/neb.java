package defpackage;
public final class neb implements Runnable {
    public final byte a;
    public final oeb b;

    public neb(oeb oebVar, byte b) {
        this.a = b;
        this.b = oebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oeb oebVar = this.b;
        switch (b) {
            case 0:
                peb pebVar = oebVar.v;
                pebVar.s = 0;
                pebVar.requestLayout();
                qeb qebVar = pebVar.L;
                qebVar.L(qebVar.getWidth(), qebVar.getHeight());
                qebVar.requestLayout();
                return;
            case 1:
                peb pebVar2 = oebVar.v;
                pebVar2.s = 0;
                pebVar2.requestLayout();
                qeb qebVar2 = pebVar2.L;
                qebVar2.L(qebVar2.getWidth(), qebVar2.getHeight());
                qebVar2.requestLayout();
                return;
            case 2:
                oebVar.v.post(new neb(oebVar, (byte) 3));
                return;
            default:
                oebVar.v.y = true;
                return;
        }
    }
}
