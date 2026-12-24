package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jl7 implements Runnable {
    public final byte a;
    public final pq7 b;
    public final ArrayList c;
    public final long d;

    public jl7(pq7 pq7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = pq7Var;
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
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                et7 messagesStorage = pq7Var.getMessagesStorage();
                long j4 = this.d;
                ArrayList arrayList2 = this.c;
                pq7Var.getMessagesStorage().W1(j4, -j4, arrayList2, messagesStorage.S0(j4, arrayList2, false, true, 0, 0));
                return;
            case 1:
                pq7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j3), Boolean.FALSE);
                if (j3 == 0) {
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        fi7 fi7Var = (fi7) pq7Var.a0.get(((Integer) arrayList.get(i2)).intValue());
                        if (fi7Var != null) {
                            fi7Var.Z = true;
                        }
                    }
                    return;
                }
                ArrayList arrayList3 = (ArrayList) pq7Var.X.f(-j3);
                if (arrayList3 != null) {
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        fi7 fi7Var2 = (fi7) arrayList3.get(i3);
                        int size2 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size2) {
                                break;
                            } else if (fi7Var2.i1() == ((Integer) arrayList.get(i4)).intValue()) {
                                fi7Var2.Z = true;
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
                    pq7Var.getClass();
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i5);
                        pq7 messagesController = pq7Var.getMessagesController();
                        int i6 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        if (message != null) {
                            i = message.date;
                        } else {
                            i = 0;
                        }
                        long j5 = this.d;
                        if (pq7Var.E2(j5)) {
                            j = km3.n(tL_forumTopic.from_id);
                        } else {
                            j = tL_forumTopic.id;
                        }
                        messagesController.v3(j5, i6, 0, i, false, j, 0, true, 0);
                        et7 messagesStorage2 = pq7Var.getMessagesStorage();
                        long j6 = -j5;
                        if (pq7Var.E2(j5)) {
                            j2 = km3.n(tL_forumTopic.from_id);
                        } else {
                            j2 = tL_forumTopic.id;
                        }
                        messagesStorage2.j2(tL_forumTopic.top_message, 0, j6, j2);
                    }
                }
                pq7Var.getMessagesStorage().a.b(new co7(pq7Var, (byte) 4));
                return;
            case 3:
                pq7Var.E5(0, -j3, arrayList);
                pq7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 4:
                cn.g3(new jl7(this.b, this.d, this.c, (byte) 5));
                return;
            default:
                pq7Var.E5(0, j3, arrayList);
                pq7Var.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public jl7(pq7 pq7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = arrayList;
        this.d = j;
    }
}
