package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class be7 implements Runnable {
    public final byte a;
    public final ij7 b;
    public final ArrayList c;
    public final long d;

    public be7(ij7 ij7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ij7Var;
        this.d = j;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        int i;
        long j;
        long j2;
        byte b = this.a;
        long j3 = this.d;
        ArrayList arrayList = this.c;
        ij7 ij7Var = this.b;
        switch (b) {
            case 0:
                wl7 messagesStorage = ij7Var.getMessagesStorage();
                long j4 = this.d;
                ArrayList arrayList2 = this.c;
                ij7Var.getMessagesStorage().V1(j4, -j4, arrayList2, messagesStorage.R0(j4, arrayList2, false, true, 0, 0));
                return;
            case 1:
                ij7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j3), Boolean.FALSE);
                if (j3 == 0) {
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        xa7 xa7Var = (xa7) ij7Var.X.get(((Integer) arrayList.get(i2)).intValue());
                        if (xa7Var != null) {
                            xa7Var.Z = true;
                        }
                    }
                    return;
                }
                ArrayList arrayList3 = (ArrayList) ij7Var.U.f(-j3);
                if (arrayList3 != null) {
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        xa7 xa7Var2 = (xa7) arrayList3.get(i3);
                        int size2 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size2) {
                                break;
                            } else if (xa7Var2.f1() == ((Integer) arrayList.get(i4)).intValue()) {
                                xa7Var2.Z = true;
                            } else {
                                i4++;
                            }
                        }
                    }
                    return;
                }
                return;
            case 2:
                if (arrayList != null) {
                    ij7Var.getClass();
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i5);
                        ij7 messagesController = ij7Var.getMessagesController();
                        int i6 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        if (message != null) {
                            i = message.date;
                        } else {
                            i = 0;
                        }
                        long j5 = this.d;
                        if (ij7Var.B2(j5)) {
                            j = ri3.n(tL_forumTopic.from_id);
                        } else {
                            j = tL_forumTopic.id;
                        }
                        messagesController.r3(j5, i6, 0, i, false, j, 0, true, 0);
                        wl7 messagesStorage2 = ij7Var.getMessagesStorage();
                        long j6 = -j5;
                        if (ij7Var.B2(j5)) {
                            j2 = ri3.n(tL_forumTopic.from_id);
                        } else {
                            j2 = tL_forumTopic.id;
                        }
                        messagesStorage2.i2(tL_forumTopic.top_message, 0, j6, j2);
                    }
                }
                ij7Var.getMessagesStorage().a.b(new ug7(ij7Var, (byte) 3));
                return;
            case 3:
                ij7Var.A5(0, -j3, arrayList);
                ij7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 4:
                bm.f3(new be7(this.b, this.d, this.c, (byte) 5));
                return;
            default:
                ij7Var.A5(0, j3, arrayList);
                ij7Var.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public be7(ij7 ij7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = ij7Var;
        this.c = arrayList;
        this.d = j;
    }
}
