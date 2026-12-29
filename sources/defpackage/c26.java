package defpackage;

import java.util.Arrays;
public final class c26 extends lqb implements lx4 {
    public final byte a;
    public boolean b;
    public final e26 c;
    public final eu8 d;
    public final Long e;

    public c26(e26 e26Var, eu8 eu8Var, Long l, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = e26Var;
        this.d = eu8Var;
        this.e = l;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        switch (this.a) {
            case 0:
                return new c26(this.c, this.d, this.e, wy2Var, (byte) 0);
            default:
                return new c26(this.c, this.d, this.e, wy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((c26) create(rz2Var, wy2Var)).invokeSuspend(a8fVar);
            default:
                return ((c26) create(rz2Var, wy2Var)).invokeSuspend(a8fVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        eu8 eu8Var = this.d;
        e26 e26Var = this.c;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        wzh.b(obj);
                    } else {
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    wzh.b(obj);
                    fr4 data = e26Var.c.a.getData();
                    this.b = true;
                    obj = lph.b(data, this);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                }
                nr7 nr7Var = (nr7) obj;
                if (nr7Var != null) {
                    eu8Var.getClass();
                    Object obj2 = nr7Var.a.get(eu8Var);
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
                        wzh.b(obj);
                        return obj;
                    }
                    rfe.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wzh.b(obj);
                cu8 cu8Var = e26Var.c;
                d26 d26Var = new d26(eu8Var, l, null);
                this.b = true;
                Object a = cu8Var.a(new bu8(d26Var, null, (byte) 1), this);
                if (a == sz2Var) {
                    return sz2Var;
                }
                return a;
        }
    }
}
