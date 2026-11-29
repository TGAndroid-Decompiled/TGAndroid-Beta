package defpackage;

import java.util.Arrays;
public final class uw5 extends yib implements kt4 {
    public final byte a;
    public boolean b;
    public final ww5 c;
    public final lm8 d;
    public final Long e;

    public uw5(ww5 ww5Var, lm8 lm8Var, Long l, fy2 fy2Var, byte b) {
        super(2, fy2Var);
        this.a = b;
        this.c = ww5Var;
        this.d = lm8Var;
        this.e = l;
    }

    @Override
    public final fy2 create(Object obj, fy2 fy2Var) {
        switch (this.a) {
            case 0:
                return new uw5(this.c, this.d, this.e, fy2Var, (byte) 0);
            default:
                return new uw5(this.c, this.d, this.e, fy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        icc iccVar = icc.a;
        az2 az2Var = (az2) obj;
        fy2 fy2Var = (fy2) obj2;
        switch (b) {
            case 0:
                return ((uw5) create(az2Var, fy2Var)).invokeSuspend(iccVar);
            default:
                return ((uw5) create(az2Var, fy2Var)).invokeSuspend(iccVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        lm8 lm8Var = this.d;
        ww5 ww5Var = this.c;
        bz2 bz2Var = bz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        w0f.b(obj);
                    } else {
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    w0f.b(obj);
                    pn4 data = ww5Var.c.a.getData();
                    this.b = true;
                    obj = cqe.b(data, this);
                    if (obj == bz2Var) {
                        return bz2Var;
                    }
                }
                wl7 wl7Var = (wl7) obj;
                if (wl7Var != null) {
                    lm8Var.getClass();
                    Object obj2 = wl7Var.a.get(lm8Var);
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
                        w0f.b(obj);
                        return obj;
                    }
                    okb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w0f.b(obj);
                jm8 jm8Var = ww5Var.c;
                vw5 vw5Var = new vw5(lm8Var, l, null);
                this.b = true;
                Object a = jm8Var.a(new im8(vw5Var, null, (byte) 1), this);
                if (a == bz2Var) {
                    return bz2Var;
                }
                return a;
        }
    }
}
