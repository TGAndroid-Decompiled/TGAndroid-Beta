package defpackage;

import java.io.File;
public final class ja3 extends lob implements tv4 {
    public final byte a;
    public byte b;
    public Object c;
    public Object d;
    public final Object e;

    public ja3(Object obj, gz2 gz2Var, byte b) {
        super(2, gz2Var);
        this.a = b;
        this.e = obj;
    }

    @Override
    public final gz2 create(Object obj, gz2 gz2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                ja3 ja3Var = new ja3((xa3) obj2, gz2Var, (byte) 0);
                ja3Var.c = obj;
                return ja3Var;
            default:
                ja3 ja3Var2 = new ja3((File) obj2, gz2Var, (byte) 1);
                ja3Var2.c = obj;
                return ja3Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        whc whcVar = whc.a;
        switch (b) {
            case 0:
                return ((ja3) create((xp4) obj, (gz2) obj2)).invokeSuspend(whcVar);
            default:
                return ((ja3) create((tw8) obj, (gz2) obj2)).invokeSuspend(whcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ja3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
