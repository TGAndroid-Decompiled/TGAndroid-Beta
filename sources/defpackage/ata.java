package defpackage;

import android.util.Log;
public final class ata extends spb implements gw4 {
    public boolean a;
    public iq4 b;
    public Throwable c;
    public final fta d;

    public ata(fta ftaVar, qz2 qz2Var) {
        super(3, qz2Var);
        this.d = ftaVar;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        ata ataVar = new ata(this.d, (qz2) obj3);
        ataVar.b = (iq4) obj;
        ataVar.c = (Throwable) obj2;
        return ataVar.invokeSuspend(fjc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (z) {
            if (z) {
                q8f.b(obj);
            } else {
                irb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        } else {
            q8f.b(obj);
            iq4 iq4Var = this.b;
            Throwable th = this.c;
            uia a = this.d.b.a(null);
            qia qiaVar = new qia(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = iq4Var.c(qiaVar, this);
            m03 m03Var = m03.a;
            if (c == m03Var) {
                return m03Var;
            }
        }
        return fjc.a;
    }
}
