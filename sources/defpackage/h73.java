package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class h73 extends oib implements ft4 {
    public Iterator a;
    public ama b;
    public Object c;
    public byte d;
    public Object e;
    public final List f;
    public final ArrayList h;

    public h73(List list, ArrayList arrayList, ix2 ix2Var) {
        super(2, ix2Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override
    public final ix2 create(Object obj, ix2 ix2Var) {
        h73 h73Var = new h73(this.f, this.h, ix2Var);
        h73Var.e = obj;
        return h73Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((h73) create(obj, (ix2) obj2)).invokeSuspend(xbc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h73.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
