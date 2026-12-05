package defpackage;

import java.util.Arrays;
public final class gz5 extends hnb implements jv4 {
    public final byte a;
    public boolean b;
    public final iz5 c;
    public final oq8 d;
    public final Long e;

    public gz5(iz5 iz5Var, oq8 oq8Var, Long l, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = iz5Var;
        this.d = oq8Var;
        this.e = l;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        switch (this.a) {
            case 0:
                return new gz5(this.c, this.d, this.e, wy2Var, (byte) 0);
            default:
                return new gz5(this.c, this.d, this.e, wy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((gz5) create(rz2Var, wy2Var)).invokeSuspend(vgcVar);
            default:
                return ((gz5) create(rz2Var, wy2Var)).invokeSuspend(vgcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        oq8 oq8Var = this.d;
        iz5 iz5Var = this.c;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        e6f.b(obj);
                    } else {
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    e6f.b(obj);
                    op4 data = iz5Var.c.a.getData();
                    this.b = true;
                    obj = gve.b(data, this);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                }
                eo7 eo7Var = (eo7) obj;
                if (eo7Var != null) {
                    oq8Var.getClass();
                    Object obj2 = eo7Var.a.get(oq8Var);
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
                        e6f.b(obj);
                        return obj;
                    }
                    xob.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e6f.b(obj);
                mq8 mq8Var = iz5Var.c;
                hz5 hz5Var = new hz5(oq8Var, l, null);
                this.b = true;
                Object a = mq8Var.a(new lq8(hz5Var, null, (byte) 1), this);
                if (a == sz2Var) {
                    return sz2Var;
                }
                return a;
        }
    }
}
