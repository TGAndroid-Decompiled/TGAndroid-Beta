package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class p37 implements RequestDelegate {
    public final byte a = 1;
    public final pdc b;
    public final long c;
    public final boolean d;
    public final qdc e;
    public final Runnable f;
    public final Object g;
    public final Cloneable h;
    public final Serializable i;

    public p37(x57 x57Var, pdc pdcVar, long j, mv6 mv6Var, boolean z, qdc qdcVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = x57Var;
        this.b = pdcVar;
        this.c = j;
        this.h = mv6Var;
        this.d = z;
        this.e = qdcVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Serializable serializable = this.i;
        qdc qdcVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        pdc pdcVar = this.b;
        Object obj = this.g;
        switch (b) {
            case 0:
                x57 x57Var = (x57) obj;
                mv6 mv6Var = (mv6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) serializable;
                qdc.a(pdcVar);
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
                            wz5.T(arrayList);
                            x57Var.o(messages_messages.messages, mv6Var, messages_messages.users, messages_messages.chats, j, false);
                            x57Var.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                            x57Var.Y1(mv6Var, messages_messages.messages, z);
                        }
                    }
                } else {
                    qdc.c(qdcVar, "messages.getMessages error: " + tL_error.code + " " + tL_error.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    cn.g3(runnable);
                    return;
                }
                return;
            default:
                fqb fqbVar = (fqb) obj;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) serializable;
                int i2 = fqbVar.a;
                qdc.a(pdcVar);
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        fi7 fi7Var = (fi7) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = tL_stories_stories.stories.size();
                            long j2 = this.c;
                            if (i4 < size2) {
                                if (tL_stories_stories.stories.get(i4).id == fqb.d(fi7Var)) {
                                    fqb.a(i2, j2, fi7Var, tL_stories_stories.stories.get(i4));
                                } else {
                                    i4++;
                                }
                            } else {
                                TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                tL_storyItemDeleted.id = fqb.d(fi7Var);
                                fqb.a(i2, j2, fi7Var, tL_storyItemDeleted);
                            }
                        }
                        if (z) {
                            fqbVar.b.a.b(new rpb(fqbVar, arrayList2, (byte) 4));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (tL_error != null) {
                        qdc.c(qdcVar, "fillMessagesWithStories: getStoriesByID error " + tL_error.code + " " + tL_error.text);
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

    public p37(fqb fqbVar, pdc pdcVar, ArrayList arrayList, long j, boolean z, qdc qdcVar, int[] iArr, Runnable runnable) {
        this.g = fqbVar;
        this.b = pdcVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = qdcVar;
        this.i = iArr;
        this.f = runnable;
    }
}
