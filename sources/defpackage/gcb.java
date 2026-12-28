package defpackage;
public final class gcb implements Runnable {
    public final byte a;
    public final tcb b;

    public gcb(tcb tcbVar, byte b) {
        this.a = b;
        this.b = tcbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tcb tcbVar = this.b;
        switch (b) {
            case 0:
                tcbVar.m1.f();
                return;
            case 1:
                tcbVar.m1.f();
                return;
            case 2:
                tcbVar.dismiss();
                sy6.e0(tcbVar.a).j2(tcbVar.getContext(), tcbVar.L1, 1, tcbVar.E1, false, false);
                return;
            case 3:
                gj7.w1(tcbVar.a).O3("stickers", tcbVar.E1, 1, null);
                return;
            default:
                tcbVar.dismiss();
                sy6.e0(tcbVar.a).j2(tcbVar.getContext(), tcbVar.L1, 1, tcbVar.E1, false, false);
                return;
        }
    }
}
