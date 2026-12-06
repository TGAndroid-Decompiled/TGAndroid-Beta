package defpackage;
public final class aza implements Runnable {
    public final byte a;
    public final m2b b;
    public final long c;

    public aza(m2b m2bVar, long j, byte b) {
        this.a = b;
        this.b = m2bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        m2b m2bVar = this.b;
        switch (b) {
            case 0:
                m2bVar.T1(j);
                return;
            case 1:
                m2bVar.T1(j);
                return;
            case 2:
                yya yyaVar = m2bVar.o3;
                m2bVar.u2(1, true, null);
                if (j > 0) {
                    ul.r(yyaVar);
                    ul.e3(yyaVar);
                    return;
                }
                return;
            case 3:
                m2bVar.T1(j);
                return;
            case 4:
                m2bVar.T1(j);
                return;
            case 5:
                q6b q6bVar = new q6b(m2bVar.getContext(), m2bVar.H0, this.c, 10, null, new yza(m2bVar, new boolean[]{false}, (byte) 4), 0L);
                q6bVar.setOnDismissListener(new h0b(m2bVar, (byte) 0));
                q6bVar.show();
                return;
            case 6:
                m2bVar.P1(j);
                return;
            case 7:
                m2bVar.T1(j);
                return;
            case 8:
                m2bVar.P1(j);
                return;
            case 9:
                m2bVar.T1(j);
                return;
            case 10:
                m2bVar.P1(j);
                return;
            case 11:
                m2bVar.T1(j);
                return;
            default:
                m2bVar.P1(j);
                return;
        }
    }
}
