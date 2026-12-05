package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class nu6 implements RequestDelegate {
    public final byte a = 0;
    public final c0c b;
    public final long c;
    public final boolean d;
    public final d0c e;
    public final Runnable f;
    public final Object g;
    public final Cloneable h;
    public final Serializable i;

    public nu6(sw6 sw6Var, c0c c0cVar, long j, lm6 lm6Var, boolean z, d0c d0cVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = sw6Var;
        this.b = c0cVar;
        this.c = j;
        this.h = lm6Var;
        this.d = z;
        this.e = d0cVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Serializable serializable = this.i;
        d0c d0cVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        c0c c0cVar = this.b;
        Object obj = this.g;
        switch (b) {
            case 0:
                sw6 sw6Var = (sw6) obj;
                lm6 lm6Var = (lm6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) serializable;
                d0c.a(c0cVar);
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
                            kr5.T(arrayList);
                            sw6Var.n(messages_messages.messages, lm6Var, messages_messages.users, messages_messages.chats, j, false);
                            sw6Var.getMessagesStorage().o1(messages_messages.users, messages_messages.chats, true, true);
                            sw6Var.X1(lm6Var, messages_messages.messages, z);
                        }
                    }
                } else {
                    d0c.c(d0cVar, "messages.getMessages error: " + tL_error.code + " " + tL_error.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    pl.e3(runnable);
                    return;
                }
                return;
            default:
                ydb ydbVar = (ydb) obj;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) serializable;
                int i2 = ydbVar.a;
                d0c.a(c0cVar);
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        e97 e97Var = (e97) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = tL_stories_stories.stories.size();
                            long j2 = this.c;
                            if (i4 < size2) {
                                if (tL_stories_stories.stories.get(i4).id == ydb.d(e97Var)) {
                                    ydb.a(i2, j2, e97Var, tL_stories_stories.stories.get(i4));
                                } else {
                                    i4++;
                                }
                            } else {
                                TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                tL_storyItemDeleted.id = ydb.d(e97Var);
                                ydb.a(i2, j2, e97Var, tL_storyItemDeleted);
                            }
                        }
                        if (z) {
                            ydbVar.b.a.b(new pza(ydbVar, arrayList2, (byte) 29));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (tL_error != null) {
                        d0c.c(d0cVar, "fillMessagesWithStories: getStoriesByID error " + tL_error.code + " " + tL_error.text);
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

    public nu6(ydb ydbVar, c0c c0cVar, ArrayList arrayList, long j, boolean z, d0c d0cVar, int[] iArr, Runnable runnable) {
        this.g = ydbVar;
        this.b = c0cVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = d0cVar;
        this.i = iArr;
        this.f = runnable;
    }
}
