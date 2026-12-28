package defpackage;
public final class cia extends dob implements kx4 {
    public fx5 a;
    public eia b;
    public bia c;
    public dn4 d;
    public yha e;
    public hja f;
    public byte h;
    public final eia n;
    public final yha r;

    public cia(eia eiaVar, yha yhaVar, uy2 uy2Var) {
        super(2, uy2Var);
        this.n = eiaVar;
        this.r = yhaVar;
    }

    @Override
    public final uy2 create(Object obj, uy2 uy2Var) {
        return new cia(this.n, this.r, uy2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((cia) create((pz2) obj, (uy2) obj2)).invokeSuspend(j4f.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cia.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
