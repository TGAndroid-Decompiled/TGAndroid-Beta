package defpackage;
public final class oha extends hob implements rv4 {
    public zv5 a;
    public qha b;
    public nha c;
    public sl4 d;
    public kha e;
    public uia f;
    public byte h;
    public final qha n;
    public final kha r;

    public oha(qha qhaVar, kha khaVar, dz2 dz2Var) {
        super(2, dz2Var);
        this.n = qhaVar;
        this.r = khaVar;
    }

    @Override
    public final dz2 create(Object obj, dz2 dz2Var) {
        return new oha(this.n, this.r, dz2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((oha) create((yz2) obj, (dz2) obj2)).invokeSuspend(mhc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oha.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
