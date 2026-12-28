package defpackage;

import java.io.File;
public final class aa3 extends dob implements kx4 {
    public final byte a;
    public byte b;
    public Object c;
    public Object d;
    public final Object e;

    public aa3(Object obj, uy2 uy2Var, byte b) {
        super(2, uy2Var);
        this.a = b;
        this.e = obj;
    }

    @Override
    public final uy2 create(Object obj, uy2 uy2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                aa3 aa3Var = new aa3((oa3) obj2, uy2Var, (byte) 0);
                aa3Var.c = obj;
                return aa3Var;
            default:
                aa3 aa3Var2 = new aa3((File) obj2, uy2Var, (byte) 1);
                aa3Var2.c = obj;
                return aa3Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        switch (b) {
            case 0:
                return ((aa3) create((fr4) obj, (uy2) obj2)).invokeSuspend(j4fVar);
            default:
                return ((aa3) create((ex8) obj, (uy2) obj2)).invokeSuspend(j4fVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aa3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
