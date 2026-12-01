package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
public final class mo8 extends alb implements hu4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final hu4 d;

    public mo8(hu4 hu4Var, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.d = hu4Var;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        hu4 hu4Var = this.d;
        switch (b) {
            case 0:
                mo8 mo8Var = new mo8(hu4Var, dy2Var, (byte) 0);
                mo8Var.c = obj;
                return mo8Var;
            default:
                mo8 mo8Var2 = new mo8(hu4Var, dy2Var, (byte) 1);
                mo8Var2.c = obj;
                return mo8Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        jec jecVar = jec.a;
        dn7 dn7Var = (dn7) obj;
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
            case 0:
                return ((mo8) create(dn7Var, dy2Var)).invokeSuspend(jecVar);
            default:
                return ((mo8) create(dn7Var, dy2Var)).invokeSuspend(jecVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        hu4 hu4Var = this.d;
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
                    this.b = true;
                    obj = hu4Var.invoke((dn7) this.c, this);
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
                        l3f.b(obj);
                        return dn7Var2;
                    }
                    qmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l3f.b(obj);
                dn7 dn7Var3 = new dn7(new LinkedHashMap(((dn7) this.c).a()), false);
                this.c = dn7Var3;
                this.b = true;
                if (hu4Var.invoke(dn7Var3, this) == zy2Var) {
                    return zy2Var;
                }
                return dn7Var3;
        }
    }
}
