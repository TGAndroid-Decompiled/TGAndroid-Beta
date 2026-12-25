package defpackage;

import java.util.List;
import org.json.JSONObject;
public final class ll1 extends bzb implements o15 {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;

    public ll1(Object obj, Object obj2, v13 v13Var, byte b) {
        super(2, v13Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final v13 create(Object obj, v13 v13Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ll1 ll1Var = new ll1((ml1) obj2, v13Var, (byte) 0);
                ll1Var.c = obj;
                return ll1Var;
            case 1:
                ll1 ll1Var2 = new ll1((ml1) obj2, v13Var, (byte) 1);
                ll1Var2.c = obj;
                return ll1Var2;
            case 2:
                ll1 ll1Var3 = new ll1((bma) obj2, v13Var, (byte) 2);
                ll1Var3.c = obj;
                return ll1Var3;
            case 3:
                ll1 ll1Var4 = new ll1((List) obj2, v13Var, (byte) 3);
                ll1Var4.c = obj;
                return ll1Var4;
            case 4:
                return new ll1((o15) this.c, (nb3) obj2, v13Var, (byte) 4);
            case 5:
                ll1 ll1Var5 = new ll1((rd3) obj2, v13Var, (byte) 5);
                ll1Var5.c = obj;
                return ll1Var5;
            case 6:
                return new ll1((a86) this.c, (a15) obj2, v13Var, (byte) 6);
            case 7:
                ll1 ll1Var6 = new ll1((qq9) obj2, v13Var, (byte) 7);
                ll1Var6.c = obj;
                return ll1Var6;
            default:
                ll1 ll1Var7 = new ll1((hv4) obj2, v13Var, (byte) 8);
                ll1Var7.c = obj;
                return ll1Var7;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        etc etcVar = etc.a;
        switch (b) {
            case 0:
                return ((ll1) create((y49) obj, (v13) obj2)).invokeSuspend(etcVar);
            case 1:
                return ((ll1) create((hv4) obj, (v13) obj2)).invokeSuspend(etcVar);
            case 2:
                return ((ll1) create((q23) obj, (v13) obj2)).invokeSuspend(etcVar);
            case 3:
                return ((ll1) create((uc3) obj, (v13) obj2)).invokeSuspend(etcVar);
            case 4:
                return ((ll1) create((q23) obj, (v13) obj2)).invokeSuspend(etcVar);
            case 5:
                return ((ll1) create((gg7) obj, (v13) obj2)).invokeSuspend(etcVar);
            case 6:
                return ((ll1) create((q23) obj, (v13) obj2)).invokeSuspend(etcVar);
            case 7:
                return ((ll1) create((JSONObject) obj, (v13) obj2)).invokeSuspend(etcVar);
            default:
                return ((ll1) create(obj, (v13) obj2)).invokeSuspend(etcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ll1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public ll1(Object obj, v13 v13Var, byte b) {
        super(2, v13Var);
        this.a = b;
        this.d = obj;
    }
}
