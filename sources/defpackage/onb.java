package defpackage;
public final class onb implements Runnable {
    public final byte a;
    public final bob b;

    public onb(bob bobVar, byte b) {
        this.a = b;
        this.b = bobVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bob bobVar = this.b;
        switch (b) {
            case 0:
                bobVar.m1.f();
                return;
            case 1:
                bobVar.m1.f();
                return;
            case 2:
                bobVar.dismiss();
                q57.e0(bobVar.a).j2(bobVar.getContext(), bobVar.L1, 1, bobVar.E1, false, false);
                return;
            case 3:
                kq7.w1(bobVar.a).O3("stickers", bobVar.E1, 1, null);
                return;
            default:
                bobVar.dismiss();
                q57.e0(bobVar.a).j2(bobVar.getContext(), bobVar.L1, 1, bobVar.E1, false, false);
                return;
        }
    }
}
