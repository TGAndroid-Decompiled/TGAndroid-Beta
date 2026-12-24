package defpackage;
public final class s72 implements cqc {
    public final byte a;
    public final q82 b;
    public final int c;

    public s72(q82 q82Var, int i, byte b) {
        this.a = b;
        this.b = q82Var;
        this.c = i;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        q82 q82Var = this.b;
        switch (b) {
            case 0:
                q82Var.w0(i, (mr8) obj);
                return;
            default:
                q82Var.w0(i, new rr8((String) obj));
                return;
        }
    }
}
