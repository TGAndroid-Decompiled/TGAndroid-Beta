package defpackage;
public final class pt3 implements Runnable {
    public final byte a;
    public final ut3 b;
    public final String c;

    public pt3(ut3 ut3Var, String str, byte b) {
        this.a = b;
        this.b = ut3Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ut3 ut3Var = this.b;
        switch (b) {
            case 0:
                ut3Var.D(str);
                return;
            default:
                ut3Var.O = str;
                ns3 ns3Var = new ns3(voc.B0(voc.G0(str, null, null)), 0L, null, false);
                ns3Var.e = str;
                ns3Var.f = 2131232507;
                ut3Var.b(ns3Var);
                return;
        }
    }
}
