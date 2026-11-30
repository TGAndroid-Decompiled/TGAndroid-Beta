package defpackage;

import java.io.FileInputStream;
public final class gd4 extends jx2 {
    public Object a;
    public FileInputStream b;
    public Object c;
    public final hd4 d;
    public int e;

    public gd4(hd4 hd4Var, jx2 jx2Var) {
        super(jx2Var);
        this.d = hd4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return hd4.a(this.d, this);
    }
}
