package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
public final class lq8 extends hnb implements jv4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final jv4 d;

    public lq8(jv4 jv4Var, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.d = jv4Var;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        jv4 jv4Var = this.d;
        switch (b) {
            case 0:
                lq8 lq8Var = new lq8(jv4Var, wy2Var, (byte) 0);
                lq8Var.c = obj;
                return lq8Var;
            default:
                lq8 lq8Var2 = new lq8(jv4Var, wy2Var, (byte) 1);
                lq8Var2.c = obj;
                return lq8Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        eo7 eo7Var = (eo7) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((lq8) create(eo7Var, wy2Var)).invokeSuspend(vgcVar);
            default:
                return ((lq8) create(eo7Var, wy2Var)).invokeSuspend(vgcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        jv4 jv4Var = this.d;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        e6f.b(obj);
                    } else {
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    e6f.b(obj);
                    this.b = true;
                    obj = jv4Var.invoke((eo7) this.c, this);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                }
                eo7 eo7Var = (eo7) obj;
                eo7Var.getClass();
                ((AtomicBoolean) eo7Var.b.b).set(true);
                return eo7Var;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        eo7 eo7Var2 = (eo7) this.c;
                        e6f.b(obj);
                        return eo7Var2;
                    }
                    xob.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e6f.b(obj);
                eo7 eo7Var3 = new eo7(new LinkedHashMap(((eo7) this.c).a()), false);
                this.c = eo7Var3;
                this.b = true;
                if (jv4Var.invoke(eo7Var3, this) == sz2Var) {
                    return sz2Var;
                }
                return eo7Var3;
        }
    }
}
