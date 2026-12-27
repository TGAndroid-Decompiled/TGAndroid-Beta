package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
public final class bs4 extends q13 {
    public LinkedHashMap a;
    public Iterator b;
    public wsa c;
    public LinkedHashMap d;
    public Object e;
    public Object f;
    public final cs4 h;
    public int n;

    public bs4(cs4 cs4Var, p13 p13Var) {
        super(p13Var);
        this.h = cs4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.b(this);
    }
}
