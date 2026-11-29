package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class g83 extends yib implements kt4 {
    public Iterator a;
    public ima b;
    public Object c;
    public byte d;
    public Object e;
    public final List f;
    public final ArrayList h;

    public g83(List list, ArrayList arrayList, fy2 fy2Var) {
        super(2, fy2Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override
    public final fy2 create(Object obj, fy2 fy2Var) {
        g83 g83Var = new g83(this.f, this.h, fy2Var);
        g83Var.e = obj;
        return g83Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((g83) create(obj, (fy2) obj2)).invokeSuspend(icc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g83.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
