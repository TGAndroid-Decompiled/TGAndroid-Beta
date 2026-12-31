package defpackage;

import android.util.Log;
public final class hma extends ajb implements vu4 {
    public final byte a;
    public boolean b;
    public final lma c;

    public hma(lma lmaVar, hx2 hx2Var, byte b) {
        super(2, hx2Var);
        this.a = b;
        this.c = lmaVar;
    }

    @Override
    public final hx2 create(Object obj, hx2 hx2Var) {
        byte b = this.a;
        lma lmaVar = this.c;
        switch (b) {
            case 0:
                return new hma(lmaVar, hx2Var, (byte) 0);
            default:
                return new hma(lmaVar, hx2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        cy2 cy2Var = (cy2) obj;
        hx2 hx2Var = (hx2) obj2;
        switch (b) {
            case 0:
                return ((hma) create(cy2Var, hx2Var)).invokeSuspend(fgfVar);
            default:
                return ((hma) create(cy2Var, hx2Var)).invokeSuspend(fgfVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        Object obj2 = dy2.a;
        lma lmaVar = this.c;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        x7i.b(obj);
                        return fgfVar;
                    }
                    une.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x7i.b(obj);
                nw3 nw3Var = new nw3(lmaVar.e.getData(), new gma(lmaVar, null), (byte) 7);
                l83 l83Var = new l83(lmaVar, (byte) 2);
                this.b = true;
                if (nw3Var.o(l83Var, this) == obj2) {
                    return obj2;
                }
                return fgfVar;
            default:
                boolean z2 = this.b;
                try {
                    if (z2) {
                        if (z2) {
                            x7i.b(obj);
                        } else {
                            une.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    } else {
                        x7i.b(obj);
                        a83 a83Var = lmaVar.e;
                        jma jmaVar = new jma(lmaVar, null, (byte) 0);
                        this.b = true;
                        if (a83Var.a(jmaVar, this) == obj2) {
                            fgfVar = obj2;
                        }
                    }
                    return fgfVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    gda gdaVar = lmaVar.h;
                    if (gdaVar != null) {
                        lmaVar.d.getClass();
                        lmaVar.h = gda.a(gdaVar, null, qye.a(), null, 5);
                        return fgfVar;
                    }
                    lv5.f("localSessionData");
                    throw null;
                }
        }
    }
}
