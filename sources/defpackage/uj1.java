package defpackage;

import java.util.List;
import org.json.JSONObject;
public final class uj1 extends dqb implements hw4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;

    public uj1(Object obj, Object obj2, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                uj1 uj1Var = new uj1((vj1) obj2, qz2Var, (byte) 0);
                uj1Var.c = obj;
                return uj1Var;
            case 1:
                uj1 uj1Var2 = new uj1((vj1) obj2, qz2Var, (byte) 1);
                uj1Var2.c = obj;
                return uj1Var2;
            case 2:
                uj1 uj1Var3 = new uj1((nda) obj2, qz2Var, (byte) 2);
                uj1Var3.c = obj;
                return uj1Var3;
            case 3:
                uj1 uj1Var4 = new uj1((List) obj2, qz2Var, (byte) 3);
                uj1Var4.c = obj;
                return uj1Var4;
            case 4:
                return new uj1((hw4) this.c, (f93) obj2, qz2Var, (byte) 4);
            case 5:
                uj1 uj1Var5 = new uj1((jb3) obj2, qz2Var, (byte) 5);
                uj1Var5.c = obj;
                return uj1Var5;
            case 6:
                return new uj1((o16) this.c, (tv4) obj2, qz2Var, (byte) 6);
            case 7:
                uj1 uj1Var6 = new uj1((aj9) obj2, qz2Var, (byte) 7);
                uj1Var6.c = obj;
                return uj1Var6;
            default:
                uj1 uj1Var7 = new uj1((lq4) obj2, qz2Var, (byte) 8);
                uj1Var7.c = obj;
                return uj1Var7;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        switch (b) {
            case 0:
                return ((uj1) create((ox8) obj, (qz2) obj2)).invokeSuspend(ojcVar);
            case 1:
                return ((uj1) create((lq4) obj, (qz2) obj2)).invokeSuspend(ojcVar);
            case 2:
                return ((uj1) create((l03) obj, (qz2) obj2)).invokeSuspend(ojcVar);
            case 3:
                return ((uj1) create((ma3) obj, (qz2) obj2)).invokeSuspend(ojcVar);
            case 4:
                return ((uj1) create((l03) obj, (qz2) obj2)).invokeSuspend(ojcVar);
            case 5:
                return ((uj1) create((q97) obj, (qz2) obj2)).invokeSuspend(ojcVar);
            case 6:
                return ((uj1) create((l03) obj, (qz2) obj2)).invokeSuspend(ojcVar);
            case 7:
                return ((uj1) create((JSONObject) obj, (qz2) obj2)).invokeSuspend(ojcVar);
            default:
                return ((uj1) create(obj, (qz2) obj2)).invokeSuspend(ojcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uj1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public uj1(Object obj, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.d = obj;
    }
}
