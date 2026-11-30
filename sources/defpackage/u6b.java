package defpackage;
public final class u6b implements Runnable {
    public final byte a;
    public final i7b b;

    public u6b(i7b i7bVar, byte b) {
        this.a = b;
        this.b = i7bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i7b i7bVar = this.b;
        switch (b) {
            case 0:
                i7bVar.n1.f();
                return;
            case 1:
                i7bVar.n1.f();
                return;
            case 2:
                i7bVar.dismiss();
                ot6.d0(i7bVar.a).i2(i7bVar.getContext(), i7bVar.M1, 1, i7bVar.F1, false, false);
                return;
            case 3:
                ce7.s1(i7bVar.a).H3("stickers", i7bVar.F1, 1, null);
                return;
            default:
                i7bVar.dismiss();
                ot6.d0(i7bVar.a).i2(i7bVar.getContext(), i7bVar.M1, 1, i7bVar.F1, false, false);
                return;
        }
    }
}
