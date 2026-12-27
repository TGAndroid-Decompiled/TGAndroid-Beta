package defpackage;

import android.util.Log;
public final class g2b extends b0c implements k15 {
    public final byte a;
    public boolean b;
    public final k2b c;

    public g2b(k2b k2bVar, p13 p13Var, byte b) {
        super(2, p13Var);
        this.a = b;
        this.c = k2bVar;
    }

    @Override
    public final p13 create(Object obj, p13 p13Var) {
        byte b = this.a;
        k2b k2bVar = this.c;
        switch (b) {
            case 0:
                return new g2b(k2bVar, p13Var, (byte) 0);
            default:
                return new g2b(k2bVar, p13Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        rde rdeVar = rde.a;
        k23 k23Var = (k23) obj;
        p13 p13Var = (p13) obj2;
        switch (b) {
            case 0:
                return ((g2b) create(k23Var, p13Var)).invokeSuspend(rdeVar);
            default:
                return ((g2b) create(k23Var, p13Var)).invokeSuspend(rdeVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        rde rdeVar = rde.a;
        Object obj2 = l23.a;
        k2b k2bVar = this.c;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        q5h.b(obj);
                        return rdeVar;
                    }
                    dld.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q5h.b(obj);
                us4 us4Var = new us4(k2bVar.e.getData(), new f2b(k2bVar, null), (byte) 1);
                wc3 wc3Var = new wc3(k2bVar, (byte) 2);
                this.b = true;
                if (us4Var.f(wc3Var, this) == obj2) {
                    return obj2;
                }
                return rdeVar;
            default:
                boolean z2 = this.b;
                try {
                    if (z2) {
                        if (z2) {
                            q5h.b(obj);
                        } else {
                            dld.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    } else {
                        q5h.b(obj);
                        lc3 lc3Var = k2bVar.e;
                        i2b i2bVar = new i2b(k2bVar, null, (byte) 0);
                        this.b = true;
                        if (lc3Var.a(i2bVar, this) == obj2) {
                            rdeVar = obj2;
                        }
                    }
                    return rdeVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    csa csaVar = k2bVar.h;
                    if (csaVar != null) {
                        k2bVar.d.getClass();
                        k2bVar.h = csa.a(csaVar, null, rvd.a(), null, 5);
                        return rdeVar;
                    }
                    i46.f("localSessionData");
                    throw null;
                }
        }
    }
}
