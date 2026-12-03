package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class bu6 implements RequestDelegate {
    public final byte a = 0;
    public final myb b;
    public final long c;
    public final boolean d;
    public final nyb e;
    public final Runnable f;
    public final Object g;
    public final Cloneable h;
    public final Serializable i;

    public bu6(gw6 gw6Var, myb mybVar, long j, zl6 zl6Var, boolean z, nyb nybVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = gw6Var;
        this.b = mybVar;
        this.c = j;
        this.h = zl6Var;
        this.d = z;
        this.e = nybVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Serializable serializable = this.i;
        nyb nybVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        myb mybVar = this.b;
        Object obj = this.g;
        switch (b) {
            case 0:
                gw6 gw6Var = (gw6) obj;
                zl6 zl6Var = (zl6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) serializable;
                nyb.a(mybVar);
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
                            br5.T(arrayList);
                            gw6Var.n(messages_messages.messages, zl6Var, messages_messages.users, messages_messages.chats, j, false);
                            gw6Var.getMessagesStorage().n1(messages_messages.users, messages_messages.chats, true, true);
                            gw6Var.X1(zl6Var, messages_messages.messages, z);
                        }
                    }
                } else {
                    nyb.c(nybVar, "messages.getMessages error: " + tL_error.code + " " + tL_error.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    ol.d3(runnable);
                    return;
                }
                return;
            default:
                hcb hcbVar = (hcb) obj;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) serializable;
                int i2 = hcbVar.a;
                nyb.a(mybVar);
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        s87 s87Var = (s87) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = tL_stories_stories.stories.size();
                            long j2 = this.c;
                            if (i4 < size2) {
                                if (tL_stories_stories.stories.get(i4).id == hcb.d(s87Var)) {
                                    hcb.a(i2, j2, s87Var, tL_stories_stories.stories.get(i4));
                                } else {
                                    i4++;
                                }
                            } else {
                                TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                tL_storyItemDeleted.id = hcb.d(s87Var);
                                hcb.a(i2, j2, s87Var, tL_storyItemDeleted);
                            }
                        }
                        if (z) {
                            hcbVar.b.a.c(new o2b(hcbVar, arrayList2, (byte) 18));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (tL_error != null) {
                        nyb.c(nybVar, "fillMessagesWithStories: getStoriesByID error " + tL_error.code + " " + tL_error.text);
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

    public bu6(hcb hcbVar, myb mybVar, ArrayList arrayList, long j, boolean z, nyb nybVar, int[] iArr, Runnable runnable) {
        this.g = hcbVar;
        this.b = mybVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = nybVar;
        this.i = iArr;
        this.f = runnable;
    }
}
