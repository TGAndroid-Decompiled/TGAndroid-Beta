package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
public final class kpa extends tlb implements zu4 {
    public final byte a;
    public Object b;
    public final mpa c;

    public kpa(mpa mpaVar, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = mpaVar;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        mpa mpaVar = this.c;
        switch (b) {
            case 0:
                kpa kpaVar = new kpa(mpaVar, wy2Var, (byte) 0);
                kpaVar.b = obj;
                return kpaVar;
            default:
                kpa kpaVar2 = new kpa(mpaVar, wy2Var, (byte) 1);
                kpaVar2.b = obj;
                return kpaVar2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        afa afaVar = (afa) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((kpa) create(afaVar, wy2Var)).invokeSuspend(ffcVar);
            default:
                return ((kpa) create(afaVar, wy2Var)).invokeSuspend(ffcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z;
        efa efaVar;
        p28 p28Var;
        byte b = this.a;
        mpa mpaVar = this.c;
        switch (b) {
            case 0:
                j4f.b(obj);
                mpaVar.d.getClass();
                return afa.a((afa) this.b, null, oxb.a(), null, 5);
            default:
                j4f.b(obj);
                afa afaVar = (afa) this.b;
                rt8 rt8Var = mpaVar.f;
                boolean d = mpaVar.d(afaVar);
                Map map = afaVar.c;
                if (map != null) {
                    rt8Var.getClass();
                    z = false;
                    if (!rt8Var.f) {
                        ArrayList c = t4.c(rt8Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = c.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = c.get(i);
                            i++;
                            tt8 tt8Var = (tt8) obj2;
                            pt8 pt8Var = (pt8) map.get(tt8Var.a);
                            if (pt8Var != null) {
                                p28Var = new p28(tt8Var, pt8Var);
                            } else {
                                p28Var = null;
                            }
                            if (p28Var != null) {
                                arrayList.add(p28Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                p28 p28Var2 = (p28) obj3;
                                tt8 tt8Var2 = (tt8) p28Var2.a;
                                pt8 pt8Var2 = (pt8) p28Var2.b;
                                boolean a = ov5.a(rt8Var.a(), tt8Var2.a);
                                int i3 = tt8Var2.b;
                                if (a) {
                                    if (i3 == pt8Var2.a && ov5.a((String) rt8Var.d.getValue(), pt8Var2.b)) {
                                    }
                                } else if (i3 != pt8Var2.a) {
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
                boolean c2 = mpaVar.c(afaVar);
                if (z) {
                    map = rt8Var.b(b54.a);
                } else if (c2) {
                    map = rt8Var.b(map);
                }
                if (z) {
                    efaVar = null;
                } else {
                    efaVar = afaVar.a;
                }
                if (!d && !z) {
                    if (c2) {
                        return afa.a(afaVar, null, null, rt8Var.b(map), 3);
                    }
                    return afaVar;
                }
                efa a2 = mpaVar.b.a(efaVar);
                kfa kfaVar = mpaVar.c;
                j1e.b(hle.a(kfaVar.e), new ifa(kfaVar, a2, null));
                rt8Var.f = true;
                return new afa(a2, null, map);
        }
    }
}
