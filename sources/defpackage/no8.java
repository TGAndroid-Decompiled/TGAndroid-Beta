package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
public final class no8 extends blb implements gu4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final gu4 d;

    public no8(gu4 gu4Var, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.d = gu4Var;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        gu4 gu4Var = this.d;
        switch (b) {
            case 0:
                no8 no8Var = new no8(gu4Var, dy2Var, (byte) 0);
                no8Var.c = obj;
                return no8Var;
            default:
                no8 no8Var2 = new no8(gu4Var, dy2Var, (byte) 1);
                no8Var2.c = obj;
                return no8Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        lec lecVar = lec.a;
        dn7 dn7Var = (dn7) obj;
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
            case 0:
                return ((no8) create(dn7Var, dy2Var)).invokeSuspend(lecVar);
            default:
                return ((no8) create(dn7Var, dy2Var)).invokeSuspend(lecVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        gu4 gu4Var = this.d;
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
                    this.b = true;
                    obj = gu4Var.invoke((dn7) this.c, this);
                    if (obj == zy2Var) {
                        return zy2Var;
                    }
                }
                dn7 dn7Var = (dn7) obj;
                dn7Var.getClass();
                ((AtomicBoolean) dn7Var.b.b).set(true);
                return dn7Var;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        dn7 dn7Var2 = (dn7) this.c;
                        m3f.b(obj);
                        return dn7Var2;
                    }
                    rmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                m3f.b(obj);
                dn7 dn7Var3 = new dn7(new LinkedHashMap(((dn7) this.c).a()), false);
                this.c = dn7Var3;
                this.b = true;
                if (gu4Var.invoke(dn7Var3, this) == zy2Var) {
                    return zy2Var;
                }
                return dn7Var3;
        }
    }
}
