package defpackage;
public final class pda implements Runnable {
    public final byte a;
    public final yda b;

    public pda(yda ydaVar, byte b) {
        this.a = b;
        this.b = ydaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yda ydaVar = this.b;
        switch (b) {
            case 0:
                ydaVar.V0(false);
                return;
            case 1:
                ydaVar.V0(true);
                return;
            case 2:
                s4b s4bVar = new s4b(ydaVar.getContext(), ydaVar.P1, ydaVar.Q1, ydaVar.H0, null);
                long j = ydaVar.T1.id;
                String str = ydaVar.W1;
                s4bVar.l3 = true;
                d7b.v(s4bVar.a, false).H(j, new to9(s4bVar, str, (byte) 12));
                return;
            case 3:
                p00.W0(ydaVar.H0, ydaVar.getContext(), ydaVar.T1);
                return;
            case 4:
                new z8b(ydaVar.getContext(), ydaVar.H0).show();
                return;
            default:
                ydaVar.dismiss();
                return;
        }
    }
}
