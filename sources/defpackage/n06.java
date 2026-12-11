package defpackage;

import java.util.Arrays;
public final class n06 extends hob implements rv4 {
    public final byte a;
    public boolean b;
    public final p06 c;
    public final qr8 d;
    public final Long e;

    public n06(p06 p06Var, qr8 qr8Var, Long l, dz2 dz2Var, byte b) {
        super(2, dz2Var);
        this.a = b;
        this.c = p06Var;
        this.d = qr8Var;
        this.e = l;
    }

    @Override
    public final dz2 create(Object obj, dz2 dz2Var) {
        switch (this.a) {
            case 0:
                return new n06(this.c, this.d, this.e, dz2Var, (byte) 0);
            default:
                return new n06(this.c, this.d, this.e, dz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        yz2 yz2Var = (yz2) obj;
        dz2 dz2Var = (dz2) obj2;
        switch (b) {
            case 0:
                return ((n06) create(yz2Var, dz2Var)).invokeSuspend(mhcVar);
            default:
                return ((n06) create(yz2Var, dz2Var)).invokeSuspend(mhcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        qr8 qr8Var = this.d;
        p06 p06Var = this.c;
        zz2 zz2Var = zz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        w6f.b(obj);
                    } else {
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    w6f.b(obj);
                    up4 data = p06Var.c.a.getData();
                    this.b = true;
                    obj = wve.b(data, this);
                    if (obj == zz2Var) {
                        return zz2Var;
                    }
                }
                ep7 ep7Var = (ep7) obj;
                if (ep7Var != null) {
                    qr8Var.getClass();
                    Object obj2 = ep7Var.a.get(qr8Var);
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
                        w6f.b(obj);
                        return obj;
                    }
                    xpb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w6f.b(obj);
                or8 or8Var = p06Var.c;
                o06 o06Var = new o06(qr8Var, l, null);
                this.b = true;
                Object a = or8Var.a(new nr8(o06Var, null, (byte) 1), this);
                if (a == zz2Var) {
                    return zz2Var;
                }
                return a;
        }
    }
}
