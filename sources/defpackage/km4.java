package defpackage;
public final class km4 extends pnb implements ov4 {
    public final byte a;
    public byte b;
    public Object c;
    public final Object d;

    public km4(Object obj, Object obj2, bz2 bz2Var, byte b) {
        super(2, bz2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final bz2 create(Object obj, bz2 bz2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new km4((lm4) this.c, (eia) obj2, bz2Var, (byte) 0);
            case 1:
                return new km4((hra) this.c, (tga) obj2, bz2Var, (byte) 1);
            default:
                return new km4((z6d) obj2, bz2Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        chc chcVar = chc.a;
        wz2 wz2Var = (wz2) obj;
        bz2 bz2Var = (bz2) obj2;
        switch (b) {
            case 0:
                return ((km4) create(wz2Var, bz2Var)).invokeSuspend(chcVar);
            case 1:
                return ((km4) create(wz2Var, bz2Var)).invokeSuspend(chcVar);
            default:
                return ((km4) create(wz2Var, bz2Var)).invokeSuspend(chcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.km4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public km4(z6d z6dVar, bz2 bz2Var) {
        super(2, bz2Var);
        this.a = (byte) 2;
        this.d = z6dVar;
    }
}
