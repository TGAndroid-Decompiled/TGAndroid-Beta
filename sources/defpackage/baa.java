package defpackage;
public final class baa implements Runnable {
    public final byte a;
    public final kaa b;

    public baa(kaa kaaVar, byte b) {
        this.a = b;
        this.b = kaaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kaa kaaVar = this.b;
        switch (b) {
            case 0:
                kaaVar.V0(false);
                return;
            case 1:
                kaaVar.V0(true);
                return;
            case 2:
                p0b p0bVar = new p0b(kaaVar.getContext(), kaaVar.P1, kaaVar.Q1, kaaVar.H0, null);
                long j = kaaVar.T1.id;
                String str = kaaVar.W1;
                p0bVar.h3 = true;
                b3b.v(p0bVar.a, false).H(j, new ow9(p0bVar, str, (byte) 9));
                return;
            case 3:
                d00.W0(kaaVar.H0, kaaVar.getContext(), kaaVar.T1);
                return;
            case 4:
                new v4b(kaaVar.getContext(), kaaVar.H0).show();
                return;
            default:
                kaaVar.dismiss();
                return;
        }
    }
}
