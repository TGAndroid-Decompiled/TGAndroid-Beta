package defpackage;

import android.util.Log;
public final class qqa extends hnb implements jv4 {
    public final byte a;
    public boolean b;
    public final uqa c;

    public qqa(uqa uqaVar, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = uqaVar;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        uqa uqaVar = this.c;
        switch (b) {
            case 0:
                return new qqa(uqaVar, wy2Var, (byte) 0);
            default:
                return new qqa(uqaVar, wy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((qqa) create(rz2Var, wy2Var)).invokeSuspend(vgcVar);
            default:
                return ((qqa) create(rz2Var, wy2Var)).invokeSuspend(vgcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        Object obj2 = sz2.a;
        uqa uqaVar = this.c;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        e6f.b(obj);
                        return vgcVar;
                    }
                    xob.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e6f.b(obj);
                y17 y17Var = new y17(uqaVar.e.getData(), new pqa(uqaVar, null), false, (byte) 29);
                y93 y93Var = new y93(uqaVar, (byte) 2);
                this.b = true;
                if (y17Var.k(y93Var, this) == obj2) {
                    return obj2;
                }
                return vgcVar;
            default:
                boolean z2 = this.b;
                try {
                    if (z2) {
                        if (z2) {
                            e6f.b(obj);
                        } else {
                            xob.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    } else {
                        e6f.b(obj);
                        n93 n93Var = uqaVar.e;
                        sqa sqaVar = new sqa(uqaVar, null, (byte) 0);
                        this.b = true;
                        if (n93Var.a(sqaVar, this) == obj2) {
                            vgcVar = obj2;
                        }
                    }
                    return vgcVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    iga igaVar = uqaVar.h;
                    if (igaVar != null) {
                        uqaVar.d.getClass();
                        uqaVar.h = iga.a(igaVar, null, fzb.a(), null, 5);
                        return vgcVar;
                    }
                    yv5.e("localSessionData");
                    throw null;
                }
        }
    }
}
