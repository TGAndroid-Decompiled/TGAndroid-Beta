package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
public final class ns8 extends spb implements ew4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final ew4 d;

    public ns8(ew4 ew4Var, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.d = ew4Var;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        ew4 ew4Var = this.d;
        switch (b) {
            case 0:
                ns8 ns8Var = new ns8(ew4Var, qz2Var, (byte) 0);
                ns8Var.c = obj;
                return ns8Var;
            default:
                ns8 ns8Var2 = new ns8(ew4Var, qz2Var, (byte) 1);
                ns8Var2.c = obj;
                return ns8Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fjc fjcVar = fjc.a;
        aq7 aq7Var = (aq7) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
            case 0:
                return ((ns8) create(aq7Var, qz2Var)).invokeSuspend(fjcVar);
            default:
                return ((ns8) create(aq7Var, qz2Var)).invokeSuspend(fjcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        ew4 ew4Var = this.d;
        m03 m03Var = m03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        q8f.b(obj);
                    } else {
                        irb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    q8f.b(obj);
                    this.b = true;
                    obj = ew4Var.invoke((aq7) this.c, this);
                    if (obj == m03Var) {
                        return m03Var;
                    }
                }
                aq7 aq7Var = (aq7) obj;
                aq7Var.getClass();
                ((AtomicBoolean) aq7Var.b.a).set(true);
                return aq7Var;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        aq7 aq7Var2 = (aq7) this.c;
                        q8f.b(obj);
                        return aq7Var2;
                    }
                    irb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q8f.b(obj);
                aq7 aq7Var3 = new aq7(new LinkedHashMap(((aq7) this.c).a()), false);
                this.c = aq7Var3;
                this.b = true;
                if (ew4Var.invoke(aq7Var3, this) == m03Var) {
                    return m03Var;
                }
                return aq7Var3;
        }
    }
}
