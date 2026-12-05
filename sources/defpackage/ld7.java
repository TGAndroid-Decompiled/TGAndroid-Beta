package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ld7 implements Runnable {
    public final byte a;
    public final kh7 b;
    public final long c;
    public final long d;
    public final int e;
    public final ArrayList f;

    public ld7(kh7 kh7Var, long j, int i, long j2, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = kh7Var;
        this.c = j;
        this.e = i;
        this.d = j2;
        this.f = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.f;
        kh7 kh7Var = this.b;
        switch (b) {
            case 0:
                long j = this.c;
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                long j2 = this.d;
                int i2 = this.e;
                if (i == 0) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) kh7Var.T.f(j2);
                    if (dialog == null) {
                        kh7Var.getMessagesStorage().T1(j2, i2, true, false);
                        return;
                    }
                    int i3 = dialog.unread_poll_votes_count + i2;
                    dialog.unread_poll_votes_count = i3;
                    if (i3 < 0) {
                        dialog.unread_poll_votes_count = 0;
                    }
                    kh7Var.getMessagesStorage().k2(dialog.unread_poll_votes_count, j2, 0L, false);
                    kh7Var.getNotificationCenter().k(308, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(dialog.unread_poll_votes_count), arrayList);
                    return;
                }
                int B = kh7Var.getMessagesController().j4.B(i2, j2, j, true);
                if (B >= 0) {
                    kh7Var.getMessagesStorage().k2(B, j2, j, true);
                    kh7Var.getNotificationCenter().k(308, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(B), arrayList);
                    return;
                }
                return;
            case 1:
                long j3 = this.c;
                int i4 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                long j4 = this.d;
                int i5 = this.e;
                if (i4 == 0) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) kh7Var.T.f(j4);
                    if (dialog2 == null) {
                        kh7Var.getMessagesStorage().T1(j4, i5, true, true);
                        return;
                    }
                    int i6 = dialog2.unread_reactions_count + i5;
                    dialog2.unread_reactions_count = i6;
                    if (i6 < 0) {
                        dialog2.unread_reactions_count = 0;
                    }
                    kh7Var.getMessagesStorage().l2(dialog2.unread_reactions_count, j4, 0L, false);
                    if (kh7Var.v2(j4) || kh7Var.B2(j4) || j4 > 0) {
                        kh7Var.getNotificationCenter().k(307, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(dialog2.unread_reactions_count), arrayList);
                        return;
                    }
                    return;
                }
                int C = kh7Var.getMessagesController().j4.C(i5, j4, j3, true);
                if (C >= 0) {
                    kh7Var.getMessagesStorage().l2(C, j4, j3, true);
                    if (kh7Var.v2(j4) || kh7Var.B2(j4) || j4 > 0) {
                        kh7Var.getNotificationCenter().k(307, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(C), arrayList);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                e6c e6cVar = kh7Var.getMessagesController().j4;
                int i7 = this.e;
                long j5 = this.c;
                long j6 = this.d;
                e6cVar.C(i7, j5, j6, false);
                kh7Var.getMessagesStorage().l2(i7, j5, j6, false);
                kh7Var.getNotificationCenter().k(307, Long.valueOf(j5), Long.valueOf(j6), Integer.valueOf(i7), arrayList);
                return;
            case 3:
                lm6 lm6Var = kh7Var.T;
                long j7 = this.c;
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) lm6Var.f(j7);
                int i8 = this.e;
                if (dialog3 == null) {
                    kh7Var.getMessagesStorage().T1(j7, i8, false, false);
                    return;
                }
                dialog3.unread_poll_votes_count = i8;
                ak7 messagesStorage = kh7Var.getMessagesStorage();
                long j8 = this.d;
                messagesStorage.k2(i8, j7, j8, false);
                kh7Var.getNotificationCenter().k(308, Long.valueOf(j7), Long.valueOf(j8), Integer.valueOf(i8), arrayList);
                return;
            case 4:
                e6c e6cVar2 = kh7Var.getMessagesController().j4;
                int i9 = this.e;
                long j9 = this.c;
                long j10 = this.d;
                e6cVar2.C(i9, j9, j10, false);
                kh7Var.getMessagesStorage().l2(i9, j9, j10, false);
                kh7Var.getNotificationCenter().k(307, Long.valueOf(j9), Long.valueOf(j10), Integer.valueOf(i9), arrayList);
                return;
            case 5:
                lm6 lm6Var2 = kh7Var.T;
                long j11 = this.c;
                TLRPC.Dialog dialog4 = (TLRPC.Dialog) lm6Var2.f(j11);
                int i10 = this.e;
                if (dialog4 == null) {
                    kh7Var.getMessagesStorage().T1(j11, i10, false, true);
                    return;
                }
                dialog4.unread_reactions_count = i10;
                ak7 messagesStorage2 = kh7Var.getMessagesStorage();
                long j12 = this.d;
                messagesStorage2.l2(i10, j11, j12, false);
                kh7Var.getNotificationCenter().k(307, Long.valueOf(j11), Long.valueOf(j12), Integer.valueOf(i10), arrayList);
                return;
            default:
                e6c e6cVar3 = kh7Var.getMessagesController().j4;
                int i11 = this.e;
                long j13 = this.c;
                long j14 = this.d;
                e6cVar3.B(i11, j13, j14, false);
                kh7Var.getMessagesStorage().k2(i11, j13, j14, false);
                kh7Var.getNotificationCenter().k(308, Long.valueOf(j13), Long.valueOf(j14), Integer.valueOf(i11), arrayList);
                return;
        }
    }

    public ld7(kh7 kh7Var, long j, long j2, int i, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = kh7Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = arrayList;
    }
}
