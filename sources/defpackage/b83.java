package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class b83 extends oib implements rs4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final x83 n;
    public final hba r;

    public b83(x83 x83Var, hba hbaVar, ix2 ix2Var) {
        super(1, ix2Var);
        this.n = x83Var;
        this.r = hbaVar;
    }

    @Override
    public final ix2 create(ix2 ix2Var) {
        return new b83(this.n, this.r, ix2Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((b83) create((ix2) obj)).invokeSuspend(xbc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b83.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
