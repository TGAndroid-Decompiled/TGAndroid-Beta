package defpackage;
public final class vba implements Runnable {
    public final byte a;
    public final eca b;

    public vba(eca ecaVar, byte b) {
        this.a = b;
        this.b = ecaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eca ecaVar = this.b;
        switch (b) {
            case 0:
                ecaVar.V0(false);
                return;
            case 1:
                ecaVar.V0(true);
                return;
            case 2:
                m2b m2bVar = new m2b(ecaVar.getContext(), ecaVar.P1, ecaVar.Q1, ecaVar.H0, null);
                long j = ecaVar.T1.id;
                String str = ecaVar.W1;
                m2bVar.h3 = true;
                x4b.v(m2bVar.a, false).H(j, new iy9(m2bVar, str, (byte) 9));
                return;
            case 3:
                j00.W0(ecaVar.H0, ecaVar.getContext(), ecaVar.T1);
                return;
            case 4:
                new r6b(ecaVar.getContext(), ecaVar.H0).show();
                return;
            default:
                ecaVar.dismiss();
                return;
        }
    }
}
