package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
public final class ts8 extends fqb implements jw4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final jw4 d;

    public ts8(jw4 jw4Var, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.d = jw4Var;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        jw4 jw4Var = this.d;
        switch (b) {
            case 0:
                ts8 ts8Var = new ts8(jw4Var, qz2Var, (byte) 0);
                ts8Var.c = obj;
                return ts8Var;
            default:
                ts8 ts8Var2 = new ts8(jw4Var, qz2Var, (byte) 1);
                ts8Var2.c = obj;
                return ts8Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        qjc qjcVar = qjc.a;
        gq7 gq7Var = (gq7) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
            case 0:
                return ((ts8) create(gq7Var, qz2Var)).invokeSuspend(qjcVar);
            default:
                return ((ts8) create(gq7Var, qz2Var)).invokeSuspend(qjcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        jw4 jw4Var = this.d;
        m03 m03Var = m03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        e9f.b(obj);
                    } else {
                        vrb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    e9f.b(obj);
                    this.b = true;
                    obj = jw4Var.invoke((gq7) this.c, this);
                    if (obj == m03Var) {
                        return m03Var;
                    }
                }
                gq7 gq7Var = (gq7) obj;
                gq7Var.getClass();
                ((AtomicBoolean) gq7Var.b.a).set(true);
                return gq7Var;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        gq7 gq7Var2 = (gq7) this.c;
                        e9f.b(obj);
                        return gq7Var2;
                    }
                    vrb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e9f.b(obj);
                gq7 gq7Var3 = new gq7(new LinkedHashMap(((gq7) this.c).a()), false);
                this.c = gq7Var3;
                this.b = true;
                if (jw4Var.invoke(gq7Var3, this) == m03Var) {
                    return m03Var;
                }
                return gq7Var3;
        }
    }
}
