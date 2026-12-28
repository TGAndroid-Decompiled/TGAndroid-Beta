package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;
public final class o99 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public o99(xhb xhbVar, tub tubVar, xl7 xl7Var, long j) {
        this.a = (byte) 15;
        this.d = xhbVar;
        this.e = tubVar;
        this.b = xl7Var;
        this.c = j;
    }

    private final void a() {
        String str;
        String str2;
        final zfb zfbVar = (zfb) this.d;
        final wq wqVar = (wq) this.b;
        Runnable runnable = (Runnable) this.e;
        long j = this.c;
        final byte b = 0;
        int i = 0;
        while (!zfbVar.i) {
            try {
                long g = zfbVar.g(j, 0L);
                if (g < 0) {
                    if (wqVar != null) {
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                wq wqVar2 = wqVar;
                                zfb zfbVar2 = zfbVar;
                                switch (b2) {
                                    case 0:
                                        zfbVar2.k(wqVar2.b, (sfb) wqVar2.c, (bl2) wqVar2.d, null);
                                        return;
                                    default:
                                        zfbVar2.k(wqVar2.b, (sfb) wqVar2.c, (bl2) wqVar2.d, null);
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (g == -2) {
                        nm.h3(new oeb(zfbVar, runnable, (byte) 9));
                        return;
                    } else {
                        return;
                    }
                }
                int b2 = zfb.b(g);
                ?? obj = new Object();
                long j2 = b2 * 30000;
                byte b3 = b;
                wq wqVar2 = wqVar;
                obj.b = Math.max(0L, j2 - 3500);
                obj.c = ((b2 + 1) * 30000) + 3500;
                long[] jArr = new long[1];
                jArr[b3] = j2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                float[] d = zfbVar.d(zfbVar.c, obj.b, obj.c, jArr, zfbVar.p);
                obj.a = d;
                obj.d = jArr[b3];
                if (d != null && !zfbVar.i) {
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    String[] strArr = new String[1];
                    boolean[] zArr = new boolean[1];
                    bl2 C = DictationAsr.C(obj.a, strArr, zArr);
                    StringBuilder sb = new StringBuilder();
                    sb.append("Dictation: captions: chunk ");
                    sb.append(b2);
                    sb.append(" heard in ");
                    sb.append(SystemClock.elapsedRealtime() - elapsedRealtime2);
                    sb.append(" ms (decoded in ");
                    sb.append(elapsedRealtime2 - elapsedRealtime);
                    sb.append(" ms): ");
                    if (C != null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(C);
                        if (zArr[b3]) {
                            str2 = "";
                        } else {
                            str2 = ", unsure";
                        }
                        sb2.append(str2);
                        str = sb2.toString();
                    } else {
                        str = strArr[b3];
                        if (str == null) {
                            str = "no verdict";
                        }
                    }
                    sb.append(str);
                    tg4.b(sb.toString());
                    if (C != null) {
                        if (!zArr[b3]) {
                            if (wqVar2 == null) {
                                wqVar = new wq(b2, (sfb) obj, C);
                            } else {
                                wqVar = wqVar2;
                            }
                            i++;
                            if (i >= 3) {
                                nm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b22 = b;
                                        wq wqVar22 = wqVar;
                                        zfb zfbVar2 = zfbVar;
                                        switch (b22) {
                                            case 0:
                                                zfbVar2.k(wqVar22.b, (sfb) wqVar22.c, (bl2) wqVar22.d, null);
                                                return;
                                            default:
                                                zfbVar2.k(wqVar22.b, (sfb) wqVar22.c, (bl2) wqVar22.d, null);
                                                return;
                                        }
                                    }
                                });
                                return;
                            }
                            j = obj.c;
                            b = b3;
                        } else {
                            nm.h3(new dbb(zfbVar, b2, (Object) obj, C, strArr, (byte) 1));
                            return;
                        }
                    } else if (strArr[b3] != null) {
                        nm.h3(new dbb(zfbVar, b2, (Object) obj, C, strArr, (byte) 1));
                        return;
                    } else {
                        wqVar = wqVar2;
                        j = obj.c;
                        b = b3;
                    }
                } else {
                    return;
                }
            } catch (Throwable th) {
                tg4.e("Dictation: captions: can't look for speech", th);
                return;
            }
        }
    }

    private final void b() {
        tte tteVar = (tte) this.d;
        TLObject tLObject = (TLObject) this.b;
        cve cveVar = (cve) this.e;
        tteVar.getClass();
        ArrayList arrayList = new ArrayList();
        Object obj = null;
        Object obj2 = null;
        int i = 0;
        if (tLObject instanceof acd) {
            acd acdVar = (acd) tLObject;
            xo6 xo6Var = new xo6();
            for (int i2 = 0; i2 < acdVar.messages.size(); i2++) {
                xo6Var.k(acdVar.messages.get(i2).id, acdVar.messages.get(i2));
            }
            tteVar.getMessagesController().q4(acdVar.users, false);
            tteVar.getMessagesController().j4(acdVar.chats, false);
            ArrayList<TLRPC.TL_forumTopic> arrayList2 = acdVar.topics;
            long j = this.c;
            tteVar.v(j, arrayList2, xo6Var, false, 2, -1);
            tteVar.getMessagesStorage().H1(tteVar.getConnectionsManager().getCurrentTime(), -j, (List) tteVar.a.f(j), true);
            tteVar.getMessagesStorage().o1(acdVar.messages, false, true, false, 0, false, 0, 0L);
            ArrayList<TLRPC.TL_forumTopic> arrayList3 = acdVar.topics;
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                TLRPC.TL_forumTopic tL_forumTopic = arrayList3.get(i3);
                i3++;
                TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                TLRPC.TL_forumTopic g = tteVar.g(j, tL_forumTopic2.id);
                if (g != null) {
                    tL_forumTopic2 = g;
                }
                arrayList.add(tL_forumTopic2);
            }
            int i4 = acdVar.count;
            if (!acdVar.topics.isEmpty()) {
                TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) h50.g(1, acdVar.topics);
                TLRPC.Message message = (TLRPC.Message) xo6Var.f(tL_forumTopic3.top_message);
                ?? obj3 = new Object();
                if (acdVar.order_by_create_date) {
                    i = tL_forumTopic3.date;
                } else if (message != null) {
                    i = message.date;
                }
                obj3.a = i;
                obj3.b = tL_forumTopic3.top_message;
                obj3.c = tL_forumTopic3.id;
                obj2 = obj3;
            }
            i = i4;
            obj = obj2;
        }
        cveVar.a(arrayList, obj, Integer.valueOf(i));
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o99.run():void");
    }

    public o99(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = obj2;
        this.e = obj3;
    }

    public o99(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = j;
        this.e = obj3;
    }

    public o99(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = j;
    }
}
