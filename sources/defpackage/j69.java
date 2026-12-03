package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class j69 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public j69(nfb nfbVar, TLRPC.Chat chat, pj7 pj7Var, long j) {
        this.a = (byte) 14;
        this.d = nfbVar;
        this.e = chat;
        this.b = pj7Var;
        this.c = j;
    }

    private final void a() {
        q4c q4cVar = (q4c) this.d;
        TLObject tLObject = (TLObject) this.b;
        b6c b6cVar = (b6c) this.e;
        q4cVar.getClass();
        ArrayList arrayList = new ArrayList();
        Object obj = null;
        Object obj2 = null;
        int i = 0;
        if (tLObject instanceof TLRPC.TL_messages_forumTopics) {
            TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
            bm6 bm6Var = new bm6();
            for (int i2 = 0; i2 < tL_messages_forumTopics.messages.size(); i2++) {
                bm6Var.k(tL_messages_forumTopics.messages.get(i2).id, tL_messages_forumTopics.messages.get(i2));
            }
            q4cVar.getMessagesController().k4(tL_messages_forumTopics.users, false);
            q4cVar.getMessagesController().d4(tL_messages_forumTopics.chats, false);
            ArrayList<TLRPC.TL_forumTopic> arrayList2 = tL_messages_forumTopics.topics;
            long j = this.c;
            q4cVar.u(j, arrayList2, bm6Var, false, 2, -1);
            q4cVar.getMessagesStorage().E1(q4cVar.getConnectionsManager().getCurrentTime(), -j, (List) q4cVar.a.f(j), true);
            q4cVar.getMessagesStorage().l1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
            ArrayList<TLRPC.TL_forumTopic> arrayList3 = tL_messages_forumTopics.topics;
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                TLRPC.TL_forumTopic tL_forumTopic = arrayList3.get(i3);
                i3++;
                TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                TLRPC.TL_forumTopic f = q4cVar.f(j, tL_forumTopic2.id);
                if (f != null) {
                    tL_forumTopic2 = f;
                }
                arrayList.add(tL_forumTopic2);
            }
            int i4 = tL_messages_forumTopics.count;
            if (!tL_messages_forumTopics.topics.isEmpty()) {
                TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) a10.g(1, tL_messages_forumTopics.topics);
                TLRPC.Message message = (TLRPC.Message) bm6Var.f(tL_forumTopic3.top_message);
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
        b6cVar.a(arrayList, obj, Integer.valueOf(i));
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j69.run():void");
    }

    public j69(Object obj, long j, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = tLObject;
        this.e = obj2;
    }

    public j69(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = j;
        this.e = obj3;
    }

    public j69(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = j;
    }
}
