package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class cu6 implements RequestDelegate {
    public final byte a = 0;
    public final nyb b;
    public final long c;
    public final boolean d;
    public final oyb e;
    public final Runnable f;
    public final Object g;
    public final Cloneable h;
    public final Serializable i;

    public cu6(hw6 hw6Var, nyb nybVar, long j, am6 am6Var, boolean z, oyb oybVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = hw6Var;
        this.b = nybVar;
        this.c = j;
        this.h = am6Var;
        this.d = z;
        this.e = oybVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Serializable serializable = this.i;
        oyb oybVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        nyb nybVar = this.b;
        Object obj = this.g;
        switch (b) {
            case 0:
                hw6 hw6Var = (hw6) obj;
                am6 am6Var = (am6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) serializable;
                oyb.a(nybVar);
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
                            cr5.T(arrayList);
                            hw6Var.n(messages_messages.messages, am6Var, messages_messages.users, messages_messages.chats, j, false);
                            hw6Var.getMessagesStorage().n1(messages_messages.users, messages_messages.chats, true, true);
                            hw6Var.X1(am6Var, messages_messages.messages, z);
                        }
                    }
                } else {
                    oyb.c(oybVar, "messages.getMessages error: " + tL_error.code + " " + tL_error.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    ol.d3(runnable);
                    return;
                }
                return;
            default:
                icb icbVar = (icb) obj;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) serializable;
                int i2 = icbVar.a;
                oyb.a(nybVar);
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        t87 t87Var = (t87) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = tL_stories_stories.stories.size();
                            long j2 = this.c;
                            if (i4 < size2) {
                                if (tL_stories_stories.stories.get(i4).id == icb.d(t87Var)) {
                                    icb.a(i2, j2, t87Var, tL_stories_stories.stories.get(i4));
                                } else {
                                    i4++;
                                }
                            } else {
                                TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                tL_storyItemDeleted.id = icb.d(t87Var);
                                icb.a(i2, j2, t87Var, tL_storyItemDeleted);
                            }
                        }
                        if (z) {
                            icbVar.b.a.c(new p2b(icbVar, arrayList2, (byte) 18));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (tL_error != null) {
                        oyb.c(oybVar, "fillMessagesWithStories: getStoriesByID error " + tL_error.code + " " + tL_error.text);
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

    public cu6(icb icbVar, nyb nybVar, ArrayList arrayList, long j, boolean z, oyb oybVar, int[] iArr, Runnable runnable) {
        this.g = icbVar;
        this.b = nybVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = oybVar;
        this.i = iArr;
        this.f = runnable;
    }
}
