package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
public final class hn8 extends vjb implements kt4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final kt4 d;

    public hn8(kt4 kt4Var, kx2 kx2Var, byte b) {
        super(2, kx2Var);
        this.a = b;
        this.d = kt4Var;
    }

    @Override
    public final kx2 create(Object obj, kx2 kx2Var) {
        byte b = this.a;
        kt4 kt4Var = this.d;
        switch (b) {
            case 0:
                hn8 hn8Var = new hn8(kt4Var, kx2Var, (byte) 0);
                hn8Var.c = obj;
                return hn8Var;
            default:
                hn8 hn8Var2 = new hn8(kt4Var, kx2Var, (byte) 1);
                hn8Var2.c = obj;
                return hn8Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        edc edcVar = edc.a;
        dm7 dm7Var = (dm7) obj;
        kx2 kx2Var = (kx2) obj2;
        switch (b) {
            case 0:
                return ((hn8) create(dm7Var, kx2Var)).invokeSuspend(edcVar);
            default:
                return ((hn8) create(dm7Var, kx2Var)).invokeSuspend(edcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        kt4 kt4Var = this.d;
        gy2 gy2Var = gy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        e2f.b(obj);
                    } else {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    e2f.b(obj);
                    this.b = true;
                    obj = kt4Var.invoke((dm7) this.c, this);
                    if (obj == gy2Var) {
                        return gy2Var;
                    }
                }
                dm7 dm7Var = (dm7) obj;
                dm7Var.getClass();
                ((AtomicBoolean) dm7Var.b.b).set(true);
                return dm7Var;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        dm7 dm7Var2 = (dm7) this.c;
                        e2f.b(obj);
                        return dm7Var2;
                    }
                    llb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e2f.b(obj);
                dm7 dm7Var3 = new dm7(new LinkedHashMap(((dm7) this.c).a()), false);
                this.c = dm7Var3;
                this.b = true;
                if (kt4Var.invoke(dm7Var3, this) == gy2Var) {
                    return gy2Var;
                }
                return dm7Var3;
        }
    }
}
