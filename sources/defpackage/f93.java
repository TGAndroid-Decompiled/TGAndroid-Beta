package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class f93 extends hob implements rv4 {
    public Iterator a;
    public mra b;
    public Object c;
    public byte d;
    public Object e;
    public final List f;
    public final ArrayList h;

    public f93(List list, ArrayList arrayList, dz2 dz2Var) {
        super(2, dz2Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override
    public final dz2 create(Object obj, dz2 dz2Var) {
        f93 f93Var = new f93(this.f, this.h, dz2Var);
        f93Var.e = obj;
        return f93Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((f93) create(obj, (dz2) obj2)).invokeSuspend(mhc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f93.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
