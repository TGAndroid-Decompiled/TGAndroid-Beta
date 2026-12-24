package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class nx6 implements RequestDelegate {
    public final byte a = 1;
    public final r5c b;
    public final long c;
    public final boolean d;
    public final s5c e;
    public final Runnable f;
    public final Object g;
    public final Cloneable h;
    public final Serializable i;

    public nx6(uz6 uz6Var, r5c r5cVar, long j, kp6 kp6Var, boolean z, s5c s5cVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = uz6Var;
        this.b = r5cVar;
        this.c = j;
        this.h = kp6Var;
        this.d = z;
        this.e = s5cVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Serializable serializable = this.i;
        s5c s5cVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        r5c r5cVar = this.b;
        Object obj = this.g;
        switch (b) {
            case 0:
                uz6 uz6Var = (uz6) obj;
                kp6 kp6Var = (kp6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) serializable;
                s5c.a(r5cVar);
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    int i = 0;
                    while (true) {
                        int size = messages_messages.messages.size();
                        ArrayList<TLRPC.Message> arrayList = messages_messages.messages;
                        long j = this.c;
                        if (i < size) {
                            TLRPC.Message message = arrayList.get(i);
                            if (message.dialog_id == 0) {
                                message.dialog_id = j;
                            }
                            i++;
                        } else {
                            fu5.T(arrayList);
                            uz6Var.o(messages_messages.messages, kp6Var, messages_messages.users, messages_messages.chats, j, false);
                            uz6Var.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                            uz6Var.Y1(kp6Var, messages_messages.messages, z);
                        }
                    }
                } else {
                    s5c.c(s5cVar, "messages.getMessages error: " + tL_error.code + " " + tL_error.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    bm.g3(runnable);
                    return;
                }
                return;
            default:
                jib jibVar = (jib) obj;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) serializable;
                int i2 = jibVar.a;
                s5c.a(r5cVar);
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        fc7 fc7Var = (fc7) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = tL_stories_stories.stories.size();
                            long j2 = this.c;
                            if (i4 < size2) {
                                if (tL_stories_stories.stories.get(i4).id == jib.d(fc7Var)) {
                                    jib.a(i2, j2, fc7Var, tL_stories_stories.stories.get(i4));
                                } else {
                                    i4++;
                                }
                            } else {
                                TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                tL_storyItemDeleted.id = jib.d(fc7Var);
                                jib.a(i2, j2, fc7Var, tL_storyItemDeleted);
                            }
                        }
                        if (z) {
                            jibVar.b.a.b(new c7b(jibVar, arrayList2, (byte) 20));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (tL_error != null) {
                        s5c.c(s5cVar, "fillMessagesWithStories: getStoriesByID error " + tL_error.code + " " + tL_error.text);
                    }
                }
                int i5 = iArr[c] - 1;
                iArr[c] = i5;
                if (i5 == 0) {
                    runnable.run();
                    return;
                }
                return;
        }
    }

    public nx6(jib jibVar, r5c r5cVar, ArrayList arrayList, long j, boolean z, s5c s5cVar, int[] iArr, Runnable runnable) {
        this.g = jibVar;
        this.b = r5cVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = s5cVar;
        this.i = iArr;
        this.f = runnable;
    }
}
