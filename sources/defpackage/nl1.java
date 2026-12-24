package defpackage;

import java.util.List;
import org.json.JSONObject;
public final class nl1 extends i0c implements q15 {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;

    public nl1(Object obj, Object obj2, x13 x13Var, byte b) {
        super(2, x13Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final x13 create(Object obj, x13 x13Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                nl1 nl1Var = new nl1((ol1) obj2, x13Var, (byte) 0);
                nl1Var.c = obj;
                return nl1Var;
            case 1:
                nl1 nl1Var2 = new nl1((ol1) obj2, x13Var, (byte) 1);
                nl1Var2.c = obj;
                return nl1Var2;
            case 2:
                nl1 nl1Var3 = new nl1((bna) obj2, x13Var, (byte) 2);
                nl1Var3.c = obj;
                return nl1Var3;
            case 3:
                nl1 nl1Var4 = new nl1((List) obj2, x13Var, (byte) 3);
                nl1Var4.c = obj;
                return nl1Var4;
            case 4:
                return new nl1((q15) this.c, (pb3) obj2, x13Var, (byte) 4);
            case 5:
                nl1 nl1Var5 = new nl1((td3) obj2, x13Var, (byte) 5);
                nl1Var5.c = obj;
                return nl1Var5;
            case 6:
                return new nl1((d86) this.c, (c15) obj2, x13Var, (byte) 6);
            case 7:
                nl1 nl1Var6 = new nl1((qr9) obj2, x13Var, (byte) 7);
                nl1Var6.c = obj;
                return nl1Var6;
            default:
                nl1 nl1Var7 = new nl1((jv4) obj2, x13Var, (byte) 8);
                nl1Var7.c = obj;
                return nl1Var7;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        switch (b) {
            case 0:
                return ((nl1) create((x59) obj, (x13) obj2)).invokeSuspend(nucVar);
            case 1:
                return ((nl1) create((jv4) obj, (x13) obj2)).invokeSuspend(nucVar);
            case 2:
                return ((nl1) create((s23) obj, (x13) obj2)).invokeSuspend(nucVar);
            case 3:
                return ((nl1) create((wc3) obj, (x13) obj2)).invokeSuspend(nucVar);
            case 4:
                return ((nl1) create((s23) obj, (x13) obj2)).invokeSuspend(nucVar);
            case 5:
                return ((nl1) create((vg7) obj, (x13) obj2)).invokeSuspend(nucVar);
            case 6:
                return ((nl1) create((s23) obj, (x13) obj2)).invokeSuspend(nucVar);
            case 7:
                return ((nl1) create((JSONObject) obj, (x13) obj2)).invokeSuspend(nucVar);
            default:
                return ((nl1) create(obj, (x13) obj2)).invokeSuspend(nucVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nl1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public nl1(Object obj, x13 x13Var, byte b) {
        super(2, x13Var);
        this.a = b;
        this.d = obj;
    }
}
