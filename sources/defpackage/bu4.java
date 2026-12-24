package defpackage;
public final class bu4 implements Runnable {
    public final byte a;
    public final k8c b;

    public bu4(k8c k8cVar, byte b) {
        this.a = b;
        this.b = k8cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k8c k8cVar = this.b;
        switch (b) {
            case 0:
                j38.e().k(280, k8cVar, Boolean.TRUE, null, -1);
                return;
            default:
                k8cVar.r();
                return;
        }
    }
}
