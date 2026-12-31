package defpackage;

import java.util.Arrays;
public final class ry5 extends ajb implements vu4 {
    public final byte a;
    public boolean b;
    public final ty5 c;
    public final hp8 d;
    public final Long e;

    public ry5(ty5 ty5Var, hp8 hp8Var, Long l, hx2 hx2Var, byte b) {
        super(2, hx2Var);
        this.a = b;
        this.c = ty5Var;
        this.d = hp8Var;
        this.e = l;
    }

    @Override
    public final hx2 create(Object obj, hx2 hx2Var) {
        switch (this.a) {
            case 0:
                return new ry5(this.c, this.d, this.e, hx2Var, (byte) 0);
            default:
                return new ry5(this.c, this.d, this.e, hx2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        cy2 cy2Var = (cy2) obj;
        hx2 hx2Var = (hx2) obj2;
        switch (b) {
            case 0:
                return ((ry5) create(cy2Var, hx2Var)).invokeSuspend(fgfVar);
            default:
                return ((ry5) create(cy2Var, hx2Var)).invokeSuspend(fgfVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        hp8 hp8Var = this.d;
        ty5 ty5Var = this.c;
        dy2 dy2Var = dy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        x7i.b(obj);
                    } else {
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    x7i.b(obj);
                    to4 data = ty5Var.c.a.getData();
                    this.b = true;
                    obj = pxh.b(data, this);
                    if (obj == dy2Var) {
                        return dy2Var;
                    }
                }
                in7 in7Var = (in7) obj;
                if (in7Var != null) {
                    hp8Var.getClass();
                    Object obj2 = in7Var.a.get(hp8Var);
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
                        x7i.b(obj);
                        return obj;
                    }
                    une.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x7i.b(obj);
                fp8 fp8Var = ty5Var.c;
                sy5 sy5Var = new sy5(hp8Var, l, null);
                this.b = true;
                Object a = fp8Var.a(new ep8(sy5Var, null, (byte) 1), this);
                if (a == dy2Var) {
                    return dy2Var;
                }
                return a;
        }
    }
}
