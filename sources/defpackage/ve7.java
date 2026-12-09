package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ve7 implements Runnable {
    public final byte a;
    public final xi7 b;
    public final long c;
    public final long d;
    public final int e;
    public final ArrayList f;

    public ve7(xi7 xi7Var, long j, int i, long j2, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = xi7Var;
        this.c = j;
        this.e = i;
        this.d = j2;
        this.f = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.f;
        xi7 xi7Var = this.b;
        switch (b) {
            case 0:
                long j = this.c;
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                long j2 = this.d;
                int i2 = this.e;
                if (i == 0) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) xi7Var.T.f(j2);
                    if (dialog == null) {
                        xi7Var.getMessagesStorage().T1(j2, i2, true, false);
                        return;
                    }
                    int i3 = dialog.unread_poll_votes_count + i2;
                    dialog.unread_poll_votes_count = i3;
                    if (i3 < 0) {
                        dialog.unread_poll_votes_count = 0;
                    }
                    xi7Var.getMessagesStorage().k2(dialog.unread_poll_votes_count, j2, 0L, false);
                    xi7Var.getNotificationCenter().k(308, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(dialog.unread_poll_votes_count), arrayList);
                    return;
                }
                int B = xi7Var.getMessagesController().j4.B(i2, j2, j, true);
                if (B >= 0) {
                    xi7Var.getMessagesStorage().k2(B, j2, j, true);
                    xi7Var.getNotificationCenter().k(308, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(B), arrayList);
                    return;
                }
                return;
            case 1:
                long j3 = this.c;
                int i4 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                long j4 = this.d;
                int i5 = this.e;
                if (i4 == 0) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) xi7Var.T.f(j4);
                    if (dialog2 == null) {
                        xi7Var.getMessagesStorage().T1(j4, i5, true, true);
                        return;
                    }
                    int i6 = dialog2.unread_reactions_count + i5;
                    dialog2.unread_reactions_count = i6;
                    if (i6 < 0) {
                        dialog2.unread_reactions_count = 0;
                    }
                    xi7Var.getMessagesStorage().l2(dialog2.unread_reactions_count, j4, 0L, false);
                    if (xi7Var.v2(j4) || xi7Var.B2(j4) || j4 > 0) {
                        xi7Var.getNotificationCenter().k(307, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(dialog2.unread_reactions_count), arrayList);
                        return;
                    }
                    return;
                }
                int C = xi7Var.getMessagesController().j4.C(i5, j4, j3, true);
                if (C >= 0) {
                    xi7Var.getMessagesStorage().l2(C, j4, j3, true);
                    if (xi7Var.v2(j4) || xi7Var.B2(j4) || j4 > 0) {
                        xi7Var.getNotificationCenter().k(307, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(C), arrayList);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                f7c f7cVar = xi7Var.getMessagesController().j4;
                int i7 = this.e;
                long j5 = this.c;
                long j6 = this.d;
                f7cVar.B(i7, j5, j6, false);
                xi7Var.getMessagesStorage().k2(i7, j5, j6, false);
                xi7Var.getNotificationCenter().k(308, Long.valueOf(j5), Long.valueOf(j6), Integer.valueOf(i7), arrayList);
                return;
            case 3:
                wn6 wn6Var = xi7Var.T;
                long j7 = this.c;
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) wn6Var.f(j7);
                int i8 = this.e;
                if (dialog3 == null) {
                    xi7Var.getMessagesStorage().T1(j7, i8, false, true);
                    return;
                }
                dialog3.unread_reactions_count = i8;
                ml7 messagesStorage = xi7Var.getMessagesStorage();
                long j8 = this.d;
                messagesStorage.l2(i8, j7, j8, false);
                xi7Var.getNotificationCenter().k(307, Long.valueOf(j7), Long.valueOf(j8), Integer.valueOf(i8), arrayList);
                return;
            case 4:
                wn6 wn6Var2 = xi7Var.T;
                long j9 = this.c;
                TLRPC.Dialog dialog4 = (TLRPC.Dialog) wn6Var2.f(j9);
                int i9 = this.e;
                if (dialog4 == null) {
                    xi7Var.getMessagesStorage().T1(j9, i9, false, false);
                    return;
                }
                dialog4.unread_poll_votes_count = i9;
                ml7 messagesStorage2 = xi7Var.getMessagesStorage();
                long j10 = this.d;
                messagesStorage2.k2(i9, j9, j10, false);
                xi7Var.getNotificationCenter().k(308, Long.valueOf(j9), Long.valueOf(j10), Integer.valueOf(i9), arrayList);
                return;
            case 5:
                f7c f7cVar2 = xi7Var.getMessagesController().j4;
                int i10 = this.e;
                long j11 = this.c;
                long j12 = this.d;
                f7cVar2.C(i10, j11, j12, false);
                xi7Var.getMessagesStorage().l2(i10, j11, j12, false);
                xi7Var.getNotificationCenter().k(307, Long.valueOf(j11), Long.valueOf(j12), Integer.valueOf(i10), arrayList);
                return;
            default:
                f7c f7cVar3 = xi7Var.getMessagesController().j4;
                int i11 = this.e;
                long j13 = this.c;
                long j14 = this.d;
                f7cVar3.C(i11, j13, j14, false);
                xi7Var.getMessagesStorage().l2(i11, j13, j14, false);
                xi7Var.getNotificationCenter().k(307, Long.valueOf(j13), Long.valueOf(j14), Integer.valueOf(i11), arrayList);
                return;
        }
    }

    public ve7(xi7 xi7Var, long j, long j2, int i, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = xi7Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = arrayList;
    }
}
