package defpackage;
public final class uca implements Runnable {
    public final byte a;
    public final dda b;

    public uca(dda ddaVar, byte b) {
        this.a = b;
        this.b = ddaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dda ddaVar = this.b;
        switch (b) {
            case 0:
                ddaVar.W0(false);
                return;
            case 1:
                ddaVar.W0(true);
                return;
            case 2:
                c3b c3bVar = new c3b(ddaVar.getContext(), ddaVar.S1, ddaVar.T1, ddaVar.K0, null);
                long j = ddaVar.W1.id;
                String str = ddaVar.Z1;
                c3bVar.r3 = true;
                o5b.v(c3bVar.a, false).H(j, new jl9(c3bVar, str, (byte) 15));
                return;
            case 3:
                e10.X0(ddaVar.K0, ddaVar.getContext(), ddaVar.W1);
                return;
            case 4:
                new i7b(ddaVar.getContext(), ddaVar.K0).show();
                return;
            default:
                ddaVar.dismiss();
                return;
        }
    }
}
