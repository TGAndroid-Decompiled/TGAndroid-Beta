package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class e83 extends xkb implements gu4 {
    public Iterator a;
    public koa b;
    public Object c;
    public byte d;
    public Object e;
    public final List f;
    public final ArrayList h;

    public e83(List list, ArrayList arrayList, dy2 dy2Var) {
        super(2, dy2Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        e83 e83Var = new e83(this.f, this.h, dy2Var);
        e83Var.e = obj;
        return e83Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((e83) create(obj, (dy2) obj2)).invokeSuspend(gec.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e83.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
