package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class kw6 implements RequestDelegate {
    public final byte a = 1;
    public final x2c b;
    public final long c;
    public final boolean d;
    public final y2c e;
    public final Runnable f;
    public final Object g;
    public final Cloneable h;
    public final Serializable i;

    public kw6(py6 py6Var, x2c x2cVar, long j, to6 to6Var, boolean z, y2c y2cVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = py6Var;
        this.b = x2cVar;
        this.c = j;
        this.h = to6Var;
        this.d = z;
        this.e = y2cVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Serializable serializable = this.i;
        y2c y2cVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        x2c x2cVar = this.b;
        Object obj = this.g;
        switch (b) {
            case 0:
                py6 py6Var = (py6) obj;
                to6 to6Var = (to6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) serializable;
                y2c.a(x2cVar);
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
                            rt5.T(arrayList);
                            py6Var.n(messages_messages.messages, to6Var, messages_messages.users, messages_messages.chats, j, false);
                            py6Var.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                            py6Var.X1(to6Var, messages_messages.messages, z);
                        }
                    }
                } else {
                    y2c.c(y2cVar, "messages.getMessages error: " + tL_error.code + " " + tL_error.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    bm.f3(runnable);
                    return;
                }
                return;
            default:
                mgb mgbVar = (mgb) obj;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) serializable;
                int i2 = mgbVar.a;
                y2c.a(x2cVar);
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        ab7 ab7Var = (ab7) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = tL_stories_stories.stories.size();
                            long j2 = this.c;
                            if (i4 < size2) {
                                if (tL_stories_stories.stories.get(i4).id == mgb.d(ab7Var)) {
                                    mgb.a(i2, j2, ab7Var, tL_stories_stories.stories.get(i4));
                                } else {
                                    i4++;
                                }
                            } else {
                                TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                tL_storyItemDeleted.id = mgb.d(ab7Var);
                                mgb.a(i2, j2, ab7Var, tL_storyItemDeleted);
                            }
                        }
                        if (z) {
                            mgbVar.b.a.b(new seb(mgbVar, arrayList2, (byte) 10));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (tL_error != null) {
                        y2c.c(y2cVar, "fillMessagesWithStories: getStoriesByID error " + tL_error.code + " " + tL_error.text);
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

    public kw6(mgb mgbVar, x2c x2cVar, ArrayList arrayList, long j, boolean z, y2c y2cVar, int[] iArr, Runnable runnable) {
        this.g = mgbVar;
        this.b = x2cVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = y2cVar;
        this.i = iArr;
        this.f = runnable;
    }
}
