package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
public final class sq8 extends pnb implements ov4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final ov4 d;

    public sq8(ov4 ov4Var, bz2 bz2Var, byte b) {
        super(2, bz2Var);
        this.a = b;
        this.d = ov4Var;
    }

    @Override
    public final bz2 create(Object obj, bz2 bz2Var) {
        byte b = this.a;
        ov4 ov4Var = this.d;
        switch (b) {
            case 0:
                sq8 sq8Var = new sq8(ov4Var, bz2Var, (byte) 0);
                sq8Var.c = obj;
                return sq8Var;
            default:
                sq8 sq8Var2 = new sq8(ov4Var, bz2Var, (byte) 1);
                sq8Var2.c = obj;
                return sq8Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        chc chcVar = chc.a;
        ko7 ko7Var = (ko7) obj;
        bz2 bz2Var = (bz2) obj2;
        switch (b) {
            case 0:
                return ((sq8) create(ko7Var, bz2Var)).invokeSuspend(chcVar);
            default:
                return ((sq8) create(ko7Var, bz2Var)).invokeSuspend(chcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        ov4 ov4Var = this.d;
        xz2 xz2Var = xz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        i6f.b(obj);
                    } else {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    i6f.b(obj);
                    this.b = true;
                    obj = ov4Var.invoke((ko7) this.c, this);
                    if (obj == xz2Var) {
                        return xz2Var;
                    }
                }
                ko7 ko7Var = (ko7) obj;
                ko7Var.getClass();
                ((AtomicBoolean) ko7Var.b.a).set(true);
                return ko7Var;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        ko7 ko7Var2 = (ko7) this.c;
                        i6f.b(obj);
                        return ko7Var2;
                    }
                    fpb.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i6f.b(obj);
                ko7 ko7Var3 = new ko7(new LinkedHashMap(((ko7) this.c).a()), false);
                this.c = ko7Var3;
                this.b = true;
                if (ov4Var.invoke(ko7Var3, this) == xz2Var) {
                    return xz2Var;
                }
                return ko7Var3;
        }
    }
}
