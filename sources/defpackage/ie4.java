package defpackage;

import java.io.FileInputStream;
public final class ie4 extends ey2 {
    public Object a;
    public FileInputStream b;
    public Object c;
    public final je4 d;
    public int e;

    public ie4(je4 je4Var, ey2 ey2Var) {
        super(ey2Var);
        this.d = je4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return je4.a(this.d, this);
    }
}
