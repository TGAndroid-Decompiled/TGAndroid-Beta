package defpackage;
public final class fva implements Runnable {
    public final byte a;
    public final sya b;
    public final long c;

    public fva(sya syaVar, long j, byte b) {
        this.a = b;
        this.b = syaVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        sya syaVar = this.b;
        switch (b) {
            case 0:
                syaVar.Z1(j);
                return;
            case 1:
                syaVar.Z1(j);
                return;
            case 2:
                dva dvaVar = syaVar.s3;
                syaVar.A2(1, true, null);
                if (j > 0) {
                    hl.r(dvaVar);
                    hl.d3(dvaVar);
                    return;
                }
                return;
            case 3:
                syaVar.Z1(j);
                return;
            case 4:
                syaVar.Z1(j);
                return;
            case 5:
                x2b x2bVar = new x2b(syaVar.getContext(), syaVar.J0, this.c, 10, null, new yaa(syaVar, new boolean[]{false}, (byte) 22), 0L);
                x2bVar.setOnDismissListener(new nwa(syaVar, (byte) 0));
                x2bVar.show();
                return;
            case 6:
                syaVar.V1(j);
                return;
            case 7:
                syaVar.Z1(j);
                return;
            case 8:
                syaVar.V1(j);
                return;
            case 9:
                syaVar.Z1(j);
                return;
            case 10:
                syaVar.V1(j);
                return;
            case 11:
                syaVar.Z1(j);
                return;
            default:
                syaVar.V1(j);
                return;
        }
    }
}
