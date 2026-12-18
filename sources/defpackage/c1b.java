package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
public final class c1b extends gyb implements l05 {
    public final byte a;
    public Object b;
    public final e1b c;

    public c1b(e1b e1bVar, v03 v03Var, byte b) {
        super(2, v03Var);
        this.a = b;
        this.c = e1bVar;
    }

    @Override
    public final v03 create(Object obj, v03 v03Var) {
        byte b = this.a;
        e1b e1bVar = this.c;
        switch (b) {
            case 0:
                c1b c1bVar = new c1b(e1bVar, v03Var, (byte) 0);
                c1bVar.b = obj;
                return c1bVar;
            default:
                c1b c1bVar2 = new c1b(e1bVar, v03Var, (byte) 1);
                c1bVar2.b = obj;
                return c1bVar2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        tqa tqaVar = (tqa) obj;
        v03 v03Var = (v03) obj2;
        switch (b) {
            case 0:
                return ((c1b) create(tqaVar, v03Var)).invokeSuspend(fscVar);
            default:
                return ((c1b) create(tqaVar, v03Var)).invokeSuspend(fscVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z;
        xqa xqaVar;
        wc8 wc8Var;
        byte b = this.a;
        e1b e1bVar = this.c;
        switch (b) {
            case 0:
                wjf.b(obj);
                e1bVar.d.getClass();
                return tqa.a((tqa) this.b, null, lac.a(), null, 5);
            default:
                wjf.b(obj);
                tqa tqaVar = (tqa) this.b;
                b49 b49Var = e1bVar.f;
                boolean d = e1bVar.d(tqaVar);
                Map map = tqaVar.c;
                if (map != null) {
                    b49Var.getClass();
                    z = false;
                    if (!b49Var.f) {
                        ArrayList d2 = t4.d(b49Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = d2.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = d2.get(i);
                            i++;
                            c49 c49Var = (c49) obj2;
                            z39 z39Var = (z39) map.get(c49Var.a);
                            if (z39Var != null) {
                                wc8Var = new wc8(c49Var, z39Var);
                            } else {
                                wc8Var = null;
                            }
                            if (wc8Var != null) {
                                arrayList.add(wc8Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                wc8 wc8Var2 = (wc8) obj3;
                                c49 c49Var2 = (c49) wc8Var2.a;
                                z39 z39Var2 = (z39) wc8Var2.b;
                                boolean a = j36.a(b49Var.a(), c49Var2.a);
                                int i3 = c49Var2.b;
                                if (a) {
                                    if (i3 == z39Var2.a && j36.a((String) b49Var.d.getValue(), z39Var2.b)) {
                                    }
                                } else if (i3 != z39Var2.a) {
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
                boolean c = e1bVar.c(tqaVar);
                if (z) {
                    map = b49Var.b(s84.a);
                } else if (c) {
                    map = b49Var.b(map);
                }
                if (z) {
                    xqaVar = null;
                } else {
                    xqaVar = tqaVar.a;
                }
                if (!d && !z) {
                    if (c) {
                        return tqa.a(tqaVar, null, null, b49Var.b(map), 3);
                    }
                    return tqaVar;
                }
                xqa a2 = e1bVar.b.a(xqaVar);
                dra draVar = e1bVar.c;
                lge.b(h1f.a(draVar.e), new bra(draVar, a2, null));
                b49Var.f = true;
                return new tqa(a2, null, map);
        }
    }
}
