package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
public final class q1b extends bzb implements o15 {
    public final byte a;
    public Object b;
    public final s1b c;

    public q1b(s1b s1bVar, v13 v13Var, byte b) {
        super(2, v13Var);
        this.a = b;
        this.c = s1bVar;
    }

    @Override
    public final v13 create(Object obj, v13 v13Var) {
        byte b = this.a;
        s1b s1bVar = this.c;
        switch (b) {
            case 0:
                q1b q1bVar = new q1b(s1bVar, v13Var, (byte) 0);
                q1bVar.b = obj;
                return q1bVar;
            default:
                q1b q1bVar2 = new q1b(s1bVar, v13Var, (byte) 1);
                q1bVar2.b = obj;
                return q1bVar2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        etc etcVar = etc.a;
        kra kraVar = (kra) obj;
        v13 v13Var = (v13) obj2;
        switch (b) {
            case 0:
                return ((q1b) create(kraVar, v13Var)).invokeSuspend(etcVar);
            default:
                return ((q1b) create(kraVar, v13Var)).invokeSuspend(etcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z;
        ora oraVar;
        ld8 ld8Var;
        byte b = this.a;
        s1b s1bVar = this.c;
        switch (b) {
            case 0:
                blf.b(obj);
                s1bVar.d.getClass();
                return kra.a((kra) this.b, null, cbc.a(), null, 5);
            default:
                blf.b(obj);
                kra kraVar = (kra) this.b;
                q49 q49Var = s1bVar.f;
                boolean d = s1bVar.d(kraVar);
                Map map = kraVar.c;
                if (map != null) {
                    q49Var.getClass();
                    z = false;
                    if (!q49Var.f) {
                        ArrayList c = t4.c(q49Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = c.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = c.get(i);
                            i++;
                            s49 s49Var = (s49) obj2;
                            o49 o49Var = (o49) map.get(s49Var.a);
                            if (o49Var != null) {
                                ld8Var = new ld8(s49Var, o49Var);
                            } else {
                                ld8Var = null;
                            }
                            if (ld8Var != null) {
                                arrayList.add(ld8Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                ld8 ld8Var2 = (ld8) obj3;
                                s49 s49Var2 = (s49) ld8Var2.a;
                                o49 o49Var2 = (o49) ld8Var2.b;
                                boolean a = n46.a(q49Var.a(), s49Var2.a);
                                int i3 = s49Var2.b;
                                if (a) {
                                    if (i3 == o49Var2.a && n46.a((String) q49Var.d.getValue(), o49Var2.b)) {
                                    }
                                } else if (i3 != o49Var2.a) {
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
                boolean c2 = s1bVar.c(kraVar);
                if (z) {
                    map = q49Var.b(x94.a);
                } else if (c2) {
                    map = q49Var.b(map);
                }
                if (z) {
                    oraVar = null;
                } else {
                    oraVar = kraVar.a;
                }
                if (!d && !z) {
                    if (c2) {
                        return kra.a(kraVar, null, null, q49Var.b(map), 3);
                    }
                    return kraVar;
                }
                ora a2 = s1bVar.b.a(oraVar);
                ura uraVar = s1bVar.c;
                the.b(q2f.a(uraVar.e), new sra(uraVar, a2, null));
                q49Var.f = true;
                return new kra(a2, null, map);
        }
    }
}
