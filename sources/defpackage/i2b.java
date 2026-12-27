package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
public final class i2b extends b0c implements k15 {
    public final byte a;
    public Object b;
    public final k2b c;

    public i2b(k2b k2bVar, p13 p13Var, byte b) {
        super(2, p13Var);
        this.a = b;
        this.c = k2bVar;
    }

    @Override
    public final p13 create(Object obj, p13 p13Var) {
        byte b = this.a;
        k2b k2bVar = this.c;
        switch (b) {
            case 0:
                i2b i2bVar = new i2b(k2bVar, p13Var, (byte) 0);
                i2bVar.b = obj;
                return i2bVar;
            default:
                i2b i2bVar2 = new i2b(k2bVar, p13Var, (byte) 1);
                i2bVar2.b = obj;
                return i2bVar2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        rde rdeVar = rde.a;
        csa csaVar = (csa) obj;
        p13 p13Var = (p13) obj2;
        switch (b) {
            case 0:
                return ((i2b) create(csaVar, p13Var)).invokeSuspend(rdeVar);
            default:
                return ((i2b) create(csaVar, p13Var)).invokeSuspend(rdeVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z;
        gsa gsaVar;
        ge8 ge8Var;
        byte b = this.a;
        k2b k2bVar = this.c;
        switch (b) {
            case 0:
                q5h.b(obj);
                k2bVar.d.getClass();
                return csa.a((csa) this.b, null, rvd.a(), null, 5);
            default:
                q5h.b(obj);
                csa csaVar = (csa) this.b;
                k59 k59Var = k2bVar.f;
                boolean d = k2bVar.d(csaVar);
                Map map = csaVar.c;
                if (map != null) {
                    k59Var.getClass();
                    z = false;
                    if (!k59Var.f) {
                        ArrayList c = t4.c(k59Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = c.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = c.get(i);
                            i++;
                            m59 m59Var = (m59) obj2;
                            i59 i59Var = (i59) map.get(m59Var.a);
                            if (i59Var != null) {
                                ge8Var = new ge8(m59Var, i59Var);
                            } else {
                                ge8Var = null;
                            }
                            if (ge8Var != null) {
                                arrayList.add(ge8Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                ge8 ge8Var2 = (ge8) obj3;
                                m59 m59Var2 = (m59) ge8Var2.a;
                                i59 i59Var2 = (i59) ge8Var2.b;
                                boolean a = i46.a(k59Var.a(), m59Var2.a);
                                int i3 = m59Var2.b;
                                if (a) {
                                    if (i3 == i59Var2.a && i46.a((String) k59Var.d.getValue(), i59Var2.b)) {
                                    }
                                } else if (i3 != i59Var2.a) {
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
                boolean c2 = k2bVar.c(csaVar);
                if (z) {
                    map = k59Var.b(t94.a);
                } else if (c2) {
                    map = k59Var.b(map);
                }
                if (z) {
                    gsaVar = null;
                } else {
                    gsaVar = csaVar.a;
                }
                if (!d && !z) {
                    if (c2) {
                        return csa.a(csaVar, null, null, k59Var.b(map), 3);
                    }
                    return csaVar;
                }
                gsa a2 = k2bVar.b.a(gsaVar);
                msa msaVar = k2bVar.c;
                i2g.b(fng.a(msaVar.e), new ksa(msaVar, a2, null));
                k59Var.f = true;
                return new csa(a2, null, map);
        }
    }
}
