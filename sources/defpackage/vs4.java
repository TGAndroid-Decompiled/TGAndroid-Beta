package defpackage;
public final class vs4 implements Runnable {
    public final byte a;
    public final i6c b;

    public vs4(i6c i6cVar, byte b) {
        this.a = b;
        this.b = i6cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i6c i6cVar = this.b;
        switch (b) {
            case 0:
                v18.e().k(276, i6cVar, Boolean.TRUE, null, -1);
                return;
            default:
                i6cVar.r();
                return;
        }
    }
}
