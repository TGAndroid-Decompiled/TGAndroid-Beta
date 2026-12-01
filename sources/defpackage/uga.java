package defpackage;
public final class uga extends ey2 {
    public Object a;
    public final vga b;
    public int c;

    public uga(vga vgaVar, ey2 ey2Var) {
        super(ey2Var);
        this.b = vgaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.c(null, this);
    }
}
