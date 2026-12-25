package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class bc3 extends bzb implements o15 {
    public Iterator a;
    public i1b b;
    public Object c;
    public byte d;
    public Object e;
    public final List f;
    public final ArrayList h;

    public bc3(List list, ArrayList arrayList, v13 v13Var) {
        super(2, v13Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override
    public final v13 create(Object obj, v13 v13Var) {
        bc3 bc3Var = new bc3(this.f, this.h, v13Var);
        bc3Var.e = obj;
        return bc3Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((bc3) create(obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bc3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
