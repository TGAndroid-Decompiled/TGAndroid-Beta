package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
public final class rk4 extends gy2 {
    public LinkedHashMap a;
    public Iterator b;
    public bda c;
    public LinkedHashMap d;
    public Object e;
    public Object f;
    public final sk4 h;
    public int n;

    public rk4(sk4 sk4Var, fy2 fy2Var) {
        super(fy2Var);
        this.h = sk4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.b(this);
    }
}
