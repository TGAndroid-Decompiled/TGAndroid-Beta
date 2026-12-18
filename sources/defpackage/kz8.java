package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
public final class kz8 extends gyb implements l05 {
    public final byte a;
    public boolean b;
    public Object c;
    public final l05 d;

    public kz8(l05 l05Var, v03 v03Var, byte b) {
        super(2, v03Var);
        this.a = b;
        this.d = l05Var;
    }

    @Override
    public final v03 create(Object obj, v03 v03Var) {
        byte b = this.a;
        l05 l05Var = this.d;
        switch (b) {
            case 0:
                kz8 kz8Var = new kz8(l05Var, v03Var, (byte) 0);
                kz8Var.c = obj;
                return kz8Var;
            default:
                kz8 kz8Var2 = new kz8(l05Var, v03Var, (byte) 1);
                kz8Var2.c = obj;
                return kz8Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        fw7 fw7Var = (fw7) obj;
        v03 v03Var = (v03) obj2;
        switch (b) {
            case 0:
                return ((kz8) create(fw7Var, v03Var)).invokeSuspend(fscVar);
            default:
                return ((kz8) create(fw7Var, v03Var)).invokeSuspend(fscVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        l05 l05Var = this.d;
        r13 r13Var = r13.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        wjf.b(obj);
                    } else {
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    wjf.b(obj);
                    this.b = true;
                    obj = l05Var.invoke((fw7) this.c, this);
                    if (obj == r13Var) {
                        return r13Var;
                    }
                }
                fw7 fw7Var = (fw7) obj;
                fw7Var.getClass();
                ((AtomicBoolean) fw7Var.b.a).set(true);
                return fw7Var;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        fw7 fw7Var2 = (fw7) this.c;
                        wjf.b(obj);
                        return fw7Var2;
                    }
                    wzb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wjf.b(obj);
                fw7 fw7Var3 = new fw7(new LinkedHashMap(((fw7) this.c).a()), false);
                this.c = fw7Var3;
                this.b = true;
                if (l05Var.invoke(fw7Var3, this) == r13Var) {
                    return r13Var;
                }
                return fw7Var3;
        }
    }
}
