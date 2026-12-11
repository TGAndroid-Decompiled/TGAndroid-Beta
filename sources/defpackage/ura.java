package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
public final class ura extends hob implements rv4 {
    public final byte a;
    public Object b;
    public final wra c;

    public ura(wra wraVar, dz2 dz2Var, byte b) {
        super(2, dz2Var);
        this.a = b;
        this.c = wraVar;
    }

    @Override
    public final dz2 create(Object obj, dz2 dz2Var) {
        byte b = this.a;
        wra wraVar = this.c;
        switch (b) {
            case 0:
                ura uraVar = new ura(wraVar, dz2Var, (byte) 0);
                uraVar.b = obj;
                return uraVar;
            default:
                ura uraVar2 = new ura(wraVar, dz2Var, (byte) 1);
                uraVar2.b = obj;
                return uraVar2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        gha ghaVar = (gha) obj;
        dz2 dz2Var = (dz2) obj2;
        switch (b) {
            case 0:
                return ((ura) create(ghaVar, dz2Var)).invokeSuspend(mhcVar);
            default:
                return ((ura) create(ghaVar, dz2Var)).invokeSuspend(mhcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z;
        kha khaVar;
        b58 b58Var;
        byte b = this.a;
        wra wraVar = this.c;
        switch (b) {
            case 0:
                w6f.b(obj);
                wraVar.d.getClass();
                return gha.a((gha) this.b, null, b0c.a(), null, 5);
            default:
                w6f.b(obj);
                gha ghaVar = (gha) this.b;
                dw8 dw8Var = wraVar.f;
                boolean d = wraVar.d(ghaVar);
                Map map = ghaVar.c;
                if (map != null) {
                    dw8Var.getClass();
                    z = false;
                    if (!dw8Var.f) {
                        ArrayList d2 = t4.d(dw8Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = d2.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = d2.get(i);
                            i++;
                            ew8 ew8Var = (ew8) obj2;
                            bw8 bw8Var = (bw8) map.get(ew8Var.a);
                            if (bw8Var != null) {
                                b58Var = new b58(ew8Var, bw8Var);
                            } else {
                                b58Var = null;
                            }
                            if (b58Var != null) {
                                arrayList.add(b58Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                b58 b58Var2 = (b58) obj3;
                                ew8 ew8Var2 = (ew8) b58Var2.a;
                                bw8 bw8Var2 = (bw8) b58Var2.b;
                                boolean a = fx5.a(dw8Var.a(), ew8Var2.a);
                                int i3 = ew8Var2.b;
                                if (a) {
                                    if (i3 == bw8Var2.a && fx5.a((String) dw8Var.d.getValue(), bw8Var2.b)) {
                                    }
                                } else if (i3 != bw8Var2.a) {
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
                boolean c = wraVar.c(ghaVar);
                if (z) {
                    map = dw8Var.b(i54.a);
                } else if (c) {
                    map = dw8Var.b(map);
                }
                if (z) {
                    khaVar = null;
                } else {
                    khaVar = ghaVar.a;
                }
                if (!d && !z) {
                    if (c) {
                        return gha.a(ghaVar, null, null, dw8Var.b(map), 3);
                    }
                    return ghaVar;
                }
                kha a2 = wraVar.b.a(khaVar);
                qha qhaVar = wraVar.c;
                q3e.b(nne.a(qhaVar.e), new oha(qhaVar, a2, null));
                dw8Var.f = true;
                return new gha(a2, null, map);
        }
    }
}
