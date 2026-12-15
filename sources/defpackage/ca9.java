package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;
public final class ca9 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public ca9(vjb vjbVar, TLRPC.Chat chat, am7 am7Var, long j) {
        this.a = (byte) 15;
        this.d = vjbVar;
        this.e = chat;
        this.b = am7Var;
        this.c = j;
    }

    private final void a() {
        String str;
        String str2;
        final vhb vhbVar = (vhb) this.d;
        final kq kqVar = (kq) this.b;
        Runnable runnable = (Runnable) this.e;
        long j = this.c;
        final byte b = 0;
        int i = 0;
        while (!vhbVar.h) {
            try {
                long h = vhbVar.h(j, 0L);
                if (h < 0) {
                    if (kqVar != null) {
                        bm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                kq kqVar2 = kqVar;
                                vhb vhbVar2 = vhbVar;
                                switch (b2) {
                                    case 0:
                                        vhbVar2.j(kqVar2.b, (nhb) kqVar2.c, (lp3) kqVar2.d, null);
                                        return;
                                    default:
                                        vhbVar2.j(kqVar2.b, (nhb) kqVar2.c, (lp3) kqVar2.d, null);
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (h == -2) {
                        bm.f3(new teb(vhbVar, runnable, (byte) 19));
                        return;
                    } else {
                        return;
                    }
                }
                int b2 = vhb.b(h);
                ?? obj = new Object();
                long j2 = b2 * 30000;
                byte b3 = b;
                kq kqVar2 = kqVar;
                obj.b = Math.max(0L, j2 - 3500);
                obj.c = ((b2 + 1) * 30000) + 3500;
                long[] jArr = new long[1];
                jArr[b3] = j2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                float[] e = vhbVar.e(vhbVar.c, obj.b, obj.c, jArr, vhbVar.o);
                obj.a = e;
                obj.d = jArr[b3];
                if (e != null && !vhbVar.h) {
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    String[] strArr = new String[1];
                    boolean[] zArr = new boolean[1];
                    lp3 t = DictationAsr.t(obj.a, strArr, zArr);
                    StringBuilder sb = new StringBuilder();
                    sb.append("Dictation: captions: chunk ");
                    sb.append(b2);
                    sb.append(" heard in ");
                    sb.append(SystemClock.elapsedRealtime() - elapsedRealtime2);
                    sb.append(" ms (decoded in ");
                    sb.append(elapsedRealtime2 - elapsedRealtime);
                    sb.append(" ms): ");
                    if (t != null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(t);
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
                    cg4.b(sb.toString());
                    if (t != null) {
                        if (!zArr[b3]) {
                            if (kqVar2 == null) {
                                kqVar = new kq(b2, (nhb) obj, t);
                            } else {
                                kqVar = kqVar2;
                            }
                            i++;
                            if (i >= 3) {
                                bm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b22 = b;
                                        kq kqVar22 = kqVar;
                                        vhb vhbVar2 = vhbVar;
                                        switch (b22) {
                                            case 0:
                                                vhbVar2.j(kqVar22.b, (nhb) kqVar22.c, (lp3) kqVar22.d, null);
                                                return;
                                            default:
                                                vhbVar2.j(kqVar22.b, (nhb) kqVar22.c, (lp3) kqVar22.d, null);
                                                return;
                                        }
                                    }
                                });
                                return;
                            }
                            j = obj.c;
                            b = b3;
                        } else {
                            bm.f3(new jhb(vhbVar, b2, obj, t, strArr, (byte) 0));
                            return;
                        }
                    } else if (strArr[b3] != null) {
                        bm.f3(new jhb(vhbVar, b2, obj, t, strArr, (byte) 0));
                        return;
                    } else {
                        kqVar = kqVar2;
                        j = obj.c;
                        b = b3;
                    }
                } else {
                    return;
                }
            } catch (Throwable th) {
                cg4.e("Dictation: captions: can't look for speech", th);
                return;
            }
        }
    }

    private final void b() {
        b9c b9cVar = (b9c) this.d;
        TLObject tLObject = (TLObject) this.b;
        jac jacVar = (jac) this.e;
        b9cVar.getClass();
        ArrayList arrayList = new ArrayList();
        Object obj = null;
        Object obj2 = null;
        int i = 0;
        if (tLObject instanceof TLRPC.TL_messages_forumTopics) {
            TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
            uo6 uo6Var = new uo6();
            for (int i2 = 0; i2 < tL_messages_forumTopics.messages.size(); i2++) {
                uo6Var.k(tL_messages_forumTopics.messages.get(i2).id, tL_messages_forumTopics.messages.get(i2));
            }
            b9cVar.getMessagesController().k4(tL_messages_forumTopics.users, false);
            b9cVar.getMessagesController().d4(tL_messages_forumTopics.chats, false);
            ArrayList<TLRPC.TL_forumTopic> arrayList2 = tL_messages_forumTopics.topics;
            long j = this.c;
            b9cVar.u(j, arrayList2, uo6Var, false, 2, -1);
            b9cVar.getMessagesStorage().G1(b9cVar.getConnectionsManager().getCurrentTime(), -j, (List) b9cVar.a.f(j), true);
            b9cVar.getMessagesStorage().n1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
            ArrayList<TLRPC.TL_forumTopic> arrayList3 = tL_messages_forumTopics.topics;
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                TLRPC.TL_forumTopic tL_forumTopic = arrayList3.get(i3);
                i3++;
                TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                TLRPC.TL_forumTopic f = b9cVar.f(j, tL_forumTopic2.id);
                if (f != null) {
                    tL_forumTopic2 = f;
                }
                arrayList.add(tL_forumTopic2);
            }
            int i4 = tL_messages_forumTopics.count;
            if (!tL_messages_forumTopics.topics.isEmpty()) {
                TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) o40.h(1, tL_messages_forumTopics.topics);
                TLRPC.Message message = (TLRPC.Message) uo6Var.f(tL_forumTopic3.top_message);
                ?? obj3 = new Object();
                if (tL_messages_forumTopics.order_by_create_date) {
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
        jacVar.a(arrayList, obj, Integer.valueOf(i));
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ca9.run():void");
    }

    public ca9(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = obj2;
        this.e = obj3;
    }

    public ca9(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = j;
        this.e = obj3;
    }

    public ca9(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = j;
    }
}
