package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class nw6 implements RequestDelegate {
    public final byte a = 1;
    public final vne b;
    public final long c;
    public final boolean d;
    public final wne e;
    public final Runnable f;
    public final Object g;
    public final Cloneable h;
    public final Serializable i;

    public nw6(sy6 sy6Var, vne vneVar, long j, xo6 xo6Var, boolean z, wne wneVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = sy6Var;
        this.b = vneVar;
        this.c = j;
        this.h = xo6Var;
        this.d = z;
        this.e = wneVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Serializable serializable = this.i;
        wne wneVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        vne vneVar = this.b;
        Object obj = this.g;
        switch (b) {
            case 0:
                sy6 sy6Var = (sy6) obj;
                xo6 xo6Var = (xo6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) serializable;
                wne.a(vneVar);
                if (tL_error == null) {
                    pcd pcdVar = (pcd) tLObject;
                    int i = 0;
                    while (true) {
                        int size = pcdVar.messages.size();
                        ArrayList<TLRPC.Message> arrayList = pcdVar.messages;
                        long j = this.c;
                        if (i < size) {
                            TLRPC.Message message = arrayList.get(i);
                            if (message.dialog_id == 0) {
                                message.dialog_id = j;
                            }
                            i++;
                        } else {
                            xt5.T(arrayList);
                            sy6Var.o(pcdVar.messages, xo6Var, pcdVar.users, pcdVar.chats, j, false);
                            sy6Var.getMessagesStorage().r1(pcdVar.users, pcdVar.chats, true, true);
                            sy6Var.Y1(xo6Var, pcdVar.messages, z);
                        }
                    }
                } else {
                    wne.c(wneVar, "messages.getMessages error: " + tL_error.code + " " + tL_error.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    nm.h3(runnable);
                    return;
                }
                return;
            default:
                peb pebVar = (peb) obj;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) serializable;
                int i2 = pebVar.a;
                wne.a(vneVar);
                if (tLObject != null) {
                    uhd uhdVar = (uhd) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        xa7 xa7Var = (xa7) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = uhdVar.stories.size();
                            long j2 = this.c;
                            if (i4 < size2) {
                                if (uhdVar.stories.get(i4).id == peb.d(xa7Var)) {
                                    peb.a(i2, j2, xa7Var, uhdVar.stories.get(i4));
                                } else {
                                    i4++;
                                }
                            } else {
                                TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                tL_storyItemDeleted.id = peb.d(xa7Var);
                                peb.a(i2, j2, xa7Var, tL_storyItemDeleted);
                            }
                        }
                        if (z) {
                            pebVar.b.a.b(new r0b(pebVar, arrayList2, (byte) 28));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (tL_error != null) {
                        wne.c(wneVar, "fillMessagesWithStories: getStoriesByID error " + tL_error.code + " " + tL_error.text);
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

    public nw6(peb pebVar, vne vneVar, ArrayList arrayList, long j, boolean z, wne wneVar, int[] iArr, Runnable runnable) {
        this.g = pebVar;
        this.b = vneVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = wneVar;
        this.i = iArr;
        this.f = runnable;
    }
}
