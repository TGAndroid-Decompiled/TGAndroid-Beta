package defpackage;
public final class u7b implements Runnable {
    public final byte a;
    public final k8b b;

    public u7b(k8b k8bVar, byte b) {
        this.a = b;
        this.b = k8bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k8b k8bVar = this.b;
        switch (b) {
            case 0:
                k8bVar.J1 = true;
                k8bVar.z0(null);
                am.g3(new u7b(k8bVar, (byte) 1), 240L);
                return;
            case 1:
                k8bVar.dismiss();
                return;
            default:
                z7b z7bVar = k8bVar.o1;
                z7bVar.G = false;
                z7bVar.invalidate();
                return;
        }
    }
}
