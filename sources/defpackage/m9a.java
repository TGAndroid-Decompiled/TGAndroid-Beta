package defpackage;
public final class m9a implements Runnable {
    public final byte a;
    public final v9a b;

    public m9a(v9a v9aVar, byte b) {
        this.a = b;
        this.b = v9aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v9a v9aVar = this.b;
        switch (b) {
            case 0:
                v9aVar.V0(false);
                return;
            case 1:
                v9aVar.V0(true);
                return;
            case 2:
                wza wzaVar = new wza(v9aVar.getContext(), v9aVar.P1, v9aVar.Q1, v9aVar.H0, null);
                long j = v9aVar.T1.id;
                String str = v9aVar.W1;
                wzaVar.h3 = true;
                i2b.v(wzaVar.a, false).H(j, new yv9(wzaVar, str, (byte) 9));
                return;
            case 3:
                qz.W0(v9aVar.H0, v9aVar.getContext(), v9aVar.T1);
                return;
            case 4:
                new c4b(v9aVar.getContext(), v9aVar.H0).show();
                return;
            default:
                v9aVar.dismiss();
                return;
        }
    }
}
