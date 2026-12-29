package defpackage;
public final class ag5 implements Runnable {
    public final byte a;
    public final bg5 b;

    public ag5(bg5 bg5Var, byte b) {
        this.a = b;
        this.b = bg5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bg5 bg5Var = this.b;
        switch (b) {
            case 0:
                ub ubVar = bg5Var.b;
                if (ubVar != null) {
                    ubVar.setVisibility(0);
                }
                nm.i3(new ag5(bg5Var, (byte) 2), 16L);
                return;
            case 1:
                ub ubVar2 = bg5Var.b;
                if (ubVar2 != null) {
                    ubVar2.setVisibility(4);
                    return;
                }
                return;
            default:
                bg5Var.b();
                return;
        }
    }
}
