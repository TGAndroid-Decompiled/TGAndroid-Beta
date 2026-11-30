package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
public final class pna extends vjb implements kt4 {
    public final byte a;
    public Object b;
    public final rna c;

    public pna(rna rnaVar, kx2 kx2Var, byte b) {
        super(2, kx2Var);
        this.a = b;
        this.c = rnaVar;
    }

    @Override
    public final kx2 create(Object obj, kx2 kx2Var) {
        byte b = this.a;
        rna rnaVar = this.c;
        switch (b) {
            case 0:
                pna pnaVar = new pna(rnaVar, kx2Var, (byte) 0);
                pnaVar.b = obj;
                return pnaVar;
            default:
                pna pnaVar2 = new pna(rnaVar, kx2Var, (byte) 1);
                pnaVar2.b = obj;
                return pnaVar2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        edc edcVar = edc.a;
        hda hdaVar = (hda) obj;
        kx2 kx2Var = (kx2) obj2;
        switch (b) {
            case 0:
                return ((pna) create(hdaVar, kx2Var)).invokeSuspend(edcVar);
            default:
                return ((pna) create(hdaVar, kx2Var)).invokeSuspend(edcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z;
        lda ldaVar;
        v08 v08Var;
        byte b = this.a;
        rna rnaVar = this.c;
        switch (b) {
            case 0:
                e2f.b(obj);
                rnaVar.d.getClass();
                return hda.a((hda) this.b, null, pvb.a(), null, 5);
            default:
                e2f.b(obj);
                hda hdaVar = (hda) this.b;
                yr8 yr8Var = rnaVar.f;
                boolean d = rnaVar.d(hdaVar);
                Map map = hdaVar.c;
                if (map != null) {
                    yr8Var.getClass();
                    z = false;
                    if (!yr8Var.f) {
                        ArrayList c = t4.c(yr8Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = c.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = c.get(i);
                            i++;
                            as8 as8Var = (as8) obj2;
                            wr8 wr8Var = (wr8) map.get(as8Var.a);
                            if (wr8Var != null) {
                                v08Var = new v08(as8Var, wr8Var);
                            } else {
                                v08Var = null;
                            }
                            if (v08Var != null) {
                                arrayList.add(v08Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                v08 v08Var2 = (v08) obj3;
                                as8 as8Var2 = (as8) v08Var2.a;
                                wr8 wr8Var2 = (wr8) v08Var2.b;
                                boolean a = xt5.a(yr8Var.a(), as8Var2.a);
                                int i3 = as8Var2.b;
                                if (a) {
                                    if (i3 == wr8Var2.a && xt5.a((String) yr8Var.d.getValue(), wr8Var2.b)) {
                                    }
                                } else if (i3 != wr8Var2.a) {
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
                boolean c2 = rnaVar.c(hdaVar);
                if (z) {
                    map = yr8Var.b(k34.a);
                } else if (c2) {
                    map = yr8Var.b(map);
                }
                if (z) {
                    ldaVar = null;
                } else {
                    ldaVar = hdaVar.a;
                }
                if (!d && !z) {
                    if (c2) {
                        return hda.a(hdaVar, null, null, yr8Var.b(map), 3);
                    }
                    return hdaVar;
                }
                lda a2 = rnaVar.b.a(ldaVar);
                rda rdaVar = rnaVar.c;
                czd.b(yie.a(rdaVar.e), new pda(rdaVar, a2, null));
                yr8Var.f = true;
                return new hda(a2, null, map);
        }
    }
}
