package defpackage;
public final class gua implements Runnable {
    public final byte a;
    public final sxa b;
    public final long c;

    public gua(sxa sxaVar, long j, byte b) {
        this.a = b;
        this.b = sxaVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        sxa sxaVar = this.b;
        switch (b) {
            case 0:
                sxaVar.Z1(j);
                return;
            case 1:
                sxaVar.Z1(j);
                return;
            case 2:
                eua euaVar = sxaVar.s3;
                sxaVar.A2(1, true, null);
                if (j > 0) {
                    hm.r(euaVar);
                    hm.c3(euaVar);
                    return;
                }
                return;
            case 3:
                sxaVar.Z1(j);
                return;
            case 4:
                sxaVar.Z1(j);
                return;
            case 5:
                x1b x1bVar = new x1b(sxaVar.getContext(), sxaVar.J0, this.c, 10, null, new naa(sxaVar, new boolean[]{false}, (byte) 19), 0L);
                x1bVar.setOnDismissListener(new mva(sxaVar, (byte) 0));
                x1bVar.show();
                return;
            case 6:
                sxaVar.V1(j);
                return;
            case 7:
                sxaVar.Z1(j);
                return;
            case 8:
                sxaVar.V1(j);
                return;
            case 9:
                sxaVar.Z1(j);
                return;
            case 10:
                sxaVar.V1(j);
                return;
            case 11:
                sxaVar.Z1(j);
                return;
            default:
                sxaVar.V1(j);
                return;
        }
    }
}
