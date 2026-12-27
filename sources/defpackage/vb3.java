package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class vb3 extends b0c implements k15 {
    public Iterator a;
    public a2b b;
    public Object c;
    public byte d;
    public Object e;
    public final List f;
    public final ArrayList h;

    public vb3(List list, ArrayList arrayList, p13 p13Var) {
        super(2, p13Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override
    public final p13 create(Object obj, p13 p13Var) {
        vb3 vb3Var = new vb3(this.f, this.h, p13Var);
        vb3Var.e = obj;
        return vb3Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((vb3) create(obj, (p13) obj2)).invokeSuspend(rde.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vb3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
