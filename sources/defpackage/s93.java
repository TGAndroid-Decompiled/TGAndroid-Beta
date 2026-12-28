package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class s93 extends dob implements ww4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final oa3 n;
    public final ewf r;

    public s93(oa3 oa3Var, ewf ewfVar, uy2 uy2Var) {
        super(1, uy2Var);
        this.n = oa3Var;
        this.r = ewfVar;
    }

    @Override
    public final uy2 create(uy2 uy2Var) {
        return new s93(this.n, this.r, uy2Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((s93) create((uy2) obj)).invokeSuspend(j4f.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s93.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
