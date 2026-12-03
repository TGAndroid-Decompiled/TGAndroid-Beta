package defpackage;

import android.util.Log;
public final class ipa extends tlb implements zu4 {
    public final byte a;
    public boolean b;
    public final mpa c;

    public ipa(mpa mpaVar, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = mpaVar;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        mpa mpaVar = this.c;
        switch (b) {
            case 0:
                return new ipa(mpaVar, wy2Var, (byte) 0);
            default:
                return new ipa(mpaVar, wy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((ipa) create(rz2Var, wy2Var)).invokeSuspend(ffcVar);
            default:
                return ((ipa) create(rz2Var, wy2Var)).invokeSuspend(ffcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        Object obj2 = sz2.a;
        mpa mpaVar = this.c;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        j4f.b(obj);
                        return ffcVar;
                    }
                    jnb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4f.b(obj);
                m17 m17Var = new m17(mpaVar.e.getData(), new hpa(mpaVar, null), false, (byte) 29);
                y93 y93Var = new y93(mpaVar, (byte) 2);
                this.b = true;
                if (m17Var.k(y93Var, this) == obj2) {
                    return obj2;
                }
                return ffcVar;
            default:
                boolean z2 = this.b;
                try {
                    if (z2) {
                        if (z2) {
                            j4f.b(obj);
                        } else {
                            jnb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    } else {
                        j4f.b(obj);
                        n93 n93Var = mpaVar.e;
                        kpa kpaVar = new kpa(mpaVar, null, (byte) 0);
                        this.b = true;
                        if (n93Var.a(kpaVar, this) == obj2) {
                            ffcVar = obj2;
                        }
                    }
                    return ffcVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    afa afaVar = mpaVar.h;
                    if (afaVar != null) {
                        mpaVar.d.getClass();
                        mpaVar.h = afa.a(afaVar, null, oxb.a(), null, 5);
                        return ffcVar;
                    }
                    ov5.e("localSessionData");
                    throw null;
                }
        }
    }
}
