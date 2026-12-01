package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class jt6 implements RequestDelegate {
    public final byte a = 1;
    public final sxb b;
    public final long c;
    public final boolean d;
    public final txb e;
    public final Runnable f;
    public final Object g;
    public final Cloneable h;
    public final Serializable i;

    public jt6(ov6 ov6Var, sxb sxbVar, long j, gl6 gl6Var, boolean z, txb txbVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = ov6Var;
        this.b = sxbVar;
        this.c = j;
        this.h = gl6Var;
        this.d = z;
        this.e = txbVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Serializable serializable = this.i;
        txb txbVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        sxb sxbVar = this.b;
        Object obj = this.g;
        switch (b) {
            case 0:
                ov6 ov6Var = (ov6) obj;
                gl6 gl6Var = (gl6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) serializable;
                txb.a(sxbVar);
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
                            iq5.S(arrayList);
                            ov6Var.n(messages_messages.messages, gl6Var, messages_messages.users, messages_messages.chats, j, false);
                            ov6Var.getMessagesStorage().n1(messages_messages.users, messages_messages.chats, true, true);
                            ov6Var.X1(gl6Var, messages_messages.messages, z);
                        }
                    }
                } else {
                    txb.c(txbVar, "messages.getMessages error: " + tL_error.code + " " + tL_error.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    gl.d3(runnable);
                    return;
                }
                return;
            default:
                obb obbVar = (obb) obj;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) serializable;
                int i2 = obbVar.a;
                txb.a(sxbVar);
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        a87 a87Var = (a87) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = tL_stories_stories.stories.size();
                            long j2 = this.c;
                            if (i4 < size2) {
                                if (tL_stories_stories.stories.get(i4).id == obb.d(a87Var)) {
                                    obb.a(i2, j2, a87Var, tL_stories_stories.stories.get(i4));
                                } else {
                                    i4++;
                                }
                            } else {
                                TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                tL_storyItemDeleted.id = obb.d(a87Var);
                                obb.a(i2, j2, a87Var, tL_storyItemDeleted);
                            }
                        }
                        if (z) {
                            obbVar.b.a.c(new y1b(obbVar, arrayList2, (byte) 17));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (tL_error != null) {
                        txb.c(txbVar, "fillMessagesWithStories: getStoriesByID error " + tL_error.code + " " + tL_error.text);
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

    public jt6(obb obbVar, sxb sxbVar, ArrayList arrayList, long j, boolean z, txb txbVar, int[] iArr, Runnable runnable) {
        this.g = obbVar;
        this.b = sxbVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = txbVar;
        this.i = iArr;
        this.f = runnable;
    }
}
