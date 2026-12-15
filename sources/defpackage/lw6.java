package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class lw6 implements RequestDelegate {
    public final byte a = 1;
    public final z2c b;
    public final long c;
    public final boolean d;
    public final a3c e;
    public final Runnable f;
    public final Object g;
    public final Cloneable h;
    public final Serializable i;

    public lw6(qy6 qy6Var, z2c z2cVar, long j, uo6 uo6Var, boolean z, a3c a3cVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = qy6Var;
        this.b = z2cVar;
        this.c = j;
        this.h = uo6Var;
        this.d = z;
        this.e = a3cVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Serializable serializable = this.i;
        a3c a3cVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        z2c z2cVar = this.b;
        Object obj = this.g;
        switch (b) {
            case 0:
                qy6 qy6Var = (qy6) obj;
                uo6 uo6Var = (uo6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) serializable;
                a3c.a(z2cVar);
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
                            st5.T(arrayList);
                            qy6Var.n(messages_messages.messages, uo6Var, messages_messages.users, messages_messages.chats, j, false);
                            qy6Var.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                            qy6Var.X1(uo6Var, messages_messages.messages, z);
                        }
                    }
                } else {
                    a3c.c(a3cVar, "messages.getMessages error: " + tL_error.code + " " + tL_error.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    bm.f3(runnable);
                    return;
                }
                return;
            default:
                ngb ngbVar = (ngb) obj;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) serializable;
                int i2 = ngbVar.a;
                a3c.a(z2cVar);
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        bb7 bb7Var = (bb7) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = tL_stories_stories.stories.size();
                            long j2 = this.c;
                            if (i4 < size2) {
                                if (tL_stories_stories.stories.get(i4).id == ngb.d(bb7Var)) {
                                    ngb.a(i2, j2, bb7Var, tL_stories_stories.stories.get(i4));
                                } else {
                                    i4++;
                                }
                            } else {
                                TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                tL_storyItemDeleted.id = ngb.d(bb7Var);
                                ngb.a(i2, j2, bb7Var, tL_storyItemDeleted);
                            }
                        }
                        if (z) {
                            ngbVar.b.a.b(new teb(ngbVar, arrayList2, (byte) 10));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (tL_error != null) {
                        a3c.c(a3cVar, "fillMessagesWithStories: getStoriesByID error " + tL_error.code + " " + tL_error.text);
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

    public lw6(ngb ngbVar, z2c z2cVar, ArrayList arrayList, long j, boolean z, a3c a3cVar, int[] iArr, Runnable runnable) {
        this.g = ngbVar;
        this.b = z2cVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = a3cVar;
        this.i = iArr;
        this.f = runnable;
    }
}
