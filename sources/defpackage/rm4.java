package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
public final class rm4 extends cz2 {
    public LinkedHashMap a;
    public Iterator b;
    public nha c;
    public LinkedHashMap d;
    public Object e;
    public Object f;
    public final sm4 h;
    public int n;

    public rm4(sm4 sm4Var, bz2 bz2Var) {
        super(bz2Var);
        this.h = sm4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.b(this);
    }
}
