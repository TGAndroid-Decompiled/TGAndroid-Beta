package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
public final class q2b extends i0c implements q15 {
    public final byte a;
    public Object b;
    public final s2b c;

    public q2b(s2b s2bVar, x13 x13Var, byte b) {
        super(2, x13Var);
        this.a = b;
        this.c = s2bVar;
    }

    @Override
    public final x13 create(Object obj, x13 x13Var) {
        byte b = this.a;
        s2b s2bVar = this.c;
        switch (b) {
            case 0:
                q2b q2bVar = new q2b(s2bVar, x13Var, (byte) 0);
                q2bVar.b = obj;
                return q2bVar;
            default:
                q2b q2bVar2 = new q2b(s2bVar, x13Var, (byte) 1);
                q2bVar2.b = obj;
                return q2bVar2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        ksa ksaVar = (ksa) obj;
        x13 x13Var = (x13) obj2;
        switch (b) {
            case 0:
                return ((q2b) create(ksaVar, x13Var)).invokeSuspend(nucVar);
            default:
                return ((q2b) create(ksaVar, x13Var)).invokeSuspend(nucVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z;
        osa osaVar;
        le8 le8Var;
        byte b = this.a;
        s2b s2bVar = this.c;
        switch (b) {
            case 0:
                jmf.b(obj);
                s2bVar.d.getClass();
                return ksa.a((ksa) this.b, null, ncc.a(), null, 5);
            default:
                jmf.b(obj);
                ksa ksaVar = (ksa) this.b;
                p59 p59Var = s2bVar.f;
                boolean d = s2bVar.d(ksaVar);
                Map map = ksaVar.c;
                if (map != null) {
                    p59Var.getClass();
                    z = false;
                    if (!p59Var.f) {
                        ArrayList c = t4.c(p59Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = c.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = c.get(i);
                            i++;
                            r59 r59Var = (r59) obj2;
                            n59 n59Var = (n59) map.get(r59Var.a);
                            if (n59Var != null) {
                                le8Var = new le8(r59Var, n59Var);
                            } else {
                                le8Var = null;
                            }
                            if (le8Var != null) {
                                arrayList.add(le8Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                le8 le8Var2 = (le8) obj3;
                                r59 r59Var2 = (r59) le8Var2.a;
                                n59 n59Var2 = (n59) le8Var2.b;
                                boolean a = q46.a(p59Var.a(), r59Var2.a);
                                int i3 = r59Var2.b;
                                if (a) {
                                    if (i3 == n59Var2.a && q46.a((String) p59Var.d.getValue(), n59Var2.b)) {
                                    }
                                } else if (i3 != n59Var2.a) {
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
                boolean c2 = s2bVar.c(ksaVar);
                if (z) {
                    map = p59Var.b(z94.a);
                } else if (c2) {
                    map = p59Var.b(map);
                }
                if (z) {
                    osaVar = null;
                } else {
                    osaVar = ksaVar.a;
                }
                if (!d && !z) {
                    if (c2) {
                        return ksa.a(ksaVar, null, null, p59Var.b(map), 3);
                    }
                    return ksaVar;
                }
                osa a2 = s2bVar.b.a(osaVar);
                usa usaVar = s2bVar.c;
                bje.b(v3f.a(usaVar.e), new ssa(usaVar, a2, null));
                p59Var.f = true;
                return new ksa(a2, null, map);
        }
    }
}
