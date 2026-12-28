package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
public final class fo4 extends vy2 {
    public LinkedHashMap a;
    public Iterator b;
    public oia c;
    public LinkedHashMap d;
    public Object e;
    public Object f;
    public final go4 h;
    public int n;

    public fo4(go4 go4Var, uy2 uy2Var) {
        super(uy2Var);
        this.h = go4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.b(this);
    }
}
