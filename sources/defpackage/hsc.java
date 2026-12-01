package defpackage;
public final class hsc implements Runnable {
    public final byte a;
    public final msc b;
    public final int c;

    public hsc(msc mscVar, int i, byte b) {
        this.a = b;
        this.b = mscVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        msc mscVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new hsc(mscVar, i, (byte) 2));
                return;
            case 1:
                gl.d3(new hsc(mscVar, i, (byte) 3));
                return;
            case 2:
                mscVar.c(i);
                return;
            default:
                mscVar.a(i);
                return;
        }
    }
}
