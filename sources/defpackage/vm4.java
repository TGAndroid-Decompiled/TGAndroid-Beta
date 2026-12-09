package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
public final class vm4 extends hz2 {
    public LinkedHashMap a;
    public Iterator b;
    public iia c;
    public LinkedHashMap d;
    public Object e;
    public Object f;
    public final wm4 h;
    public int n;

    public vm4(wm4 wm4Var, gz2 gz2Var) {
        super(gz2Var);
        this.h = wm4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.b(this);
    }
}
