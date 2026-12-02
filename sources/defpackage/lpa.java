package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
public final class lpa extends ulb implements av4 {
    public final byte a;
    public Object b;
    public final npa c;

    public lpa(npa npaVar, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = npaVar;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        npa npaVar = this.c;
        switch (b) {
            case 0:
                lpa lpaVar = new lpa(npaVar, wy2Var, (byte) 0);
                lpaVar.b = obj;
                return lpaVar;
            default:
                lpa lpaVar2 = new lpa(npaVar, wy2Var, (byte) 1);
                lpaVar2.b = obj;
                return lpaVar2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        bfa bfaVar = (bfa) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((lpa) create(bfaVar, wy2Var)).invokeSuspend(gfcVar);
            default:
                return ((lpa) create(bfaVar, wy2Var)).invokeSuspend(gfcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z;
        ffa ffaVar;
        q28 q28Var;
        byte b = this.a;
        npa npaVar = this.c;
        switch (b) {
            case 0:
                k4f.b(obj);
                npaVar.d.getClass();
                return bfa.a((bfa) this.b, null, pxb.a(), null, 5);
            default:
                k4f.b(obj);
                bfa bfaVar = (bfa) this.b;
                st8 st8Var = npaVar.f;
                boolean d = npaVar.d(bfaVar);
                Map map = bfaVar.c;
                if (map != null) {
                    st8Var.getClass();
                    z = false;
                    if (!st8Var.f) {
                        ArrayList c = t4.c(st8Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = c.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = c.get(i);
                            i++;
                            ut8 ut8Var = (ut8) obj2;
                            qt8 qt8Var = (qt8) map.get(ut8Var.a);
                            if (qt8Var != null) {
                                q28Var = new q28(ut8Var, qt8Var);
                            } else {
                                q28Var = null;
                            }
                            if (q28Var != null) {
                                arrayList.add(q28Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                q28 q28Var2 = (q28) obj3;
                                ut8 ut8Var2 = (ut8) q28Var2.a;
                                qt8 qt8Var2 = (qt8) q28Var2.b;
                                boolean a = pv5.a(st8Var.a(), ut8Var2.a);
                                int i3 = ut8Var2.b;
                                if (a) {
                                    if (i3 == qt8Var2.a && pv5.a((String) st8Var.d.getValue(), qt8Var2.b)) {
                                    }
                                } else if (i3 != qt8Var2.a) {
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
                boolean c2 = npaVar.c(bfaVar);
                if (z) {
                    map = st8Var.b(b54.a);
                } else if (c2) {
                    map = st8Var.b(map);
                }
                if (z) {
                    ffaVar = null;
                } else {
                    ffaVar = bfaVar.a;
                }
                if (!d && !z) {
                    if (c2) {
                        return bfa.a(bfaVar, null, null, st8Var.b(map), 3);
                    }
                    return bfaVar;
                }
                ffa a2 = npaVar.b.a(ffaVar);
                lfa lfaVar = npaVar.c;
                k1e.b(ile.a(lfaVar.e), new jfa(lfaVar, a2, null));
                st8Var.f = true;
                return new bfa(a2, null, map);
        }
    }
}
