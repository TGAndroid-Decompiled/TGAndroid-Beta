package defpackage;
public final class j9a implements Runnable {
    public final byte a;
    public final s9a b;

    public j9a(s9a s9aVar, byte b) {
        this.a = b;
        this.b = s9aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s9a s9aVar = this.b;
        switch (b) {
            case 0:
                s9aVar.V0(false);
                return;
            case 1:
                s9aVar.V0(true);
                return;
            case 2:
                tza tzaVar = new tza(s9aVar.getContext(), s9aVar.P1, s9aVar.Q1, s9aVar.H0, null);
                long j = s9aVar.T1.id;
                String str = s9aVar.W1;
                tzaVar.h3 = true;
                f2b.v(tzaVar.a, false).H(j, new vv9(tzaVar, str, (byte) 9));
                return;
            case 3:
                qz.W0(s9aVar.H0, s9aVar.getContext(), s9aVar.T1);
                return;
            case 4:
                new z3b(s9aVar.getContext(), s9aVar.H0).show();
                return;
            default:
                s9aVar.dismiss();
                return;
        }
    }
}
