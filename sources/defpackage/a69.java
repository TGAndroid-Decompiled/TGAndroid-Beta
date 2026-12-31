package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Dictation.DictationAsr;
public final class a69 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public a69(ncb ncbVar, iqb iqbVar, wi7 wi7Var, long j) {
        this.a = (byte) 15;
        this.d = ncbVar;
        this.e = iqbVar;
        this.b = wi7Var;
        this.c = j;
    }

    private final void a() {
        String str;
        String str2;
        final qab qabVar = (qab) this.d;
        final yq yqVar = (yq) this.b;
        Runnable runnable = (Runnable) this.e;
        long j = this.c;
        final byte b = 0;
        int i = 0;
        while (!qabVar.i) {
            try {
                long i2 = qabVar.i(j, 0L);
                if (i2 < 0) {
                    if (yqVar != null) {
                        pm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                yq yqVar2 = yqVar;
                                qab qabVar2 = qabVar;
                                switch (b2) {
                                    case 0:
                                        qabVar2.m(yqVar2.b, (iab) yqVar2.c, (oh2) yqVar2.d, null);
                                        return;
                                    default:
                                        qabVar2.m(yqVar2.b, (iab) yqVar2.c, (oh2) yqVar2.d, null);
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (i2 == -2) {
                        pm.h3(new q8b(qabVar, runnable, (byte) 14));
                        return;
                    } else {
                        return;
                    }
                }
                int c = qab.c(i2);
                ?? obj = new Object();
                long j2 = c * 30000;
                byte b2 = b;
                yq yqVar2 = yqVar;
                obj.b = Math.max(0L, j2 - 3500);
                obj.c = ((c + 1) * 30000) + 3500;
                long[] jArr = new long[1];
                jArr[b2] = j2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                float[] e = qabVar.e(qabVar.c, obj.b, obj.c, jArr, qabVar.p);
                obj.a = e;
                obj.d = jArr[b2];
                if (e != null && !qabVar.i) {
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    String[] strArr = new String[1];
                    boolean[] zArr = new boolean[1];
                    oh2 C = DictationAsr.C(obj.a, strArr, zArr);
                    StringBuilder sb = new StringBuilder();
                    sb.append("Dictation: captions: chunk ");
                    sb.append(c);
                    sb.append(" heard in ");
                    sb.append(SystemClock.elapsedRealtime() - elapsedRealtime2);
                    sb.append(" ms (decoded in ");
                    sb.append(elapsedRealtime2 - elapsedRealtime);
                    sb.append(" ms): ");
                    if (C != null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(C);
                        if (zArr[b2]) {
                            str2 = "";
                        } else {
                            str2 = ", unsure";
                        }
                        sb2.append(str2);
                        str = sb2.toString();
                    } else {
                        str = strArr[b2];
                        if (str == null) {
                            str = "no verdict";
                        }
                    }
                    sb.append(str);
                    qe4.b(sb.toString());
                    if (C != null) {
                        if (!zArr[b2]) {
                            if (yqVar2 == null) {
                                yqVar = new yq(c, (iab) obj, C);
                            } else {
                                yqVar = yqVar2;
                            }
                            i++;
                            if (i >= 3) {
                                pm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b22 = b;
                                        yq yqVar22 = yqVar;
                                        qab qabVar2 = qabVar;
                                        switch (b22) {
                                            case 0:
                                                qabVar2.m(yqVar22.b, (iab) yqVar22.c, (oh2) yqVar22.d, null);
                                                return;
                                            default:
                                                qabVar2.m(yqVar22.b, (iab) yqVar22.c, (oh2) yqVar22.d, null);
                                                return;
                                        }
                                    }
                                });
                                return;
                            }
                            j = obj.c;
                            b = b2;
                        } else {
                            pm.h3(new v5b(qabVar, c, (Object) obj, C, strArr, (byte) 1));
                            return;
                        }
                    } else if (strArr[b2] != null) {
                        pm.h3(new v5b(qabVar, c, (Object) obj, C, strArr, (byte) 1));
                        return;
                    } else {
                        yqVar = yqVar2;
                        j = obj.c;
                        b = b2;
                    }
                } else {
                    return;
                }
            } catch (Throwable th) {
                qe4.e("Dictation: captions: can't look for speech", th);
                return;
            }
        }
    }

    private final void b() {
        r5f r5fVar = (r5f) this.d;
        TLObject tLObject = (TLObject) this.b;
        r6f r6fVar = (r6f) this.e;
        r5fVar.getClass();
        ArrayList arrayList = new ArrayList();
        Object obj = null;
        Object obj2 = null;
        int i = 0;
        if (tLObject instanceof bnd) {
            bnd bndVar = (bnd) tLObject;
            bm6 bm6Var = new bm6();
            for (int i2 = 0; i2 < bndVar.messages.size(); i2++) {
                bm6Var.k(bndVar.messages.get(i2).id, bndVar.messages.get(i2));
            }
            r5fVar.getMessagesController().o4(bndVar.users, false);
            r5fVar.getMessagesController().h4(bndVar.chats, false);
            ArrayList<fyb> arrayList2 = bndVar.topics;
            long j = this.c;
            r5fVar.v(j, arrayList2, bm6Var, false, 2, -1);
            r5fVar.getMessagesStorage().I1(r5fVar.getConnectionsManager().getCurrentTime(), -j, (List) r5fVar.a.f(j), true);
            r5fVar.getMessagesStorage().p1(bndVar.messages, false, true, false, 0, false, 0, 0L);
            ArrayList<fyb> arrayList3 = bndVar.topics;
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                fyb fybVar = arrayList3.get(i3);
                i3++;
                fyb fybVar2 = fybVar;
                fyb g = r5fVar.g(j, fybVar2.id);
                if (g != null) {
                    fybVar2 = g;
                }
                arrayList.add(fybVar2);
            }
            int i4 = bndVar.count;
            if (!bndVar.topics.isEmpty()) {
                fyb fybVar3 = (fyb) c50.g(1, bndVar.topics);
                fac facVar = (fac) bm6Var.f(fybVar3.top_message);
                ?? obj3 = new Object();
                if (bndVar.order_by_create_date) {
                    i = fybVar3.date;
                } else if (facVar != null) {
                    i = facVar.date;
                }
                obj3.a = i;
                obj3.b = fybVar3.top_message;
                obj3.c = fybVar3.id;
                obj2 = obj3;
            }
            i = i4;
            obj = obj2;
        }
        r6fVar.a(arrayList, obj, Integer.valueOf(i));
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a69.run():void");
    }

    public a69(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = obj2;
        this.e = obj3;
    }

    public a69(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = j;
        this.e = obj3;
    }

    public a69(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = j;
    }
}
