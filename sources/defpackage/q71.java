package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.telegram.ui.ProfileActivity;
public final class q71 implements Runnable {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public q71(cw6 cw6Var, ArrayList arrayList, long j, boolean z) {
        this.a = (byte) 3;
        this.d = cw6Var;
        this.e = arrayList;
        this.b = j;
        this.c = z;
    }

    @Override
    public final void run() {
        String str;
        xyb xybVar = null;
        switch (this.a) {
            case 0:
                ((h81) this.d).x0(this.c, this.b, (w71) this.e);
                return;
            case 1:
                l85 l85Var = (l85) this.d;
                long j = this.b;
                boolean z = this.c;
                ol3 ol3Var = (ol3) this.e;
                l85Var.getClass();
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    try {
                        l85Var.f = null;
                    } catch (Exception e) {
                        l85Var.m(e);
                        if (e instanceof j85) {
                            str = e.getMessage();
                        } else {
                            str = "STORAGE_BROKEN";
                        }
                        xybVar = str;
                        for (v75 v75Var : linkedHashMap.values()) {
                            v75Var.close();
                        }
                    }
                    try {
                        synchronized (l85.g) {
                            try {
                                l85Var.c(j);
                                k85 s = l85Var.s();
                                if (s.b != z || ((LinkedHashMap) s.e).isEmpty()) {
                                    if (z && !l85.i(l85Var.a)) {
                                        throw new Exception("AUTH_UNAVAILABLE");
                                    }
                                    if (!((LinkedHashMap) s.e).isEmpty()) {
                                        l85Var.b(j, false);
                                        for (String str2 : ((LinkedHashMap) s.e).keySet()) {
                                            linkedHashMap.put(str2, l85Var.h(s, str2, j));
                                        }
                                    }
                                    s.b = z;
                                    ((LinkedHashMap) s.e).clear();
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        ((LinkedHashMap) s.e).put((String) entry.getKey(), l85Var.j(s, (String) entry.getKey(), (v75) entry.getValue(), arrayList, j));
                                    }
                                    s.c = false;
                                    synchronized (l85.g) {
                                        l85Var.c(j);
                                        l85Var.w(s, linkedHashMap);
                                        l85Var.d(s);
                                    }
                                }
                                for (v75 v75Var2 : linkedHashMap.values()) {
                                    v75Var2.close();
                                }
                                l85Var.e(arrayList);
                                pm.h3(new dd7(l85Var, ol3Var, j, xybVar, (byte) 9));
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
                    for (v75 v75Var3 : linkedHashMap.values()) {
                        v75Var3.close();
                    }
                    l85Var.e(arrayList);
                    throw th3;
                }
                break;
            case 2:
                dc6 dc6Var = (dc6) this.d;
                long j2 = this.b;
                String str3 = (String) this.e;
                boolean z2 = this.c;
                if (dc6Var.x.d) {
                    wb5 wb5Var = dc6Var.x.a;
                    int i = dc6Var.a;
                    rd5 rd5Var = wb5Var.a;
                    if (i == 0) {
                        bnc bncVar = rd5Var.t2;
                        if (bncVar != null) {
                            rd5Var.j3.a(rd5Var.m1.a, z77.G1(bncVar), j2, str3, z2);
                            return;
                        }
                        return;
                    }
                    ed2 ed2Var = rd5Var.S2;
                    if (ed2Var != null) {
                        xybVar = (xyb) ed2Var.p.get(i);
                    }
                    if (xybVar != null) {
                        rd5Var.j3.a(rd5Var.m1.a, z77.G1(xybVar.peer), j2, str3, z2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                cw6 cw6Var = (cw6) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                long j3 = this.b;
                boolean z3 = this.c;
                if (arrayList2 != null && j3 != 0) {
                    cw6Var.t0[z3 ? 1 : 0] = j3;
                }
                cw6Var.A0[z3 ? 1 : 0] = false;
                cw6Var.O0(z3, false);
                return;
            case 4:
                cw6 cw6Var2 = (cw6) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.c;
                long j4 = this.b;
                if (tLObject instanceof zmd) {
                    zmd zmdVar = (zmd) tLObject;
                    cw6Var2.w1(z4, zmdVar.sets, zmdVar.unread, zmdVar.premium, false, (int) (System.currentTimeMillis() / 1000), zmdVar.hash);
                    return;
                } else if (tLObject instanceof and) {
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    pm.h3(new st6(cw6Var2, z4, currentTimeMillis, (byte) 1));
                    cw6Var2.L1(z4, null, null, currentTimeMillis, j4, false);
                    return;
                } else {
                    cw6Var2.w1(z4, null, null, false, false, (int) (System.currentTimeMillis() / 1000), j4);
                    return;
                }
            case 5:
                gg7 gg7Var = (gg7) this.d;
                long j5 = this.b;
                boolean z5 = this.c;
                gg7Var.v1.k(j5, (bm6) this.e);
                if (z5) {
                    gg7Var.w1.delete(j5);
                    gg7Var.d3(j5, false);
                    gg7Var.getNotificationCenter().k(112, Long.valueOf(j5));
                    return;
                }
                return;
            case 6:
                gg7 gg7Var2 = (gg7) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                boolean z6 = this.c;
                long j6 = this.b;
                if (tLObject2 instanceof vld) {
                    ArrayList<iqb> arrayList3 = ((vld) tLObject2).chats;
                    gg7Var2.h4(arrayList3, false);
                    hf7 hf7Var = new hf7();
                    hf7Var.a = z6;
                    hf7Var.b.addAll(arrayList3);
                    if (tLObject2 instanceof xld) {
                        hf7Var.c = Math.max(0, ((xld) tLObject2).count - arrayList3.size());
                    } else if (!gg7Var2.getUserConfig().p()) {
                        boolean z7 = n21.a;
                    }
                    gg7Var2.W4.put(Long.valueOf(j6), hf7Var);
                    gg7Var2.getNotificationCenter().k(208, Long.valueOf(j6));
                    return;
                } else if (tLObject2 instanceof lud) {
                    ArrayList<s8d> arrayList4 = ((lud) tLObject2).users;
                    gg7Var2.o4(arrayList4, false);
                    hf7 hf7Var2 = new hf7();
                    hf7Var2.a = z6;
                    hf7Var2.b.addAll(arrayList4);
                    if (tLObject2 instanceof nud) {
                        hf7Var2.c = Math.max(0, ((nud) tLObject2).count - arrayList4.size());
                    } else if (!gg7Var2.getUserConfig().p()) {
                        boolean z8 = n21.a;
                    }
                    gg7Var2.W4.put(Long.valueOf(j6), hf7Var2);
                    gg7Var2.getNotificationCenter().k(208, Long.valueOf(j6));
                    return;
                } else {
                    return;
                }
            case 7:
                gg7 gg7Var3 = (gg7) this.d;
                boolean z9 = this.c;
                long j7 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                if (z9) {
                    gg7Var3.getNotificationCenter().k(2, 64);
                }
                gg7Var3.E5(0, j7, arrayList5);
                gg7Var3.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                ((wi7) this.d).getMessagesController().Q4(null, (vue) this.e, this.c, this.b);
                return;
            case 9:
                long j8 = this.b;
                ArrayList arrayList6 = (ArrayList) this.e;
                boolean z10 = this.c;
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) this.d).getMessagesController().S1().r0(j8, arrayList6, z10, null);
                return;
            case 10:
                ecf ecfVar = (ecf) this.d;
                long j9 = this.b;
                z77 z77Var = (z77) this.e;
                boolean z11 = this.c;
                if (ecfVar.F(j9) && LocalTranslate.g()) {
                    ecfVar.O(z77Var, ecfVar.o(j9), z11);
                    return;
                }
                return;
            default:
                ((VideoPlayerHolderBase) this.d).lambda$seekTo$12(this.b, this.c, (Runnable) this.e);
                return;
        }
    }

    public q71(jh0 jh0Var, Object obj, boolean z, long j, byte b) {
        this.a = b;
        this.d = jh0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
    }

    public q71(byte b, long j, ss7 ss7Var, Object obj, boolean z) {
        this.a = b;
        this.d = ss7Var;
        this.c = z;
        this.b = j;
        this.e = obj;
    }

    public q71(Object obj, long j, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = z;
    }

    public q71(Object obj, long j, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
        this.e = obj2;
    }
}
