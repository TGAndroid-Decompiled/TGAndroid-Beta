package defpackage;
public final class ta3 extends lob implements fv4 {
    public final byte a = 0;
    public byte b;
    public final xa3 c;
    public Object d;
    public final Object e;
    public final Object f;

    public ta3(sg9 sg9Var, xa3 xa3Var, qg9 qg9Var, gz2 gz2Var) {
        super(1, gz2Var);
        this.e = sg9Var;
        this.c = xa3Var;
        this.f = qg9Var;
    }

    @Override
    public final gz2 create(gz2 gz2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        xa3 xa3Var = this.c;
        switch (b) {
            case 0:
                return new ta3((sg9) obj2, xa3Var, (qg9) obj, gz2Var);
            default:
                return new ta3(xa3Var, (tz2) obj2, (tv4) obj, gz2Var);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        whc whcVar = whc.a;
        gz2 gz2Var = (gz2) obj;
        switch (b) {
            case 0:
                return ((ta3) create(gz2Var)).invokeSuspend(whcVar);
            default:
                return ((ta3) create(gz2Var)).invokeSuspend(whcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public ta3(xa3 xa3Var, tz2 tz2Var, tv4 tv4Var, gz2 gz2Var) {
        super(1, gz2Var);
        this.c = xa3Var;
        this.e = tz2Var;
        this.f = tv4Var;
    }
}
