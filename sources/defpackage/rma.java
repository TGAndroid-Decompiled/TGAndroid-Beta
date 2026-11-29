package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
public final class rma extends yib implements kt4 {
    public final byte a;
    public Object b;
    public final tma c;

    public rma(tma tmaVar, fy2 fy2Var, byte b) {
        super(2, fy2Var);
        this.a = b;
        this.c = tmaVar;
    }

    @Override
    public final fy2 create(Object obj, fy2 fy2Var) {
        byte b = this.a;
        tma tmaVar = this.c;
        switch (b) {
            case 0:
                rma rmaVar = new rma(tmaVar, fy2Var, (byte) 0);
                rmaVar.b = obj;
                return rmaVar;
            default:
                rma rmaVar2 = new rma(tmaVar, fy2Var, (byte) 1);
                rmaVar2.b = obj;
                return rmaVar2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        icc iccVar = icc.a;
        hca hcaVar = (hca) obj;
        fy2 fy2Var = (fy2) obj2;
        switch (b) {
            case 0:
                return ((rma) create(hcaVar, fy2Var)).invokeSuspend(iccVar);
            default:
                return ((rma) create(hcaVar, fy2Var)).invokeSuspend(iccVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z;
        lca lcaVar;
        a08 a08Var;
        byte b = this.a;
        tma tmaVar = this.c;
        switch (b) {
            case 0:
                w0f.b(obj);
                tmaVar.d.getClass();
                return hca.a((hca) this.b, null, uub.a(), null, 5);
            default:
                w0f.b(obj);
                hca hcaVar = (hca) this.b;
                xq8 xq8Var = tmaVar.f;
                boolean d = tmaVar.d(hcaVar);
                Map map = hcaVar.c;
                if (map != null) {
                    xq8Var.getClass();
                    z = false;
                    if (!xq8Var.f) {
                        ArrayList c = t4.c(xq8Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = c.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = c.get(i);
                            i++;
                            zq8 zq8Var = (zq8) obj2;
                            vq8 vq8Var = (vq8) map.get(zq8Var.a);
                            if (vq8Var != null) {
                                a08Var = new a08(zq8Var, vq8Var);
                            } else {
                                a08Var = null;
                            }
                            if (a08Var != null) {
                                arrayList.add(a08Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                a08 a08Var2 = (a08) obj3;
                                zq8 zq8Var2 = (zq8) a08Var2.a;
                                vq8 vq8Var2 = (vq8) a08Var2.b;
                                boolean a = pt5.a(xq8Var.a(), zq8Var2.a);
                                int i3 = zq8Var2.b;
                                if (a) {
                                    if (i3 == vq8Var2.a && pt5.a((String) xq8Var.d.getValue(), vq8Var2.b)) {
                                    }
                                } else if (i3 != vq8Var2.a) {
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
                boolean c2 = tmaVar.c(hcaVar);
                if (z) {
                    map = xq8Var.b(d44.a);
                } else if (c2) {
                    map = xq8Var.b(map);
                }
                if (z) {
                    lcaVar = null;
                } else {
                    lcaVar = hcaVar.a;
                }
                if (!d && !z) {
                    if (c2) {
                        return hca.a(hcaVar, null, null, xq8Var.b(map), 3);
                    }
                    return hcaVar;
                }
                lca a2 = tmaVar.b.a(lcaVar);
                rca rcaVar = tmaVar.c;
                vxd.b(nhe.a(rcaVar.e), new pca(rcaVar, a2, null));
                xq8Var.f = true;
                return new hca(a2, null, map);
        }
    }
}
