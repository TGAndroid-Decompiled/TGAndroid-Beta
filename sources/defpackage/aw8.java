package defpackage;
public final class aw8 implements Runnable {
    public final byte a;
    public final qw8 b;
    public final int c;

    public aw8(qw8 qw8Var, int i, byte b) {
        this.a = b;
        this.b = qw8Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        qw8 qw8Var = this.b;
        switch (b) {
            case 0:
                qw8Var.f.scrollBy(0, i);
                return;
            default:
                wa waVar = qw8Var.f;
                if (waVar != null) {
                    waVar.setSpanCount(i);
                    return;
                }
                return;
        }
    }
}
