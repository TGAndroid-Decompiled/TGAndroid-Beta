package defpackage;

import java.util.List;
import org.json.JSONObject;
public final class rj1 extends lsb implements ow4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;

    public rj1(Object obj, Object obj2, nz2 nz2Var, byte b) {
        super(2, nz2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final nz2 create(Object obj, nz2 nz2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                rj1 rj1Var = new rj1((sj1) obj2, nz2Var, (byte) 0);
                rj1Var.c = obj;
                return rj1Var;
            case 1:
                rj1 rj1Var2 = new rj1((sj1) obj2, nz2Var, (byte) 1);
                rj1Var2.c = obj;
                return rj1Var2;
            case 2:
                rj1 rj1Var3 = new rj1((lfa) obj2, nz2Var, (byte) 2);
                rj1Var3.c = obj;
                return rj1Var3;
            case 3:
                rj1 rj1Var4 = new rj1((List) obj2, nz2Var, (byte) 3);
                rj1Var4.c = obj;
                return rj1Var4;
            case 4:
                return new rj1((ow4) this.c, (a93) obj2, nz2Var, (byte) 4);
            case 5:
                rj1 rj1Var5 = new rj1((eb3) obj2, nz2Var, (byte) 5);
                rj1Var5.c = obj;
                return rj1Var5;
            case 6:
                return new rj1((b26) this.c, (aw4) obj2, nz2Var, (byte) 6);
            case 7:
                rj1 rj1Var6 = new rj1((xk9) obj2, nz2Var, (byte) 7);
                rj1Var6.c = obj;
                return rj1Var6;
            default:
                rj1 rj1Var7 = new rj1((kq4) obj2, nz2Var, (byte) 8);
                rj1Var7.c = obj;
                return rj1Var7;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        emc emcVar = emc.a;
        switch (b) {
            case 0:
                return ((rj1) create((fz8) obj, (nz2) obj2)).invokeSuspend(emcVar);
            case 1:
                return ((rj1) create((kq4) obj, (nz2) obj2)).invokeSuspend(emcVar);
            case 2:
                return ((rj1) create((i03) obj, (nz2) obj2)).invokeSuspend(emcVar);
            case 3:
                return ((rj1) create((ha3) obj, (nz2) obj2)).invokeSuspend(emcVar);
            case 4:
                return ((rj1) create((i03) obj, (nz2) obj2)).invokeSuspend(emcVar);
            case 5:
                return ((rj1) create((ua7) obj, (nz2) obj2)).invokeSuspend(emcVar);
            case 6:
                return ((rj1) create((i03) obj, (nz2) obj2)).invokeSuspend(emcVar);
            case 7:
                return ((rj1) create((JSONObject) obj, (nz2) obj2)).invokeSuspend(emcVar);
            default:
                return ((rj1) create(obj, (nz2) obj2)).invokeSuspend(emcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rj1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public rj1(Object obj, nz2 nz2Var, byte b) {
        super(2, nz2Var);
        this.a = b;
        this.d = obj;
    }
}
