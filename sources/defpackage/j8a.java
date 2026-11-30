package defpackage;
public final class j8a implements Runnable {
    public final byte a;
    public final s8a b;

    public j8a(s8a s8aVar, byte b) {
        this.a = b;
        this.b = s8aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s8a s8aVar = this.b;
        switch (b) {
            case 0:
                s8aVar.b1(false);
                return;
            case 1:
                s8aVar.b1(true);
                return;
            case 2:
                sya syaVar = new sya(s8aVar.getContext(), s8aVar.T1, s8aVar.U1, s8aVar.J0, null);
                long j = s8aVar.X1.id;
                String str = s8aVar.a2;
                syaVar.l3 = true;
                e1b.v(syaVar.a, false).H(j, new wu9(syaVar, str, (byte) 9));
                return;
            case 3:
                ez.c1(s8aVar.J0, s8aVar.getContext(), s8aVar.X1);
                return;
            case 4:
                new y2b(s8aVar.getContext(), s8aVar.J0).show();
                return;
            default:
                s8aVar.dismiss();
                return;
        }
    }
}
