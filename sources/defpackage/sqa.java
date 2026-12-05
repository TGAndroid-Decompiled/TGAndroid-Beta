package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
public final class sqa extends hnb implements jv4 {
    public final byte a;
    public Object b;
    public final uqa c;

    public sqa(uqa uqaVar, wy2 wy2Var, byte b) {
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
                sqa sqaVar = new sqa(uqaVar, wy2Var, (byte) 0);
                sqaVar.b = obj;
                return sqaVar;
            default:
                sqa sqaVar2 = new sqa(uqaVar, wy2Var, (byte) 1);
                sqaVar2.b = obj;
                return sqaVar2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        iga igaVar = (iga) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((sqa) create(igaVar, wy2Var)).invokeSuspend(vgcVar);
            default:
                return ((sqa) create(igaVar, wy2Var)).invokeSuspend(vgcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z;
        mga mgaVar;
        y38 y38Var;
        byte b = this.a;
        uqa uqaVar = this.c;
        switch (b) {
            case 0:
                e6f.b(obj);
                uqaVar.d.getClass();
                return iga.a((iga) this.b, null, fzb.a(), null, 5);
            default:
                e6f.b(obj);
                iga igaVar = (iga) this.b;
                bv8 bv8Var = uqaVar.f;
                boolean d = uqaVar.d(igaVar);
                Map map = igaVar.c;
                if (map != null) {
                    bv8Var.getClass();
                    z = false;
                    if (!bv8Var.f) {
                        ArrayList c = t4.c(bv8Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = c.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = c.get(i);
                            i++;
                            dv8 dv8Var = (dv8) obj2;
                            zu8 zu8Var = (zu8) map.get(dv8Var.a);
                            if (zu8Var != null) {
                                y38Var = new y38(dv8Var, zu8Var);
                            } else {
                                y38Var = null;
                            }
                            if (y38Var != null) {
                                arrayList.add(y38Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                y38 y38Var2 = (y38) obj3;
                                dv8 dv8Var2 = (dv8) y38Var2.a;
                                zu8 zu8Var2 = (zu8) y38Var2.b;
                                boolean a = yv5.a(bv8Var.a(), dv8Var2.a);
                                int i3 = dv8Var2.b;
                                if (a) {
                                    if (i3 == zu8Var2.a && yv5.a((String) bv8Var.d.getValue(), zu8Var2.b)) {
                                    }
                                } else if (i3 != zu8Var2.a) {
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
                boolean c2 = uqaVar.c(igaVar);
                if (z) {
                    map = bv8Var.b(c54.a);
                } else if (c2) {
                    map = bv8Var.b(map);
                }
                if (z) {
                    mgaVar = null;
                } else {
                    mgaVar = igaVar.a;
                }
                if (!d && !z) {
                    if (c2) {
                        return iga.a(igaVar, null, null, bv8Var.b(map), 3);
                    }
                    return igaVar;
                }
                mga a2 = uqaVar.b.a(mgaVar);
                sga sgaVar = uqaVar.c;
                z2e.b(wme.a(sgaVar.e), new qga(sgaVar, a2, null));
                bv8Var.f = true;
                return new iga(a2, null, map);
        }
    }
}
