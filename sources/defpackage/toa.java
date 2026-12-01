package defpackage;

import android.util.Log;
public final class toa extends alb implements hu4 {
    public final byte a;
    public boolean b;
    public final xoa c;

    public toa(xoa xoaVar, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.c = xoaVar;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        xoa xoaVar = this.c;
        switch (b) {
            case 0:
                return new toa(xoaVar, dy2Var, (byte) 0);
            default:
                return new toa(xoaVar, dy2Var, (byte) 1);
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
                return ((toa) create(yy2Var, dy2Var)).invokeSuspend(jecVar);
            default:
                return ((toa) create(yy2Var, dy2Var)).invokeSuspend(jecVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        jec jecVar = jec.a;
        Object obj2 = zy2.a;
        xoa xoaVar = this.c;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        l3f.b(obj);
                        return jecVar;
                    }
                    qmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l3f.b(obj);
                u07 u07Var = new u07(xoaVar.e.getData(), new soa(xoaVar, null), false, (byte) 29);
                f93 f93Var = new f93(xoaVar, (byte) 2);
                this.b = true;
                if (u07Var.k(f93Var, this) == obj2) {
                    return obj2;
                }
                return jecVar;
            default:
                boolean z2 = this.b;
                try {
                    if (z2) {
                        if (z2) {
                            l3f.b(obj);
                        } else {
                            qmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    } else {
                        l3f.b(obj);
                        u83 u83Var = xoaVar.e;
                        voa voaVar = new voa(xoaVar, null, (byte) 0);
                        this.b = true;
                        if (u83Var.a(voaVar, this) == obj2) {
                            jecVar = obj2;
                        }
                    }
                    return jecVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    lea leaVar = xoaVar.h;
                    if (leaVar != null) {
                        xoaVar.d.getClass();
                        xoaVar.h = lea.a(leaVar, null, uwb.a(), null, 5);
                        return jecVar;
                    }
                    vu5.e("localSessionData");
                    throw null;
                }
        }
    }
}
