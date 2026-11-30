package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
public final class jk4 extends jx2 {
    public LinkedHashMap a;
    public Iterator b;
    public vca c;
    public LinkedHashMap d;
    public Object e;
    public Object f;
    public final kk4 h;
    public int n;

    public jk4(kk4 kk4Var, ix2 ix2Var) {
        super(ix2Var);
        this.h = kk4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.b(this);
    }
}
