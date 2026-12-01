package defpackage;

import java.util.Arrays;
public final class by5 extends alb implements hu4 {
    public final byte a;
    public boolean b;
    public final dy5 c;
    public final po8 d;
    public final Long e;

    public by5(dy5 dy5Var, po8 po8Var, Long l, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.c = dy5Var;
        this.d = po8Var;
        this.e = l;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        switch (this.a) {
            case 0:
                return new by5(this.c, this.d, this.e, dy2Var, (byte) 0);
            default:
                return new by5(this.c, this.d, this.e, dy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        jec jecVar = jec.a;
        yy2 yy2Var = (yy2) obj;
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
            case 0:
                return ((by5) create(yy2Var, dy2Var)).invokeSuspend(jecVar);
            default:
                return ((by5) create(yy2Var, dy2Var)).invokeSuspend(jecVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        po8 po8Var = this.d;
        dy5 dy5Var = this.c;
        zy2 zy2Var = zy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        l3f.b(obj);
                    } else {
                        qmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    l3f.b(obj);
                    mo4 data = dy5Var.c.a.getData();
                    this.b = true;
                    obj = rse.b(data, this);
                    if (obj == zy2Var) {
                        return zy2Var;
                    }
                }
                dn7 dn7Var = (dn7) obj;
                if (dn7Var != null) {
                    po8Var.getClass();
                    Object obj2 = dn7Var.a.get(po8Var);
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
                        l3f.b(obj);
                        return obj;
                    }
                    qmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l3f.b(obj);
                no8 no8Var = dy5Var.c;
                cy5 cy5Var = new cy5(po8Var, l, null);
                this.b = true;
                Object a = no8Var.a(new mo8(cy5Var, null, (byte) 1), this);
                if (a == zy2Var) {
                    return zy2Var;
                }
                return a;
        }
    }
}
