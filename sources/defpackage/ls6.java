package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ls6 implements RequestDelegate {
    public final byte a = 1;
    public final mwb b;
    public final long c;
    public final boolean d;
    public final nwb e;
    public final Runnable f;
    public final Object g;
    public final Cloneable h;
    public final Serializable i;

    public ls6(qu6 qu6Var, mwb mwbVar, long j, ik6 ik6Var, boolean z, nwb nwbVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = qu6Var;
        this.b = mwbVar;
        this.c = j;
        this.h = ik6Var;
        this.d = z;
        this.e = nwbVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Serializable serializable = this.i;
        nwb nwbVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        mwb mwbVar = this.b;
        Object obj = this.g;
        switch (b) {
            case 0:
                qu6 qu6Var = (qu6) obj;
                ik6 ik6Var = (ik6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) serializable;
                nwb.a(mwbVar);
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
                            lp5.S(arrayList);
                            qu6Var.n(messages_messages.messages, ik6Var, messages_messages.users, messages_messages.chats, j, false);
                            qu6Var.getMessagesStorage().n1(messages_messages.users, messages_messages.chats, true, true);
                            qu6Var.X1(ik6Var, messages_messages.messages, z);
                        }
                    }
                } else {
                    nwb.c(nwbVar, "messages.getMessages error: " + tL_error.code + " " + tL_error.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    hl.d3(runnable);
                    return;
                }
                return;
            default:
                kab kabVar = (kab) obj;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) serializable;
                int i2 = kabVar.a;
                nwb.a(mwbVar);
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        a77 a77Var = (a77) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = tL_stories_stories.stories.size();
                            long j2 = this.c;
                            if (i4 < size2) {
                                if (tL_stories_stories.stories.get(i4).id == kab.d(a77Var)) {
                                    kab.a(i2, j2, a77Var, tL_stories_stories.stories.get(i4));
                                } else {
                                    i4++;
                                }
                            } else {
                                TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                tL_storyItemDeleted.id = kab.d(a77Var);
                                kab.a(i2, j2, a77Var, tL_storyItemDeleted);
                            }
                        }
                        if (z) {
                            kabVar.b.a.c(new u0b(kabVar, arrayList2, (byte) 17));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (tL_error != null) {
                        nwb.c(nwbVar, "fillMessagesWithStories: getStoriesByID error " + tL_error.code + " " + tL_error.text);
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

    public ls6(kab kabVar, mwb mwbVar, ArrayList arrayList, long j, boolean z, nwb nwbVar, int[] iArr, Runnable runnable) {
        this.g = kabVar;
        this.b = mwbVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = nwbVar;
        this.i = iArr;
        this.f = runnable;
    }
}
