package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class cf7 implements Runnable {
    public final byte a;
    public final mk7 b;
    public final ArrayList c;
    public final long d;

    public cf7(mk7 mk7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = mk7Var;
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
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                cn7 messagesStorage = mk7Var.getMessagesStorage();
                long j4 = this.d;
                ArrayList arrayList2 = this.c;
                mk7Var.getMessagesStorage().Y1(j4, -j4, arrayList2, messagesStorage.U0(j4, arrayList2, false, true, 0, 0));
                return;
            case 1:
                mk7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j3), Boolean.FALSE);
                if (j3 == 0) {
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        dc7 dc7Var = (dc7) mk7Var.a0.get(((Integer) arrayList.get(i2)).intValue());
                        if (dc7Var != null) {
                            dc7Var.Z = true;
                        }
                    }
                    return;
                }
                ArrayList arrayList3 = (ArrayList) mk7Var.X.f(-j3);
                if (arrayList3 != null) {
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        dc7 dc7Var2 = (dc7) arrayList3.get(i3);
                        int size2 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size2) {
                                break;
                            } else if (dc7Var2.j1() == ((Integer) arrayList.get(i4)).intValue()) {
                                dc7Var2.Z = true;
                            } else {
                                i4++;
                            }
                        }
                    }
                    return;
                }
                return;
            case 2:
                nm.h3(new cf7(this.b, this.d, this.c, (byte) 5));
                return;
            case 3:
                if (arrayList != null) {
                    mk7Var.getClass();
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i5);
                        mk7 messagesController = mk7Var.getMessagesController();
                        int i6 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        if (message != null) {
                            i = message.date;
                        } else {
                            i = 0;
                        }
                        long j5 = this.d;
                        if (mk7Var.F2(j5)) {
                            j = gj3.n(tL_forumTopic.from_id);
                        } else {
                            j = tL_forumTopic.id;
                        }
                        messagesController.u3(j5, i6, 0, i, false, j, 0, true, 0);
                        cn7 messagesStorage2 = mk7Var.getMessagesStorage();
                        long j6 = -j5;
                        if (mk7Var.F2(j5)) {
                            j2 = gj3.n(tL_forumTopic.from_id);
                        } else {
                            j2 = tL_forumTopic.id;
                        }
                        messagesStorage2.l2(tL_forumTopic.top_message, 0, j6, j2);
                    }
                }
                mk7Var.getMessagesStorage().a.b(new ei7(mk7Var, (byte) 2));
                return;
            case 4:
                mk7Var.E5(0, -j3, arrayList);
                mk7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            default:
                mk7Var.E5(0, j3, arrayList);
                mk7Var.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public cf7(mk7 mk7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = arrayList;
        this.d = j;
    }
}
