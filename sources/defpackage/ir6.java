package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ir6 implements RequestDelegate {
    public final byte a = 1;
    public final fvb b;
    public final long c;
    public final boolean d;
    public final gvb e;
    public final Runnable f;
    public final Object g;
    public final Cloneable h;
    public final Serializable i;

    public ir6(ot6 ot6Var, fvb fvbVar, long j, ej6 ej6Var, boolean z, gvb gvbVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = ot6Var;
        this.b = fvbVar;
        this.c = j;
        this.h = ej6Var;
        this.d = z;
        this.e = gvbVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Serializable serializable = this.i;
        gvb gvbVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        fvb fvbVar = this.b;
        Object obj = this.g;
        switch (b) {
            case 0:
                ot6 ot6Var = (ot6) obj;
                ej6 ej6Var = (ej6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) serializable;
                gvb.a(fvbVar);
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
                            ho5.S(arrayList);
                            ot6Var.n(messages_messages.messages, ej6Var, messages_messages.users, messages_messages.chats, j, false);
                            ot6Var.getMessagesStorage().n1(messages_messages.users, messages_messages.chats, true, true);
                            ot6Var.X1(ej6Var, messages_messages.messages, z);
                        }
                    }
                } else {
                    gvb.c(gvbVar, "messages.getMessages error: " + tL_error.code + " " + tL_error.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    gl.d3(runnable);
                    return;
                }
                return;
            default:
                d9b d9bVar = (d9b) obj;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) serializable;
                int i2 = d9bVar.a;
                gvb.a(fvbVar);
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        y57 y57Var = (y57) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = tL_stories_stories.stories.size();
                            long j2 = this.c;
                            if (i4 < size2) {
                                if (tL_stories_stories.stories.get(i4).id == d9b.d(y57Var)) {
                                    d9b.a(i2, j2, y57Var, tL_stories_stories.stories.get(i4));
                                } else {
                                    i4++;
                                }
                            } else {
                                TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                tL_storyItemDeleted.id = d9b.d(y57Var);
                                d9b.a(i2, j2, y57Var, tL_storyItemDeleted);
                            }
                        }
                        if (z) {
                            d9bVar.b.a.c(new h0b(d9bVar, arrayList2, (byte) 16));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (tL_error != null) {
                        gvb.c(gvbVar, "fillMessagesWithStories: getStoriesByID error " + tL_error.code + " " + tL_error.text);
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

    public ir6(d9b d9bVar, fvb fvbVar, ArrayList arrayList, long j, boolean z, gvb gvbVar, int[] iArr, Runnable runnable) {
        this.g = d9bVar;
        this.b = fvbVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = gvbVar;
        this.i = iArr;
        this.f = runnable;
    }
}
