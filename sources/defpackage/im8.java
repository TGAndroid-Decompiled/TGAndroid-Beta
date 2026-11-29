package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
public final class im8 extends yib implements kt4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final kt4 d;

    public im8(kt4 kt4Var, fy2 fy2Var, byte b) {
        super(2, fy2Var);
        this.a = b;
        this.d = kt4Var;
    }

    @Override
    public final fy2 create(Object obj, fy2 fy2Var) {
        byte b = this.a;
        kt4 kt4Var = this.d;
        switch (b) {
            case 0:
                im8 im8Var = new im8(kt4Var, fy2Var, (byte) 0);
                im8Var.c = obj;
                return im8Var;
            default:
                im8 im8Var2 = new im8(kt4Var, fy2Var, (byte) 1);
                im8Var2.c = obj;
                return im8Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        icc iccVar = icc.a;
        wl7 wl7Var = (wl7) obj;
        fy2 fy2Var = (fy2) obj2;
        switch (b) {
            case 0:
                return ((im8) create(wl7Var, fy2Var)).invokeSuspend(iccVar);
            default:
                return ((im8) create(wl7Var, fy2Var)).invokeSuspend(iccVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        kt4 kt4Var = this.d;
        bz2 bz2Var = bz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        w0f.b(obj);
                    } else {
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    w0f.b(obj);
                    this.b = true;
                    obj = kt4Var.invoke((wl7) this.c, this);
                    if (obj == bz2Var) {
                        return bz2Var;
                    }
                }
                wl7 wl7Var = (wl7) obj;
                wl7Var.getClass();
                ((AtomicBoolean) wl7Var.b.b).set(true);
                return wl7Var;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        wl7 wl7Var2 = (wl7) this.c;
                        w0f.b(obj);
                        return wl7Var2;
                    }
                    okb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w0f.b(obj);
                wl7 wl7Var3 = new wl7(new LinkedHashMap(((wl7) this.c).a()), false);
                this.c = wl7Var3;
                this.b = true;
                if (kt4Var.invoke(wl7Var3, this) == bz2Var) {
                    return bz2Var;
                }
                return wl7Var3;
        }
    }
}
