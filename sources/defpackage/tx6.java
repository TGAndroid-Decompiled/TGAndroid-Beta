package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class tx6 implements RequestDelegate {
    public final byte a = 1;
    public final wqe b;
    public final long c;
    public final boolean d;
    public final xqe e;
    public final Runnable f;
    public final Object g;
    public final Cloneable h;
    public final Serializable i;

    public tx6(zz6 zz6Var, wqe wqeVar, long j, sp6 sp6Var, boolean z, xqe xqeVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = zz6Var;
        this.b = wqeVar;
        this.c = j;
        this.h = sp6Var;
        this.d = z;
        this.e = xqeVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Serializable serializable = this.i;
        xqe xqeVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        wqe wqeVar = this.b;
        Object obj = this.g;
        switch (b) {
            case 0:
                zz6 zz6Var = (zz6) obj;
                sp6 sp6Var = (sp6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) serializable;
                xqe.a(wqeVar);
                if (tL_error == null) {
                    ifd ifdVar = (ifd) tLObject;
                    int i = 0;
                    while (true) {
                        int size = ifdVar.messages.size();
                        ArrayList<TLRPC.Message> arrayList = ifdVar.messages;
                        long j = this.c;
                        if (i < size) {
                            TLRPC.Message message = arrayList.get(i);
                            if (message.dialog_id == 0) {
                                message.dialog_id = j;
                            }
                            i++;
                        } else {
                            zt5.T(arrayList);
                            zz6Var.o(ifdVar.messages, sp6Var, ifdVar.users, ifdVar.chats, j, false);
                            zz6Var.getMessagesStorage().s1(ifdVar.users, ifdVar.chats, true, true);
                            zz6Var.Y1(sp6Var, ifdVar.messages, z);
                        }
                    }
                } else {
                    xqe.c(xqeVar, "messages.getMessages error: " + tL_error.code + " " + tL_error.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    nm.h3(runnable);
                    return;
                }
                return;
            default:
                igb igbVar = (igb) obj;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) serializable;
                int i2 = igbVar.a;
                xqe.a(wqeVar);
                if (tLObject != null) {
                    okd okdVar = (okd) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        dc7 dc7Var = (dc7) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = okdVar.stories.size();
                            long j2 = this.c;
                            if (i4 < size2) {
                                if (okdVar.stories.get(i4).id == igb.d(dc7Var)) {
                                    igb.a(i2, j2, dc7Var, okdVar.stories.get(i4));
                                } else {
                                    i4++;
                                }
                            } else {
                                TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                tL_storyItemDeleted.id = igb.d(dc7Var);
                                igb.a(i2, j2, dc7Var, tL_storyItemDeleted);
                            }
                        }
                        if (z) {
                            igbVar.b.a.b(new ufb(igbVar, arrayList2, (byte) 3));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (tL_error != null) {
                        xqe.c(xqeVar, "fillMessagesWithStories: getStoriesByID error " + tL_error.code + " " + tL_error.text);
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

    public tx6(igb igbVar, wqe wqeVar, ArrayList arrayList, long j, boolean z, xqe xqeVar, int[] iArr, Runnable runnable) {
        this.g = igbVar;
        this.b = wqeVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = xqeVar;
        this.i = iArr;
        this.f = runnable;
    }
}
