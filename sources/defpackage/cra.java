package defpackage;

import android.util.Log;
public final class cra extends pnb implements qv4 {
    public boolean a;
    public rp4 b;
    public Throwable c;
    public final hra d;

    public cra(hra hraVar, bz2 bz2Var) {
        super(3, bz2Var);
        this.d = hraVar;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        cra craVar = new cra(this.d, (bz2) obj3);
        craVar.b = (rp4) obj;
        craVar.c = (Throwable) obj2;
        return craVar.invokeSuspend(chc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (z) {
            if (z) {
                i6f.b(obj);
            } else {
                fpb.c("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        } else {
            i6f.b(obj);
            rp4 rp4Var = this.b;
            Throwable th = this.c;
            xga a = this.d.b.a(null);
            tga tgaVar = new tga(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = rp4Var.c(tgaVar, this);
            xz2 xz2Var = xz2.a;
            if (c == xz2Var) {
                return xz2Var;
            }
        }
        return chc.a;
    }
}
