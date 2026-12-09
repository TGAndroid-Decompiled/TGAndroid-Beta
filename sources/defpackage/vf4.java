package defpackage;

import java.io.FileInputStream;
public final class vf4 extends hz2 {
    public Object a;
    public FileInputStream b;
    public Object c;
    public final wf4 d;
    public int e;

    public vf4(wf4 wf4Var, hz2 hz2Var) {
        super(hz2Var);
        this.d = wf4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return wf4.a(this.d, this);
    }
}
