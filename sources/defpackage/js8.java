package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
public final class js8 extends dob implements kx4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final kx4 d;

    public js8(kx4 kx4Var, uy2 uy2Var, byte b) {
        super(2, uy2Var);
        this.a = b;
        this.d = kx4Var;
    }

    @Override
    public final uy2 create(Object obj, uy2 uy2Var) {
        byte b = this.a;
        kx4 kx4Var = this.d;
        switch (b) {
            case 0:
                js8 js8Var = new js8(kx4Var, uy2Var, (byte) 0);
                js8Var.c = obj;
                return js8Var;
            default:
                js8 js8Var2 = new js8(kx4Var, uy2Var, (byte) 1);
                js8Var2.c = obj;
                return js8Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        iq7 iq7Var = (iq7) obj;
        uy2 uy2Var = (uy2) obj2;
        switch (b) {
            case 0:
                return ((js8) create(iq7Var, uy2Var)).invokeSuspend(j4fVar);
            default:
                return ((js8) create(iq7Var, uy2Var)).invokeSuspend(j4fVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        kx4 kx4Var = this.d;
        qz2 qz2Var = qz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        gwh.b(obj);
                    } else {
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    gwh.b(obj);
                    this.b = true;
                    obj = kx4Var.invoke((iq7) this.c, this);
                    if (obj == qz2Var) {
                        return qz2Var;
                    }
                }
                iq7 iq7Var = (iq7) obj;
                iq7Var.getClass();
                ((AtomicBoolean) iq7Var.b.a).set(true);
                return iq7Var;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        iq7 iq7Var2 = (iq7) this.c;
                        gwh.b(obj);
                        return iq7Var2;
                    }
                    vce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                gwh.b(obj);
                iq7 iq7Var3 = new iq7(new LinkedHashMap(((iq7) this.c).a()), false);
                this.c = iq7Var3;
                this.b = true;
                if (kx4Var.invoke(iq7Var3, this) == qz2Var) {
                    return qz2Var;
                }
                return iq7Var3;
        }
    }
}
