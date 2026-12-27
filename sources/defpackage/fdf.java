package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
public final class fdf extends qdf {
    public final byte b = 0;
    public final Object c;
    public final Object d;

    public fdf(gdf gdfVar, pdf pdfVar, nx2 nx2Var) {
        super(pdfVar);
        this.c = nx2Var;
        this.d = gdfVar;
    }

    @Override
    public final void a() {
        yu5 ebfVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((gdf) obj).c.h((nx2) obj2);
                return;
            default:
                jdf jdfVar = (jdf) obj2;
                cff cffVar = (cff) obj;
                if (jdfVar.k(0)) {
                    nx2 nx2Var = cffVar.b;
                    if (nx2Var.d()) {
                        nff nffVar = cffVar.c;
                        g4h.h(nffVar);
                        nx2 nx2Var2 = nffVar.c;
                        if (!nx2Var2.d()) {
                            String valueOf = String.valueOf(nx2Var2);
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                            jdfVar.h(nx2Var2);
                            return;
                        }
                        jdfVar.H = true;
                        IBinder iBinder = nffVar.b;
                        if (iBinder == null) {
                            ebfVar = 0;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof yu5) {
                                ebfVar = (yu5) queryLocalInterface;
                            } else {
                                ebfVar = new ebf(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        g4h.h(ebfVar);
                        jdfVar.I = ebfVar;
                        jdfVar.J = nffVar.d;
                        jdfVar.K = nffVar.e;
                        jdfVar.c();
                        return;
                    } else if (jdfVar.x && !nx2Var.b()) {
                        jdfVar.g();
                        jdfVar.c();
                        return;
                    } else {
                        jdfVar.h(nx2Var);
                        return;
                    }
                }
                return;
        }
    }

    public fdf(hdf hdfVar, jdf jdfVar, jdf jdfVar2, cff cffVar) {
        super(jdfVar);
        this.c = jdfVar2;
        this.d = cffVar;
    }
}
