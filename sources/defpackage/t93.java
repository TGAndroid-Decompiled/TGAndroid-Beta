package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class t93 extends lqb implements xw4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final pa3 n;
    public final zzf r;

    public t93(pa3 pa3Var, zzf zzfVar, wy2 wy2Var) {
        super(1, wy2Var);
        this.n = pa3Var;
        this.r = zzfVar;
    }

    @Override
    public final wy2 create(wy2 wy2Var) {
        return new t93(this.n, this.r, wy2Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((t93) create((wy2) obj)).invokeSuspend(a8f.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t93.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
