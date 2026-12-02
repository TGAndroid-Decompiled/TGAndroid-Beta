package defpackage;
public final class caa implements Runnable {
    public final byte a;
    public final laa b;

    public caa(laa laaVar, byte b) {
        this.a = b;
        this.b = laaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        laa laaVar = this.b;
        switch (b) {
            case 0:
                laaVar.V0(false);
                return;
            case 1:
                laaVar.V0(true);
                return;
            case 2:
                q0b q0bVar = new q0b(laaVar.getContext(), laaVar.P1, laaVar.Q1, laaVar.H0, null);
                long j = laaVar.T1.id;
                String str = laaVar.W1;
                q0bVar.h3 = true;
                c3b.v(q0bVar.a, false).H(j, new pw9(q0bVar, str, (byte) 9));
                return;
            case 3:
                d00.W0(laaVar.H0, laaVar.getContext(), laaVar.T1);
                return;
            case 4:
                new w4b(laaVar.getContext(), laaVar.H0).show();
                return;
            default:
                laaVar.dismiss();
                return;
        }
    }
}
