package defpackage;

import java.util.List;
import org.json.JSONObject;
public final class jj1 extends ulb implements av4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;

    public jj1(Object obj, Object obj2, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                jj1 jj1Var = new jj1((kj1) obj2, wy2Var, (byte) 0);
                jj1Var.c = obj;
                return jj1Var;
            case 1:
                jj1 jj1Var2 = new jj1((kj1) obj2, wy2Var, (byte) 1);
                jj1Var2.c = obj;
                return jj1Var2;
            case 2:
                jj1 jj1Var3 = new jj1((z9a) obj2, wy2Var, (byte) 2);
                jj1Var3.c = obj;
                return jj1Var3;
            case 3:
                jj1 jj1Var4 = new jj1((List) obj2, wy2Var, (byte) 3);
                jj1Var4.c = obj;
                return jj1Var4;
            case 4:
                return new jj1((av4) this.c, (j83) obj2, wy2Var, (byte) 4);
            case 5:
                jj1 jj1Var5 = new jj1((na3) obj2, wy2Var, (byte) 5);
                jj1Var5.c = obj;
                return jj1Var5;
            case 6:
                return new jj1((xy5) this.c, (mu4) obj2, wy2Var, (byte) 6);
            case 7:
                jj1 jj1Var6 = new jj1((kf9) obj2, wy2Var, (byte) 7);
                jj1Var6.c = obj;
                return jj1Var6;
            default:
                jj1 jj1Var7 = new jj1((gp4) obj2, wy2Var, (byte) 8);
                jj1Var7.c = obj;
                return jj1Var7;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        switch (b) {
            case 0:
                return ((jj1) create((bu8) obj, (wy2) obj2)).invokeSuspend(gfcVar);
            case 1:
                return ((jj1) create((gp4) obj, (wy2) obj2)).invokeSuspend(gfcVar);
            case 2:
                return ((jj1) create((rz2) obj, (wy2) obj2)).invokeSuspend(gfcVar);
            case 3:
                return ((jj1) create((q93) obj, (wy2) obj2)).invokeSuspend(gfcVar);
            case 4:
                return ((jj1) create((rz2) obj, (wy2) obj2)).invokeSuspend(gfcVar);
            case 5:
                return ((jj1) create((i77) obj, (wy2) obj2)).invokeSuspend(gfcVar);
            case 6:
                return ((jj1) create((rz2) obj, (wy2) obj2)).invokeSuspend(gfcVar);
            case 7:
                return ((jj1) create((JSONObject) obj, (wy2) obj2)).invokeSuspend(gfcVar);
            default:
                return ((jj1) create(obj, (wy2) obj2)).invokeSuspend(gfcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public jj1(Object obj, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.d = obj;
    }
}
