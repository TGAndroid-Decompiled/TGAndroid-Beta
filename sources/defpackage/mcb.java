package defpackage;
public final class mcb implements Runnable {
    public final byte a;
    public final adb b;

    public mcb(adb adbVar, byte b) {
        this.a = b;
        this.b = adbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        adb adbVar = this.b;
        switch (b) {
            case 0:
                adbVar.j1.f();
                return;
            case 1:
                adbVar.j1.f();
                return;
            case 2:
                adbVar.dismiss();
                rx6.d0(adbVar.a).i2(adbVar.getContext(), adbVar.I1, 1, adbVar.B1, false, false);
                return;
            case 3:
                li7.s1(adbVar.a).I3("stickers", adbVar.B1, 1, null);
                return;
            default:
                adbVar.dismiss();
                rx6.d0(adbVar.a).i2(adbVar.getContext(), adbVar.I1, 1, adbVar.B1, false, false);
                return;
        }
    }
}
