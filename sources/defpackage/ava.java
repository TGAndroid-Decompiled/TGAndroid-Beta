package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
public final class ava extends lsb implements ow4 {
    public final byte a;
    public Object b;
    public final cva c;

    public ava(cva cvaVar, nz2 nz2Var, byte b) {
        super(2, nz2Var);
        this.a = b;
        this.c = cvaVar;
    }

    @Override
    public final nz2 create(Object obj, nz2 nz2Var) {
        byte b = this.a;
        cva cvaVar = this.c;
        switch (b) {
            case 0:
                ava avaVar = new ava(cvaVar, nz2Var, (byte) 0);
                avaVar.b = obj;
                return avaVar;
            default:
                ava avaVar2 = new ava(cvaVar, nz2Var, (byte) 1);
                avaVar2.b = obj;
                return avaVar2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        emc emcVar = emc.a;
        ska skaVar = (ska) obj;
        nz2 nz2Var = (nz2) obj2;
        switch (b) {
            case 0:
                return ((ava) create(skaVar, nz2Var)).invokeSuspend(emcVar);
            default:
                return ((ava) create(skaVar, nz2Var)).invokeSuspend(emcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z;
        wka wkaVar;
        z78 z78Var;
        byte b = this.a;
        cva cvaVar = this.c;
        switch (b) {
            case 0:
                icf.b(obj);
                cvaVar.d.getClass();
                return ska.a((ska) this.b, null, q4c.a(), null, 5);
            default:
                icf.b(obj);
                ska skaVar = (ska) this.b;
                xy8 xy8Var = cvaVar.f;
                boolean d = cvaVar.d(skaVar);
                Map map = skaVar.c;
                if (map != null) {
                    xy8Var.getClass();
                    z = false;
                    if (!xy8Var.f) {
                        ArrayList c = t4.c(xy8Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = c.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = c.get(i);
                            i++;
                            zy8 zy8Var = (zy8) obj2;
                            vy8 vy8Var = (vy8) map.get(zy8Var.a);
                            if (vy8Var != null) {
                                z78Var = new z78(zy8Var, vy8Var);
                            } else {
                                z78Var = null;
                            }
                            if (z78Var != null) {
                                arrayList.add(z78Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                z78 z78Var2 = (z78) obj3;
                                zy8 zy8Var2 = (zy8) z78Var2.a;
                                vy8 vy8Var2 = (vy8) z78Var2.b;
                                boolean a = ry5.a(xy8Var.a(), zy8Var2.a);
                                int i3 = zy8Var2.b;
                                if (a) {
                                    if (i3 == vy8Var2.a && ry5.a((String) xy8Var.d.getValue(), vy8Var2.b)) {
                                    }
                                } else if (i3 != vy8Var2.a) {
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
                boolean c2 = cvaVar.c(skaVar);
                if (z) {
                    map = xy8Var.b(x54.a);
                } else if (c2) {
                    map = xy8Var.b(map);
                }
                if (z) {
                    wkaVar = null;
                } else {
                    wkaVar = skaVar.a;
                }
                if (!d && !z) {
                    if (c2) {
                        return ska.a(skaVar, null, null, xy8Var.b(map), 3);
                    }
                    return skaVar;
                }
                wka a2 = cvaVar.b.a(wkaVar);
                cla claVar = cvaVar.c;
                y8e.b(use.a(claVar.e), new ala(claVar, a2, null));
                xy8Var.f = true;
                return new ska(a2, null, map);
        }
    }
}
