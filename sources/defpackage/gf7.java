package defpackage;

import java.util.ArrayList;
public final class gf7 implements Runnable {
    public final byte a;
    public final gj7 b;
    public final long c;
    public final long d;
    public final int e;
    public final ArrayList f;

    public gf7(gj7 gj7Var, long j, int i, long j2, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = j;
        this.e = i;
        this.d = j2;
        this.f = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.f;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                long j = this.c;
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                long j2 = this.d;
                int i2 = this.e;
                if (i == 0) {
                    yxb yxbVar = (yxb) gj7Var.W.f(j2);
                    if (yxbVar == null) {
                        gj7Var.getMessagesStorage().W1(j2, i2, true, false);
                        return;
                    }
                    int i3 = yxbVar.unread_poll_votes_count + i2;
                    yxbVar.unread_poll_votes_count = i3;
                    if (i3 < 0) {
                        yxbVar.unread_poll_votes_count = 0;
                    }
                    gj7Var.getMessagesStorage().o2(yxbVar.unread_poll_votes_count, j2, 0L, false);
                    gj7Var.getNotificationCenter().k(312, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(yxbVar.unread_poll_votes_count), arrayList);
                    return;
                }
                int C = gj7Var.getMessagesController().m4.C(i2, j2, j, true);
                if (C >= 0) {
                    gj7Var.getMessagesStorage().o2(C, j2, j, true);
                    gj7Var.getNotificationCenter().k(312, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(C), arrayList);
                    return;
                }
                return;
            case 1:
                long j3 = this.c;
                int i4 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                long j4 = this.d;
                int i5 = this.e;
                if (i4 == 0) {
                    yxb yxbVar2 = (yxb) gj7Var.W.f(j4);
                    if (yxbVar2 == null) {
                        gj7Var.getMessagesStorage().W1(j4, i5, true, true);
                        return;
                    }
                    int i6 = yxbVar2.unread_reactions_count + i5;
                    yxbVar2.unread_reactions_count = i6;
                    if (i6 < 0) {
                        yxbVar2.unread_reactions_count = 0;
                    }
                    gj7Var.getMessagesStorage().p2(yxbVar2.unread_reactions_count, j4, 0L, false);
                    if (gj7Var.z2(j4) || gj7Var.F2(j4) || j4 > 0) {
                        gj7Var.getNotificationCenter().k(311, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(yxbVar2.unread_reactions_count), arrayList);
                        return;
                    }
                    return;
                }
                int D = gj7Var.getMessagesController().m4.D(i5, j4, j3, true);
                if (D >= 0) {
                    gj7Var.getMessagesStorage().p2(D, j4, j3, true);
                    if (gj7Var.z2(j4) || gj7Var.F2(j4) || j4 > 0) {
                        gj7Var.getNotificationCenter().k(311, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(D), arrayList);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                xo6 xo6Var = gj7Var.W;
                long j5 = this.c;
                yxb yxbVar3 = (yxb) xo6Var.f(j5);
                int i7 = this.e;
                if (yxbVar3 == null) {
                    gj7Var.getMessagesStorage().W1(j5, i7, false, true);
                    return;
                }
                yxbVar3.unread_reactions_count = i7;
                xl7 messagesStorage = gj7Var.getMessagesStorage();
                long j6 = this.d;
                messagesStorage.p2(i7, j5, j6, false);
                gj7Var.getNotificationCenter().k(311, Long.valueOf(j5), Long.valueOf(j6), Integer.valueOf(i7), arrayList);
                return;
            case 3:
                xo6 xo6Var2 = gj7Var.W;
                long j7 = this.c;
                yxb yxbVar4 = (yxb) xo6Var2.f(j7);
                int i8 = this.e;
                if (yxbVar4 == null) {
                    gj7Var.getMessagesStorage().W1(j7, i8, false, false);
                    return;
                }
                yxbVar4.unread_poll_votes_count = i8;
                xl7 messagesStorage2 = gj7Var.getMessagesStorage();
                long j8 = this.d;
                messagesStorage2.o2(i8, j7, j8, false);
                gj7Var.getNotificationCenter().k(312, Long.valueOf(j7), Long.valueOf(j8), Integer.valueOf(i8), arrayList);
                return;
            case 4:
                tte tteVar = gj7Var.getMessagesController().m4;
                int i9 = this.e;
                long j9 = this.c;
                long j10 = this.d;
                tteVar.C(i9, j9, j10, false);
                gj7Var.getMessagesStorage().o2(i9, j9, j10, false);
                gj7Var.getNotificationCenter().k(312, Long.valueOf(j9), Long.valueOf(j10), Integer.valueOf(i9), arrayList);
                return;
            case 5:
                tte tteVar2 = gj7Var.getMessagesController().m4;
                int i10 = this.e;
                long j11 = this.c;
                long j12 = this.d;
                tteVar2.D(i10, j11, j12, false);
                gj7Var.getMessagesStorage().p2(i10, j11, j12, false);
                gj7Var.getNotificationCenter().k(311, Long.valueOf(j11), Long.valueOf(j12), Integer.valueOf(i10), arrayList);
                return;
            default:
                tte tteVar3 = gj7Var.getMessagesController().m4;
                int i11 = this.e;
                long j13 = this.c;
                long j14 = this.d;
                tteVar3.D(i11, j13, j14, false);
                gj7Var.getMessagesStorage().p2(i11, j13, j14, false);
                gj7Var.getNotificationCenter().k(311, Long.valueOf(j13), Long.valueOf(j14), Integer.valueOf(i11), arrayList);
                return;
        }
    }

    public gf7(gj7 gj7Var, long j, long j2, int i, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = arrayList;
    }
}
