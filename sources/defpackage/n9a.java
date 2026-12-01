package defpackage;
public final class n9a implements Runnable {
    public final byte a;
    public final w9a b;

    public n9a(w9a w9aVar, byte b) {
        this.a = b;
        this.b = w9aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w9a w9aVar = this.b;
        switch (b) {
            case 0:
                w9aVar.V0(false);
                return;
            case 1:
                w9aVar.V0(true);
                return;
            case 2:
                xza xzaVar = new xza(w9aVar.getContext(), w9aVar.P1, w9aVar.Q1, w9aVar.H0, null);
                long j = w9aVar.T1.id;
                String str = w9aVar.W1;
                xzaVar.h3 = true;
                j2b.v(xzaVar.a, false).H(j, new zv9(xzaVar, str, (byte) 9));
                return;
            case 3:
                qz.W0(w9aVar.H0, w9aVar.getContext(), w9aVar.T1);
                return;
            case 4:
                new d4b(w9aVar.getContext(), w9aVar.H0).show();
                return;
            default:
                w9aVar.dismiss();
                return;
        }
    }
}
