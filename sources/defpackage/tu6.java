package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class tu6 implements RequestDelegate {
    public final byte a = 1;
    public final j0c b;
    public final long c;
    public final boolean d;
    public final k0c e;
    public final Runnable f;
    public final Object g;
    public final Cloneable h;
    public final Serializable i;

    public tu6(yw6 yw6Var, j0c j0cVar, long j, qm6 qm6Var, boolean z, k0c k0cVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = yw6Var;
        this.b = j0cVar;
        this.c = j;
        this.h = qm6Var;
        this.d = z;
        this.e = k0cVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Serializable serializable = this.i;
        k0c k0cVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        j0c j0cVar = this.b;
        Object obj = this.g;
        switch (b) {
            case 0:
                yw6 yw6Var = (yw6) obj;
                qm6 qm6Var = (qm6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) serializable;
                k0c.a(j0cVar);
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
                            rr5.T(arrayList);
                            yw6Var.n(messages_messages.messages, qm6Var, messages_messages.users, messages_messages.chats, j, false);
                            yw6Var.getMessagesStorage().o1(messages_messages.users, messages_messages.chats, true, true);
                            yw6Var.X1(qm6Var, messages_messages.messages, z);
                        }
                    }
                } else {
                    k0c.c(k0cVar, "messages.getMessages error: " + tL_error.code + " " + tL_error.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    ul.e3(runnable);
                    return;
                }
                return;
            default:
                heb hebVar = (heb) obj;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) serializable;
                int i2 = hebVar.a;
                k0c.a(j0cVar);
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        k97 k97Var = (k97) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = tL_stories_stories.stories.size();
                            long j2 = this.c;
                            if (i4 < size2) {
                                if (tL_stories_stories.stories.get(i4).id == heb.d(k97Var)) {
                                    heb.a(i2, j2, k97Var, tL_stories_stories.stories.get(i4));
                                } else {
                                    i4++;
                                }
                            } else {
                                TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                tL_storyItemDeleted.id = heb.d(k97Var);
                                heb.a(i2, j2, k97Var, tL_storyItemDeleted);
                            }
                        }
                        if (z) {
                            hebVar.b.a.b(new yza(hebVar, arrayList2, (byte) 29));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (tL_error != null) {
                        k0c.c(k0cVar, "fillMessagesWithStories: getStoriesByID error " + tL_error.code + " " + tL_error.text);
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

    public tu6(heb hebVar, j0c j0cVar, ArrayList arrayList, long j, boolean z, k0c k0cVar, int[] iArr, Runnable runnable) {
        this.g = hebVar;
        this.b = j0cVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = k0cVar;
        this.i = iArr;
        this.f = runnable;
    }
}
