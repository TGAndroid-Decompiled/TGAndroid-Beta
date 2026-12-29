package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
public final class bu8 extends lqb implements lx4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final lx4 d;

    public bu8(lx4 lx4Var, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.d = lx4Var;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        lx4 lx4Var = this.d;
        switch (b) {
            case 0:
                bu8 bu8Var = new bu8(lx4Var, wy2Var, (byte) 0);
                bu8Var.c = obj;
                return bu8Var;
            default:
                bu8 bu8Var2 = new bu8(lx4Var, wy2Var, (byte) 1);
                bu8Var2.c = obj;
                return bu8Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        nr7 nr7Var = (nr7) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((bu8) create(nr7Var, wy2Var)).invokeSuspend(a8fVar);
            default:
                return ((bu8) create(nr7Var, wy2Var)).invokeSuspend(a8fVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        lx4 lx4Var = this.d;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        wzh.b(obj);
                    } else {
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    wzh.b(obj);
                    this.b = true;
                    obj = lx4Var.invoke((nr7) this.c, this);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                }
                nr7 nr7Var = (nr7) obj;
                nr7Var.getClass();
                ((AtomicBoolean) nr7Var.b.a).set(true);
                return nr7Var;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        nr7 nr7Var2 = (nr7) this.c;
                        wzh.b(obj);
                        return nr7Var2;
                    }
                    rfe.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wzh.b(obj);
                nr7 nr7Var3 = new nr7(new LinkedHashMap(((nr7) this.c).a()), false);
                this.c = nr7Var3;
                this.b = true;
                if (lx4Var.invoke(nr7Var3, this) == sz2Var) {
                    return sz2Var;
                }
                return nr7Var3;
        }
    }
}
