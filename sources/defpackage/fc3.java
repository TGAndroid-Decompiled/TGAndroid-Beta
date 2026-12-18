package defpackage;
public final class fc3 extends gyb implements l05 {
    public final byte a;
    public byte b;
    public final pc3 c;

    public fc3(pc3 pc3Var, v03 v03Var, byte b) {
        super(2, v03Var);
        this.a = b;
        this.c = pc3Var;
    }

    @Override
    public final v03 create(Object obj, v03 v03Var) {
        byte b = this.a;
        pc3 pc3Var = this.c;
        switch (b) {
            case 0:
                return new fc3(pc3Var, v03Var, (byte) 0);
            default:
                return new fc3(pc3Var, v03Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        q13 q13Var = (q13) obj;
        v03 v03Var = (v03) obj2;
        switch (b) {
            case 0:
                return ((fc3) create(q13Var, v03Var)).invokeSuspend(fscVar);
            default:
                return ((fc3) create(q13Var, v03Var)).invokeSuspend(fscVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
