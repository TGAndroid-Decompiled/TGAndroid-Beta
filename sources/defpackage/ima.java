package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
public final class ima extends oib implements ft4 {
    public final byte a;
    public Object b;
    public final kma c;

    public ima(kma kmaVar, ix2 ix2Var, byte b) {
        super(2, ix2Var);
        this.a = b;
        this.c = kmaVar;
    }

    @Override
    public final ix2 create(Object obj, ix2 ix2Var) {
        byte b = this.a;
        kma kmaVar = this.c;
        switch (b) {
            case 0:
                ima imaVar = new ima(kmaVar, ix2Var, (byte) 0);
                imaVar.b = obj;
                return imaVar;
            default:
                ima imaVar2 = new ima(kmaVar, ix2Var, (byte) 1);
                imaVar2.b = obj;
                return imaVar2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        bca bcaVar = (bca) obj;
        ix2 ix2Var = (ix2) obj2;
        switch (b) {
            case 0:
                return ((ima) create(bcaVar, ix2Var)).invokeSuspend(xbcVar);
            default:
                return ((ima) create(bcaVar, ix2Var)).invokeSuspend(xbcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z;
        fca fcaVar;
        oz7 oz7Var;
        byte b = this.a;
        kma kmaVar = this.c;
        switch (b) {
            case 0:
                k0f.b(obj);
                kmaVar.d.getClass();
                return bca.a((bca) this.b, null, iub.a(), null, 5);
            default:
                k0f.b(obj);
                bca bcaVar = (bca) this.b;
                qq8 qq8Var = kmaVar.f;
                boolean d = kmaVar.d(bcaVar);
                Map map = bcaVar.c;
                if (map != null) {
                    qq8Var.getClass();
                    z = false;
                    if (!qq8Var.f) {
                        ArrayList c = t4.c(qq8Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = c.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = c.get(i);
                            i++;
                            sq8 sq8Var = (sq8) obj2;
                            oq8 oq8Var = (oq8) map.get(sq8Var.a);
                            if (oq8Var != null) {
                                oz7Var = new oz7(sq8Var, oq8Var);
                            } else {
                                oz7Var = null;
                            }
                            if (oz7Var != null) {
                                arrayList.add(oz7Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                oz7 oz7Var2 = (oz7) obj3;
                                sq8 sq8Var2 = (sq8) oz7Var2.a;
                                oq8 oq8Var2 = (oq8) oz7Var2.b;
                                boolean a = us5.a(qq8Var.a(), sq8Var2.a);
                                int i3 = sq8Var2.b;
                                if (a) {
                                    if (i3 == oq8Var2.a && us5.a((String) qq8Var.d.getValue(), oq8Var2.b)) {
                                    }
                                } else if (i3 != oq8Var2.a) {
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
                boolean c2 = kmaVar.c(bcaVar);
                if (z) {
                    map = qq8Var.b(h34.a);
                } else if (c2) {
                    map = qq8Var.b(map);
                }
                if (z) {
                    fcaVar = null;
                } else {
                    fcaVar = bcaVar.a;
                }
                if (!d && !z) {
                    if (c2) {
                        return bca.a(bcaVar, null, null, qq8Var.b(map), 3);
                    }
                    return bcaVar;
                }
                fca a2 = kmaVar.b.a(fcaVar);
                lca lcaVar = kmaVar.c;
                cxd.b(uge.a(lcaVar.e), new jca(lcaVar, a2, null));
                qq8Var.f = true;
                return new bca(a2, null, map);
        }
    }
}
