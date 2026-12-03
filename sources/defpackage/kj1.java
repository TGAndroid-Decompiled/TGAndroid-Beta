package defpackage;

import java.util.List;
import org.json.JSONObject;
public final class kj1 extends ulb implements bv4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;

    public kj1(Object obj, Object obj2, xy2 xy2Var, byte b) {
        super(2, xy2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final xy2 create(Object obj, xy2 xy2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                kj1 kj1Var = new kj1((lj1) obj2, xy2Var, (byte) 0);
                kj1Var.c = obj;
                return kj1Var;
            case 1:
                kj1 kj1Var2 = new kj1((lj1) obj2, xy2Var, (byte) 1);
                kj1Var2.c = obj;
                return kj1Var2;
            case 2:
                kj1 kj1Var3 = new kj1((z9a) obj2, xy2Var, (byte) 2);
                kj1Var3.c = obj;
                return kj1Var3;
            case 3:
                kj1 kj1Var4 = new kj1((List) obj2, xy2Var, (byte) 3);
                kj1Var4.c = obj;
                return kj1Var4;
            case 4:
                return new kj1((bv4) this.c, (k83) obj2, xy2Var, (byte) 4);
            case 5:
                kj1 kj1Var5 = new kj1((oa3) obj2, xy2Var, (byte) 5);
                kj1Var5.c = obj;
                return kj1Var5;
            case 6:
                return new kj1((yy5) this.c, (nu4) obj2, xy2Var, (byte) 6);
            case 7:
                kj1 kj1Var6 = new kj1((kf9) obj2, xy2Var, (byte) 7);
                kj1Var6.c = obj;
                return kj1Var6;
            default:
                kj1 kj1Var7 = new kj1((hp4) obj2, xy2Var, (byte) 8);
                kj1Var7.c = obj;
                return kj1Var7;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        switch (b) {
            case 0:
                return ((kj1) create((bu8) obj, (xy2) obj2)).invokeSuspend(gfcVar);
            case 1:
                return ((kj1) create((hp4) obj, (xy2) obj2)).invokeSuspend(gfcVar);
            case 2:
                return ((kj1) create((sz2) obj, (xy2) obj2)).invokeSuspend(gfcVar);
            case 3:
                return ((kj1) create((r93) obj, (xy2) obj2)).invokeSuspend(gfcVar);
            case 4:
                return ((kj1) create((sz2) obj, (xy2) obj2)).invokeSuspend(gfcVar);
            case 5:
                return ((kj1) create((j77) obj, (xy2) obj2)).invokeSuspend(gfcVar);
            case 6:
                return ((kj1) create((sz2) obj, (xy2) obj2)).invokeSuspend(gfcVar);
            case 7:
                return ((kj1) create((JSONObject) obj, (xy2) obj2)).invokeSuspend(gfcVar);
            default:
                return ((kj1) create(obj, (xy2) obj2)).invokeSuspend(gfcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kj1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public kj1(Object obj, xy2 xy2Var, byte b) {
        super(2, xy2Var);
        this.a = b;
        this.d = obj;
    }
}
