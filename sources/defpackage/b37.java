package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class b37 implements RequestDelegate {
    public final byte a = 1;
    public final fcc b;
    public final long c;
    public final boolean d;
    public final gcc e;
    public final Runnable f;
    public final Object g;
    public final Cloneable h;
    public final Serializable i;

    public b37(i57 i57Var, fcc fccVar, long j, jv6 jv6Var, boolean z, gcc gccVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = i57Var;
        this.b = fccVar;
        this.c = j;
        this.h = jv6Var;
        this.d = z;
        this.e = gccVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Runnable runnable = this.f;
        Serializable serializable = this.i;
        gcc gccVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        fcc fccVar = this.b;
        Object obj = this.g;
        int i = 0;
        switch (b) {
            case 0:
                i57 i57Var = (i57) obj;
                jv6 jv6Var = (jv6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) serializable;
                gcc.a(fccVar);
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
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
                            sz5.T(arrayList);
                            i57Var.o(messages_messages.messages, jv6Var, messages_messages.users, messages_messages.chats, j, false);
                            i57Var.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                            i57Var.Y1(jv6Var, messages_messages.messages, z);
                        }
                    }
                } else {
                    gcc.c(gccVar, "messages.getMessages error: " + tL_error.code + " " + tL_error.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    cn.g3(runnable);
                    return;
                }
                return;
            default:
                gpb gpbVar = (gpb) obj;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) serializable;
                int i2 = gpbVar.a;
                gcc.a(fccVar);
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        qh7 qh7Var = (qh7) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = tL_stories_stories.stories.size();
                            long j2 = this.c;
                            if (i4 < size2) {
                                if (tL_stories_stories.stories.get(i4).id == gpb.d(qh7Var)) {
                                    gpb.a(i2, j2, qh7Var, tL_stories_stories.stories.get(i4));
                                } else {
                                    i4++;
                                }
                            } else {
                                TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                tL_storyItemDeleted.id = gpb.d(qh7Var);
                                gpb.a(i2, j2, qh7Var, tL_storyItemDeleted);
                            }
                        }
                        if (z) {
                            gpbVar.b.a.b(new epb(gpbVar, arrayList2, (byte) 0));
                        }
                    }
                } else if (tL_error != null) {
                    gcc.c(gccVar, "fillMessagesWithStories: getStoriesByID error " + tL_error.code + " " + tL_error.text);
                }
                int i5 = iArr[0] - 1;
                iArr[0] = i5;
                if (i5 == 0) {
                    runnable.run();
                    return;
                }
                return;
        }
    }

    public b37(gpb gpbVar, fcc fccVar, ArrayList arrayList, long j, boolean z, gcc gccVar, int[] iArr, Runnable runnable) {
        this.g = gpbVar;
        this.b = fccVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = gccVar;
        this.i = iArr;
        this.f = runnable;
    }
}
