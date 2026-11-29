package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ds6 implements RequestDelegate {
    public final byte a = 0;
    public final rvb b;
    public final long c;
    public final boolean d;
    public final svb e;
    public final Runnable f;
    public final Object g;
    public final Cloneable h;
    public final Serializable i;

    public ds6(iu6 iu6Var, rvb rvbVar, long j, zj6 zj6Var, boolean z, svb svbVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = iu6Var;
        this.b = rvbVar;
        this.c = j;
        this.h = zj6Var;
        this.d = z;
        this.e = svbVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Serializable serializable = this.i;
        svb svbVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        rvb rvbVar = this.b;
        Object obj = this.g;
        switch (b) {
            case 0:
                iu6 iu6Var = (iu6) obj;
                zj6 zj6Var = (zj6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) serializable;
                svb.a(rvbVar);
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
                            dp5.S(arrayList);
                            iu6Var.n(messages_messages.messages, zj6Var, messages_messages.users, messages_messages.chats, j, false);
                            iu6Var.getMessagesStorage().n1(messages_messages.users, messages_messages.chats, true, true);
                            iu6Var.X1(zj6Var, messages_messages.messages, z);
                        }
                    }
                } else {
                    svb.c(svbVar, "messages.getMessages error: " + tL_error.code + " " + tL_error.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    hm.c3(runnable);
                    return;
                }
                return;
            default:
                l9b l9bVar = (l9b) obj;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) serializable;
                int i2 = l9bVar.a;
                svb.a(rvbVar);
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        s67 s67Var = (s67) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = tL_stories_stories.stories.size();
                            long j2 = this.c;
                            if (i4 < size2) {
                                if (tL_stories_stories.stories.get(i4).id == l9b.d(s67Var)) {
                                    l9b.a(i2, j2, s67Var, tL_stories_stories.stories.get(i4));
                                } else {
                                    i4++;
                                }
                            } else {
                                TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                tL_storyItemDeleted.id = l9b.d(s67Var);
                                l9b.a(i2, j2, s67Var, tL_storyItemDeleted);
                            }
                        }
                        if (z) {
                            l9bVar.b.a.c(new e5b(l9bVar, arrayList2, (byte) 14));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (tL_error != null) {
                        svb.c(svbVar, "fillMessagesWithStories: getStoriesByID error " + tL_error.code + " " + tL_error.text);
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

    public ds6(l9b l9bVar, rvb rvbVar, ArrayList arrayList, long j, boolean z, svb svbVar, int[] iArr, Runnable runnable) {
        this.g = l9bVar;
        this.b = rvbVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = svbVar;
        this.i = iArr;
        this.f = runnable;
    }
}
