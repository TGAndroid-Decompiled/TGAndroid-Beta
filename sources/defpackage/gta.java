package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
public final class gta extends zpb implements gw4 {
    public final byte a;
    public Object b;
    public final ita c;

    public gta(ita itaVar, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = itaVar;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        ita itaVar = this.c;
        switch (b) {
            case 0:
                gta gtaVar = new gta(itaVar, qz2Var, (byte) 0);
                gtaVar.b = obj;
                return gtaVar;
            default:
                gta gtaVar2 = new gta(itaVar, qz2Var, (byte) 1);
                gtaVar2.b = obj;
                return gtaVar2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mjc mjcVar = mjc.a;
        tia tiaVar = (tia) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
            case 0:
                return ((gta) create(tiaVar, qz2Var)).invokeSuspend(mjcVar);
            default:
                return ((gta) create(tiaVar, qz2Var)).invokeSuspend(mjcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z;
        xia xiaVar;
        f68 f68Var;
        byte b = this.a;
        ita itaVar = this.c;
        switch (b) {
            case 0:
                a9f.b(obj);
                itaVar.d.getClass();
                return tia.a((tia) this.b, null, z1c.a(), null, 5);
            default:
                a9f.b(obj);
                tia tiaVar = (tia) this.b;
                fx8 fx8Var = itaVar.f;
                boolean d = itaVar.d(tiaVar);
                Map map = tiaVar.c;
                if (map != null) {
                    fx8Var.getClass();
                    z = false;
                    if (!fx8Var.f) {
                        ArrayList d2 = t4.d(fx8Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = d2.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = d2.get(i);
                            i++;
                            gx8 gx8Var = (gx8) obj2;
                            dx8 dx8Var = (dx8) map.get(gx8Var.a);
                            if (dx8Var != null) {
                                f68Var = new f68(gx8Var, dx8Var);
                            } else {
                                f68Var = null;
                            }
                            if (f68Var != null) {
                                arrayList.add(f68Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                f68 f68Var2 = (f68) obj3;
                                gx8 gx8Var2 = (gx8) f68Var2.a;
                                dx8 dx8Var2 = (dx8) f68Var2.b;
                                boolean a = dy5.a(fx8Var.a(), gx8Var2.a);
                                int i3 = gx8Var2.b;
                                if (a) {
                                    if (i3 == dx8Var2.a && dy5.a((String) fx8Var.d.getValue(), dx8Var2.b)) {
                                    }
                                } else if (i3 != dx8Var2.a) {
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
                boolean c = itaVar.c(tiaVar);
                if (z) {
                    map = fx8Var.b(y54.a);
                } else if (c) {
                    map = fx8Var.b(map);
                }
                if (z) {
                    xiaVar = null;
                } else {
                    xiaVar = tiaVar.a;
                }
                if (!d && !z) {
                    if (c) {
                        return tia.a(tiaVar, null, null, fx8Var.b(map), 3);
                    }
                    return tiaVar;
                }
                xia a2 = itaVar.b.a(xiaVar);
                dja djaVar = itaVar.c;
                s5e.b(vpe.a(djaVar.e), new bja(djaVar, a2, null));
                fx8Var.f = true;
                return new tia(a2, null, map);
        }
    }
}
