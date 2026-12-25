package defpackage;
public final class nd3 extends bzb implements a15 {
    public final byte a = 0;
    public byte b;
    public final rd3 c;
    public Object d;
    public final Object e;
    public final Object f;

    public nd3(fp9 fp9Var, rd3 rd3Var, dp9 dp9Var, v13 v13Var) {
        super(1, v13Var);
        this.e = fp9Var;
        this.c = rd3Var;
        this.f = dp9Var;
    }

    @Override
    public final v13 create(v13 v13Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        rd3 rd3Var = this.c;
        switch (b) {
            case 0:
                return new nd3((fp9) obj2, rd3Var, (dp9) obj, v13Var);
            default:
                return new nd3(rd3Var, (i23) obj2, (o15) obj, v13Var);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        etc etcVar = etc.a;
        v13 v13Var = (v13) obj;
        switch (b) {
            case 0:
                return ((nd3) create(v13Var)).invokeSuspend(etcVar);
            default:
                return ((nd3) create(v13Var)).invokeSuspend(etcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nd3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public nd3(rd3 rd3Var, i23 i23Var, o15 o15Var, v13 v13Var) {
        super(1, v13Var);
        this.c = rd3Var;
        this.e = i23Var;
        this.f = o15Var;
    }
}
