package defpackage;

import java.util.Arrays;
public final class l16 extends zpb implements gw4 {
    public final byte a;
    public boolean b;
    public final n16 c;
    public final ts8 d;
    public final Long e;

    public l16(n16 n16Var, ts8 ts8Var, Long l, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = n16Var;
        this.d = ts8Var;
        this.e = l;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        switch (this.a) {
            case 0:
                return new l16(this.c, this.d, this.e, qz2Var, (byte) 0);
            default:
                return new l16(this.c, this.d, this.e, qz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mjc mjcVar = mjc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
            case 0:
                return ((l16) create(l03Var, qz2Var)).invokeSuspend(mjcVar);
            default:
                return ((l16) create(l03Var, qz2Var)).invokeSuspend(mjcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        ts8 ts8Var = this.d;
        n16 n16Var = this.c;
        m03 m03Var = m03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        a9f.b(obj);
                    } else {
                        prb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    a9f.b(obj);
                    jq4 data = n16Var.c.a.getData();
                    this.b = true;
                    obj = eye.b(data, this);
                    if (obj == m03Var) {
                        return m03Var;
                    }
                }
                dq7 dq7Var = (dq7) obj;
                if (dq7Var != null) {
                    ts8Var.getClass();
                    Object obj2 = dq7Var.a.get(ts8Var);
                    if (obj2 instanceof byte[]) {
                        byte[] bArr = (byte[]) obj2;
                        obj2 = Arrays.copyOf(bArr, bArr.length);
                    }
                    if (obj2 != null) {
                        return obj2;
                    }
                    return l;
                }
                return l;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        a9f.b(obj);
                        return obj;
                    }
                    prb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                a9f.b(obj);
                rs8 rs8Var = n16Var.c;
                m16 m16Var = new m16(ts8Var, l, null);
                this.b = true;
                Object a = rs8Var.a(new qs8(m16Var, null, (byte) 1), this);
                if (a == m03Var) {
                    return m03Var;
                }
                return a;
        }
    }
}
