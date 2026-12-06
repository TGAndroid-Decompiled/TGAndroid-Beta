package defpackage;
public final class d7b implements Runnable {
    public final byte a;
    public final t7b b;

    public d7b(t7b t7bVar, byte b) {
        this.a = b;
        this.b = t7bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t7b t7bVar = this.b;
        switch (b) {
            case 0:
                t7bVar.J1 = true;
                t7bVar.z0(null);
                ul.f3(new d7b(t7bVar, (byte) 1), 240L);
                return;
            case 1:
                t7bVar.dismiss();
                return;
            default:
                i7b i7bVar = t7bVar.o1;
                i7bVar.G = false;
                i7bVar.invalidate();
                return;
        }
    }
}
