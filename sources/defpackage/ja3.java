package defpackage;
public final class ja3 extends lqb implements lx4 {
    public final byte a;
    public byte b;
    public boolean c;
    public final pa3 d;
    public final int e;
    public Object f;

    public ja3(pa3 pa3Var, int i, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.d = pa3Var;
        this.e = i;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        int i = this.e;
        pa3 pa3Var = this.d;
        switch (b) {
            case 0:
                ja3 ja3Var = new ja3(pa3Var, i, wy2Var, (byte) 0);
                ja3Var.c = ((Boolean) obj).booleanValue();
                return ja3Var;
            default:
                ja3 ja3Var2 = new ja3(pa3Var, i, wy2Var, (byte) 1);
                ja3Var2.c = ((Boolean) obj).booleanValue();
                return ja3Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((ja3) create(bool, wy2Var)).invokeSuspend(a8fVar);
            default:
                return ((ja3) create(bool, wy2Var)).invokeSuspend(a8fVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ja3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
