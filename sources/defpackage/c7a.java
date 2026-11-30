package defpackage;
public final class c7a implements Runnable {
    public final byte a;
    public final l7a b;

    public c7a(l7a l7aVar, byte b) {
        this.a = b;
        this.b = l7aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l7a l7aVar = this.b;
        switch (b) {
            case 0:
                l7aVar.b1(false);
                return;
            case 1:
                l7aVar.b1(true);
                return;
            case 2:
                kxa kxaVar = new kxa(l7aVar.getContext(), l7aVar.T1, l7aVar.U1, l7aVar.J0, null);
                long j = l7aVar.X1.id;
                String str = l7aVar.a2;
                kxaVar.l3 = true;
                wza.v(kxaVar.a, false).H(j, new tw9(kxaVar, str, (byte) 8));
                return;
            case 3:
                ez.c1(l7aVar.J0, l7aVar.getContext(), l7aVar.X1);
                return;
            case 4:
                new s1b(l7aVar.getContext(), l7aVar.J0).show();
                return;
            default:
                l7aVar.dismiss();
                return;
        }
    }
}
