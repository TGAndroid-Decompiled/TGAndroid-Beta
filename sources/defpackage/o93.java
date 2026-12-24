package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class o93 extends lsb implements ow4 {
    public Iterator a;
    public sua b;
    public Object c;
    public byte d;
    public Object e;
    public final List f;
    public final ArrayList h;

    public o93(List list, ArrayList arrayList, nz2 nz2Var) {
        super(2, nz2Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override
    public final nz2 create(Object obj, nz2 nz2Var) {
        o93 o93Var = new o93(this.f, this.h, nz2Var);
        o93Var.e = obj;
        return o93Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((o93) create(obj, (nz2) obj2)).invokeSuspend(emc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o93.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
