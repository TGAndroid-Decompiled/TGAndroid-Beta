package defpackage;
public final class d16 extends tl9 implements rv4 {
    public yt7 b;
    public wi2 c;
    public byte d;
    public Object e;
    public final h16 f;

    public d16(dz2 dz2Var, h16 h16Var) {
        super(2, dz2Var);
        this.f = h16Var;
    }

    @Override
    public final dz2 create(Object obj, dz2 dz2Var) {
        d16 d16Var = new d16(dz2Var, this.f);
        d16Var.e = obj;
        return d16Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((d16) create((yfa) obj, (dz2) obj2)).invokeSuspend(mhc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d16.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
