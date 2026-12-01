package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class it6 implements RequestDelegate {
    public final byte a = 1;
    public final pxb b;
    public final long c;
    public final boolean d;
    public final qxb e;
    public final Runnable f;
    public final Object g;
    public final Cloneable h;
    public final Serializable i;

    public it6(nv6 nv6Var, pxb pxbVar, long j, fl6 fl6Var, boolean z, qxb qxbVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = nv6Var;
        this.b = pxbVar;
        this.c = j;
        this.h = fl6Var;
        this.d = z;
        this.e = qxbVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Serializable serializable = this.i;
        qxb qxbVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        pxb pxbVar = this.b;
        Object obj = this.g;
        switch (b) {
            case 0:
                nv6 nv6Var = (nv6) obj;
                fl6 fl6Var = (fl6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) serializable;
                qxb.a(pxbVar);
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
                            hq5.S(arrayList);
                            nv6Var.n(messages_messages.messages, fl6Var, messages_messages.users, messages_messages.chats, j, false);
                            nv6Var.getMessagesStorage().n1(messages_messages.users, messages_messages.chats, true, true);
                            nv6Var.X1(fl6Var, messages_messages.messages, z);
                        }
                    }
                } else {
                    qxb.c(qxbVar, "messages.getMessages error: " + tL_error.code + " " + tL_error.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    gl.d3(runnable);
                    return;
                }
                return;
            default:
                mbb mbbVar = (mbb) obj;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) serializable;
                int i2 = mbbVar.a;
                qxb.a(pxbVar);
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        z77 z77Var = (z77) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = tL_stories_stories.stories.size();
                            long j2 = this.c;
                            if (i4 < size2) {
                                if (tL_stories_stories.stories.get(i4).id == mbb.d(z77Var)) {
                                    mbb.a(i2, j2, z77Var, tL_stories_stories.stories.get(i4));
                                } else {
                                    i4++;
                                }
                            } else {
                                TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                tL_storyItemDeleted.id = mbb.d(z77Var);
                                mbb.a(i2, j2, z77Var, tL_storyItemDeleted);
                            }
                        }
                        if (z) {
                            mbbVar.b.a.c(new v1b(mbbVar, arrayList2, (byte) 17));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (tL_error != null) {
                        qxb.c(qxbVar, "fillMessagesWithStories: getStoriesByID error " + tL_error.code + " " + tL_error.text);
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

    public it6(mbb mbbVar, pxb pxbVar, ArrayList arrayList, long j, boolean z, qxb qxbVar, int[] iArr, Runnable runnable) {
        this.g = mbbVar;
        this.b = pxbVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = qxbVar;
        this.i = iArr;
        this.f = runnable;
    }
}
