package defpackage;
public final class ka3 extends dob implements ww4 {
    public final byte a = 1;
    public byte b;
    public final oa3 c;
    public Object d;
    public final Object e;
    public final Object f;

    public ka3(ug9 ug9Var, oa3 oa3Var, sg9 sg9Var, uy2 uy2Var) {
        super(1, uy2Var);
        this.e = ug9Var;
        this.c = oa3Var;
        this.f = sg9Var;
    }

    @Override
    public final uy2 create(uy2 uy2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        oa3 oa3Var = this.c;
        switch (b) {
            case 0:
                return new ka3((ug9) obj2, oa3Var, (sg9) obj, uy2Var);
            default:
                return new ka3(oa3Var, (hz2) obj2, (kx4) obj, uy2Var);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        uy2 uy2Var = (uy2) obj;
        switch (b) {
            case 0:
                return ((ka3) create(uy2Var)).invokeSuspend(j4fVar);
            default:
                return ((ka3) create(uy2Var)).invokeSuspend(j4fVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ka3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public ka3(oa3 oa3Var, hz2 hz2Var, kx4 kx4Var, uy2 uy2Var) {
        super(1, uy2Var);
        this.c = oa3Var;
        this.e = hz2Var;
        this.f = kx4Var;
    }
}
