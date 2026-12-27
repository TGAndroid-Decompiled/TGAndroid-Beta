package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class pc3 extends b0c implements w05 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final ld3 n;
    public final ira r;

    public pc3(ld3 ld3Var, ira iraVar, p13 p13Var) {
        super(1, p13Var);
        this.n = ld3Var;
        this.r = iraVar;
    }

    @Override
    public final p13 create(p13 p13Var) {
        return new pc3(this.n, this.r, p13Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((pc3) create((p13) obj)).invokeSuspend(rde.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pc3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
