package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
public final class voa extends alb implements hu4 {
    public final byte a;
    public Object b;
    public final xoa c;

    public voa(xoa xoaVar, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.c = xoaVar;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        xoa xoaVar = this.c;
        switch (b) {
            case 0:
                voa voaVar = new voa(xoaVar, dy2Var, (byte) 0);
                voaVar.b = obj;
                return voaVar;
            default:
                voa voaVar2 = new voa(xoaVar, dy2Var, (byte) 1);
                voaVar2.b = obj;
                return voaVar2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        jec jecVar = jec.a;
        lea leaVar = (lea) obj;
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
            case 0:
                return ((voa) create(leaVar, dy2Var)).invokeSuspend(jecVar);
            default:
                return ((voa) create(leaVar, dy2Var)).invokeSuspend(jecVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z;
        pea peaVar;
        z18 z18Var;
        byte b = this.a;
        xoa xoaVar = this.c;
        switch (b) {
            case 0:
                l3f.b(obj);
                xoaVar.d.getClass();
                return lea.a((lea) this.b, null, uwb.a(), null, 5);
            default:
                l3f.b(obj);
                lea leaVar = (lea) this.b;
                ct8 ct8Var = xoaVar.f;
                boolean d = xoaVar.d(leaVar);
                Map map = leaVar.c;
                if (map != null) {
                    ct8Var.getClass();
                    z = false;
                    if (!ct8Var.f) {
                        ArrayList c = t4.c(ct8Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = c.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = c.get(i);
                            i++;
                            et8 et8Var = (et8) obj2;
                            at8 at8Var = (at8) map.get(et8Var.a);
                            if (at8Var != null) {
                                z18Var = new z18(et8Var, at8Var);
                            } else {
                                z18Var = null;
                            }
                            if (z18Var != null) {
                                arrayList.add(z18Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                z18 z18Var2 = (z18) obj3;
                                et8 et8Var2 = (et8) z18Var2.a;
                                at8 at8Var2 = (at8) z18Var2.b;
                                boolean a = vu5.a(ct8Var.a(), et8Var2.a);
                                int i3 = et8Var2.b;
                                if (a) {
                                    if (i3 == at8Var2.a && vu5.a((String) ct8Var.d.getValue(), at8Var2.b)) {
                                    }
                                } else if (i3 != at8Var2.a) {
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
                boolean c2 = xoaVar.c(leaVar);
                if (z) {
                    map = ct8Var.b(h44.a);
                } else if (c2) {
                    map = ct8Var.b(map);
                }
                if (z) {
                    peaVar = null;
                } else {
                    peaVar = leaVar.a;
                }
                if (!d && !z) {
                    if (c2) {
                        return lea.a(leaVar, null, null, ct8Var.b(map), 3);
                    }
                    return leaVar;
                }
                pea a2 = xoaVar.b.a(peaVar);
                vea veaVar = xoaVar.c;
                j0e.b(ike.a(veaVar.e), new tea(veaVar, a2, null));
                ct8Var.f = true;
                return new lea(a2, null, map);
        }
    }
}
