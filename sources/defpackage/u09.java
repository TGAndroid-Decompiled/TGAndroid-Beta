package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
public final class u09 extends b0c implements k15 {
    public final byte a;
    public boolean b;
    public Object c;
    public final k15 d;

    public u09(k15 k15Var, p13 p13Var, byte b) {
        super(2, p13Var);
        this.a = b;
        this.d = k15Var;
    }

    @Override
    public final p13 create(Object obj, p13 p13Var) {
        byte b = this.a;
        k15 k15Var = this.d;
        switch (b) {
            case 0:
                u09 u09Var = new u09(k15Var, p13Var, (byte) 0);
                u09Var.c = obj;
                return u09Var;
            default:
                u09 u09Var2 = new u09(k15Var, p13Var, (byte) 1);
                u09Var2.c = obj;
                return u09Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        rde rdeVar = rde.a;
        mx7 mx7Var = (mx7) obj;
        p13 p13Var = (p13) obj2;
        switch (b) {
            case 0:
                return ((u09) create(mx7Var, p13Var)).invokeSuspend(rdeVar);
            default:
                return ((u09) create(mx7Var, p13Var)).invokeSuspend(rdeVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        k15 k15Var = this.d;
        l23 l23Var = l23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        q5h.b(obj);
                    } else {
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    q5h.b(obj);
                    this.b = true;
                    obj = k15Var.invoke((mx7) this.c, this);
                    if (obj == l23Var) {
                        return l23Var;
                    }
                }
                mx7 mx7Var = (mx7) obj;
                mx7Var.getClass();
                ((AtomicBoolean) mx7Var.b.a).set(true);
                return mx7Var;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        mx7 mx7Var2 = (mx7) this.c;
                        q5h.b(obj);
                        return mx7Var2;
                    }
                    dld.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q5h.b(obj);
                mx7 mx7Var3 = new mx7(new LinkedHashMap(((mx7) this.c).a()), false);
                this.c = mx7Var3;
                this.b = true;
                if (k15Var.invoke(mx7Var3, this) == l23Var) {
                    return l23Var;
                }
                return mx7Var3;
        }
    }
}
