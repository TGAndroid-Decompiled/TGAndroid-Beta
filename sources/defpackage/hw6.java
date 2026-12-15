package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class hw6 implements RequestDelegate {
    public final byte a = 1;
    public final p2c b;
    public final long c;
    public final boolean d;
    public final q2c e;
    public final Runnable f;
    public final Object g;
    public final Cloneable h;
    public final Serializable i;

    public hw6(my6 my6Var, p2c p2cVar, long j, ro6 ro6Var, boolean z, q2c q2cVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = my6Var;
        this.b = p2cVar;
        this.c = j;
        this.h = ro6Var;
        this.d = z;
        this.e = q2cVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Serializable serializable = this.i;
        q2c q2cVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        p2c p2cVar = this.b;
        Object obj = this.g;
        switch (b) {
            case 0:
                my6 my6Var = (my6) obj;
                ro6 ro6Var = (ro6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) serializable;
                q2c.a(p2cVar);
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
                            pt5.T(arrayList);
                            my6Var.n(messages_messages.messages, ro6Var, messages_messages.users, messages_messages.chats, j, false);
                            my6Var.getMessagesStorage().p1(messages_messages.users, messages_messages.chats, true, true);
                            my6Var.X1(ro6Var, messages_messages.messages, z);
                        }
                    }
                } else {
                    q2c.c(q2cVar, "messages.getMessages error: " + tL_error.code + " " + tL_error.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    bm.f3(runnable);
                    return;
                }
                return;
            default:
                jgb jgbVar = (jgb) obj;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) serializable;
                int i2 = jgbVar.a;
                q2c.a(p2cVar);
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        xa7 xa7Var = (xa7) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = tL_stories_stories.stories.size();
                            long j2 = this.c;
                            if (i4 < size2) {
                                if (tL_stories_stories.stories.get(i4).id == jgb.d(xa7Var)) {
                                    jgb.a(i2, j2, xa7Var, tL_stories_stories.stories.get(i4));
                                } else {
                                    i4++;
                                }
                            } else {
                                TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                tL_storyItemDeleted.id = jgb.d(xa7Var);
                                jgb.a(i2, j2, xa7Var, tL_storyItemDeleted);
                            }
                        }
                        if (z) {
                            jgbVar.b.a.b(new efb(jgbVar, arrayList2, (byte) 9));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (tL_error != null) {
                        q2c.c(q2cVar, "fillMessagesWithStories: getStoriesByID error " + tL_error.code + " " + tL_error.text);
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

    public hw6(jgb jgbVar, p2c p2cVar, ArrayList arrayList, long j, boolean z, q2c q2cVar, int[] iArr, Runnable runnable) {
        this.g = jgbVar;
        this.b = p2cVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = q2cVar;
        this.i = iArr;
        this.f = runnable;
    }
}
