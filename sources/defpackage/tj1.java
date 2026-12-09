package defpackage;

import java.util.List;
import org.json.JSONObject;
public final class tj1 extends lob implements tv4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;

    public tj1(Object obj, Object obj2, gz2 gz2Var, byte b) {
        super(2, gz2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final gz2 create(Object obj, gz2 gz2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                tj1 tj1Var = new tj1((uj1) obj2, gz2Var, (byte) 0);
                tj1Var.c = obj;
                return tj1Var;
            case 1:
                tj1 tj1Var2 = new tj1((uj1) obj2, gz2Var, (byte) 1);
                tj1Var2.c = obj;
                return tj1Var2;
            case 2:
                tj1 tj1Var3 = new tj1((mca) obj2, gz2Var, (byte) 2);
                tj1Var3.c = obj;
                return tj1Var3;
            case 3:
                tj1 tj1Var4 = new tj1((List) obj2, gz2Var, (byte) 3);
                tj1Var4.c = obj;
                return tj1Var4;
            case 4:
                return new tj1((tv4) this.c, (t83) obj2, gz2Var, (byte) 4);
            case 5:
                tj1 tj1Var5 = new tj1((xa3) obj2, gz2Var, (byte) 5);
                tj1Var5.c = obj;
                return tj1Var5;
            case 6:
                return new tj1((r06) this.c, (fv4) obj2, gz2Var, (byte) 6);
            case 7:
                tj1 tj1Var6 = new tj1((di9) obj2, gz2Var, (byte) 7);
                tj1Var6.c = obj;
                return tj1Var6;
            default:
                tj1 tj1Var7 = new tj1((xp4) obj2, gz2Var, (byte) 8);
                tj1Var7.c = obj;
                return tj1Var7;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        whc whcVar = whc.a;
        switch (b) {
            case 0:
                return ((tj1) create((tw8) obj, (gz2) obj2)).invokeSuspend(whcVar);
            case 1:
                return ((tj1) create((xp4) obj, (gz2) obj2)).invokeSuspend(whcVar);
            case 2:
                return ((tj1) create((b03) obj, (gz2) obj2)).invokeSuspend(whcVar);
            case 3:
                return ((tj1) create((aa3) obj, (gz2) obj2)).invokeSuspend(whcVar);
            case 4:
                return ((tj1) create((b03) obj, (gz2) obj2)).invokeSuspend(whcVar);
            case 5:
                return ((tj1) create((d97) obj, (gz2) obj2)).invokeSuspend(whcVar);
            case 6:
                return ((tj1) create((b03) obj, (gz2) obj2)).invokeSuspend(whcVar);
            case 7:
                return ((tj1) create((JSONObject) obj, (gz2) obj2)).invokeSuspend(whcVar);
            default:
                return ((tj1) create(obj, (gz2) obj2)).invokeSuspend(whcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tj1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public tj1(Object obj, gz2 gz2Var, byte b) {
        super(2, gz2Var);
        this.a = b;
        this.d = obj;
    }
}
