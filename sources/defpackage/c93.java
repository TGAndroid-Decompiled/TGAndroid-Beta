package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class c93 extends pnb implements ov4 {
    public Iterator a;
    public xqa b;
    public Object c;
    public byte d;
    public Object e;
    public final List f;
    public final ArrayList h;

    public c93(List list, ArrayList arrayList, bz2 bz2Var) {
        super(2, bz2Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override
    public final bz2 create(Object obj, bz2 bz2Var) {
        c93 c93Var = new c93(this.f, this.h, bz2Var);
        c93Var.e = obj;
        return c93Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((c93) create(obj, (bz2) obj2)).invokeSuspend(chc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c93.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
