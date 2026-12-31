package defpackage;

import java.io.FileInputStream;
public final class af4 extends ix2 {
    public Object a;
    public FileInputStream b;
    public Object c;
    public final bf4 d;
    public int e;

    public af4(bf4 bf4Var, ix2 ix2Var) {
        super(ix2Var);
        this.d = bf4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return bf4.a(this.d, this);
    }
}
