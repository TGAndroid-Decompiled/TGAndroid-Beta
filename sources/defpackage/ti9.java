package defpackage;
public final class ti9 implements Runnable {
    public final byte a;
    public final wi9 b;

    public ti9(wi9 wi9Var, byte b) {
        this.a = b;
        this.b = wi9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wi9 wi9Var = this.b;
        switch (b) {
            case 0:
                wi9Var.T0();
                return;
            default:
                wi9Var.Z1.O(true);
                ol.e3(new ti9(wi9Var, (byte) 0), 150L);
                return;
        }
    }
}
