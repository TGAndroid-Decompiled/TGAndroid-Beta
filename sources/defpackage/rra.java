package defpackage;

import android.util.Log;
public final class rra extends hob implements tv4 {
    public boolean a;
    public vp4 b;
    public Throwable c;
    public final wra d;

    public rra(wra wraVar, dz2 dz2Var) {
        super(3, dz2Var);
        this.d = wraVar;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        rra rraVar = new rra(this.d, (dz2) obj3);
        rraVar.b = (vp4) obj;
        rraVar.c = (Throwable) obj2;
        return rraVar.invokeSuspend(mhc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (z) {
            if (z) {
                w6f.b(obj);
            } else {
                xpb.d("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        } else {
            w6f.b(obj);
            vp4 vp4Var = this.b;
            Throwable th = this.c;
            kha a = this.d.b.a(null);
            gha ghaVar = new gha(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = vp4Var.c(ghaVar, this);
            zz2 zz2Var = zz2.a;
            if (c == zz2Var) {
                return zz2Var;
            }
        }
        return mhc.a;
    }
}
