package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class tb3 extends gyb implements xz4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final pc3 n;
    public final zpa r;

    public tb3(pc3 pc3Var, zpa zpaVar, v03 v03Var) {
        super(1, v03Var);
        this.n = pc3Var;
        this.r = zpaVar;
    }

    @Override
    public final v03 create(v03 v03Var) {
        return new tb3(this.n, this.r, v03Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((tb3) create((v03) obj)).invokeSuspend(fsc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tb3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
