package defpackage;

import java.util.List;
import org.json.JSONObject;
public final class hl1 extends b0c implements k15 {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;

    public hl1(Object obj, Object obj2, p13 p13Var, byte b) {
        super(2, p13Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final p13 create(Object obj, p13 p13Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                hl1 hl1Var = new hl1((il1) obj2, p13Var, (byte) 0);
                hl1Var.c = obj;
                return hl1Var;
            case 1:
                hl1 hl1Var2 = new hl1((il1) obj2, p13Var, (byte) 1);
                hl1Var2.c = obj;
                return hl1Var2;
            case 2:
                hl1 hl1Var3 = new hl1((tma) obj2, p13Var, (byte) 2);
                hl1Var3.c = obj;
                return hl1Var3;
            case 3:
                hl1 hl1Var4 = new hl1((List) obj2, p13Var, (byte) 3);
                hl1Var4.c = obj;
                return hl1Var4;
            case 4:
                return new hl1((k15) this.c, (hb3) obj2, p13Var, (byte) 4);
            case 5:
                hl1 hl1Var5 = new hl1((ld3) obj2, p13Var, (byte) 5);
                hl1Var5.c = obj;
                return hl1Var5;
            case 6:
                return new hl1((v76) this.c, (w05) obj2, p13Var, (byte) 6);
            case 7:
                hl1 hl1Var6 = new hl1((kr9) obj2, p13Var, (byte) 7);
                hl1Var6.c = obj;
                return hl1Var6;
            default:
                hl1 hl1Var7 = new hl1((dv4) obj2, p13Var, (byte) 8);
                hl1Var7.c = obj;
                return hl1Var7;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        rde rdeVar = rde.a;
        switch (b) {
            case 0:
                return ((hl1) create((s59) obj, (p13) obj2)).invokeSuspend(rdeVar);
            case 1:
                return ((hl1) create((dv4) obj, (p13) obj2)).invokeSuspend(rdeVar);
            case 2:
                return ((hl1) create((k23) obj, (p13) obj2)).invokeSuspend(rdeVar);
            case 3:
                return ((hl1) create((oc3) obj, (p13) obj2)).invokeSuspend(rdeVar);
            case 4:
                return ((hl1) create((k23) obj, (p13) obj2)).invokeSuspend(rdeVar);
            case 5:
                return ((hl1) create((mg7) obj, (p13) obj2)).invokeSuspend(rdeVar);
            case 6:
                return ((hl1) create((k23) obj, (p13) obj2)).invokeSuspend(rdeVar);
            case 7:
                return ((hl1) create((JSONObject) obj, (p13) obj2)).invokeSuspend(rdeVar);
            default:
                return ((hl1) create(obj, (p13) obj2)).invokeSuspend(rdeVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public hl1(Object obj, p13 p13Var, byte b) {
        super(2, p13Var);
        this.a = b;
        this.d = obj;
    }
}
