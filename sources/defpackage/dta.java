package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
public final class dta extends spb implements ew4 {
    public final byte a;
    public Object b;
    public final fta c;

    public dta(fta ftaVar, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = ftaVar;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        fta ftaVar = this.c;
        switch (b) {
            case 0:
                dta dtaVar = new dta(ftaVar, qz2Var, (byte) 0);
                dtaVar.b = obj;
                return dtaVar;
            default:
                dta dtaVar2 = new dta(ftaVar, qz2Var, (byte) 1);
                dtaVar2.b = obj;
                return dtaVar2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fjc fjcVar = fjc.a;
        qia qiaVar = (qia) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
            case 0:
                return ((dta) create(qiaVar, qz2Var)).invokeSuspend(fjcVar);
            default:
                return ((dta) create(qiaVar, qz2Var)).invokeSuspend(fjcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z;
        uia uiaVar;
        c68 c68Var;
        byte b = this.a;
        fta ftaVar = this.c;
        switch (b) {
            case 0:
                q8f.b(obj);
                ftaVar.d.getClass();
                return qia.a((qia) this.b, null, s1c.a(), null, 5);
            default:
                q8f.b(obj);
                qia qiaVar = (qia) this.b;
                cx8 cx8Var = ftaVar.f;
                boolean d = ftaVar.d(qiaVar);
                Map map = qiaVar.c;
                if (map != null) {
                    cx8Var.getClass();
                    z = false;
                    if (!cx8Var.f) {
                        ArrayList d2 = t4.d(cx8Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = d2.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = d2.get(i);
                            i++;
                            dx8 dx8Var = (dx8) obj2;
                            ax8 ax8Var = (ax8) map.get(dx8Var.a);
                            if (ax8Var != null) {
                                c68Var = new c68(dx8Var, ax8Var);
                            } else {
                                c68Var = null;
                            }
                            if (c68Var != null) {
                                arrayList.add(c68Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                c68 c68Var2 = (c68) obj3;
                                dx8 dx8Var2 = (dx8) c68Var2.a;
                                ax8 ax8Var2 = (ax8) c68Var2.b;
                                boolean a = by5.a(cx8Var.a(), dx8Var2.a);
                                int i3 = dx8Var2.b;
                                if (a) {
                                    if (i3 == ax8Var2.a && by5.a((String) cx8Var.d.getValue(), ax8Var2.b)) {
                                    }
                                } else if (i3 != ax8Var2.a) {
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
                boolean c = ftaVar.c(qiaVar);
                if (z) {
                    map = cx8Var.b(w54.a);
                } else if (c) {
                    map = cx8Var.b(map);
                }
                if (z) {
                    uiaVar = null;
                } else {
                    uiaVar = qiaVar.a;
                }
                if (!d && !z) {
                    if (c) {
                        return qia.a(qiaVar, null, null, cx8Var.b(map), 3);
                    }
                    return qiaVar;
                }
                uia a2 = ftaVar.b.a(uiaVar);
                aja ajaVar = ftaVar.c;
                i5e.b(lpe.a(ajaVar.e), new yia(ajaVar, a2, null));
                cx8Var.f = true;
                return new qia(a2, null, map);
        }
    }
}
