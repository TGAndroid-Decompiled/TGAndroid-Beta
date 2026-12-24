package defpackage;

import java.io.FileInputStream;
public final class dl4 extends y13 {
    public Object a;
    public FileInputStream b;
    public Object c;
    public final el4 d;
    public int e;

    public dl4(el4 el4Var, y13 y13Var) {
        super(y13Var);
        this.d = el4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return el4.a(this.d, this);
    }
}
