package defpackage;
public final class ena implements Runnable {
    public final byte a;
    public final nna b;

    public ena(nna nnaVar, byte b) {
        this.a = b;
        this.b = nnaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nna nnaVar = this.b;
        switch (b) {
            case 0:
                nnaVar.W0(false);
                return;
            case 1:
                nnaVar.W0(true);
                return;
            case 2:
                meb mebVar = new meb(nnaVar.getContext(), nnaVar.S1, nnaVar.T1, nnaVar.K0, null);
                long j = nnaVar.W1.id;
                String str = nnaVar.Z1;
                mebVar.r3 = true;
                ygb.v(mebVar.a, false).H(j, new vh9(mebVar, str, (byte) 16));
                return;
            case 3:
                v10.X0(nnaVar.K0, nnaVar.getContext(), nnaVar.W1);
                return;
            case 4:
                new tib(nnaVar.getContext(), nnaVar.K0).show();
                return;
            default:
                nnaVar.dismiss();
                return;
        }
    }
}
