package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
public final class jta extends fqb implements jw4 {
    public final byte a;
    public Object b;
    public final lta c;

    public jta(lta ltaVar, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = ltaVar;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        lta ltaVar = this.c;
        switch (b) {
            case 0:
                jta jtaVar = new jta(ltaVar, qz2Var, (byte) 0);
                jtaVar.b = obj;
                return jtaVar;
            default:
                jta jtaVar2 = new jta(ltaVar, qz2Var, (byte) 1);
                jtaVar2.b = obj;
                return jtaVar2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        qjc qjcVar = qjc.a;
        wia wiaVar = (wia) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
            case 0:
                return ((jta) create(wiaVar, qz2Var)).invokeSuspend(qjcVar);
            default:
                return ((jta) create(wiaVar, qz2Var)).invokeSuspend(qjcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z;
        aja ajaVar;
        i68 i68Var;
        byte b = this.a;
        lta ltaVar = this.c;
        switch (b) {
            case 0:
                e9f.b(obj);
                ltaVar.d.getClass();
                return wia.a((wia) this.b, null, d2c.a(), null, 5);
            default:
                e9f.b(obj);
                wia wiaVar = (wia) this.b;
                ix8 ix8Var = ltaVar.f;
                boolean d = ltaVar.d(wiaVar);
                Map map = wiaVar.c;
                if (map != null) {
                    ix8Var.getClass();
                    z = false;
                    if (!ix8Var.f) {
                        ArrayList d2 = t4.d(ix8Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = d2.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = d2.get(i);
                            i++;
                            jx8 jx8Var = (jx8) obj2;
                            gx8 gx8Var = (gx8) map.get(jx8Var.a);
                            if (gx8Var != null) {
                                i68Var = new i68(jx8Var, gx8Var);
                            } else {
                                i68Var = null;
                            }
                            if (i68Var != null) {
                                arrayList.add(i68Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                i68 i68Var2 = (i68) obj3;
                                jx8 jx8Var2 = (jx8) i68Var2.a;
                                gx8 gx8Var2 = (gx8) i68Var2.b;
                                boolean a = gy5.a(ix8Var.a(), jx8Var2.a);
                                int i3 = jx8Var2.b;
                                if (a) {
                                    if (i3 == gx8Var2.a && gy5.a((String) ix8Var.d.getValue(), gx8Var2.b)) {
                                    }
                                } else if (i3 != gx8Var2.a) {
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
                boolean c = ltaVar.c(wiaVar);
                if (z) {
                    map = ix8Var.b(z54.a);
                } else if (c) {
                    map = ix8Var.b(map);
                }
                if (z) {
                    ajaVar = null;
                } else {
                    ajaVar = wiaVar.a;
                }
                if (!d && !z) {
                    if (c) {
                        return wia.a(wiaVar, null, null, ix8Var.b(map), 3);
                    }
                    return wiaVar;
                }
                aja a2 = ltaVar.b.a(ajaVar);
                gja gjaVar = ltaVar.c;
                w5e.b(zpe.a(gjaVar.e), new eja(gjaVar, a2, null));
                ix8Var.f = true;
                return new wia(a2, null, map);
        }
    }
}
