package defpackage;
public final class nla implements Runnable {
    public final byte a;
    public final wla b;

    public nla(wla wlaVar, byte b) {
        this.a = b;
        this.b = wlaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wla wlaVar = this.b;
        switch (b) {
            case 0:
                wlaVar.V0(false);
                return;
            case 1:
                wlaVar.V0(true);
                return;
            case 2:
                pcb pcbVar = new pcb(wlaVar.getContext(), wlaVar.S1, wlaVar.T1, wlaVar.K0, null);
                long j = wlaVar.W1.id;
                String str = wlaVar.Z1;
                pcbVar.p3 = true;
                afb.v(pcbVar.a, false).H(j, new tv9(pcbVar, str, (byte) 12));
                return;
            case 3:
                v00.W0(wlaVar.K0, wlaVar.getContext(), wlaVar.W1);
                return;
            case 4:
                new vgb(wlaVar.getContext(), wlaVar.K0).show();
                return;
            default:
                wlaVar.dismiss();
                return;
        }
    }
}
