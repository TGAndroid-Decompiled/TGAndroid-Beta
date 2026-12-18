package defpackage;
public final class dp6 implements Runnable {
    public final byte a;
    public final jp6 b;
    public final Integer c;

    public dp6(jp6 jp6Var, Integer num, byte b) {
        this.a = b;
        this.b = jp6Var;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Integer num = this.c;
        jp6 jp6Var = this.b;
        switch (b) {
            case 0:
                if (!jp6Var.b.isEmpty()) {
                    cm.f3(new dp6(jp6Var, num, (byte) 1));
                    return;
                }
                return;
            default:
                jp6Var.getNotificationCenter().k(79, num);
                return;
        }
    }
}
