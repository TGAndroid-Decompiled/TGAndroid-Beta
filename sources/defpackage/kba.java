package defpackage;
public final class kba implements Runnable {
    public final byte a;
    public final tba b;

    public kba(tba tbaVar, byte b) {
        this.a = b;
        this.b = tbaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tba tbaVar = this.b;
        switch (b) {
            case 0:
                tbaVar.V0(false);
                return;
            case 1:
                tbaVar.V0(true);
                return;
            case 2:
                d2b d2bVar = new d2b(tbaVar.getContext(), tbaVar.P1, tbaVar.Q1, tbaVar.H0, null);
                long j = tbaVar.T1.id;
                String str = tbaVar.W1;
                d2bVar.h3 = true;
                o4b.v(d2bVar.a, false).H(j, new xx9(d2bVar, str, (byte) 9));
                return;
            case 3:
                e00.W0(tbaVar.H0, tbaVar.getContext(), tbaVar.T1);
                return;
            case 4:
                new i6b(tbaVar.getContext(), tbaVar.H0).show();
                return;
            default:
                tbaVar.dismiss();
                return;
        }
    }
}
