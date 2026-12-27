package defpackage;
public final class hd3 extends b0c implements w05 {
    public final byte a = 1;
    public byte b;
    public final ld3 c;
    public Object d;
    public final Object e;
    public final Object f;

    public hd3(zp9 zp9Var, ld3 ld3Var, xp9 xp9Var, p13 p13Var) {
        super(1, p13Var);
        this.e = zp9Var;
        this.c = ld3Var;
        this.f = xp9Var;
    }

    @Override
    public final p13 create(p13 p13Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        ld3 ld3Var = this.c;
        switch (b) {
            case 0:
                return new hd3((zp9) obj2, ld3Var, (xp9) obj, p13Var);
            default:
                return new hd3(ld3Var, (c23) obj2, (k15) obj, p13Var);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        rde rdeVar = rde.a;
        p13 p13Var = (p13) obj;
        switch (b) {
            case 0:
                return ((hd3) create(p13Var)).invokeSuspend(rdeVar);
            default:
                return ((hd3) create(p13Var)).invokeSuspend(rdeVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hd3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public hd3(ld3 ld3Var, c23 c23Var, k15 k15Var, p13 p13Var) {
        super(1, p13Var);
        this.c = ld3Var;
        this.e = c23Var;
        this.f = k15Var;
    }
}
