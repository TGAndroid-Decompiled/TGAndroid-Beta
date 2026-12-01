package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
public final class jo8 extends xkb implements gu4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final gu4 d;

    public jo8(gu4 gu4Var, dy2 dy2Var, byte b) {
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
                jo8 jo8Var = new jo8(gu4Var, dy2Var, (byte) 0);
                jo8Var.c = obj;
                return jo8Var;
            default:
                jo8 jo8Var2 = new jo8(gu4Var, dy2Var, (byte) 1);
                jo8Var2.c = obj;
                return jo8Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gec gecVar = gec.a;
        cn7 cn7Var = (cn7) obj;
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
            case 0:
                return ((jo8) create(cn7Var, dy2Var)).invokeSuspend(gecVar);
            default:
                return ((jo8) create(cn7Var, dy2Var)).invokeSuspend(gecVar);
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
                        i3f.b(obj);
                    } else {
                        nmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    i3f.b(obj);
                    this.b = true;
                    obj = gu4Var.invoke((cn7) this.c, this);
                    if (obj == zy2Var) {
                        return zy2Var;
                    }
                }
                cn7 cn7Var = (cn7) obj;
                cn7Var.getClass();
                ((AtomicBoolean) cn7Var.b.b).set(true);
                return cn7Var;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        cn7 cn7Var2 = (cn7) this.c;
                        i3f.b(obj);
                        return cn7Var2;
                    }
                    nmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i3f.b(obj);
                cn7 cn7Var3 = new cn7(new LinkedHashMap(((cn7) this.c).a()), false);
                this.c = cn7Var3;
                this.b = true;
                if (gu4Var.invoke(cn7Var3, this) == zy2Var) {
                    return zy2Var;
                }
                return cn7Var3;
        }
    }
}
