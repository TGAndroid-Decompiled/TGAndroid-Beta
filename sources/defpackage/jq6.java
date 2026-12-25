package defpackage;
public final class jq6 implements Runnable {
    public final byte a;
    public final pq6 b;
    public final Integer c;

    public jq6(pq6 pq6Var, Integer num, byte b) {
        this.a = b;
        this.b = pq6Var;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Integer num = this.c;
        pq6 pq6Var = this.b;
        switch (b) {
            case 0:
                if (!pq6Var.b.isEmpty()) {
                    cn.g3(new jq6(pq6Var, num, (byte) 1));
                    return;
                }
                return;
            default:
                pq6Var.getNotificationCenter().k(79, num);
                return;
        }
    }
}
