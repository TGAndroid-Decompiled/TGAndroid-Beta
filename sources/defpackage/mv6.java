package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class mv6 implements RequestDelegate {
    public final byte a = 0;
    public final y0c b;
    public final long c;
    public final boolean d;
    public final z0c e;
    public final Runnable f;
    public final Object g;
    public final Cloneable h;
    public final Serializable i;

    public mv6(rx6 rx6Var, y0c y0cVar, long j, vn6 vn6Var, boolean z, z0c z0cVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = rx6Var;
        this.b = y0cVar;
        this.c = j;
        this.h = vn6Var;
        this.d = z;
        this.e = z0cVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Serializable serializable = this.i;
        z0c z0cVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        y0c y0cVar = this.b;
        Object obj = this.g;
        switch (b) {
            case 0:
                rx6 rx6Var = (rx6) obj;
                vn6 vn6Var = (vn6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) serializable;
                z0c.a(y0cVar);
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
                            us5.T(arrayList);
                            rx6Var.n(messages_messages.messages, vn6Var, messages_messages.users, messages_messages.chats, j, false);
                            rx6Var.getMessagesStorage().o1(messages_messages.users, messages_messages.chats, true, true);
                            rx6Var.X1(vn6Var, messages_messages.messages, z);
                        }
                    }
                } else {
                    z0c.c(z0cVar, "messages.getMessages error: " + tL_error.code + " " + tL_error.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    am.f3(runnable);
                    return;
                }
                return;
            default:
                xeb xebVar = (xeb) obj;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) serializable;
                int i2 = xebVar.a;
                z0c.a(y0cVar);
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        ca7 ca7Var = (ca7) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = tL_stories_stories.stories.size();
                            long j2 = this.c;
                            if (i4 < size2) {
                                if (tL_stories_stories.stories.get(i4).id == xeb.d(ca7Var)) {
                                    xeb.a(i2, j2, ca7Var, tL_stories_stories.stories.get(i4));
                                } else {
                                    i4++;
                                }
                            } else {
                                TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                tL_storyItemDeleted.id = xeb.d(ca7Var);
                                xeb.a(i2, j2, ca7Var, tL_storyItemDeleted);
                            }
                        }
                        if (z) {
                            xebVar.b.a.b(new sdb(xebVar, arrayList2, (byte) 9));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (tL_error != null) {
                        z0c.c(z0cVar, "fillMessagesWithStories: getStoriesByID error " + tL_error.code + " " + tL_error.text);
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

    public mv6(xeb xebVar, y0c y0cVar, ArrayList arrayList, long j, boolean z, z0c z0cVar, int[] iArr, Runnable runnable) {
        this.g = xebVar;
        this.b = y0cVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = z0cVar;
        this.i = iArr;
        this.f = runnable;
    }
}
