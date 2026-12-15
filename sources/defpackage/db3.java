package defpackage;
public final class db3 extends fqb implements jw4 {
    public final byte a;
    public byte b;
    public boolean c;
    public final jb3 d;
    public final int e;
    public Object f;

    public db3(jb3 jb3Var, int i, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.d = jb3Var;
        this.e = i;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        int i = this.e;
        jb3 jb3Var = this.d;
        switch (b) {
            case 0:
                db3 db3Var = new db3(jb3Var, i, qz2Var, (byte) 0);
                db3Var.c = ((Boolean) obj).booleanValue();
                return db3Var;
            default:
                db3 db3Var2 = new db3(jb3Var, i, qz2Var, (byte) 1);
                db3Var2.c = ((Boolean) obj).booleanValue();
                return db3Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        qjc qjcVar = qjc.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
            case 0:
                return ((db3) create(bool, qz2Var)).invokeSuspend(qjcVar);
            default:
                return ((db3) create(bool, qz2Var)).invokeSuspend(qjcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.db3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
