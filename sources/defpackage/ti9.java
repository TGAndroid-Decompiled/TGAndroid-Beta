package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;
public final class ti9 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public ti9(rtb rtbVar, TLRPC.Chat chat, et7 et7Var, long j) {
        this.a = (byte) 15;
        this.d = rtbVar;
        this.e = chat;
        this.b = et7Var;
        this.c = j;
    }

    private final void a() {
        String str;
        String str2;
        final qrb qrbVar = (qrb) this.d;
        final lr lrVar = (lr) this.b;
        Runnable runnable = (Runnable) this.e;
        long j = this.c;
        final byte b = 0;
        int i = 0;
        while (!qrbVar.i) {
            try {
                long g = qrbVar.g(j, 0L);
                if (g < 0) {
                    if (lrVar != null) {
                        cn.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                lr lrVar2 = lrVar;
                                qrb qrbVar2 = qrbVar;
                                switch (b2) {
                                    case 0:
                                        qrbVar2.k(lrVar2.b, (jrb) lrVar2.c, (b73) lrVar2.d, null);
                                        return;
                                    default:
                                        qrbVar2.k(lrVar2.b, (jrb) lrVar2.c, (b73) lrVar2.d, null);
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (g == -2) {
                        cn.g3(new rpb(qrbVar, runnable, (byte) 14));
                        return;
                    } else {
                        return;
                    }
                }
                int b2 = qrb.b(g);
                ?? obj = new Object();
                long j2 = b2 * 30000;
                byte b3 = b;
                lr lrVar2 = lrVar;
                obj.b = Math.max(0L, j2 - 3500);
                obj.c = ((b2 + 1) * 30000) + 3500;
                long[] jArr = new long[1];
                jArr[b3] = j2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                float[] d = qrbVar.d(qrbVar.c, obj.b, obj.c, jArr, qrbVar.p);
                obj.a = d;
                obj.d = jArr[b3];
                if (d != null && !qrbVar.i) {
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    String[] strArr = new String[1];
                    boolean[] zArr = new boolean[1];
                    b73 C = DictationAsr.C(obj.a, strArr, zArr);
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
                    tk4.b(sb.toString());
                    if (C != null) {
                        if (!zArr[b3]) {
                            if (lrVar2 == null) {
                                lrVar = new lr(b2, (jrb) obj, C);
                            } else {
                                lrVar = lrVar2;
                            }
                            i++;
                            if (i >= 3) {
                                cn.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b22 = b;
                                        lr lrVar22 = lrVar;
                                        qrb qrbVar2 = qrbVar;
                                        switch (b22) {
                                            case 0:
                                                qrbVar2.k(lrVar22.b, (jrb) lrVar22.c, (b73) lrVar22.d, null);
                                                return;
                                            default:
                                                qrbVar2.k(lrVar22.b, (jrb) lrVar22.c, (b73) lrVar22.d, null);
                                                return;
                                        }
                                    }
                                });
                                return;
                            }
                            j = obj.c;
                            b = b3;
                        } else {
                            cn.g3(new smb(qrbVar, b2, (Object) obj, C, strArr, (byte) 1));
                            return;
                        }
                    } else if (strArr[b3] != null) {
                        cn.g3(new smb(qrbVar, b2, (Object) obj, C, strArr, (byte) 1));
                        return;
                    } else {
                        lrVar = lrVar2;
                        j = obj.c;
                        b = b3;
                    }
                } else {
                    return;
                }
            } catch (Throwable th) {
                tk4.e("Dictation: captions: can't look for speech", th);
                return;
            }
        }
    }

    private final void b() {
        qjc qjcVar = (qjc) this.d;
        TLObject tLObject = (TLObject) this.b;
        ykc ykcVar = (ykc) this.e;
        qjcVar.getClass();
        ArrayList arrayList = new ArrayList();
        Object obj = null;
        Object obj2 = null;
        int i = 0;
        if (tLObject instanceof TLRPC.TL_messages_forumTopics) {
            TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
            mv6 mv6Var = new mv6();
            for (int i2 = 0; i2 < tL_messages_forumTopics.messages.size(); i2++) {
                mv6Var.k(tL_messages_forumTopics.messages.get(i2).id, tL_messages_forumTopics.messages.get(i2));
            }
            qjcVar.getMessagesController().o4(tL_messages_forumTopics.users, false);
            qjcVar.getMessagesController().h4(tL_messages_forumTopics.chats, false);
            ArrayList<TLRPC.TL_forumTopic> arrayList2 = tL_messages_forumTopics.topics;
            long j = this.c;
            qjcVar.v(j, arrayList2, mv6Var, false, 2, -1);
            qjcVar.getMessagesStorage().G1(qjcVar.getConnectionsManager().getCurrentTime(), -j, (List) qjcVar.a.f(j), true);
            qjcVar.getMessagesStorage().n1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
            ArrayList<TLRPC.TL_forumTopic> arrayList3 = tL_messages_forumTopics.topics;
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                TLRPC.TL_forumTopic tL_forumTopic = arrayList3.get(i3);
                i3++;
                TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                TLRPC.TL_forumTopic g = qjcVar.g(j, tL_forumTopic2.id);
                if (g != null) {
                    tL_forumTopic2 = g;
                }
                arrayList.add(tL_forumTopic2);
            }
            int i4 = tL_messages_forumTopics.count;
            if (!tL_messages_forumTopics.topics.isEmpty()) {
                TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) y50.g(1, tL_messages_forumTopics.topics);
                TLRPC.Message message = (TLRPC.Message) mv6Var.f(tL_forumTopic3.top_message);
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
        ykcVar.a(arrayList, obj, Integer.valueOf(i));
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ti9.run():void");
    }

    public ti9(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = obj2;
        this.e = obj3;
    }

    public ti9(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = j;
        this.e = obj3;
    }

    public ti9(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = j;
    }
}
