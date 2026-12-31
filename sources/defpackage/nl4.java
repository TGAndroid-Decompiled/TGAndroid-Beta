package defpackage;
public final class nl4 extends ajb implements vu4 {
    public final byte a;
    public byte b;
    public Object c;
    public final Object d;

    public nl4(Object obj, Object obj2, hx2 hx2Var, byte b) {
        super(2, hx2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final hx2 create(Object obj, hx2 hx2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new nl4((ol4) this.c, (pea) obj2, hx2Var, (byte) 0);
            case 1:
                return new nl4((lma) this.c, (gda) obj2, hx2Var, (byte) 1);
            default:
                return new nl4((r7g) obj2, hx2Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        cy2 cy2Var = (cy2) obj;
        hx2 hx2Var = (hx2) obj2;
        switch (b) {
            case 0:
                return ((nl4) create(cy2Var, hx2Var)).invokeSuspend(fgfVar);
            case 1:
                return ((nl4) create(cy2Var, hx2Var)).invokeSuspend(fgfVar);
            default:
                return ((nl4) create(cy2Var, hx2Var)).invokeSuspend(fgfVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nl4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public nl4(r7g r7gVar, hx2 hx2Var) {
        super(2, hx2Var);
        this.a = (byte) 2;
        this.d = r7gVar;
    }
}
