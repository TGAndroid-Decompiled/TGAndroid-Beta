package defpackage;

import java.util.Arrays;
public final class o16 extends fqb implements jw4 {
    public final byte a;
    public boolean b;
    public final q16 c;
    public final ws8 d;
    public final Long e;

    public o16(q16 q16Var, ws8 ws8Var, Long l, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = q16Var;
        this.d = ws8Var;
        this.e = l;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        switch (this.a) {
            case 0:
                return new o16(this.c, this.d, this.e, qz2Var, (byte) 0);
            default:
                return new o16(this.c, this.d, this.e, qz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        qjc qjcVar = qjc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
            case 0:
                return ((o16) create(l03Var, qz2Var)).invokeSuspend(qjcVar);
            default:
                return ((o16) create(l03Var, qz2Var)).invokeSuspend(qjcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        ws8 ws8Var = this.d;
        q16 q16Var = this.c;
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
                    kq4 data = q16Var.c.a.getData();
                    this.b = true;
                    obj = iye.b(data, this);
                    if (obj == m03Var) {
                        return m03Var;
                    }
                }
                gq7 gq7Var = (gq7) obj;
                if (gq7Var != null) {
                    ws8Var.getClass();
                    Object obj2 = gq7Var.a.get(ws8Var);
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
                        e9f.b(obj);
                        return obj;
                    }
                    vrb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e9f.b(obj);
                us8 us8Var = q16Var.c;
                p16 p16Var = new p16(ws8Var, l, null);
                this.b = true;
                Object a = us8Var.a(new ts8(p16Var, null, (byte) 1), this);
                if (a == m03Var) {
                    return m03Var;
                }
                return a;
        }
    }
}
