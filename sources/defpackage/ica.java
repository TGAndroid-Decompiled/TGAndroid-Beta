package defpackage;
public final class ica implements Runnable {
    public final byte a;
    public final rca b;

    public ica(rca rcaVar, byte b) {
        this.a = b;
        this.b = rcaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rca rcaVar = this.b;
        switch (b) {
            case 0:
                rcaVar.V0(false);
                return;
            case 1:
                rcaVar.V0(true);
                return;
            case 2:
                d3b d3bVar = new d3b(rcaVar.getContext(), rcaVar.P1, rcaVar.Q1, rcaVar.H0, null);
                long j = rcaVar.T1.id;
                String str = rcaVar.W1;
                d3bVar.l3 = true;
                o5b.v(d3bVar.a, false).H(j, new yn9(d3bVar, str, (byte) 11));
                return;
            case 3:
                o00.W0(rcaVar.H0, rcaVar.getContext(), rcaVar.T1);
                return;
            case 4:
                new j7b(rcaVar.getContext(), rcaVar.H0).show();
                return;
            default:
                rcaVar.dismiss();
                return;
        }
    }
}
