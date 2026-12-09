package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class h93 extends lob implements tv4 {
    public Iterator a;
    public tra b;
    public Object c;
    public byte d;
    public Object e;
    public final List f;
    public final ArrayList h;

    public h93(List list, ArrayList arrayList, gz2 gz2Var) {
        super(2, gz2Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override
    public final gz2 create(Object obj, gz2 gz2Var) {
        h93 h93Var = new h93(this.f, this.h, gz2Var);
        h93Var.e = obj;
        return h93Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((h93) create(obj, (gz2) obj2)).invokeSuspend(whc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h93.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
