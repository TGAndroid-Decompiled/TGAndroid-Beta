package defpackage;

import android.util.Log;
public final class uoa extends blb implements gu4 {
    public final byte a;
    public boolean b;
    public final yoa c;

    public uoa(yoa yoaVar, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.c = yoaVar;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        yoa yoaVar = this.c;
        switch (b) {
            case 0:
                return new uoa(yoaVar, dy2Var, (byte) 0);
            default:
                return new uoa(yoaVar, dy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        lec lecVar = lec.a;
        yy2 yy2Var = (yy2) obj;
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
            case 0:
                return ((uoa) create(yy2Var, dy2Var)).invokeSuspend(lecVar);
            default:
                return ((uoa) create(yy2Var, dy2Var)).invokeSuspend(lecVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        lec lecVar = lec.a;
        Object obj2 = zy2.a;
        yoa yoaVar = this.c;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        m3f.b(obj);
                        return lecVar;
                    }
                    rmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                m3f.b(obj);
                t07 t07Var = new t07(yoaVar.e.getData(), new toa(yoaVar, null), false, (byte) 29);
                f93 f93Var = new f93(yoaVar, (byte) 2);
                this.b = true;
                if (t07Var.k(f93Var, this) == obj2) {
                    return obj2;
                }
                return lecVar;
            default:
                boolean z2 = this.b;
                try {
                    if (z2) {
                        if (z2) {
                            m3f.b(obj);
                        } else {
                            rmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    } else {
                        m3f.b(obj);
                        u83 u83Var = yoaVar.e;
                        woa woaVar = new woa(yoaVar, null, (byte) 0);
                        this.b = true;
                        if (u83Var.a(woaVar, this) == obj2) {
                            lecVar = obj2;
                        }
                    }
                    return lecVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    mea meaVar = yoaVar.h;
                    if (meaVar != null) {
                        yoaVar.d.getClass();
                        yoaVar.h = mea.a(meaVar, null, wwb.a(), null, 5);
                        return lecVar;
                    }
                    uu5.e("localSessionData");
                    throw null;
                }
        }
    }
}
