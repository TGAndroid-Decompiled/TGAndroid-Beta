package defpackage;

import java.io.FileInputStream;
public final class nd4 extends gy2 {
    public Object a;
    public FileInputStream b;
    public Object c;
    public final od4 d;
    public int e;

    public nd4(od4 od4Var, gy2 gy2Var) {
        super(gy2Var);
        this.d = od4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return od4.a(this.d, this);
    }
}
