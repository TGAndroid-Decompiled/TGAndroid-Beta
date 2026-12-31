package defpackage;
public final class kua implements Runnable {
    public final byte a;
    public final zxa b;
    public final long c;

    public kua(zxa zxaVar, long j, byte b) {
        this.a = b;
        this.b = zxaVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        zxa zxaVar = this.b;
        switch (b) {
            case 0:
                zxaVar.Z1(j);
                return;
            case 1:
                zxaVar.Z1(j);
                return;
            case 2:
                zxaVar.Z1(j);
                return;
            case 3:
                zxaVar.V1(j);
                return;
            case 4:
                rua ruaVar = zxaVar.y3;
                zxaVar.E2(1, true, null);
                if (j > 0) {
                    pm.r(ruaVar);
                    pm.h3(ruaVar);
                    return;
                }
                return;
            case 5:
                zxaVar.Z1(j);
                return;
            case 6:
                c2b c2bVar = new c2b(zxaVar.getContext(), zxaVar.K0, this.c, 10, null, new jua(zxaVar, new boolean[]{false}, (byte) 11), 0L);
                c2bVar.setOnDismissListener(new yva(zxaVar, (byte) 0));
                c2bVar.show();
                return;
            case 7:
                zxaVar.Z1(j);
                return;
            case 8:
                zxaVar.V1(j);
                return;
            case 9:
                zxaVar.Z1(j);
                return;
            case 10:
                zxaVar.V1(j);
                return;
            case 11:
                zxaVar.Z1(j);
                return;
            default:
                zxaVar.V1(j);
                return;
        }
    }
}
