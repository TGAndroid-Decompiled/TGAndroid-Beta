package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
public final class bp8 extends tlb implements zu4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final zu4 d;

    public bp8(zu4 zu4Var, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.d = zu4Var;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        zu4 zu4Var = this.d;
        switch (b) {
            case 0:
                bp8 bp8Var = new bp8(zu4Var, wy2Var, (byte) 0);
                bp8Var.c = obj;
                return bp8Var;
            default:
                bp8 bp8Var2 = new bp8(zu4Var, wy2Var, (byte) 1);
                bp8Var2.c = obj;
                return bp8Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        sn7 sn7Var = (sn7) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((bp8) create(sn7Var, wy2Var)).invokeSuspend(ffcVar);
            default:
                return ((bp8) create(sn7Var, wy2Var)).invokeSuspend(ffcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        zu4 zu4Var = this.d;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        j4f.b(obj);
                    } else {
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    j4f.b(obj);
                    this.b = true;
                    obj = zu4Var.invoke((sn7) this.c, this);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                }
                sn7 sn7Var = (sn7) obj;
                sn7Var.getClass();
                ((AtomicBoolean) sn7Var.b.b).set(true);
                return sn7Var;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        sn7 sn7Var2 = (sn7) this.c;
                        j4f.b(obj);
                        return sn7Var2;
                    }
                    jnb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4f.b(obj);
                sn7 sn7Var3 = new sn7(new LinkedHashMap(((sn7) this.c).a()), false);
                this.c = sn7Var3;
                this.b = true;
                if (zu4Var.invoke(sn7Var3, this) == sz2Var) {
                    return sz2Var;
                }
                return sn7Var3;
        }
    }
}
