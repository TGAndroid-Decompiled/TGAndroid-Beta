package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
public final class jkd extends ukd {
    public final byte b = 0;
    public final Object c;
    public final Object d;

    public jkd(kkd kkdVar, tkd tkdVar, kv2 kv2Var) {
        super(tkdVar);
        this.c = kv2Var;
        this.d = kkdVar;
    }

    @Override
    public final void a() {
        tp5 iidVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((kkd) obj).c.h((kv2) obj2);
                return;
            default:
                nkd nkdVar = (nkd) obj2;
                gmd gmdVar = (gmd) obj;
                if (nkdVar.k(0)) {
                    kv2 kv2Var = gmdVar.b;
                    if (kv2Var.d()) {
                        pmd pmdVar = gmdVar.c;
                        raf.h(pmdVar);
                        kv2 kv2Var2 = pmdVar.c;
                        if (!kv2Var2.d()) {
                            String valueOf = String.valueOf(kv2Var2);
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                            nkdVar.h(kv2Var2);
                            return;
                        }
                        nkdVar.E = true;
                        IBinder iBinder = pmdVar.b;
                        if (iBinder == null) {
                            iidVar = 0;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof tp5) {
                                iidVar = (tp5) queryLocalInterface;
                            } else {
                                iidVar = new iid(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        raf.h(iidVar);
                        nkdVar.F = iidVar;
                        nkdVar.G = pmdVar.d;
                        nkdVar.H = pmdVar.e;
                        nkdVar.c();
                        return;
                    } else if (nkdVar.x && !kv2Var.b()) {
                        nkdVar.g();
                        nkdVar.c();
                        return;
                    } else {
                        nkdVar.h(kv2Var);
                        return;
                    }
                }
                return;
        }
    }

    public jkd(lkd lkdVar, nkd nkdVar, nkd nkdVar2, gmd gmdVar) {
        super(nkdVar);
        this.c = nkdVar2;
        this.d = gmdVar;
    }
}
