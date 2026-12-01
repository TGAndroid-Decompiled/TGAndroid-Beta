package defpackage;
public final class kwa implements Runnable {
    public final byte a;
    public final xza b;
    public final long c;

    public kwa(xza xzaVar, long j, byte b) {
        this.a = b;
        this.b = xzaVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        xza xzaVar = this.b;
        switch (b) {
            case 0:
                xzaVar.T1(j);
                return;
            case 1:
                xzaVar.T1(j);
                return;
            case 2:
                iwa iwaVar = xzaVar.o3;
                xzaVar.u2(1, true, null);
                if (j > 0) {
                    gl.r(iwaVar);
                    gl.d3(iwaVar);
                    return;
                }
                return;
            case 3:
                xzaVar.T1(j);
                return;
            case 4:
                xzaVar.T1(j);
                return;
            case 5:
                c4b c4bVar = new c4b(xzaVar.getContext(), xzaVar.H0, this.c, 10, null, new vba(xzaVar, new boolean[]{false}, (byte) 23), 0L);
                c4bVar.setOnDismissListener(new sxa(xzaVar, (byte) 0));
                c4bVar.show();
                return;
            case 6:
                xzaVar.P1(j);
                return;
            case 7:
                xzaVar.T1(j);
                return;
            case 8:
                xzaVar.P1(j);
                return;
            case 9:
                xzaVar.T1(j);
                return;
            case 10:
                xzaVar.P1(j);
                return;
            case 11:
                xzaVar.T1(j);
                return;
            default:
                xzaVar.P1(j);
                return;
        }
    }
}
