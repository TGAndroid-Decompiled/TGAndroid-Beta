package defpackage;
public final class ema implements Runnable {
    public final byte a;
    public final nma b;

    public ema(nma nmaVar, byte b) {
        this.a = b;
        this.b = nmaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nma nmaVar = this.b;
        switch (b) {
            case 0:
                nmaVar.W0(false);
                return;
            case 1:
                nmaVar.W0(true);
                return;
            case 2:
                ndb ndbVar = new ndb(nmaVar.getContext(), nmaVar.S1, nmaVar.T1, nmaVar.K0, null);
                long j = nmaVar.W1.id;
                String str = nmaVar.Z1;
                ndbVar.r3 = true;
                zfb.v(ndbVar.a, false).H(j, new ut9(ndbVar, str, (byte) 15));
                return;
            case 3:
                v10.X0(nmaVar.K0, nmaVar.getContext(), nmaVar.W1);
                return;
            case 4:
                new uhb(nmaVar.getContext(), nmaVar.K0).show();
                return;
            default:
                nmaVar.dismiss();
                return;
        }
    }
}
