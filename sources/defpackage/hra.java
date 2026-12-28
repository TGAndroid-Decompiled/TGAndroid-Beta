package defpackage;

import android.util.Log;
public final class hra extends dob implements mx4 {
    public boolean a;
    public fr4 b;
    public Throwable c;
    public final mra d;

    public hra(mra mraVar, uy2 uy2Var) {
        super(3, uy2Var);
        this.d = mraVar;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        hra hraVar = new hra(this.d, (uy2) obj3);
        hraVar.b = (fr4) obj;
        hraVar.c = (Throwable) obj2;
        return hraVar.invokeSuspend(j4f.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (z) {
            if (z) {
                gwh.b(obj);
            } else {
                vce.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        } else {
            gwh.b(obj);
            fr4 fr4Var = this.b;
            Throwable th = this.c;
            yha a = this.d.b.a(null);
            uha uhaVar = new uha(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = fr4Var.c(uhaVar, this);
            qz2 qz2Var = qz2.a;
            if (c == qz2Var) {
                return qz2Var;
            }
        }
        return j4f.a;
    }
}
