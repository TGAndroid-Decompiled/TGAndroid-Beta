package defpackage;

import android.util.Log;
public final class ira extends dob implements kx4 {
    public final byte a;
    public boolean b;
    public final mra c;

    public ira(mra mraVar, uy2 uy2Var, byte b) {
        super(2, uy2Var);
        this.a = b;
        this.c = mraVar;
    }

    @Override
    public final uy2 create(Object obj, uy2 uy2Var) {
        byte b = this.a;
        mra mraVar = this.c;
        switch (b) {
            case 0:
                return new ira(mraVar, uy2Var, (byte) 0);
            default:
                return new ira(mraVar, uy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        pz2 pz2Var = (pz2) obj;
        uy2 uy2Var = (uy2) obj2;
        switch (b) {
            case 0:
                return ((ira) create(pz2Var, uy2Var)).invokeSuspend(j4fVar);
            default:
                return ((ira) create(pz2Var, uy2Var)).invokeSuspend(j4fVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        Object obj2 = qz2.a;
        mra mraVar = this.c;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        gwh.b(obj);
                        return j4fVar;
                    }
                    vce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                gwh.b(obj);
                jf4 jf4Var = new jf4(mraVar.e.getData(), new hra(mraVar, null), (byte) 3);
                z93 z93Var = new z93(mraVar, (byte) 2);
                this.b = true;
                if (jf4Var.f(z93Var, this) == obj2) {
                    return obj2;
                }
                return j4fVar;
            default:
                boolean z2 = this.b;
                try {
                    if (z2) {
                        if (z2) {
                            gwh.b(obj);
                        } else {
                            vce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    } else {
                        gwh.b(obj);
                        o93 o93Var = mraVar.e;
                        kra kraVar = new kra(mraVar, null, (byte) 0);
                        this.b = true;
                        if (o93Var.a(kraVar, this) == obj2) {
                            j4fVar = obj2;
                        }
                    }
                    return j4fVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    uha uhaVar = mraVar.h;
                    if (uhaVar != null) {
                        mraVar.d.getClass();
                        mraVar.h = uha.a(uhaVar, null, tme.a(), null, 5);
                        return j4fVar;
                    }
                    uy5.f("localSessionData");
                    throw null;
                }
        }
    }
}
