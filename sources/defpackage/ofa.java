package defpackage;
public final class ofa implements Runnable {
    public final byte a;
    public final xfa b;

    public ofa(xfa xfaVar, byte b) {
        this.a = b;
        this.b = xfaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xfa xfaVar = this.b;
        switch (b) {
            case 0:
                xfaVar.W0(false);
                return;
            case 1:
                xfaVar.W0(true);
                return;
            case 2:
                o6b o6bVar = new o6b(xfaVar.getContext(), xfaVar.P1, xfaVar.Q1, xfaVar.H0, null);
                long j = xfaVar.T1.id;
                String str = xfaVar.W1;
                o6bVar.o3 = true;
                a9b.v(o6bVar.a, false).H(j, new co9(o6bVar, str, (byte) 15));
                return;
            case 3:
                q00.X0(xfaVar.H0, xfaVar.getContext(), xfaVar.T1);
                return;
            case 4:
                new vab(xfaVar.getContext(), xfaVar.H0).show();
                return;
            default:
                xfaVar.dismiss();
                return;
        }
    }
}
