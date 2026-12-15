package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
public final class rs8 extends dqb implements hw4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final hw4 d;

    public rs8(hw4 hw4Var, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.d = hw4Var;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        hw4 hw4Var = this.d;
        switch (b) {
            case 0:
                rs8 rs8Var = new rs8(hw4Var, qz2Var, (byte) 0);
                rs8Var.c = obj;
                return rs8Var;
            default:
                rs8 rs8Var2 = new rs8(hw4Var, qz2Var, (byte) 1);
                rs8Var2.c = obj;
                return rs8Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        eq7 eq7Var = (eq7) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
            case 0:
                return ((rs8) create(eq7Var, qz2Var)).invokeSuspend(ojcVar);
            default:
                return ((rs8) create(eq7Var, qz2Var)).invokeSuspend(ojcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        hw4 hw4Var = this.d;
        m03 m03Var = m03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        c9f.b(obj);
                    } else {
                        trb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    c9f.b(obj);
                    this.b = true;
                    obj = hw4Var.invoke((eq7) this.c, this);
                    if (obj == m03Var) {
                        return m03Var;
                    }
                }
                eq7 eq7Var = (eq7) obj;
                eq7Var.getClass();
                ((AtomicBoolean) eq7Var.b.a).set(true);
                return eq7Var;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        eq7 eq7Var2 = (eq7) this.c;
                        c9f.b(obj);
                        return eq7Var2;
                    }
                    trb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c9f.b(obj);
                eq7 eq7Var3 = new eq7(new LinkedHashMap(((eq7) this.c).a()), false);
                this.c = eq7Var3;
                this.b = true;
                if (hw4Var.invoke(eq7Var3, this) == m03Var) {
                    return m03Var;
                }
                return eq7Var3;
        }
    }
}
