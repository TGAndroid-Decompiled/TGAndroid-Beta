package defpackage;

import java.util.Arrays;
public final class m16 extends dqb implements hw4 {
    public final byte a;
    public boolean b;
    public final o16 c;
    public final us8 d;
    public final Long e;

    public m16(o16 o16Var, us8 us8Var, Long l, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = o16Var;
        this.d = us8Var;
        this.e = l;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        switch (this.a) {
            case 0:
                return new m16(this.c, this.d, this.e, qz2Var, (byte) 0);
            default:
                return new m16(this.c, this.d, this.e, qz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
            case 0:
                return ((m16) create(l03Var, qz2Var)).invokeSuspend(ojcVar);
            default:
                return ((m16) create(l03Var, qz2Var)).invokeSuspend(ojcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        us8 us8Var = this.d;
        o16 o16Var = this.c;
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
                    kq4 data = o16Var.c.a.getData();
                    this.b = true;
                    obj = gye.b(data, this);
                    if (obj == m03Var) {
                        return m03Var;
                    }
                }
                eq7 eq7Var = (eq7) obj;
                if (eq7Var != null) {
                    us8Var.getClass();
                    Object obj2 = eq7Var.a.get(us8Var);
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
                        c9f.b(obj);
                        return obj;
                    }
                    trb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c9f.b(obj);
                ss8 ss8Var = o16Var.c;
                n16 n16Var = new n16(us8Var, l, null);
                this.b = true;
                Object a = ss8Var.a(new rs8(n16Var, null, (byte) 1), this);
                if (a == m03Var) {
                    return m03Var;
                }
                return a;
        }
    }
}
