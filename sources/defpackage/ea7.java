package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ea7 implements Runnable {
    public final byte a;
    public final ce7 b;
    public final long c;
    public final long d;
    public final int e;
    public final ArrayList f;

    public ea7(ce7 ce7Var, long j, int i, long j2, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ce7Var;
        this.c = j;
        this.e = i;
        this.d = j2;
        this.f = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.f;
        ce7 ce7Var = this.b;
        switch (b) {
            case 0:
                long j = this.c;
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                long j2 = this.d;
                int i2 = this.e;
                if (i == 0) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) ce7Var.R.f(j2);
                    if (dialog == null) {
                        ce7Var.getMessagesStorage().S1(j2, i2, true, false);
                        return;
                    }
                    int i3 = dialog.unread_poll_votes_count + i2;
                    dialog.unread_poll_votes_count = i3;
                    if (i3 < 0) {
                        dialog.unread_poll_votes_count = 0;
                    }
                    ce7Var.getMessagesStorage().j2(dialog.unread_poll_votes_count, j2, 0L, false);
                    ce7Var.getNotificationCenter().k(306, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(dialog.unread_poll_votes_count), arrayList);
                    return;
                }
                int B = ce7Var.getMessagesController().h4.B(i2, j2, j, true);
                if (B >= 0) {
                    ce7Var.getMessagesStorage().j2(B, j2, j, true);
                    ce7Var.getNotificationCenter().k(306, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(B), arrayList);
                    return;
                }
                return;
            case 1:
                long j3 = this.c;
                int i4 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                long j4 = this.d;
                int i5 = this.e;
                if (i4 == 0) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) ce7Var.R.f(j4);
                    if (dialog2 == null) {
                        ce7Var.getMessagesStorage().S1(j4, i5, true, true);
                        return;
                    }
                    int i6 = dialog2.unread_reactions_count + i5;
                    dialog2.unread_reactions_count = i6;
                    if (i6 < 0) {
                        dialog2.unread_reactions_count = 0;
                    }
                    ce7Var.getMessagesStorage().k2(dialog2.unread_reactions_count, j4, 0L, false);
                    if (ce7Var.v2(j4) || ce7Var.B2(j4) || j4 > 0) {
                        ce7Var.getNotificationCenter().k(305, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(dialog2.unread_reactions_count), arrayList);
                        return;
                    }
                    return;
                }
                int C = ce7Var.getMessagesController().h4.C(i5, j4, j3, true);
                if (C >= 0) {
                    ce7Var.getMessagesStorage().k2(C, j4, j3, true);
                    if (ce7Var.v2(j4) || ce7Var.B2(j4) || j4 > 0) {
                        ce7Var.getNotificationCenter().k(305, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(C), arrayList);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                h1c h1cVar = ce7Var.getMessagesController().h4;
                int i7 = this.e;
                long j5 = this.c;
                long j6 = this.d;
                h1cVar.C(i7, j5, j6, false);
                ce7Var.getMessagesStorage().k2(i7, j5, j6, false);
                ce7Var.getNotificationCenter().k(305, Long.valueOf(j5), Long.valueOf(j6), Integer.valueOf(i7), arrayList);
                return;
            case 3:
                h1c h1cVar2 = ce7Var.getMessagesController().h4;
                int i8 = this.e;
                long j7 = this.c;
                long j8 = this.d;
                h1cVar2.B(i8, j7, j8, false);
                ce7Var.getMessagesStorage().j2(i8, j7, j8, false);
                ce7Var.getNotificationCenter().k(306, Long.valueOf(j7), Long.valueOf(j8), Integer.valueOf(i8), arrayList);
                return;
            case 4:
                ej6 ej6Var = ce7Var.R;
                long j9 = this.c;
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) ej6Var.f(j9);
                int i9 = this.e;
                if (dialog3 == null) {
                    ce7Var.getMessagesStorage().S1(j9, i9, false, false);
                    return;
                }
                dialog3.unread_poll_votes_count = i9;
                rg7 messagesStorage = ce7Var.getMessagesStorage();
                long j10 = this.d;
                messagesStorage.j2(i9, j9, j10, false);
                ce7Var.getNotificationCenter().k(306, Long.valueOf(j9), Long.valueOf(j10), Integer.valueOf(i9), arrayList);
                return;
            case 5:
                h1c h1cVar3 = ce7Var.getMessagesController().h4;
                int i10 = this.e;
                long j11 = this.c;
                long j12 = this.d;
                h1cVar3.C(i10, j11, j12, false);
                ce7Var.getMessagesStorage().k2(i10, j11, j12, false);
                ce7Var.getNotificationCenter().k(305, Long.valueOf(j11), Long.valueOf(j12), Integer.valueOf(i10), arrayList);
                return;
            default:
                ej6 ej6Var2 = ce7Var.R;
                long j13 = this.c;
                TLRPC.Dialog dialog4 = (TLRPC.Dialog) ej6Var2.f(j13);
                int i11 = this.e;
                if (dialog4 == null) {
                    ce7Var.getMessagesStorage().S1(j13, i11, false, true);
                    return;
                }
                dialog4.unread_reactions_count = i11;
                rg7 messagesStorage2 = ce7Var.getMessagesStorage();
                long j14 = this.d;
                messagesStorage2.k2(i11, j13, j14, false);
                ce7Var.getNotificationCenter().k(305, Long.valueOf(j13), Long.valueOf(j14), Integer.valueOf(i11), arrayList);
                return;
        }
    }

    public ea7(ce7 ce7Var, long j, long j2, int i, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ce7Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = arrayList;
    }
}
