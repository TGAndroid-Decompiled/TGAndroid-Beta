package defpackage;

import java.io.FileInputStream;
public final class rf4 extends cz2 {
    public Object a;
    public FileInputStream b;
    public Object c;
    public final sf4 d;
    public int e;

    public rf4(sf4 sf4Var, cz2 cz2Var) {
        super(cz2Var);
        this.d = sf4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return sf4.a(this.d, this);
    }
}
