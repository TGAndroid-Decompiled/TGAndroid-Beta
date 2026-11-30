package defpackage;

import android.util.Log;
public final class nna extends vjb implements kt4 {
    public final byte a;
    public boolean b;
    public final rna c;

    public nna(rna rnaVar, kx2 kx2Var, byte b) {
        super(2, kx2Var);
        this.a = b;
        this.c = rnaVar;
    }

    @Override
    public final kx2 create(Object obj, kx2 kx2Var) {
        byte b = this.a;
        rna rnaVar = this.c;
        switch (b) {
            case 0:
                return new nna(rnaVar, kx2Var, (byte) 0);
            default:
                return new nna(rnaVar, kx2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        edc edcVar = edc.a;
        fy2 fy2Var = (fy2) obj;
        kx2 kx2Var = (kx2) obj2;
        switch (b) {
            case 0:
                return ((nna) create(fy2Var, kx2Var)).invokeSuspend(edcVar);
            default:
                return ((nna) create(fy2Var, kx2Var)).invokeSuspend(edcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        edc edcVar = edc.a;
        Object obj2 = gy2.a;
        rna rnaVar = this.c;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        e2f.b(obj);
                        return edcVar;
                    }
                    llb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e2f.b(obj);
                wn4 wn4Var = new wn4(rnaVar.e.getData(), new mna(rnaVar, null), (byte) 0);
                l83 l83Var = new l83(rnaVar, (byte) 2);
                this.b = true;
                if (wn4Var.j(l83Var, this) == obj2) {
                    return obj2;
                }
                return edcVar;
            default:
                boolean z2 = this.b;
                try {
                    if (z2) {
                        if (z2) {
                            e2f.b(obj);
                        } else {
                            llb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    } else {
                        e2f.b(obj);
                        a83 a83Var = rnaVar.e;
                        pna pnaVar = new pna(rnaVar, null, (byte) 0);
                        this.b = true;
                        if (a83Var.a(pnaVar, this) == obj2) {
                            edcVar = obj2;
                        }
                    }
                    return edcVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    hda hdaVar = rnaVar.h;
                    if (hdaVar != null) {
                        rnaVar.d.getClass();
                        rnaVar.h = hda.a(hdaVar, null, pvb.a(), null, 5);
                        return edcVar;
                    }
                    xt5.e("localSessionData");
                    throw null;
                }
        }
    }
}
