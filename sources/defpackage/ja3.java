package defpackage;
public final class ja3 extends hnb implements vu4 {
    public final byte a = 0;
    public byte b;
    public final na3 c;
    public Object d;
    public final Object e;
    public final Object f;

    public ja3(ef9 ef9Var, na3 na3Var, cf9 cf9Var, wy2 wy2Var) {
        super(1, wy2Var);
        this.e = ef9Var;
        this.c = na3Var;
        this.f = cf9Var;
    }

    @Override
    public final wy2 create(wy2 wy2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        na3 na3Var = this.c;
        switch (b) {
            case 0:
                return new ja3((ef9) obj2, na3Var, (cf9) obj, wy2Var);
            default:
                return new ja3(na3Var, (jz2) obj2, (jv4) obj, wy2Var);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        wy2 wy2Var = (wy2) obj;
        switch (b) {
            case 0:
                return ((ja3) create(wy2Var)).invokeSuspend(vgcVar);
            default:
                return ((ja3) create(wy2Var)).invokeSuspend(vgcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ja3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public ja3(na3 na3Var, jz2 jz2Var, jv4 jv4Var, wy2 wy2Var) {
        super(1, wy2Var);
        this.c = na3Var;
        this.e = jz2Var;
        this.f = jv4Var;
    }
}
