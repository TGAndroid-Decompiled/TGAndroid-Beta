package defpackage;

import android.view.ViewGroup;
public final class ms3 implements Runnable {
    public final byte a;
    public final ns3 b;

    public ms3(ns3 ns3Var, byte b) {
        this.a = b;
        this.b = ns3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ns3 ns3Var = this.b;
        switch (b) {
            case 0:
                if (ns3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ns3Var.getParent()).removeView(ns3Var);
                    return;
                }
                return;
            default:
                ns3Var.a();
                return;
        }
    }
}
