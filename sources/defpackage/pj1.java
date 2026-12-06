package defpackage;

import java.util.List;
import org.json.JSONObject;
public final class pj1 extends pnb implements ov4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;

    public pj1(Object obj, Object obj2, bz2 bz2Var, byte b) {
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
                pj1 pj1Var = new pj1((qj1) obj2, bz2Var, (byte) 0);
                pj1Var.c = obj;
                return pj1Var;
            case 1:
                pj1 pj1Var2 = new pj1((qj1) obj2, bz2Var, (byte) 1);
                pj1Var2.c = obj;
                return pj1Var2;
            case 2:
                pj1 pj1Var3 = new pj1((sba) obj2, bz2Var, (byte) 2);
                pj1Var3.c = obj;
                return pj1Var3;
            case 3:
                pj1 pj1Var4 = new pj1((List) obj2, bz2Var, (byte) 3);
                pj1Var4.c = obj;
                return pj1Var4;
            case 4:
                return new pj1((ov4) this.c, (o83) obj2, bz2Var, (byte) 4);
            case 5:
                pj1 pj1Var5 = new pj1((sa3) obj2, bz2Var, (byte) 5);
                pj1Var5.c = obj;
                return pj1Var5;
            case 6:
                return new pj1((nz5) this.c, (av4) obj2, bz2Var, (byte) 6);
            case 7:
                pj1 pj1Var6 = new pj1((ah9) obj2, bz2Var, (byte) 7);
                pj1Var6.c = obj;
                return pj1Var6;
            default:
                pj1 pj1Var7 = new pj1((rp4) obj2, bz2Var, (byte) 8);
                pj1Var7.c = obj;
                return pj1Var7;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        chc chcVar = chc.a;
        switch (b) {
            case 0:
                return ((pj1) create((ov8) obj, (bz2) obj2)).invokeSuspend(chcVar);
            case 1:
                return ((pj1) create((rp4) obj, (bz2) obj2)).invokeSuspend(chcVar);
            case 2:
                return ((pj1) create((wz2) obj, (bz2) obj2)).invokeSuspend(chcVar);
            case 3:
                return ((pj1) create((v93) obj, (bz2) obj2)).invokeSuspend(chcVar);
            case 4:
                return ((pj1) create((wz2) obj, (bz2) obj2)).invokeSuspend(chcVar);
            case 5:
                return ((pj1) create((z77) obj, (bz2) obj2)).invokeSuspend(chcVar);
            case 6:
                return ((pj1) create((wz2) obj, (bz2) obj2)).invokeSuspend(chcVar);
            case 7:
                return ((pj1) create((JSONObject) obj, (bz2) obj2)).invokeSuspend(chcVar);
            default:
                return ((pj1) create(obj, (bz2) obj2)).invokeSuspend(chcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pj1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public pj1(Object obj, bz2 bz2Var, byte b) {
        super(2, bz2Var);
        this.a = b;
        this.d = obj;
    }
}
