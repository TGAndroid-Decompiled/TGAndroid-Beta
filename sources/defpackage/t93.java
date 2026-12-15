package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class t93 extends zpb implements gw4 {
    public Iterator a;
    public ysa b;
    public Object c;
    public byte d;
    public Object e;
    public final List f;
    public final ArrayList h;

    public t93(List list, ArrayList arrayList, qz2 qz2Var) {
        super(2, qz2Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        t93 t93Var = new t93(this.f, this.h, qz2Var);
        t93Var.e = obj;
        return t93Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((t93) create(obj, (qz2) obj2)).invokeSuspend(mjc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t93.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
