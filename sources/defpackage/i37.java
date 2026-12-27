package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class i37 implements RequestDelegate {
    public final byte a = 0;
    public final twd b;
    public final long c;
    public final boolean d;
    public final uwd e;
    public final Runnable f;
    public final Object g;
    public final Cloneable h;
    public final Serializable i;

    public i37(q57 q57Var, twd twdVar, long j, fv6 fv6Var, boolean z, uwd uwdVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = q57Var;
        this.b = twdVar;
        this.c = j;
        this.h = fv6Var;
        this.d = z;
        this.e = uwdVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Serializable serializable = this.i;
        uwd uwdVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        twd twdVar = this.b;
        Object obj = this.g;
        switch (b) {
            case 0:
                q57 q57Var = (q57) obj;
                fv6 fv6Var = (fv6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) serializable;
                uwd.a(twdVar);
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
                            nz5.T(arrayList);
                            q57Var.o(messages_messages.messages, fv6Var, messages_messages.users, messages_messages.chats, j, false);
                            q57Var.getMessagesStorage().r1(messages_messages.users, messages_messages.chats, true, true);
                            q57Var.Y1(fv6Var, messages_messages.messages, z);
                        }
                    }
                } else {
                    uwd.c(uwdVar, "messages.getMessages error: " + tL_error.code + " " + tL_error.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    an.h3(runnable);
                    return;
                }
                return;
            default:
                ypb ypbVar = (ypb) obj;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) serializable;
                int i2 = ypbVar.a;
                uwd.a(twdVar);
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        vh7 vh7Var = (vh7) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = tL_stories_stories.stories.size();
                            long j2 = this.c;
                            if (i4 < size2) {
                                if (tL_stories_stories.stories.get(i4).id == ypb.d(vh7Var)) {
                                    ypb.a(i2, j2, vh7Var, tL_stories_stories.stories.get(i4));
                                } else {
                                    i4++;
                                }
                            } else {
                                TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                tL_storyItemDeleted.id = ypb.d(vh7Var);
                                ypb.a(i2, j2, vh7Var, tL_storyItemDeleted);
                            }
                        }
                        if (z) {
                            ypbVar.b.a.b(new lpb(ypbVar, arrayList2, (byte) 1));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (tL_error != null) {
                        uwd.c(uwdVar, "fillMessagesWithStories: getStoriesByID error " + tL_error.code + " " + tL_error.text);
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

    public i37(ypb ypbVar, twd twdVar, ArrayList arrayList, long j, boolean z, uwd uwdVar, int[] iArr, Runnable runnable) {
        this.g = ypbVar;
        this.b = twdVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = uwdVar;
        this.i = iArr;
        this.f = runnable;
    }
}
