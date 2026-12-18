package defpackage;
public final class lc3 extends gyb implements xz4 {
    public final byte a = 0;
    public byte b;
    public final pc3 c;
    public Object d;
    public final Object e;
    public final Object f;

    public lc3(mo9 mo9Var, pc3 pc3Var, ko9 ko9Var, v03 v03Var) {
        super(1, v03Var);
        this.e = mo9Var;
        this.c = pc3Var;
        this.f = ko9Var;
    }

    @Override
    public final v03 create(v03 v03Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        pc3 pc3Var = this.c;
        switch (b) {
            case 0:
                return new lc3((mo9) obj2, pc3Var, (ko9) obj, v03Var);
            default:
                return new lc3(pc3Var, (i13) obj2, (l05) obj, v03Var);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        v03 v03Var = (v03) obj;
        switch (b) {
            case 0:
                return ((lc3) create(v03Var)).invokeSuspend(fscVar);
            default:
                return ((lc3) create(v03Var)).invokeSuspend(fscVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lc3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public lc3(pc3 pc3Var, i13 i13Var, l05 l05Var, v03 v03Var) {
        super(1, v03Var);
        this.c = pc3Var;
        this.e = i13Var;
        this.f = l05Var;
    }
}
