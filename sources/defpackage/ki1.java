package defpackage;

import java.util.List;
import org.json.JSONObject;
public final class ki1 extends vjb implements kt4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;

    public ki1(Object obj, Object obj2, kx2 kx2Var, byte b) {
        super(2, kx2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final kx2 create(Object obj, kx2 kx2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ki1 ki1Var = new ki1((li1) obj2, kx2Var, (byte) 0);
                ki1Var.c = obj;
                return ki1Var;
            case 1:
                ki1 ki1Var2 = new ki1((li1) obj2, kx2Var, (byte) 1);
                ki1Var2.c = obj;
                return ki1Var2;
            case 2:
                ki1 ki1Var3 = new ki1((g8a) obj2, kx2Var, (byte) 2);
                ki1Var3.c = obj;
                return ki1Var3;
            case 3:
                ki1 ki1Var4 = new ki1((List) obj2, kx2Var, (byte) 3);
                ki1Var4.c = obj;
                return ki1Var4;
            case 4:
                return new ki1((kt4) this.c, (w63) obj2, kx2Var, (byte) 4);
            case 5:
                ki1 ki1Var5 = new ki1((a93) obj2, kx2Var, (byte) 5);
                ki1Var5.c = obj;
                return ki1Var5;
            case 6:
                return new ki1((ex5) this.c, (ws4) obj2, kx2Var, (byte) 6);
            case 7:
                ki1 ki1Var6 = new ki1((pd9) obj2, kx2Var, (byte) 7);
                ki1Var6.c = obj;
                return ki1Var6;
            default:
                ki1 ki1Var7 = new ki1((pn4) obj2, kx2Var, (byte) 8);
                ki1Var7.c = obj;
                return ki1Var7;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        edc edcVar = edc.a;
        switch (b) {
            case 0:
                return ((ki1) create((hs8) obj, (kx2) obj2)).invokeSuspend(edcVar);
            case 1:
                return ((ki1) create((pn4) obj, (kx2) obj2)).invokeSuspend(edcVar);
            case 2:
                return ((ki1) create((fy2) obj, (kx2) obj2)).invokeSuspend(edcVar);
            case 3:
                return ((ki1) create((d83) obj, (kx2) obj2)).invokeSuspend(edcVar);
            case 4:
                return ((ki1) create((fy2) obj, (kx2) obj2)).invokeSuspend(edcVar);
            case 5:
                return ((ki1) create((q57) obj, (kx2) obj2)).invokeSuspend(edcVar);
            case 6:
                return ((ki1) create((fy2) obj, (kx2) obj2)).invokeSuspend(edcVar);
            case 7:
                return ((ki1) create((JSONObject) obj, (kx2) obj2)).invokeSuspend(edcVar);
            default:
                return ((ki1) create(obj, (kx2) obj2)).invokeSuspend(edcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ki1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public ki1(Object obj, kx2 kx2Var, byte b) {
        super(2, kx2Var);
        this.a = b;
        this.d = obj;
    }
}
