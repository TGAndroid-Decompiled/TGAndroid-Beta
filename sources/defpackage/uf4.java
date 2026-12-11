package defpackage;

import java.io.FileInputStream;
public final class uf4 extends ez2 {
    public Object a;
    public FileInputStream b;
    public Object c;
    public final vf4 d;
    public int e;

    public uf4(vf4 vf4Var, ez2 ez2Var) {
        super(ez2Var);
        this.d = vf4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return vf4.a(this.d, this);
    }
}
