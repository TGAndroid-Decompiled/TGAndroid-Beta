package defpackage;
public final class bp4 implements Runnable {
    public final byte a;
    public final o0c b;

    public bp4(o0c o0cVar, byte b) {
        this.a = b;
        this.b = o0cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o0c o0cVar = this.b;
        switch (b) {
            case 0:
                xw7.e().k(279, o0cVar, Boolean.TRUE, null, -1);
                return;
            default:
                o0cVar.r();
                return;
        }
    }
}
