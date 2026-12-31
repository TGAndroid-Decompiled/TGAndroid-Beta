package defpackage;

import java.util.List;
import org.json.JSONObject;
public final class gj1 extends ajb implements vu4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;

    public gj1(Object obj, Object obj2, hx2 hx2Var, byte b) {
        super(2, hx2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final hx2 create(Object obj, hx2 hx2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                gj1 gj1Var = new gj1((hj1) obj2, hx2Var, (byte) 0);
                gj1Var.c = obj;
                return gj1Var;
            case 1:
                gj1 gj1Var2 = new gj1((hj1) obj2, hx2Var, (byte) 1);
                gj1Var2.c = obj;
                return gj1Var2;
            case 2:
                gj1 gj1Var3 = new gj1((j8a) obj2, hx2Var, (byte) 2);
                gj1Var3.c = obj;
                return gj1Var3;
            case 3:
                gj1 gj1Var4 = new gj1((List) obj2, hx2Var, (byte) 3);
                gj1Var4.c = obj;
                return gj1Var4;
            case 4:
                return new gj1((vu4) this.c, (w63) obj2, hx2Var, (byte) 4);
            case 5:
                gj1 gj1Var5 = new gj1((a93) obj2, hx2Var, (byte) 5);
                gj1Var5.c = obj;
                return gj1Var5;
            case 6:
                return new gj1((ty5) this.c, (hu4) obj2, hx2Var, (byte) 6);
            case 7:
                gj1 gj1Var6 = new gj1((ne9) obj2, hx2Var, (byte) 7);
                gj1Var6.c = obj;
                return gj1Var6;
            default:
                gj1 gj1Var7 = new gj1((uo4) obj2, hx2Var, (byte) 8);
                gj1Var7.c = obj;
                return gj1Var7;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        switch (b) {
            case 0:
                return ((gj1) create((vt8) obj, (hx2) obj2)).invokeSuspend(fgfVar);
            case 1:
                return ((gj1) create((uo4) obj, (hx2) obj2)).invokeSuspend(fgfVar);
            case 2:
                return ((gj1) create((cy2) obj, (hx2) obj2)).invokeSuspend(fgfVar);
            case 3:
                return ((gj1) create((d83) obj, (hx2) obj2)).invokeSuspend(fgfVar);
            case 4:
                return ((gj1) create((cy2) obj, (hx2) obj2)).invokeSuspend(fgfVar);
            case 5:
                return ((gj1) create((u67) obj, (hx2) obj2)).invokeSuspend(fgfVar);
            case 6:
                return ((gj1) create((cy2) obj, (hx2) obj2)).invokeSuspend(fgfVar);
            case 7:
                return ((gj1) create((JSONObject) obj, (hx2) obj2)).invokeSuspend(fgfVar);
            default:
                return ((gj1) create(obj, (hx2) obj2)).invokeSuspend(fgfVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public gj1(Object obj, hx2 hx2Var, byte b) {
        super(2, hx2Var);
        this.a = b;
        this.d = obj;
    }
}
