package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
public final class tl4 extends ix2 {
    public LinkedHashMap a;
    public Iterator b;
    public aea c;
    public LinkedHashMap d;
    public Object e;
    public Object f;
    public final ul4 h;
    public int n;

    public tl4(ul4 ul4Var, hx2 hx2Var) {
        super(hx2Var);
        this.h = ul4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.b(this);
    }
}
