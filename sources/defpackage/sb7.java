package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class sb7 implements Runnable {
    public final byte a;
    public final zg7 b;
    public final ArrayList c;
    public final long d;

    public sb7(zg7 zg7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = zg7Var;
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
        zg7 zg7Var = this.b;
        switch (b) {
            case 0:
                pj7 messagesStorage = zg7Var.getMessagesStorage();
                long j4 = this.d;
                ArrayList arrayList2 = this.c;
                zg7Var.getMessagesStorage().T1(j4, -j4, arrayList2, messagesStorage.P0(j4, arrayList2, false, true, 0, 0));
                return;
            case 1:
                zg7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j3), Boolean.FALSE);
                if (j3 == 0) {
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        t87 t87Var = (t87) zg7Var.V.get(((Integer) arrayList.get(i2)).intValue());
                        if (t87Var != null) {
                            t87Var.Z = true;
                        }
                    }
                    return;
                }
                ArrayList arrayList3 = (ArrayList) zg7Var.S.f(-j3);
                if (arrayList3 != null) {
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        t87 t87Var2 = (t87) arrayList3.get(i3);
                        int size2 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size2) {
                                break;
                            } else if (t87Var2.e1() == ((Integer) arrayList.get(i4)).intValue()) {
                                t87Var2.Z = true;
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
                    zg7Var.getClass();
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i5);
                        zg7 messagesController = zg7Var.getMessagesController();
                        int i6 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        if (message != null) {
                            i = message.date;
                        } else {
                            i = 0;
                        }
                        long j5 = this.d;
                        if (zg7Var.A2(j5)) {
                            j = uh3.n(tL_forumTopic.from_id);
                        } else {
                            j = tL_forumTopic.id;
                        }
                        messagesController.q3(j5, i6, 0, i, false, j, 0, true, 0);
                        pj7 messagesStorage2 = zg7Var.getMessagesStorage();
                        long j6 = -j5;
                        if (zg7Var.A2(j5)) {
                            j2 = uh3.n(tL_forumTopic.from_id);
                        } else {
                            j2 = tL_forumTopic.id;
                        }
                        messagesStorage2.f2(tL_forumTopic.top_message, 0, j6, j2);
                    }
                }
                zg7Var.getMessagesStorage().a.c(new te7(zg7Var, (byte) 2));
                return;
            case 3:
                zg7Var.y5(0, -j3, arrayList);
                zg7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 4:
                ol.d3(new sb7(this.b, this.d, this.c, (byte) 5));
                return;
            default:
                zg7Var.y5(0, j3, arrayList);
                zg7Var.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public sb7(zg7 zg7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = zg7Var;
        this.c = arrayList;
        this.d = j;
    }
}
