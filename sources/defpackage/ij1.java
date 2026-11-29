package defpackage;

import java.util.List;
import org.json.JSONObject;
public final class ij1 extends yib implements kt4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;

    public ij1(Object obj, Object obj2, fy2 fy2Var, byte b) {
        super(2, fy2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final fy2 create(Object obj, fy2 fy2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ij1 ij1Var = new ij1((jj1) obj2, fy2Var, (byte) 0);
                ij1Var.c = obj;
                return ij1Var;
            case 1:
                ij1 ij1Var2 = new ij1((jj1) obj2, fy2Var, (byte) 1);
                ij1Var2.c = obj;
                return ij1Var2;
            case 2:
                ij1 ij1Var3 = new ij1((g7a) obj2, fy2Var, (byte) 2);
                ij1Var3.c = obj;
                return ij1Var3;
            case 3:
                ij1 ij1Var4 = new ij1((List) obj2, fy2Var, (byte) 3);
                ij1Var4.c = obj;
                return ij1Var4;
            case 4:
                return new ij1((kt4) this.c, (s73) obj2, fy2Var, (byte) 4);
            case 5:
                ij1 ij1Var5 = new ij1((w93) obj2, fy2Var, (byte) 5);
                ij1Var5.c = obj;
                return ij1Var5;
            case 6:
                return new ij1((ww5) this.c, (ws4) obj2, fy2Var, (byte) 6);
            case 7:
                ij1 ij1Var6 = new ij1((sc9) obj2, fy2Var, (byte) 7);
                ij1Var6.c = obj;
                return ij1Var6;
            default:
                ij1 ij1Var7 = new ij1((qn4) obj2, fy2Var, (byte) 8);
                ij1Var7.c = obj;
                return ij1Var7;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        icc iccVar = icc.a;
        switch (b) {
            case 0:
                return ((ij1) create((gr8) obj, (fy2) obj2)).invokeSuspend(iccVar);
            case 1:
                return ((ij1) create((qn4) obj, (fy2) obj2)).invokeSuspend(iccVar);
            case 2:
                return ((ij1) create((az2) obj, (fy2) obj2)).invokeSuspend(iccVar);
            case 3:
                return ((ij1) create((z83) obj, (fy2) obj2)).invokeSuspend(iccVar);
            case 4:
                return ((ij1) create((az2) obj, (fy2) obj2)).invokeSuspend(iccVar);
            case 5:
                return ((ij1) create((i57) obj, (fy2) obj2)).invokeSuspend(iccVar);
            case 6:
                return ((ij1) create((az2) obj, (fy2) obj2)).invokeSuspend(iccVar);
            case 7:
                return ((ij1) create((JSONObject) obj, (fy2) obj2)).invokeSuspend(iccVar);
            default:
                return ((ij1) create(obj, (fy2) obj2)).invokeSuspend(iccVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public ij1(Object obj, fy2 fy2Var, byte b) {
        super(2, fy2Var);
        this.a = b;
        this.d = obj;
    }
}
