package defpackage;

import java.io.FileInputStream;
public final class md4 extends lx2 {
    public Object a;
    public FileInputStream b;
    public Object c;
    public final nd4 d;
    public int e;

    public md4(nd4 nd4Var, lx2 lx2Var) {
        super(lx2Var);
        this.d = nd4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return nd4.a(this.d, this);
    }
}
