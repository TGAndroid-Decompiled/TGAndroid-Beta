package defpackage;
public final class oea implements Runnable {
    public final byte a;
    public final xea b;

    public oea(xea xeaVar, byte b) {
        this.a = b;
        this.b = xeaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xea xeaVar = this.b;
        switch (b) {
            case 0:
                xeaVar.W0(false);
                return;
            case 1:
                xeaVar.W0(true);
                return;
            case 2:
                v4b v4bVar = new v4b(xeaVar.getContext(), xeaVar.S1, xeaVar.T1, xeaVar.K0, null);
                long j = xeaVar.W1.id;
                String str = xeaVar.Z1;
                v4bVar.r3 = true;
                h7b.v(v4bVar.a, false).H(j, new yn9(v4bVar, str, (byte) 14));
                return;
            case 3:
                e10.X0(xeaVar.K0, xeaVar.getContext(), xeaVar.W1);
                return;
            case 4:
                new b9b(xeaVar.getContext(), xeaVar.K0).show();
                return;
            default:
                xeaVar.dismiss();
                return;
        }
    }
}
