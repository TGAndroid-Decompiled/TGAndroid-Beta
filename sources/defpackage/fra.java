package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
public final class fra extends pnb implements ov4 {
    public final byte a;
    public Object b;
    public final hra c;

    public fra(hra hraVar, bz2 bz2Var, byte b) {
        super(2, bz2Var);
        this.a = b;
        this.c = hraVar;
    }

    @Override
    public final bz2 create(Object obj, bz2 bz2Var) {
        byte b = this.a;
        hra hraVar = this.c;
        switch (b) {
            case 0:
                fra fraVar = new fra(hraVar, bz2Var, (byte) 0);
                fraVar.b = obj;
                return fraVar;
            default:
                fra fraVar2 = new fra(hraVar, bz2Var, (byte) 1);
                fraVar2.b = obj;
                return fraVar2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        chc chcVar = chc.a;
        tga tgaVar = (tga) obj;
        bz2 bz2Var = (bz2) obj2;
        switch (b) {
            case 0:
                return ((fra) create(tgaVar, bz2Var)).invokeSuspend(chcVar);
            default:
                return ((fra) create(tgaVar, bz2Var)).invokeSuspend(chcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z;
        xga xgaVar;
        e48 e48Var;
        byte b = this.a;
        hra hraVar = this.c;
        switch (b) {
            case 0:
                i6f.b(obj);
                hraVar.d.getClass();
                return tga.a((tga) this.b, null, mzb.a(), null, 5);
            default:
                i6f.b(obj);
                tga tgaVar = (tga) this.b;
                hv8 hv8Var = hraVar.f;
                boolean d = hraVar.d(tgaVar);
                Map map = tgaVar.c;
                if (map != null) {
                    hv8Var.getClass();
                    z = false;
                    if (!hv8Var.f) {
                        ArrayList d2 = t4.d(hv8Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = d2.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = d2.get(i);
                            i++;
                            iv8 iv8Var = (iv8) obj2;
                            fv8 fv8Var = (fv8) map.get(iv8Var.a);
                            if (fv8Var != null) {
                                e48Var = new e48(iv8Var, fv8Var);
                            } else {
                                e48Var = null;
                            }
                            if (e48Var != null) {
                                arrayList.add(e48Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                e48 e48Var2 = (e48) obj3;
                                iv8 iv8Var2 = (iv8) e48Var2.a;
                                fv8 fv8Var2 = (fv8) e48Var2.b;
                                boolean a = dw5.a(hv8Var.a(), iv8Var2.a);
                                int i3 = iv8Var2.b;
                                if (a) {
                                    if (i3 == fv8Var2.a && dw5.a((String) hv8Var.d.getValue(), fv8Var2.b)) {
                                    }
                                } else if (i3 != fv8Var2.a) {
                                }
                            }
                        }
                        z = true;
                    }
                    if (z) {
                        Log.d("FirebaseSessions", "Cold app start detected");
                    }
                } else {
                    Log.d("FirebaseSessions", "No process data map");
                    z = true;
                }
                boolean c = hraVar.c(tgaVar);
                if (z) {
                    map = hv8Var.b(g54.a);
                } else if (c) {
                    map = hv8Var.b(map);
                }
                if (z) {
                    xgaVar = null;
                } else {
                    xgaVar = tgaVar.a;
                }
                if (!d && !z) {
                    if (c) {
                        return tga.a(tgaVar, null, null, hv8Var.b(map), 3);
                    }
                    return tgaVar;
                }
                xga a2 = hraVar.b.a(xgaVar);
                dha dhaVar = hraVar.c;
                e3e.b(cne.a(dhaVar.e), new bha(dhaVar, a2, null));
                hv8Var.f = true;
                return new tga(a2, null, map);
        }
    }
}
