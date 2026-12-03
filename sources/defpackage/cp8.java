package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
public final class cp8 extends ulb implements bv4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final bv4 d;

    public cp8(bv4 bv4Var, xy2 xy2Var, byte b) {
        super(2, xy2Var);
        this.a = b;
        this.d = bv4Var;
    }

    @Override
    public final xy2 create(Object obj, xy2 xy2Var) {
        byte b = this.a;
        bv4 bv4Var = this.d;
        switch (b) {
            case 0:
                cp8 cp8Var = new cp8(bv4Var, xy2Var, (byte) 0);
                cp8Var.c = obj;
                return cp8Var;
            default:
                cp8 cp8Var2 = new cp8(bv4Var, xy2Var, (byte) 1);
                cp8Var2.c = obj;
                return cp8Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        tn7 tn7Var = (tn7) obj;
        xy2 xy2Var = (xy2) obj2;
        switch (b) {
            case 0:
                return ((cp8) create(tn7Var, xy2Var)).invokeSuspend(gfcVar);
            default:
                return ((cp8) create(tn7Var, xy2Var)).invokeSuspend(gfcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        bv4 bv4Var = this.d;
        tz2 tz2Var = tz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        j4f.b(obj);
                    } else {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    j4f.b(obj);
                    this.b = true;
                    obj = bv4Var.invoke((tn7) this.c, this);
                    if (obj == tz2Var) {
                        return tz2Var;
                    }
                }
                tn7 tn7Var = (tn7) obj;
                tn7Var.getClass();
                ((AtomicBoolean) tn7Var.b.b).set(true);
                return tn7Var;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        tn7 tn7Var2 = (tn7) this.c;
                        j4f.b(obj);
                        return tn7Var2;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4f.b(obj);
                tn7 tn7Var3 = new tn7(new LinkedHashMap(((tn7) this.c).a()), false);
                this.c = tn7Var3;
                this.b = true;
                if (bv4Var.invoke(tn7Var3, this) == tz2Var) {
                    return tz2Var;
                }
                return tn7Var3;
        }
    }
}
