package defpackage;

import java.io.FileInputStream;
public final class ig4 extends oz2 {
    public Object a;
    public FileInputStream b;
    public Object c;
    public final jg4 d;
    public int e;

    public ig4(jg4 jg4Var, oz2 oz2Var) {
        super(oz2Var);
        this.d = jg4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return jg4.a(this.d, this);
    }
}
