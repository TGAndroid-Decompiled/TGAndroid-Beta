package defpackage;
public final class csc implements Runnable {
    public final byte a;
    public final hsc b;
    public final int c;

    public csc(hsc hscVar, int i, byte b) {
        this.a = b;
        this.b = hscVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        hsc hscVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new csc(hscVar, i, (byte) 2));
                return;
            case 1:
                gl.d3(new csc(hscVar, i, (byte) 3));
                return;
            case 2:
                hscVar.c(i);
                return;
            default:
                hscVar.a(i);
                return;
        }
    }
}
