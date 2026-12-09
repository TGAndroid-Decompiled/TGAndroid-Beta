package defpackage;
public final class mq4 implements xp4 {
    public final byte a;
    public final sg9 b;

    public mq4(sg9 sg9Var, byte b) {
        this.a = b;
        this.b = sg9Var;
    }

    @Override
    public final Object c(Object obj, gz2 gz2Var) {
        byte b = this.a;
        sg9 sg9Var = this.b;
        switch (b) {
            case 0:
                sg9Var.a = obj;
                throw new j1(this);
            default:
                sg9Var.a = obj;
                throw new j1(this);
        }
    }
}
