package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ProfileActivity;
public final class b81 implements Runnable {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public b81(sy6 sy6Var, ArrayList arrayList, long j, boolean z) {
        this.a = (byte) 3;
        this.d = sy6Var;
        this.e = arrayList;
        this.b = j;
        this.c = z;
    }

    @Override
    public final void run() {
        String str;
        d1c d1cVar = null;
        switch (this.a) {
            case 0:
                ((s81) this.d).y0(this.c, this.b, (h81) this.e);
                return;
            case 1:
                db5 db5Var = (db5) this.d;
                long j = this.b;
                boolean z = this.c;
                en3 en3Var = (en3) this.e;
                db5Var.getClass();
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    try {
                        db5Var.f = null;
                    } catch (Exception e) {
                        db5Var.m(e);
                        if (e instanceof bb5) {
                            str = e.getMessage();
                        } else {
                            str = "STORAGE_BROKEN";
                        }
                        d1cVar = str;
                        for (oa5 oa5Var : linkedHashMap.values()) {
                            oa5Var.close();
                        }
                    }
                    try {
                        synchronized (db5.g) {
                            try {
                                db5Var.c(j);
                                cb5 s = db5Var.s();
                                if (s.b != z || ((LinkedHashMap) s.e).isEmpty()) {
                                    if (z && !db5.i(db5Var.a)) {
                                        throw new Exception("AUTH_UNAVAILABLE");
                                    }
                                    if (!((LinkedHashMap) s.e).isEmpty()) {
                                        db5Var.b(j, false);
                                        for (String str2 : ((LinkedHashMap) s.e).keySet()) {
                                            linkedHashMap.put(str2, db5Var.h(s, str2, j));
                                        }
                                    }
                                    s.b = z;
                                    ((LinkedHashMap) s.e).clear();
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        ((LinkedHashMap) s.e).put((String) entry.getKey(), db5Var.j(s, (String) entry.getKey(), (oa5) entry.getValue(), arrayList, j));
                                    }
                                    s.c = false;
                                    synchronized (db5.g) {
                                        db5Var.c(j);
                                        db5Var.w(s, linkedHashMap);
                                        db5Var.d(s);
                                    }
                                }
                                for (oa5 oa5Var2 : linkedHashMap.values()) {
                                    oa5Var2.close();
                                }
                                db5Var.e(arrayList);
                                nm.h3(new kg7(db5Var, en3Var, j, d1cVar, (byte) 9));
                                return;
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    for (oa5 oa5Var3 : linkedHashMap.values()) {
                        oa5Var3.close();
                    }
                    db5Var.e(arrayList);
                    throw th3;
                }
                break;
            case 2:
                nf6 nf6Var = (nf6) this.d;
                long j2 = this.b;
                String str3 = (String) this.e;
                boolean z2 = this.c;
                if (nf6Var.x.d) {
                    oe5 oe5Var = nf6Var.x.a;
                    int i = nf6Var.a;
                    mg5 mg5Var = oe5Var.a;
                    if (i == 0) {
                        cic cicVar = mg5Var.t2;
                        if (cicVar != null) {
                            mg5Var.j3.a(mg5Var.m1.a, xa7.G1(cicVar), j2, str3, z2);
                            return;
                        }
                        return;
                    }
                    ne2 ne2Var = mg5Var.S2;
                    if (ne2Var != null) {
                        d1cVar = (d1c) ne2Var.p.get(i);
                    }
                    if (d1cVar != null) {
                        mg5Var.j3.a(mg5Var.m1.a, xa7.G1(d1cVar.peer), j2, str3, z2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                sy6 sy6Var = (sy6) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                long j3 = this.b;
                boolean z3 = this.c;
                if (arrayList2 != null && j3 != 0) {
                    sy6Var.t0[z3 ? 1 : 0] = j3;
                }
                sy6Var.A0[z3 ? 1 : 0] = false;
                sy6Var.O0(z3, false);
                return;
            case 4:
                sy6 sy6Var2 = (sy6) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.c;
                long j4 = this.b;
                if (tLObject instanceof ybd) {
                    ybd ybdVar = (ybd) tLObject;
                    sy6Var2.w1(z4, ybdVar.sets, ybdVar.unread, ybdVar.premium, false, (int) (System.currentTimeMillis() / 1000), ybdVar.hash);
                    return;
                } else if (tLObject instanceof zbd) {
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    nm.h3(new iw6(sy6Var2, z4, currentTimeMillis, (byte) 1));
                    sy6Var2.L1(z4, null, null, currentTimeMillis, j4, false);
                    return;
                } else {
                    sy6Var2.w1(z4, null, null, false, false, (int) (System.currentTimeMillis() / 1000), j4);
                    return;
                }
            case 5:
                gj7 gj7Var = (gj7) this.d;
                long j5 = this.b;
                boolean z5 = this.c;
                gj7Var.v1.k(j5, (xo6) this.e);
                if (z5) {
                    gj7Var.w1.delete(j5);
                    gj7Var.f3(j5, false);
                    gj7Var.getNotificationCenter().k(112, Long.valueOf(j5));
                    return;
                }
                return;
            case 6:
                gj7 gj7Var2 = (gj7) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                boolean z6 = this.c;
                long j6 = this.b;
                if (tLObject2 instanceof uad) {
                    ArrayList<tub> arrayList3 = ((uad) tLObject2).chats;
                    gj7Var2.j4(arrayList3, false);
                    ii7 ii7Var = new ii7();
                    ii7Var.a = z6;
                    ii7Var.b.addAll(arrayList3);
                    if (tLObject2 instanceof wad) {
                        ii7Var.c = Math.max(0, ((wad) tLObject2).count - arrayList3.size());
                    } else if (!gj7Var2.getUserConfig().p()) {
                        boolean z7 = y21.a;
                    }
                    gj7Var2.W4.put(Long.valueOf(j6), ii7Var);
                    gj7Var2.getNotificationCenter().k(208, Long.valueOf(j6));
                    return;
                } else if (tLObject2 instanceof wid) {
                    ArrayList<qzc> arrayList4 = ((wid) tLObject2).users;
                    gj7Var2.q4(arrayList4, false);
                    ii7 ii7Var2 = new ii7();
                    ii7Var2.a = z6;
                    ii7Var2.b.addAll(arrayList4);
                    if (tLObject2 instanceof yid) {
                        ii7Var2.c = Math.max(0, ((yid) tLObject2).count - arrayList4.size());
                    } else if (!gj7Var2.getUserConfig().p()) {
                        boolean z8 = y21.a;
                    }
                    gj7Var2.W4.put(Long.valueOf(j6), ii7Var2);
                    gj7Var2.getNotificationCenter().k(208, Long.valueOf(j6));
                    return;
                } else {
                    return;
                }
            case 7:
                gj7 gj7Var3 = (gj7) this.d;
                boolean z9 = this.c;
                long j7 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                if (z9) {
                    gj7Var3.getNotificationCenter().k(2, 64);
                }
                gj7Var3.G5(0, j7, arrayList5);
                gj7Var3.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                ((xl7) this.d).getMessagesController().S4(null, (vie) this.e, this.c, this.b);
                return;
            case 9:
                long j8 = this.b;
                ArrayList arrayList6 = (ArrayList) this.e;
                boolean z10 = this.c;
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) this.d).getMessagesController().S1().r0(j8, arrayList6, z10, null);
                return;
            default:
                ((VideoPlayerHolderBase) this.d).lambda$seekTo$12(this.b, this.c, (Runnable) this.e);
                return;
        }
    }

    public b81(ph0 ph0Var, Object obj, boolean z, long j, byte b) {
        this.a = b;
        this.d = ph0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
    }

    public b81(byte b, long j, uv7 uv7Var, Object obj, boolean z) {
        this.a = b;
        this.d = uv7Var;
        this.c = z;
        this.b = j;
        this.e = obj;
    }

    public b81(Object obj, long j, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = z;
    }

    public b81(Object obj, long j, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
        this.e = obj2;
    }
}
