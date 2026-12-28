package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class vd7 implements Runnable {
    public final byte a;
    public final gj7 b;
    public final ArrayList c;
    public final long d;

    public vd7(gj7 gj7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = gj7Var;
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
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                xl7 messagesStorage = gj7Var.getMessagesStorage();
                long j4 = this.d;
                ArrayList arrayList2 = this.c;
                gj7Var.getMessagesStorage().X1(j4, -j4, arrayList2, messagesStorage.T0(j4, arrayList2, false, true, 0, 0));
                return;
            case 1:
                gj7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j3), Boolean.FALSE);
                if (j3 == 0) {
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        xa7 xa7Var = (xa7) gj7Var.a0.get(((Integer) arrayList.get(i2)).intValue());
                        if (xa7Var != null) {
                            xa7Var.Z = true;
                        }
                    }
                    return;
                }
                ArrayList arrayList3 = (ArrayList) gj7Var.X.f(-j3);
                if (arrayList3 != null) {
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        xa7 xa7Var2 = (xa7) arrayList3.get(i3);
                        int size2 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size2) {
                                break;
                            } else if (xa7Var2.j1() == ((Integer) arrayList.get(i4)).intValue()) {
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
                nm.h3(new vd7(this.b, this.d, this.c, (byte) 5));
                return;
            case 3:
                if (arrayList != null) {
                    gj7Var.getClass();
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i5);
                        gj7 messagesController = gj7Var.getMessagesController();
                        int i6 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        if (message != null) {
                            i = message.date;
                        } else {
                            i = 0;
                        }
                        long j5 = this.d;
                        if (gj7Var.F2(j5)) {
                            j = fj3.n(tL_forumTopic.from_id);
                        } else {
                            j = tL_forumTopic.id;
                        }
                        messagesController.w3(j5, i6, 0, i, false, j, 0, true, 0);
                        xl7 messagesStorage2 = gj7Var.getMessagesStorage();
                        long j6 = -j5;
                        if (gj7Var.F2(j5)) {
                            j2 = fj3.n(tL_forumTopic.from_id);
                        } else {
                            j2 = tL_forumTopic.id;
                        }
                        messagesStorage2.k2(tL_forumTopic.top_message, 0, j6, j2);
                    }
                }
                gj7Var.getMessagesStorage().a.b(new yg7(gj7Var, (byte) 2));
                return;
            case 4:
                gj7Var.G5(0, -j3, arrayList);
                gj7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            default:
                gj7Var.G5(0, j3, arrayList);
                gj7Var.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public vd7(gj7 gj7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = arrayList;
        this.d = j;
    }
}
