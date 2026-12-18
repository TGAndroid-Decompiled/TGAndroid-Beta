package defpackage;
public final class is3 implements Runnable {
    public final byte a;
    public final ns3 b;
    public final String c;

    public is3(ns3 ns3Var, String str, byte b) {
        this.a = b;
        this.b = ns3Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ns3 ns3Var = this.b;
        switch (b) {
            case 0:
                ns3Var.D(str);
                return;
            default:
                ns3Var.O = str;
                jr3 jr3Var = new jr3(rmc.A0(rmc.F0(str, null, null, false)), 0L, null, false);
                jr3Var.e = str;
                jr3Var.f = 2131232506;
                ns3Var.b(jr3Var);
                return;
        }
    }
}
