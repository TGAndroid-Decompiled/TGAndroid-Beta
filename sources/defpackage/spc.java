package defpackage;
public final class spc implements Runnable {
    public final byte a;
    public final xpc b;
    public final int c;

    public spc(xpc xpcVar, int i, byte b) {
        this.a = b;
        this.b = xpcVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        xpc xpcVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new spc(xpcVar, i, (byte) 2));
                return;
            case 1:
                gl.d3(new spc(xpcVar, i, (byte) 3));
                return;
            case 2:
                xpcVar.c(i);
                return;
            default:
                xpcVar.a(i);
                return;
        }
    }
}
