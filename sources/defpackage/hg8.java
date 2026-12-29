package defpackage;
public final class hg8 implements Runnable {
    public final byte a;
    public final xjb b;

    public hg8(xjb xjbVar, byte b) {
        this.a = b;
        this.b = xjbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xjb xjbVar = this.b;
        switch (b) {
            case 0:
                xjbVar.dismiss();
                return;
            case 1:
                xjbVar.dismiss();
                return;
            default:
                xjbVar.onBackPressed();
                return;
        }
    }
}
