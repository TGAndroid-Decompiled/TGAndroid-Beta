package defpackage;

import java.util.Arrays;
public final class t66 extends gyb implements l05 {
    public final byte a;
    public boolean b;
    public final v66 c;
    public final nz8 d;
    public final Long e;

    public t66(v66 v66Var, nz8 nz8Var, Long l, v03 v03Var, byte b) {
        super(2, v03Var);
        this.a = b;
        this.c = v66Var;
        this.d = nz8Var;
        this.e = l;
    }

    @Override
    public final v03 create(Object obj, v03 v03Var) {
        switch (this.a) {
            case 0:
                return new t66(this.c, this.d, this.e, v03Var, (byte) 0);
            default:
                return new t66(this.c, this.d, this.e, v03Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        q13 q13Var = (q13) obj;
        v03 v03Var = (v03) obj2;
        switch (b) {
            case 0:
                return ((t66) create(q13Var, v03Var)).invokeSuspend(fscVar);
            default:
                return ((t66) create(q13Var, v03Var)).invokeSuspend(fscVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        nz8 nz8Var = this.d;
        v66 v66Var = this.c;
        r13 r13Var = r13.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        wjf.b(obj);
                    } else {
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    wjf.b(obj);
                    du4 data = v66Var.c.a.getData();
                    this.b = true;
                    obj = b9f.b(data, this);
                    if (obj == r13Var) {
                        return r13Var;
                    }
                }
                fw7 fw7Var = (fw7) obj;
                if (fw7Var != null) {
                    nz8Var.getClass();
                    Object obj2 = fw7Var.a.get(nz8Var);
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
                        wjf.b(obj);
                        return obj;
                    }
                    wzb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wjf.b(obj);
                lz8 lz8Var = v66Var.c;
                u66 u66Var = new u66(nz8Var, l, null);
                this.b = true;
                Object a = lz8Var.a(new kz8(u66Var, null, (byte) 1), this);
                if (a == r13Var) {
                    return r13Var;
                }
                return a;
        }
    }
}
