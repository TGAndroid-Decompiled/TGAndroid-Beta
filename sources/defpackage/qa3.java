package defpackage;
public final class qa3 extends lob implements fv4 {
    public Throwable a;
    public byte b;
    public final xa3 c;

    public qa3(xa3 xa3Var, gz2 gz2Var) {
        super(1, gz2Var);
        this.c = xa3Var;
    }

    @Override
    public final gz2 create(gz2 gz2Var) {
        return new qa3(this.c, gz2Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((qa3) create((gz2) obj)).invokeSuspend(whc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qa3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
