package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
public final class f9d extends q9d {
    public final byte b = 0;
    public final Object c;
    public final Object d;

    public f9d(g9d g9dVar, p9d p9dVar, cu2 cu2Var) {
        super(p9dVar);
        this.c = cu2Var;
        this.d = g9dVar;
    }

    @Override
    public final void a() {
        qk5 e7dVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((g9d) obj).c.g((cu2) obj2);
                return;
            default:
                j9d j9dVar = (j9d) obj2;
                cbd cbdVar = (cbd) obj;
                if (j9dVar.i(0)) {
                    cu2 cu2Var = cbdVar.b;
                    if (cu2Var.c()) {
                        lbd lbdVar = cbdVar.c;
                        hze.h(lbdVar);
                        cu2 cu2Var2 = lbdVar.c;
                        if (!cu2Var2.c()) {
                            String valueOf = String.valueOf(cu2Var2);
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                            j9dVar.g(cu2Var2);
                            return;
                        }
                        j9dVar.E = true;
                        IBinder iBinder = lbdVar.b;
                        if (iBinder == null) {
                            e7dVar = 0;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof qk5) {
                                e7dVar = (qk5) queryLocalInterface;
                            } else {
                                e7dVar = new e7d(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        hze.h(e7dVar);
                        j9dVar.F = e7dVar;
                        j9dVar.G = lbdVar.d;
                        j9dVar.H = lbdVar.e;
                        j9dVar.b();
                        return;
                    } else if (j9dVar.x && !cu2Var.b()) {
                        j9dVar.f();
                        j9dVar.b();
                        return;
                    } else {
                        j9dVar.g(cu2Var);
                        return;
                    }
                }
                return;
        }
    }

    public f9d(h9d h9dVar, j9d j9dVar, j9d j9dVar2, cbd cbdVar) {
        super(j9dVar);
        this.c = j9dVar2;
        this.d = cbdVar;
    }
}
