package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class lc7 implements Runnable {
    public final byte a;
    public final qh7 b;
    public final ArrayList c;
    public final long d;

    public lc7(qh7 qh7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = qh7Var;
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
        qh7 qh7Var = this.b;
        switch (b) {
            case 0:
                gk7 messagesStorage = qh7Var.getMessagesStorage();
                long j4 = this.d;
                ArrayList arrayList2 = this.c;
                qh7Var.getMessagesStorage().U1(j4, -j4, arrayList2, messagesStorage.Q0(j4, arrayList2, false, true, 0, 0));
                return;
            case 1:
                qh7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j3), Boolean.FALSE);
                if (j3 == 0) {
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        k97 k97Var = (k97) qh7Var.X.get(((Integer) arrayList.get(i2)).intValue());
                        if (k97Var != null) {
                            k97Var.Z = true;
                        }
                    }
                    return;
                }
                ArrayList arrayList3 = (ArrayList) qh7Var.U.f(-j3);
                if (arrayList3 != null) {
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        k97 k97Var2 = (k97) arrayList3.get(i3);
                        int size2 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size2) {
                                break;
                            } else if (k97Var2.f1() == ((Integer) arrayList.get(i4)).intValue()) {
                                k97Var2.Z = true;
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
                    qh7Var.getClass();
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i5);
                        qh7 messagesController = qh7Var.getMessagesController();
                        int i6 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        if (message != null) {
                            i = message.date;
                        } else {
                            i = 0;
                        }
                        long j5 = this.d;
                        if (qh7Var.B2(j5)) {
                            j = ai3.n(tL_forumTopic.from_id);
                        } else {
                            j = tL_forumTopic.id;
                        }
                        messagesController.r3(j5, i6, 0, i, false, j, 0, true, 0);
                        gk7 messagesStorage2 = qh7Var.getMessagesStorage();
                        long j6 = -j5;
                        if (qh7Var.B2(j5)) {
                            j2 = ai3.n(tL_forumTopic.from_id);
                        } else {
                            j2 = tL_forumTopic.id;
                        }
                        messagesStorage2.g2(tL_forumTopic.top_message, 0, j6, j2);
                    }
                }
                qh7Var.getMessagesStorage().a.b(new ef7(qh7Var, (byte) 3));
                return;
            case 3:
                qh7Var.A5(0, -j3, arrayList);
                qh7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 4:
                ul.e3(new lc7(this.b, this.d, this.c, (byte) 5));
                return;
            default:
                qh7Var.A5(0, j3, arrayList);
                qh7Var.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public lc7(qh7 qh7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = qh7Var;
        this.c = arrayList;
        this.d = j;
    }
}
