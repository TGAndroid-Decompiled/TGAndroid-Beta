package defpackage;
public final class j7a implements Runnable {
    public final byte a;
    public final s7a b;

    public j7a(s7a s7aVar, byte b) {
        this.a = b;
        this.b = s7aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s7a s7aVar = this.b;
        switch (b) {
            case 0:
                s7aVar.b1(false);
                return;
            case 1:
                s7aVar.b1(true);
                return;
            case 2:
                sxa sxaVar = new sxa(s7aVar.getContext(), s7aVar.T1, s7aVar.U1, s7aVar.J0, null);
                long j = s7aVar.X1.id;
                String str = s7aVar.a2;
                sxaVar.l3 = true;
                e0b.v(sxaVar.a, false).H(j, new xt9(sxaVar, str, (byte) 9));
                return;
            case 3:
                e00.c1(s7aVar.J0, s7aVar.getContext(), s7aVar.X1);
                return;
            case 4:
                new y1b(s7aVar.getContext(), s7aVar.J0).show();
                return;
            default:
                s7aVar.dismiss();
                return;
        }
    }
}
