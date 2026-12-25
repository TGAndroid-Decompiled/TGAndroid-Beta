package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class tk7 implements Runnable {
    public final byte a;
    public final cq7 b;
    public final ArrayList c;
    public final long d;

    public tk7(cq7 cq7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = cq7Var;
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
        cq7 cq7Var = this.b;
        switch (b) {
            case 0:
                qs7 messagesStorage = cq7Var.getMessagesStorage();
                long j4 = this.d;
                ArrayList arrayList2 = this.c;
                cq7Var.getMessagesStorage().W1(j4, -j4, arrayList2, messagesStorage.S0(j4, arrayList2, false, true, 0, 0));
                return;
            case 1:
                cq7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j3), Boolean.FALSE);
                if (j3 == 0) {
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        qh7 qh7Var = (qh7) cq7Var.a0.get(((Integer) arrayList.get(i2)).intValue());
                        if (qh7Var != null) {
                            qh7Var.Z = true;
                        }
                    }
                    return;
                }
                ArrayList arrayList3 = (ArrayList) cq7Var.X.f(-j3);
                if (arrayList3 != null) {
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        qh7 qh7Var2 = (qh7) arrayList3.get(i3);
                        int size2 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size2) {
                                break;
                            } else if (qh7Var2.i1() == ((Integer) arrayList.get(i4)).intValue()) {
                                qh7Var2.Z = true;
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
                    cq7Var.getClass();
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i5);
                        cq7 messagesController = cq7Var.getMessagesController();
                        int i6 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        if (message != null) {
                            i = message.date;
                        } else {
                            i = 0;
                        }
                        long j5 = this.d;
                        if (cq7Var.F2(j5)) {
                            j = im3.n(tL_forumTopic.from_id);
                        } else {
                            j = tL_forumTopic.id;
                        }
                        messagesController.w3(j5, i6, 0, i, false, j, 0, true, 0);
                        qs7 messagesStorage2 = cq7Var.getMessagesStorage();
                        long j6 = -j5;
                        if (cq7Var.F2(j5)) {
                            j2 = im3.n(tL_forumTopic.from_id);
                        } else {
                            j2 = tL_forumTopic.id;
                        }
                        messagesStorage2.j2(tL_forumTopic.top_message, 0, j6, j2);
                    }
                }
                cq7Var.getMessagesStorage().a.b(new on7(cq7Var, (byte) 4));
                return;
            case 3:
                cq7Var.F5(0, -j3, arrayList);
                cq7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 4:
                cn.g3(new tk7(this.b, this.d, this.c, (byte) 5));
                return;
            default:
                cq7Var.F5(0, j3, arrayList);
                cq7Var.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public tk7(cq7 cq7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = cq7Var;
        this.c = arrayList;
        this.d = j;
    }
}
