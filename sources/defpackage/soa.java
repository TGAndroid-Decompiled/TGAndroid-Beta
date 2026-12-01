package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
public final class soa extends xkb implements gu4 {
    public final byte a;
    public Object b;
    public final uoa c;

    public soa(uoa uoaVar, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.c = uoaVar;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        uoa uoaVar = this.c;
        switch (b) {
            case 0:
                soa soaVar = new soa(uoaVar, dy2Var, (byte) 0);
                soaVar.b = obj;
                return soaVar;
            default:
                soa soaVar2 = new soa(uoaVar, dy2Var, (byte) 1);
                soaVar2.b = obj;
                return soaVar2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gec gecVar = gec.a;
        iea ieaVar = (iea) obj;
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
            case 0:
                return ((soa) create(ieaVar, dy2Var)).invokeSuspend(gecVar);
            default:
                return ((soa) create(ieaVar, dy2Var)).invokeSuspend(gecVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z;
        mea meaVar;
        w18 w18Var;
        byte b = this.a;
        uoa uoaVar = this.c;
        switch (b) {
            case 0:
                i3f.b(obj);
                uoaVar.d.getClass();
                return iea.a((iea) this.b, null, rwb.a(), null, 5);
            default:
                i3f.b(obj);
                iea ieaVar = (iea) this.b;
                zs8 zs8Var = uoaVar.f;
                boolean d = uoaVar.d(ieaVar);
                Map map = ieaVar.c;
                if (map != null) {
                    zs8Var.getClass();
                    z = false;
                    if (!zs8Var.f) {
                        ArrayList c = t4.c(zs8Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = c.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = c.get(i);
                            i++;
                            bt8 bt8Var = (bt8) obj2;
                            xs8 xs8Var = (xs8) map.get(bt8Var.a);
                            if (xs8Var != null) {
                                w18Var = new w18(bt8Var, xs8Var);
                            } else {
                                w18Var = null;
                            }
                            if (w18Var != null) {
                                arrayList.add(w18Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                w18 w18Var2 = (w18) obj3;
                                bt8 bt8Var2 = (bt8) w18Var2.a;
                                xs8 xs8Var2 = (xs8) w18Var2.b;
                                boolean a = uu5.a(zs8Var.a(), bt8Var2.a);
                                int i3 = bt8Var2.b;
                                if (a) {
                                    if (i3 == xs8Var2.a && uu5.a((String) zs8Var.d.getValue(), xs8Var2.b)) {
                                    }
                                } else if (i3 != xs8Var2.a) {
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
                boolean c2 = uoaVar.c(ieaVar);
                if (z) {
                    map = zs8Var.b(g44.a);
                } else if (c2) {
                    map = zs8Var.b(map);
                }
                if (z) {
                    meaVar = null;
                } else {
                    meaVar = ieaVar.a;
                }
                if (!d && !z) {
                    if (c2) {
                        return iea.a(ieaVar, null, null, zs8Var.b(map), 3);
                    }
                    return ieaVar;
                }
                mea a2 = uoaVar.b.a(meaVar);
                sea seaVar = uoaVar.c;
                g0e.b(fke.a(seaVar.e), new qea(seaVar, a2, null));
                zs8Var.f = true;
                return new iea(a2, null, map);
        }
    }
}
