package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
public final class ep8 extends ajb implements vu4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final vu4 d;

    public ep8(vu4 vu4Var, hx2 hx2Var, byte b) {
        super(2, hx2Var);
        this.a = b;
        this.d = vu4Var;
    }

    @Override
    public final hx2 create(Object obj, hx2 hx2Var) {
        byte b = this.a;
        vu4 vu4Var = this.d;
        switch (b) {
            case 0:
                ep8 ep8Var = new ep8(vu4Var, hx2Var, (byte) 0);
                ep8Var.c = obj;
                return ep8Var;
            default:
                ep8 ep8Var2 = new ep8(vu4Var, hx2Var, (byte) 1);
                ep8Var2.c = obj;
                return ep8Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        in7 in7Var = (in7) obj;
        hx2 hx2Var = (hx2) obj2;
        switch (b) {
            case 0:
                return ((ep8) create(in7Var, hx2Var)).invokeSuspend(fgfVar);
            default:
                return ((ep8) create(in7Var, hx2Var)).invokeSuspend(fgfVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        vu4 vu4Var = this.d;
        dy2 dy2Var = dy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        x7i.b(obj);
                    } else {
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    x7i.b(obj);
                    this.b = true;
                    obj = vu4Var.invoke((in7) this.c, this);
                    if (obj == dy2Var) {
                        return dy2Var;
                    }
                }
                in7 in7Var = (in7) obj;
                in7Var.getClass();
                ((AtomicBoolean) in7Var.b.a).set(true);
                return in7Var;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        in7 in7Var2 = (in7) this.c;
                        x7i.b(obj);
                        return in7Var2;
                    }
                    une.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x7i.b(obj);
                in7 in7Var3 = new in7(new LinkedHashMap(((in7) this.c).a()), false);
                this.c = in7Var3;
                this.b = true;
                if (vu4Var.invoke(in7Var3, this) == dy2Var) {
                    return dy2Var;
                }
                return in7Var3;
        }
    }
}
