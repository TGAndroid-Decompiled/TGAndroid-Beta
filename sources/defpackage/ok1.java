package defpackage;

import java.util.List;
import org.json.JSONObject;
public final class ok1 extends gyb implements l05 {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;

    public ok1(Object obj, Object obj2, v03 v03Var, byte b) {
        super(2, v03Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final v03 create(Object obj, v03 v03Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ok1 ok1Var = new ok1((pk1) obj2, v03Var, (byte) 0);
                ok1Var.c = obj;
                return ok1Var;
            case 1:
                ok1 ok1Var2 = new ok1((pk1) obj2, v03Var, (byte) 1);
                ok1Var2.c = obj;
                return ok1Var2;
            case 2:
                ok1 ok1Var3 = new ok1((kla) obj2, v03Var, (byte) 2);
                ok1Var3.c = obj;
                return ok1Var3;
            case 3:
                ok1 ok1Var4 = new ok1((List) obj2, v03Var, (byte) 3);
                ok1Var4.c = obj;
                return ok1Var4;
            case 4:
                return new ok1((l05) this.c, (la3) obj2, v03Var, (byte) 4);
            case 5:
                ok1 ok1Var5 = new ok1((pc3) obj2, v03Var, (byte) 5);
                ok1Var5.c = obj;
                return ok1Var5;
            case 6:
                return new ok1((v66) this.c, (xz4) obj2, v03Var, (byte) 6);
            case 7:
                ok1 ok1Var6 = new ok1((yp9) obj2, v03Var, (byte) 7);
                ok1Var6.c = obj;
                return ok1Var6;
            default:
                ok1 ok1Var7 = new ok1((eu4) obj2, v03Var, (byte) 8);
                ok1Var7.c = obj;
                return ok1Var7;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        switch (b) {
            case 0:
                return ((ok1) create((i49) obj, (v03) obj2)).invokeSuspend(fscVar);
            case 1:
                return ((ok1) create((eu4) obj, (v03) obj2)).invokeSuspend(fscVar);
            case 2:
                return ((ok1) create((q13) obj, (v03) obj2)).invokeSuspend(fscVar);
            case 3:
                return ((ok1) create((sb3) obj, (v03) obj2)).invokeSuspend(fscVar);
            case 4:
                return ((ok1) create((q13) obj, (v03) obj2)).invokeSuspend(fscVar);
            case 5:
                return ((ok1) create((if7) obj, (v03) obj2)).invokeSuspend(fscVar);
            case 6:
                return ((ok1) create((q13) obj, (v03) obj2)).invokeSuspend(fscVar);
            case 7:
                return ((ok1) create((JSONObject) obj, (v03) obj2)).invokeSuspend(fscVar);
            default:
                return ((ok1) create(obj, (v03) obj2)).invokeSuspend(fscVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ok1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public ok1(Object obj, v03 v03Var, byte b) {
        super(2, v03Var);
        this.a = b;
        this.d = obj;
    }
}
