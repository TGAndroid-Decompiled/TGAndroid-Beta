package defpackage;
public final class mda implements Runnable {
    public final byte a;
    public final vda b;

    public mda(vda vdaVar, byte b) {
        this.a = b;
        this.b = vdaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vda vdaVar = this.b;
        switch (b) {
            case 0:
                vdaVar.V0(false);
                return;
            case 1:
                vdaVar.V0(true);
                return;
            case 2:
                p4b p4bVar = new p4b(vdaVar.getContext(), vdaVar.P1, vdaVar.Q1, vdaVar.H0, null);
                long j = vdaVar.T1.id;
                String str = vdaVar.W1;
                p4bVar.l3 = true;
                a7b.v(p4bVar.a, false).H(j, new qo9(p4bVar, str, (byte) 12));
                return;
            case 3:
                p00.W0(vdaVar.H0, vdaVar.getContext(), vdaVar.T1);
                return;
            case 4:
                new w8b(vdaVar.getContext(), vdaVar.H0).show();
                return;
            default:
                vdaVar.dismiss();
                return;
        }
    }
}
