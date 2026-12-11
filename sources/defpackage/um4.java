package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
public final class um4 extends ez2 {
    public LinkedHashMap a;
    public Iterator b;
    public aia c;
    public LinkedHashMap d;
    public Object e;
    public Object f;
    public final vm4 h;
    public int n;

    public um4(vm4 vm4Var, dz2 dz2Var) {
        super(dz2Var);
        this.h = vm4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.b(this);
    }
}
