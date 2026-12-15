package defpackage;
public final class qda implements Runnable {
    public final byte a;
    public final zda b;

    public qda(zda zdaVar, byte b) {
        this.a = b;
        this.b = zdaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zda zdaVar = this.b;
        switch (b) {
            case 0:
                zdaVar.V0(false);
                return;
            case 1:
                zdaVar.V0(true);
                return;
            case 2:
                t4b t4bVar = new t4b(zdaVar.getContext(), zdaVar.P1, zdaVar.Q1, zdaVar.H0, null);
                long j = zdaVar.T1.id;
                String str = zdaVar.W1;
                t4bVar.l3 = true;
                e7b.v(t4bVar.a, false).H(j, new uo9(t4bVar, str, (byte) 12));
                return;
            case 3:
                p00.W0(zdaVar.H0, zdaVar.getContext(), zdaVar.T1);
                return;
            case 4:
                new a9b(zdaVar.getContext(), zdaVar.H0).show();
                return;
            default:
                zdaVar.dismiss();
                return;
        }
    }
}
