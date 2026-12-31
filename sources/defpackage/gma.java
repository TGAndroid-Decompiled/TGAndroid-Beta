package defpackage;

import android.util.Log;
public final class gma extends ajb implements xu4 {
    public boolean a;
    public uo4 b;
    public Throwable c;
    public final lma d;

    public gma(lma lmaVar, hx2 hx2Var) {
        super(3, hx2Var);
        this.d = lmaVar;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        gma gmaVar = new gma(this.d, (hx2) obj3);
        gmaVar.b = (uo4) obj;
        gmaVar.c = (Throwable) obj2;
        return gmaVar.invokeSuspend(fgf.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (z) {
            if (z) {
                x7i.b(obj);
            } else {
                une.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        } else {
            x7i.b(obj);
            uo4 uo4Var = this.b;
            Throwable th = this.c;
            kda a = this.d.b.a(null);
            gda gdaVar = new gda(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = uo4Var.c(gdaVar, this);
            dy2 dy2Var = dy2.a;
            if (c == dy2Var) {
                return dy2Var;
            }
        }
        return fgf.a;
    }
}
