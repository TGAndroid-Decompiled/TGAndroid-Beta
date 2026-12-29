package defpackage;

import java.util.ArrayList;
public final class ng7 implements Runnable {
    public final byte a;
    public final mk7 b;
    public final long c;
    public final long d;
    public final int e;
    public final ArrayList f;

    public ng7(mk7 mk7Var, long j, int i, long j2, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = j;
        this.e = i;
        this.d = j2;
        this.f = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.f;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                long j = this.c;
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                long j2 = this.d;
                int i2 = this.e;
                if (i == 0) {
                    g0c g0cVar = (g0c) mk7Var.W.f(j2);
                    if (g0cVar == null) {
                        mk7Var.getMessagesStorage().X1(j2, i2, true, false);
                        return;
                    }
                    int i3 = g0cVar.unread_poll_votes_count + i2;
                    g0cVar.unread_poll_votes_count = i3;
                    if (i3 < 0) {
                        g0cVar.unread_poll_votes_count = 0;
                    }
                    mk7Var.getMessagesStorage().p2(g0cVar.unread_poll_votes_count, j2, 0L, false);
                    mk7Var.getNotificationCenter().k(312, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(g0cVar.unread_poll_votes_count), arrayList);
                    return;
                }
                int C = mk7Var.getMessagesController().m4.C(i2, j2, j, true);
                if (C >= 0) {
                    mk7Var.getMessagesStorage().p2(C, j2, j, true);
                    mk7Var.getNotificationCenter().k(312, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(C), arrayList);
                    return;
                }
                return;
            case 1:
                long j3 = this.c;
                int i4 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                long j4 = this.d;
                int i5 = this.e;
                if (i4 == 0) {
                    g0c g0cVar2 = (g0c) mk7Var.W.f(j4);
                    if (g0cVar2 == null) {
                        mk7Var.getMessagesStorage().X1(j4, i5, true, true);
                        return;
                    }
                    int i6 = g0cVar2.unread_reactions_count + i5;
                    g0cVar2.unread_reactions_count = i6;
                    if (i6 < 0) {
                        g0cVar2.unread_reactions_count = 0;
                    }
                    mk7Var.getMessagesStorage().q2(g0cVar2.unread_reactions_count, j4, 0L, false);
                    if (mk7Var.z2(j4) || mk7Var.F2(j4) || j4 > 0) {
                        mk7Var.getNotificationCenter().k(311, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(g0cVar2.unread_reactions_count), arrayList);
                        return;
                    }
                    return;
                }
                int D = mk7Var.getMessagesController().m4.D(i5, j4, j3, true);
                if (D >= 0) {
                    mk7Var.getMessagesStorage().q2(D, j4, j3, true);
                    if (mk7Var.z2(j4) || mk7Var.F2(j4) || j4 > 0) {
                        mk7Var.getNotificationCenter().k(311, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(D), arrayList);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                sp6 sp6Var = mk7Var.W;
                long j5 = this.c;
                g0c g0cVar3 = (g0c) sp6Var.f(j5);
                int i7 = this.e;
                if (g0cVar3 == null) {
                    mk7Var.getMessagesStorage().X1(j5, i7, false, true);
                    return;
                }
                g0cVar3.unread_reactions_count = i7;
                cn7 messagesStorage = mk7Var.getMessagesStorage();
                long j6 = this.d;
                messagesStorage.q2(i7, j5, j6, false);
                mk7Var.getNotificationCenter().k(311, Long.valueOf(j5), Long.valueOf(j6), Integer.valueOf(i7), arrayList);
                return;
            case 3:
                sp6 sp6Var2 = mk7Var.W;
                long j7 = this.c;
                g0c g0cVar4 = (g0c) sp6Var2.f(j7);
                int i8 = this.e;
                if (g0cVar4 == null) {
                    mk7Var.getMessagesStorage().X1(j7, i8, false, false);
                    return;
                }
                g0cVar4.unread_poll_votes_count = i8;
                cn7 messagesStorage2 = mk7Var.getMessagesStorage();
                long j8 = this.d;
                messagesStorage2.p2(i8, j7, j8, false);
                mk7Var.getNotificationCenter().k(312, Long.valueOf(j7), Long.valueOf(j8), Integer.valueOf(i8), arrayList);
                return;
            case 4:
                wwe wweVar = mk7Var.getMessagesController().m4;
                int i9 = this.e;
                long j9 = this.c;
                long j10 = this.d;
                wweVar.C(i9, j9, j10, false);
                mk7Var.getMessagesStorage().p2(i9, j9, j10, false);
                mk7Var.getNotificationCenter().k(312, Long.valueOf(j9), Long.valueOf(j10), Integer.valueOf(i9), arrayList);
                return;
            case 5:
                wwe wweVar2 = mk7Var.getMessagesController().m4;
                int i10 = this.e;
                long j11 = this.c;
                long j12 = this.d;
                wweVar2.D(i10, j11, j12, false);
                mk7Var.getMessagesStorage().q2(i10, j11, j12, false);
                mk7Var.getNotificationCenter().k(311, Long.valueOf(j11), Long.valueOf(j12), Integer.valueOf(i10), arrayList);
                return;
            default:
                wwe wweVar3 = mk7Var.getMessagesController().m4;
                int i11 = this.e;
                long j13 = this.c;
                long j14 = this.d;
                wweVar3.D(i11, j13, j14, false);
                mk7Var.getMessagesStorage().q2(i11, j13, j14, false);
                mk7Var.getNotificationCenter().k(311, Long.valueOf(j13), Long.valueOf(j14), Integer.valueOf(i11), arrayList);
                return;
        }
    }

    public ng7(mk7 mk7Var, long j, long j2, int i, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = arrayList;
    }
}
