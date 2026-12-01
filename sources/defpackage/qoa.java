package defpackage;

import android.util.Log;
public final class qoa extends xkb implements gu4 {
    public final byte a;
    public boolean b;
    public final uoa c;

    public qoa(uoa uoaVar, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.c = uoaVar;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        uoa uoaVar = this.c;
        switch (b) {
            case 0:
                return new qoa(uoaVar, dy2Var, (byte) 0);
            default:
                return new qoa(uoaVar, dy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gec gecVar = gec.a;
        yy2 yy2Var = (yy2) obj;
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
            case 0:
                return ((qoa) create(yy2Var, dy2Var)).invokeSuspend(gecVar);
            default:
                return ((qoa) create(yy2Var, dy2Var)).invokeSuspend(gecVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        gec gecVar = gec.a;
        Object obj2 = zy2.a;
        uoa uoaVar = this.c;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        i3f.b(obj);
                        return gecVar;
                    }
                    nmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i3f.b(obj);
                t07 t07Var = new t07(uoaVar.e.getData(), new poa(uoaVar, null), false, (byte) 29);
                f93 f93Var = new f93(uoaVar, (byte) 2);
                this.b = true;
                if (t07Var.k(f93Var, this) == obj2) {
                    return obj2;
                }
                return gecVar;
            default:
                boolean z2 = this.b;
                try {
                    if (z2) {
                        if (z2) {
                            i3f.b(obj);
                        } else {
                            nmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    } else {
                        i3f.b(obj);
                        u83 u83Var = uoaVar.e;
                        soa soaVar = new soa(uoaVar, null, (byte) 0);
                        this.b = true;
                        if (u83Var.a(soaVar, this) == obj2) {
                            gecVar = obj2;
                        }
                    }
                    return gecVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    iea ieaVar = uoaVar.h;
                    if (ieaVar != null) {
                        uoaVar.d.getClass();
                        uoaVar.h = iea.a(ieaVar, null, rwb.a(), null, 5);
                        return gecVar;
                    }
                    uu5.e("localSessionData");
                    throw null;
                }
        }
    }
}
