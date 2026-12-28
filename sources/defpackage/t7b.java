package defpackage;
public final class t7b implements Runnable {
    public final byte a;
    public final j8b b;

    public t7b(j8b j8bVar, byte b) {
        this.a = b;
        this.b = j8bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j8b j8bVar = this.b;
        switch (b) {
            case 0:
                j8bVar.M1 = true;
                j8bVar.A0(null);
                nm.i3(new t7b(j8bVar, (byte) 1), 240L);
                return;
            case 1:
                j8bVar.dismiss();
                return;
            default:
                y7b y7bVar = j8bVar.r1;
                y7bVar.J = false;
                y7bVar.invalidate();
                return;
        }
    }
}
