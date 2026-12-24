package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
public final class js4 extends y13 {
    public LinkedHashMap a;
    public Iterator b;
    public eta c;
    public LinkedHashMap d;
    public Object e;
    public Object f;
    public final ks4 h;
    public int n;

    public js4(ks4 ks4Var, x13 x13Var) {
        super(x13Var);
        this.h = ks4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.b(this);
    }
}
