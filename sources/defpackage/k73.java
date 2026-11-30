package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class k73 extends vjb implements kt4 {
    public Iterator a;
    public hna b;
    public Object c;
    public byte d;
    public Object e;
    public final List f;
    public final ArrayList h;

    public k73(List list, ArrayList arrayList, kx2 kx2Var) {
        super(2, kx2Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override
    public final kx2 create(Object obj, kx2 kx2Var) {
        k73 k73Var = new k73(this.f, this.h, kx2Var);
        k73Var.e = obj;
        return k73Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((k73) create(obj, (kx2) obj2)).invokeSuspend(edc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k73.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
