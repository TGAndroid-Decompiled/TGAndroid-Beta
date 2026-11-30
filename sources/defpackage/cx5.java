package defpackage;

import java.util.Arrays;
public final class cx5 extends vjb implements kt4 {
    public final byte a;
    public boolean b;
    public final ex5 c;
    public final kn8 d;
    public final Long e;

    public cx5(ex5 ex5Var, kn8 kn8Var, Long l, kx2 kx2Var, byte b) {
        super(2, kx2Var);
        this.a = b;
        this.c = ex5Var;
        this.d = kn8Var;
        this.e = l;
    }

    @Override
    public final kx2 create(Object obj, kx2 kx2Var) {
        switch (this.a) {
            case 0:
                return new cx5(this.c, this.d, this.e, kx2Var, (byte) 0);
            default:
                return new cx5(this.c, this.d, this.e, kx2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        edc edcVar = edc.a;
        fy2 fy2Var = (fy2) obj;
        kx2 kx2Var = (kx2) obj2;
        switch (b) {
            case 0:
                return ((cx5) create(fy2Var, kx2Var)).invokeSuspend(edcVar);
            default:
                return ((cx5) create(fy2Var, kx2Var)).invokeSuspend(edcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        kn8 kn8Var = this.d;
        ex5 ex5Var = this.c;
        gy2 gy2Var = gy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        e2f.b(obj);
                    } else {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    e2f.b(obj);
                    on4 data = ex5Var.c.a.getData();
                    this.b = true;
                    obj = ore.b(data, this);
                    if (obj == gy2Var) {
                        return gy2Var;
                    }
                }
                dm7 dm7Var = (dm7) obj;
                if (dm7Var != null) {
                    kn8Var.getClass();
                    Object obj2 = dm7Var.a.get(kn8Var);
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
                        e2f.b(obj);
                        return obj;
                    }
                    llb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e2f.b(obj);
                in8 in8Var = ex5Var.c;
                dx5 dx5Var = new dx5(kn8Var, l, null);
                this.b = true;
                Object a = in8Var.a(new hn8(dx5Var, null, (byte) 1), this);
                if (a == gy2Var) {
                    return gy2Var;
                }
                return a;
        }
    }
}
