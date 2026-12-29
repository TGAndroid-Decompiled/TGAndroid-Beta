package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;
public final class hb9 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public hb9(sjb sjbVar, bxb bxbVar, cn7 cn7Var, long j) {
        this.a = (byte) 15;
        this.d = sjbVar;
        this.e = bxbVar;
        this.b = cn7Var;
        this.c = j;
    }

    private final void a() {
        String str;
        String str2;
        final uhb uhbVar = (uhb) this.d;
        final wq wqVar = (wq) this.b;
        Runnable runnable = (Runnable) this.e;
        long j = this.c;
        final byte b = 0;
        int i = 0;
        while (!uhbVar.i) {
            try {
                long i2 = uhbVar.i(j, 0L);
                if (i2 < 0) {
                    if (wqVar != null) {
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                wq wqVar2 = wqVar;
                                uhb uhbVar2 = uhbVar;
                                switch (b2) {
                                    case 0:
                                        uhbVar2.m(wqVar2.b, (mhb) wqVar2.c, (cl2) wqVar2.d, null);
                                        return;
                                    default:
                                        uhbVar2.m(wqVar2.b, (mhb) wqVar2.c, (cl2) wqVar2.d, null);
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (i2 == -2) {
                        nm.h3(new ufb(uhbVar, runnable, (byte) 14));
                        return;
                    } else {
                        return;
                    }
                }
                int c = uhb.c(i2);
                ?? obj = new Object();
                long j2 = c * 30000;
                byte b2 = b;
                wq wqVar2 = wqVar;
                obj.b = Math.max(0L, j2 - 3500);
                obj.c = ((c + 1) * 30000) + 3500;
                long[] jArr = new long[1];
                jArr[b2] = j2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                float[] e = uhbVar.e(uhbVar.c, obj.b, obj.c, jArr, uhbVar.p);
                obj.a = e;
                obj.d = jArr[b2];
                if (e != null && !uhbVar.i) {
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    String[] strArr = new String[1];
                    boolean[] zArr = new boolean[1];
                    cl2 C = DictationAsr.C(obj.a, strArr, zArr);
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
                    ug4.b(sb.toString());
                    if (C != null) {
                        if (!zArr[b2]) {
                            if (wqVar2 == null) {
                                wqVar = new wq(c, (mhb) obj, C);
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
                                        uhb uhbVar2 = uhbVar;
                                        switch (b22) {
                                            case 0:
                                                uhbVar2.m(wqVar22.b, (mhb) wqVar22.c, (cl2) wqVar22.d, null);
                                                return;
                                            default:
                                                uhbVar2.m(wqVar22.b, (mhb) wqVar22.c, (cl2) wqVar22.d, null);
                                                return;
                                        }
                                    }
                                });
                                return;
                            }
                            j = obj.c;
                            b = b2;
                        } else {
                            nm.h3(new wcb(uhbVar, c, (Object) obj, C, strArr, (byte) 1));
                            return;
                        }
                    } else if (strArr[b2] != null) {
                        nm.h3(new wcb(uhbVar, c, (Object) obj, C, strArr, (byte) 1));
                        return;
                    } else {
                        wqVar = wqVar2;
                        j = obj.c;
                        b = b2;
                    }
                } else {
                    return;
                }
            } catch (Throwable th) {
                ug4.e("Dictation: captions: can't look for speech", th);
                return;
            }
        }
    }

    private final void b() {
        wwe wweVar = (wwe) this.d;
        TLObject tLObject = (TLObject) this.b;
        gye gyeVar = (gye) this.e;
        wweVar.getClass();
        ArrayList arrayList = new ArrayList();
        Object obj = null;
        Object obj2 = null;
        int i = 0;
        if (tLObject instanceof ued) {
            ued uedVar = (ued) tLObject;
            sp6 sp6Var = new sp6();
            for (int i2 = 0; i2 < uedVar.messages.size(); i2++) {
                sp6Var.k(uedVar.messages.get(i2).id, uedVar.messages.get(i2));
            }
            wweVar.getMessagesController().o4(uedVar.users, false);
            wweVar.getMessagesController().h4(uedVar.chats, false);
            ArrayList<TLRPC.TL_forumTopic> arrayList2 = uedVar.topics;
            long j = this.c;
            wweVar.v(j, arrayList2, sp6Var, false, 2, -1);
            wweVar.getMessagesStorage().I1(wweVar.getConnectionsManager().getCurrentTime(), -j, (List) wweVar.a.f(j), true);
            wweVar.getMessagesStorage().p1(uedVar.messages, false, true, false, 0, false, 0, 0L);
            ArrayList<TLRPC.TL_forumTopic> arrayList3 = uedVar.topics;
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                TLRPC.TL_forumTopic tL_forumTopic = arrayList3.get(i3);
                i3++;
                TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                TLRPC.TL_forumTopic g = wweVar.g(j, tL_forumTopic2.id);
                if (g != null) {
                    tL_forumTopic2 = g;
                }
                arrayList.add(tL_forumTopic2);
            }
            int i4 = uedVar.count;
            if (!uedVar.topics.isEmpty()) {
                TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) h50.g(1, uedVar.topics);
                TLRPC.Message message = (TLRPC.Message) sp6Var.f(tL_forumTopic3.top_message);
                ?? obj3 = new Object();
                if (uedVar.order_by_create_date) {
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
        gyeVar.a(arrayList, obj, Integer.valueOf(i));
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb9.run():void");
    }

    public hb9(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = obj2;
        this.e = obj3;
    }

    public hb9(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = j;
        this.e = obj3;
    }

    public hb9(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = j;
    }
}
