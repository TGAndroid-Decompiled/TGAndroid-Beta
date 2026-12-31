package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
public final class jma extends ajb implements vu4 {
    public final byte a;
    public Object b;
    public final lma c;

    public jma(lma lmaVar, hx2 hx2Var, byte b) {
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
                jma jmaVar = new jma(lmaVar, hx2Var, (byte) 0);
                jmaVar.b = obj;
                return jmaVar;
            default:
                jma jmaVar2 = new jma(lmaVar, hx2Var, (byte) 1);
                jmaVar2.b = obj;
                return jmaVar2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        gda gdaVar = (gda) obj;
        hx2 hx2Var = (hx2) obj2;
        switch (b) {
            case 0:
                return ((jma) create(gdaVar, hx2Var)).invokeSuspend(fgfVar);
            default:
                return ((jma) create(gdaVar, hx2Var)).invokeSuspend(fgfVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z;
        kda kdaVar;
        u38 u38Var;
        byte b = this.a;
        lma lmaVar = this.c;
        switch (b) {
            case 0:
                x7i.b(obj);
                lmaVar.d.getClass();
                return gda.a((gda) this.b, null, qye.a(), null, 5);
            default:
                x7i.b(obj);
                gda gdaVar = (gda) this.b;
                nt8 nt8Var = lmaVar.f;
                boolean d = lmaVar.d(gdaVar);
                Map map = gdaVar.c;
                if (map != null) {
                    nt8Var.getClass();
                    z = false;
                    if (!nt8Var.f) {
                        ArrayList d2 = v4.d(nt8Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = d2.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = d2.get(i);
                            i++;
                            pt8 pt8Var = (pt8) obj2;
                            lt8 lt8Var = (lt8) map.get(pt8Var.a);
                            if (lt8Var != null) {
                                u38Var = new u38(pt8Var, lt8Var);
                            } else {
                                u38Var = null;
                            }
                            if (u38Var != null) {
                                arrayList.add(u38Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                u38 u38Var2 = (u38) obj3;
                                pt8 pt8Var2 = (pt8) u38Var2.a;
                                lt8 lt8Var2 = (lt8) u38Var2.b;
                                boolean a = lv5.a(nt8Var.a(), pt8Var2.a);
                                int i3 = pt8Var2.b;
                                if (a) {
                                    if (i3 == lt8Var2.a && lv5.a((String) nt8Var.d.getValue(), lt8Var2.b)) {
                                    }
                                } else if (i3 != lt8Var2.a) {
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
                boolean c = lmaVar.c(gdaVar);
                if (z) {
                    map = nt8Var.b(g44.a);
                } else if (c) {
                    map = nt8Var.b(map);
                }
                if (z) {
                    kdaVar = null;
                } else {
                    kdaVar = gdaVar.a;
                }
                if (!d && !z) {
                    if (c) {
                        return gda.a(gdaVar, null, null, nt8Var.b(map), 3);
                    }
                    return gdaVar;
                }
                kda a2 = lmaVar.b.a(kdaVar);
                qda qdaVar = lmaVar.c;
                w4h.b(arh.a(qdaVar.e), new oda(qdaVar, a2, null));
                nt8Var.f = true;
                return new gda(a2, null, map);
        }
    }
}
