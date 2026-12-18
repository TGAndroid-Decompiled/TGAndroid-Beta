package defpackage;
public final class oc3 extends gyb implements l05 {
    public ko9 a;
    public byte b;
    public Object c;
    public final ko9 d;
    public final pc3 e;
    public final Object f;
    public final boolean h;

    public oc3(ko9 ko9Var, pc3 pc3Var, Object obj, boolean z, v03 v03Var) {
        super(2, v03Var);
        this.d = ko9Var;
        this.e = pc3Var;
        this.f = obj;
        this.h = z;
    }

    @Override
    public final v03 create(Object obj, v03 v03Var) {
        oc3 oc3Var = new oc3(this.d, this.e, this.f, this.h, v03Var);
        oc3Var.c = obj;
        return oc3Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((oc3) create((fl4) obj, (v03) obj2)).invokeSuspend(fsc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oc3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
