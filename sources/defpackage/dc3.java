package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class dc3 extends i0c implements q15 {
    public Iterator a;
    public i2b b;
    public Object c;
    public byte d;
    public Object e;
    public final List f;
    public final ArrayList h;

    public dc3(List list, ArrayList arrayList, x13 x13Var) {
        super(2, x13Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override
    public final x13 create(Object obj, x13 x13Var) {
        dc3 dc3Var = new dc3(this.f, this.h, x13Var);
        dc3Var.e = obj;
        return dc3Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((dc3) create(obj, (x13) obj2)).invokeSuspend(nuc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
