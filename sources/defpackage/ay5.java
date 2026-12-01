package defpackage;

import java.util.Arrays;
public final class ay5 extends blb implements gu4 {
    public final byte a;
    public boolean b;
    public final cy5 c;
    public final qo8 d;
    public final Long e;

    public ay5(cy5 cy5Var, qo8 qo8Var, Long l, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.c = cy5Var;
        this.d = qo8Var;
        this.e = l;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        switch (this.a) {
            case 0:
                return new ay5(this.c, this.d, this.e, dy2Var, (byte) 0);
            default:
                return new ay5(this.c, this.d, this.e, dy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        lec lecVar = lec.a;
        yy2 yy2Var = (yy2) obj;
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
            case 0:
                return ((ay5) create(yy2Var, dy2Var)).invokeSuspend(lecVar);
            default:
                return ((ay5) create(yy2Var, dy2Var)).invokeSuspend(lecVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        qo8 qo8Var = this.d;
        cy5 cy5Var = this.c;
        zy2 zy2Var = zy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        m3f.b(obj);
                    } else {
                        rmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    m3f.b(obj);
                    lo4 data = cy5Var.c.a.getData();
                    this.b = true;
                    obj = sse.b(data, this);
                    if (obj == zy2Var) {
                        return zy2Var;
                    }
                }
                dn7 dn7Var = (dn7) obj;
                if (dn7Var != null) {
                    qo8Var.getClass();
                    Object obj2 = dn7Var.a.get(qo8Var);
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
                        m3f.b(obj);
                        return obj;
                    }
                    rmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                m3f.b(obj);
                oo8 oo8Var = cy5Var.c;
                by5 by5Var = new by5(qo8Var, l, null);
                this.b = true;
                Object a = oo8Var.a(new no8(by5Var, null, (byte) 1), this);
                if (a == zy2Var) {
                    return zy2Var;
                }
                return a;
        }
    }
}
