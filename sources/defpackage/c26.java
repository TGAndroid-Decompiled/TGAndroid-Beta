package defpackage;
public final class c26 extends dob implements kx4 {
    public Object a;
    public final ms8 b;
    public final Long c;

    public c26(ms8 ms8Var, Long l, uy2 uy2Var) {
        super(2, uy2Var);
        this.b = ms8Var;
        this.c = l;
    }

    @Override
    public final uy2 create(Object obj, uy2 uy2Var) {
        c26 c26Var = new c26(this.b, this.c, uy2Var);
        c26Var.a = obj;
        return c26Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        j4f j4fVar = j4f.a;
        ((c26) create((iq7) obj, (uy2) obj2)).invokeSuspend(j4fVar);
        return j4fVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        gwh.b(obj);
        iq7 iq7Var = (iq7) this.a;
        iq7Var.getClass();
        iq7Var.d(this.b, this.c);
        return j4f.a;
    }
}
