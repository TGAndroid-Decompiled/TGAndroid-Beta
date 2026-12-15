package defpackage;
public final class sda implements Runnable {
    public final byte a;
    public final bea b;

    public sda(bea beaVar, byte b) {
        this.a = b;
        this.b = beaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bea beaVar = this.b;
        switch (b) {
            case 0:
                beaVar.V0(false);
                return;
            case 1:
                beaVar.V0(true);
                return;
            case 2:
                v4b v4bVar = new v4b(beaVar.getContext(), beaVar.P1, beaVar.Q1, beaVar.H0, null);
                long j = beaVar.T1.id;
                String str = beaVar.W1;
                v4bVar.l3 = true;
                g7b.v(v4bVar.a, false).H(j, new wo9(v4bVar, str, (byte) 12));
                return;
            case 3:
                p00.W0(beaVar.H0, beaVar.getContext(), beaVar.T1);
                return;
            case 4:
                new c9b(beaVar.getContext(), beaVar.H0).show();
                return;
            default:
                beaVar.dismiss();
                return;
        }
    }
}
