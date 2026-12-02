package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
public final class cp8 extends ulb implements av4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final av4 d;

    public cp8(av4 av4Var, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.d = av4Var;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        av4 av4Var = this.d;
        switch (b) {
            case 0:
                cp8 cp8Var = new cp8(av4Var, wy2Var, (byte) 0);
                cp8Var.c = obj;
                return cp8Var;
            default:
                cp8 cp8Var2 = new cp8(av4Var, wy2Var, (byte) 1);
                cp8Var2.c = obj;
                return cp8Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        tn7 tn7Var = (tn7) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((cp8) create(tn7Var, wy2Var)).invokeSuspend(gfcVar);
            default:
                return ((cp8) create(tn7Var, wy2Var)).invokeSuspend(gfcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        av4 av4Var = this.d;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        k4f.b(obj);
                    } else {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    k4f.b(obj);
                    this.b = true;
                    obj = av4Var.invoke((tn7) this.c, this);
                    if (obj == sz2Var) {
                        return sz2Var;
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
                        k4f.b(obj);
                        return tn7Var2;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                k4f.b(obj);
                tn7 tn7Var3 = new tn7(new LinkedHashMap(((tn7) this.c).a()), false);
                this.c = tn7Var3;
                this.b = true;
                if (av4Var.invoke(tn7Var3, this) == sz2Var) {
                    return sz2Var;
                }
                return tn7Var3;
        }
    }
}
