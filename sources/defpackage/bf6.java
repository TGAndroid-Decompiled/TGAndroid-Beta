package defpackage;
public final class bf6 implements Runnable {
    public final byte a;
    public final hf6 b;
    public final Integer c;

    public bf6(hf6 hf6Var, Integer num, byte b) {
        this.a = b;
        this.b = hf6Var;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Integer num = this.c;
        hf6 hf6Var = this.b;
        switch (b) {
            case 0:
                if (!hf6Var.b.isEmpty()) {
                    hm.c3(new bf6(hf6Var, num, (byte) 1));
                    return;
                }
                return;
            default:
                hf6Var.getNotificationCenter().k(77, num);
                return;
        }
    }
}
