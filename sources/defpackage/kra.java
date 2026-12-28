package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
public final class kra extends dob implements kx4 {
    public final byte a;
    public Object b;
    public final mra c;

    public kra(mra mraVar, uy2 uy2Var, byte b) {
        super(2, uy2Var);
        this.a = b;
        this.c = mraVar;
    }

    @Override
    public final uy2 create(Object obj, uy2 uy2Var) {
        byte b = this.a;
        mra mraVar = this.c;
        switch (b) {
            case 0:
                kra kraVar = new kra(mraVar, uy2Var, (byte) 0);
                kraVar.b = obj;
                return kraVar;
            default:
                kra kraVar2 = new kra(mraVar, uy2Var, (byte) 1);
                kraVar2.b = obj;
                return kraVar2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        uha uhaVar = (uha) obj;
        uy2 uy2Var = (uy2) obj2;
        switch (b) {
            case 0:
                return ((kra) create(uhaVar, uy2Var)).invokeSuspend(j4fVar);
            default:
                return ((kra) create(uhaVar, uy2Var)).invokeSuspend(j4fVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z;
        yha yhaVar;
        m68 m68Var;
        byte b = this.a;
        mra mraVar = this.c;
        switch (b) {
            case 0:
                gwh.b(obj);
                mraVar.d.getClass();
                return uha.a((uha) this.b, null, tme.a(), null, 5);
            default:
                gwh.b(obj);
                uha uhaVar = (uha) this.b;
                ww8 ww8Var = mraVar.f;
                boolean d = mraVar.d(uhaVar);
                Map map = uhaVar.c;
                if (map != null) {
                    ww8Var.getClass();
                    z = false;
                    if (!ww8Var.f) {
                        ArrayList d2 = t4.d(ww8Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = d2.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = d2.get(i);
                            i++;
                            yw8 yw8Var = (yw8) obj2;
                            uw8 uw8Var = (uw8) map.get(yw8Var.a);
                            if (uw8Var != null) {
                                m68Var = new m68(yw8Var, uw8Var);
                            } else {
                                m68Var = null;
                            }
                            if (m68Var != null) {
                                arrayList.add(m68Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                m68 m68Var2 = (m68) obj3;
                                yw8 yw8Var2 = (yw8) m68Var2.a;
                                uw8 uw8Var2 = (uw8) m68Var2.b;
                                boolean a = uy5.a(ww8Var.a(), yw8Var2.a);
                                int i3 = yw8Var2.b;
                                if (a) {
                                    if (i3 == uw8Var2.a && uy5.a((String) ww8Var.d.getValue(), uw8Var2.b)) {
                                    }
                                } else if (i3 != uw8Var2.a) {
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
                boolean c = mraVar.c(uhaVar);
                if (z) {
                    map = ww8Var.b(d64.a);
                } else if (c) {
                    map = ww8Var.b(map);
                }
                if (z) {
                    yhaVar = null;
                } else {
                    yhaVar = uhaVar.a;
                }
                if (!d && !z) {
                    if (c) {
                        return uha.a(uhaVar, null, null, ww8Var.b(map), 3);
                    }
                    return uhaVar;
                }
                yha a2 = mraVar.b.a(yhaVar);
                eia eiaVar = mraVar.c;
                atg.b(bfh.a(eiaVar.e), new cia(eiaVar, a2, null));
                ww8Var.f = true;
                return new uha(a2, null, map);
        }
    }
}
