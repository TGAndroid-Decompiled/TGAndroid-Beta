package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
public final class t8d extends e9d {
    public final byte b = 0;
    public final Object c;
    public final Object d;

    public t8d(u8d u8dVar, d9d d9dVar, ft2 ft2Var) {
        super(d9dVar);
        this.c = ft2Var;
        this.d = u8dVar;
    }

    @Override
    public final void a() {
        vj5 s6dVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((u8d) obj).c.g((ft2) obj2);
                return;
            default:
                x8d x8dVar = (x8d) obj2;
                qad qadVar = (qad) obj;
                if (x8dVar.i(0)) {
                    ft2 ft2Var = qadVar.b;
                    if (ft2Var.c()) {
                        zad zadVar = qadVar.c;
                        vye.h(zadVar);
                        ft2 ft2Var2 = zadVar.c;
                        if (!ft2Var2.c()) {
                            String valueOf = String.valueOf(ft2Var2);
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                            x8dVar.g(ft2Var2);
                            return;
                        }
                        x8dVar.E = true;
                        IBinder iBinder = zadVar.b;
                        if (iBinder == null) {
                            s6dVar = 0;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof vj5) {
                                s6dVar = (vj5) queryLocalInterface;
                            } else {
                                s6dVar = new s6d(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        vye.h(s6dVar);
                        x8dVar.F = s6dVar;
                        x8dVar.G = zadVar.d;
                        x8dVar.H = zadVar.e;
                        x8dVar.b();
                        return;
                    } else if (x8dVar.x && !ft2Var.b()) {
                        x8dVar.f();
                        x8dVar.b();
                        return;
                    } else {
                        x8dVar.g(ft2Var);
                        return;
                    }
                }
                return;
        }
    }

    public t8d(v8d v8dVar, x8d x8dVar, x8d x8dVar2, qad qadVar) {
        super(x8dVar);
        this.c = x8dVar2;
        this.d = qadVar;
    }
}
