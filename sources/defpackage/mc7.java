package defpackage;

import java.util.ArrayList;
public final class mc7 implements Runnable {
    public final byte a;
    public final gg7 b;
    public final long c;
    public final long d;
    public final int e;
    public final ArrayList f;

    public mc7(gg7 gg7Var, long j, int i, long j2, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = j;
        this.e = i;
        this.d = j2;
        this.f = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.f;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                long j = this.c;
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                long j2 = this.d;
                int i2 = this.e;
                if (i == 0) {
                    qub qubVar = (qub) gg7Var.W.f(j2);
                    if (qubVar == null) {
                        gg7Var.getMessagesStorage().X1(j2, i2, true, false);
                        return;
                    }
                    int i3 = qubVar.unread_poll_votes_count + i2;
                    qubVar.unread_poll_votes_count = i3;
                    if (i3 < 0) {
                        qubVar.unread_poll_votes_count = 0;
                    }
                    gg7Var.getMessagesStorage().p2(qubVar.unread_poll_votes_count, j2, 0L, false);
                    gg7Var.getNotificationCenter().k(312, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(qubVar.unread_poll_votes_count), arrayList);
                    return;
                }
                int C = gg7Var.getMessagesController().m4.C(i2, j2, j, true);
                if (C >= 0) {
                    gg7Var.getMessagesStorage().p2(C, j2, j, true);
                    gg7Var.getNotificationCenter().k(312, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(C), arrayList);
                    return;
                }
                return;
            case 1:
                long j3 = this.c;
                int i4 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                long j4 = this.d;
                int i5 = this.e;
                if (i4 == 0) {
                    qub qubVar2 = (qub) gg7Var.W.f(j4);
                    if (qubVar2 == null) {
                        gg7Var.getMessagesStorage().X1(j4, i5, true, true);
                        return;
                    }
                    int i6 = qubVar2.unread_reactions_count + i5;
                    qubVar2.unread_reactions_count = i6;
                    if (i6 < 0) {
                        qubVar2.unread_reactions_count = 0;
                    }
                    gg7Var.getMessagesStorage().q2(qubVar2.unread_reactions_count, j4, 0L, false);
                    if (gg7Var.z2(j4) || gg7Var.F2(j4) || j4 > 0) {
                        gg7Var.getNotificationCenter().k(311, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(qubVar2.unread_reactions_count), arrayList);
                        return;
                    }
                    return;
                }
                int D = gg7Var.getMessagesController().m4.D(i5, j4, j3, true);
                if (D >= 0) {
                    gg7Var.getMessagesStorage().q2(D, j4, j3, true);
                    if (gg7Var.z2(j4) || gg7Var.F2(j4) || j4 > 0) {
                        gg7Var.getNotificationCenter().k(311, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(D), arrayList);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                r5f r5fVar = gg7Var.getMessagesController().m4;
                int i7 = this.e;
                long j5 = this.c;
                long j6 = this.d;
                r5fVar.D(i7, j5, j6, false);
                gg7Var.getMessagesStorage().q2(i7, j5, j6, false);
                gg7Var.getNotificationCenter().k(311, Long.valueOf(j5), Long.valueOf(j6), Integer.valueOf(i7), arrayList);
                return;
            case 3:
                r5f r5fVar2 = gg7Var.getMessagesController().m4;
                int i8 = this.e;
                long j7 = this.c;
                long j8 = this.d;
                r5fVar2.D(i8, j7, j8, false);
                gg7Var.getMessagesStorage().q2(i8, j7, j8, false);
                gg7Var.getNotificationCenter().k(311, Long.valueOf(j7), Long.valueOf(j8), Integer.valueOf(i8), arrayList);
                return;
            case 4:
                r5f r5fVar3 = gg7Var.getMessagesController().m4;
                int i9 = this.e;
                long j9 = this.c;
                long j10 = this.d;
                r5fVar3.C(i9, j9, j10, false);
                gg7Var.getMessagesStorage().p2(i9, j9, j10, false);
                gg7Var.getNotificationCenter().k(312, Long.valueOf(j9), Long.valueOf(j10), Integer.valueOf(i9), arrayList);
                return;
            case 5:
                bm6 bm6Var = gg7Var.W;
                long j11 = this.c;
                qub qubVar3 = (qub) bm6Var.f(j11);
                int i10 = this.e;
                if (qubVar3 == null) {
                    gg7Var.getMessagesStorage().X1(j11, i10, false, true);
                    return;
                }
                qubVar3.unread_reactions_count = i10;
                wi7 messagesStorage = gg7Var.getMessagesStorage();
                long j12 = this.d;
                messagesStorage.q2(i10, j11, j12, false);
                gg7Var.getNotificationCenter().k(311, Long.valueOf(j11), Long.valueOf(j12), Integer.valueOf(i10), arrayList);
                return;
            default:
                bm6 bm6Var2 = gg7Var.W;
                long j13 = this.c;
                qub qubVar4 = (qub) bm6Var2.f(j13);
                int i11 = this.e;
                if (qubVar4 == null) {
                    gg7Var.getMessagesStorage().X1(j13, i11, false, false);
                    return;
                }
                qubVar4.unread_poll_votes_count = i11;
                wi7 messagesStorage2 = gg7Var.getMessagesStorage();
                long j14 = this.d;
                messagesStorage2.p2(i11, j13, j14, false);
                gg7Var.getNotificationCenter().k(312, Long.valueOf(j13), Long.valueOf(j14), Integer.valueOf(i11), arrayList);
                return;
        }
    }

    public mc7(gg7 gg7Var, long j, long j2, int i, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = arrayList;
    }
}
