package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
public final class dta extends lqb implements lx4 {
    public final byte a;
    public Object b;
    public final fta c;

    public dta(fta ftaVar, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = ftaVar;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        fta ftaVar = this.c;
        switch (b) {
            case 0:
                dta dtaVar = new dta(ftaVar, wy2Var, (byte) 0);
                dtaVar.b = obj;
                return dtaVar;
            default:
                dta dtaVar2 = new dta(ftaVar, wy2Var, (byte) 1);
                dtaVar2.b = obj;
                return dtaVar2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        oja ojaVar = (oja) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((dta) create(ojaVar, wy2Var)).invokeSuspend(a8fVar);
            default:
                return ((dta) create(ojaVar, wy2Var)).invokeSuspend(a8fVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z;
        sja sjaVar;
        e88 e88Var;
        byte b = this.a;
        fta ftaVar = this.c;
        switch (b) {
            case 0:
                wzh.b(obj);
                ftaVar.d.getClass();
                return oja.a((oja) this.b, null, upe.a(), null, 5);
            default:
                wzh.b(obj);
                oja ojaVar = (oja) this.b;
                ny8 ny8Var = ftaVar.f;
                boolean d = ftaVar.d(ojaVar);
                Map map = ojaVar.c;
                if (map != null) {
                    ny8Var.getClass();
                    z = false;
                    if (!ny8Var.f) {
                        ArrayList d2 = t4.d(ny8Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = d2.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = d2.get(i);
                            i++;
                            py8 py8Var = (py8) obj2;
                            ly8 ly8Var = (ly8) map.get(py8Var.a);
                            if (ly8Var != null) {
                                e88Var = new e88(py8Var, ly8Var);
                            } else {
                                e88Var = null;
                            }
                            if (e88Var != null) {
                                arrayList.add(e88Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                e88 e88Var2 = (e88) obj3;
                                py8 py8Var2 = (py8) e88Var2.a;
                                ly8 ly8Var2 = (ly8) e88Var2.b;
                                boolean a = vy5.a(ny8Var.a(), py8Var2.a);
                                int i3 = py8Var2.b;
                                if (a) {
                                    if (i3 == ly8Var2.a && vy5.a((String) ny8Var.d.getValue(), ly8Var2.b)) {
                                    }
                                } else if (i3 != ly8Var2.a) {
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
                boolean c = ftaVar.c(ojaVar);
                if (z) {
                    map = ny8Var.b(e64.a);
                } else if (c) {
                    map = ny8Var.b(map);
                }
                if (z) {
                    sjaVar = null;
                } else {
                    sjaVar = ojaVar.a;
                }
                if (!d && !z) {
                    if (c) {
                        return oja.a(ojaVar, null, null, ny8Var.b(map), 3);
                    }
                    return ojaVar;
                }
                sja a2 = ftaVar.b.a(sjaVar);
                yja yjaVar = ftaVar.c;
                uwg.b(pih.a(yjaVar.e), new wja(yjaVar, a2, null));
                ny8Var.f = true;
                return new oja(a2, null, map);
        }
    }
}
