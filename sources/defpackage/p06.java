package defpackage;

import java.util.Arrays;
public final class p06 extends lob implements tv4 {
    public final byte a;
    public boolean b;
    public final r06 c;
    public final as8 d;
    public final Long e;

    public p06(r06 r06Var, as8 as8Var, Long l, gz2 gz2Var, byte b) {
        super(2, gz2Var);
        this.a = b;
        this.c = r06Var;
        this.d = as8Var;
        this.e = l;
    }

    @Override
    public final gz2 create(Object obj, gz2 gz2Var) {
        switch (this.a) {
            case 0:
                return new p06(this.c, this.d, this.e, gz2Var, (byte) 0);
            default:
                return new p06(this.c, this.d, this.e, gz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        whc whcVar = whc.a;
        b03 b03Var = (b03) obj;
        gz2 gz2Var = (gz2) obj2;
        switch (b) {
            case 0:
                return ((p06) create(b03Var, gz2Var)).invokeSuspend(whcVar);
            default:
                return ((p06) create(b03Var, gz2Var)).invokeSuspend(whcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        as8 as8Var = this.d;
        r06 r06Var = this.c;
        c03 c03Var = c03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        f7f.b(obj);
                    } else {
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    f7f.b(obj);
                    wp4 data = r06Var.c.a.getData();
                    this.b = true;
                    obj = ewe.b(data, this);
                    if (obj == c03Var) {
                        return c03Var;
                    }
                }
                rp7 rp7Var = (rp7) obj;
                if (rp7Var != null) {
                    as8Var.getClass();
                    Object obj2 = rp7Var.a.get(as8Var);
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
                        f7f.b(obj);
                        return obj;
                    }
                    bqb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f7f.b(obj);
                yr8 yr8Var = r06Var.c;
                q06 q06Var = new q06(as8Var, l, null);
                this.b = true;
                Object a = yr8Var.a(new xr8(q06Var, null, (byte) 1), this);
                if (a == c03Var) {
                    return c03Var;
                }
                return a;
        }
    }
}
