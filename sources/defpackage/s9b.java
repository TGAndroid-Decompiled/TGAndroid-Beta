package defpackage;
public final class s9b implements Runnable {
    public final byte a;
    public final t9b b;

    public s9b(t9b t9bVar, byte b) {
        this.a = b;
        this.b = t9bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t9b t9bVar = this.b;
        switch (b) {
            case 0:
                u9b u9bVar = t9bVar.v;
                u9bVar.s = 0;
                u9bVar.requestLayout();
                v9b v9bVar = u9bVar.L;
                v9bVar.L(v9bVar.getWidth(), v9bVar.getHeight());
                v9bVar.requestLayout();
                return;
            case 1:
                u9b u9bVar2 = t9bVar.v;
                u9bVar2.s = 0;
                u9bVar2.requestLayout();
                v9b v9bVar2 = u9bVar2.L;
                v9bVar2.L(v9bVar2.getWidth(), v9bVar2.getHeight());
                v9bVar2.requestLayout();
                return;
            case 2:
                t9bVar.v.post(new s9b(t9bVar, (byte) 3));
                return;
            default:
                t9bVar.v.y = true;
                return;
        }
    }
}
