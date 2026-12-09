package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class ba3 extends lob implements fv4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final xa3 n;
    public final uga r;

    public ba3(xa3 xa3Var, uga ugaVar, gz2 gz2Var) {
        super(1, gz2Var);
        this.n = xa3Var;
        this.r = ugaVar;
    }

    @Override
    public final gz2 create(gz2 gz2Var) {
        return new ba3(this.n, this.r, gz2Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((ba3) create((gz2) obj)).invokeSuspend(whc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
