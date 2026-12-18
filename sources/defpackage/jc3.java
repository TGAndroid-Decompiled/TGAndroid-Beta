package defpackage;
public final class jc3 extends gyb implements l05 {
    public final byte a;
    public byte b;
    public boolean c;
    public final pc3 d;
    public final int e;
    public Object f;

    public jc3(pc3 pc3Var, int i, v03 v03Var, byte b) {
        super(2, v03Var);
        this.a = b;
        this.d = pc3Var;
        this.e = i;
    }

    @Override
    public final v03 create(Object obj, v03 v03Var) {
        byte b = this.a;
        int i = this.e;
        pc3 pc3Var = this.d;
        switch (b) {
            case 0:
                jc3 jc3Var = new jc3(pc3Var, i, v03Var, (byte) 0);
                jc3Var.c = ((Boolean) obj).booleanValue();
                return jc3Var;
            default:
                jc3 jc3Var2 = new jc3(pc3Var, i, v03Var, (byte) 1);
                jc3Var2.c = ((Boolean) obj).booleanValue();
                return jc3Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        v03 v03Var = (v03) obj2;
        switch (b) {
            case 0:
                return ((jc3) create(bool, v03Var)).invokeSuspend(fscVar);
            default:
                return ((jc3) create(bool, v03Var)).invokeSuspend(fscVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
