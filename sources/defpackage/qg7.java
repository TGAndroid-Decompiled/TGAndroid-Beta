package defpackage;

import android.content.Context;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qg7 implements RequestDelegate {
    public final byte a = 2;
    public final Object b;
    public final long c;
    public final int d;
    public final int e;
    public final long f;
    public final boolean g;
    public final Object h;

    public qg7(li7 li7Var, long j, int i, int i2, long j2, boolean z, po1 po1Var) {
        this.b = li7Var;
        this.c = j;
        this.d = i;
        this.e = i2;
        this.f = j2;
        this.g = z;
        this.h = po1Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                li7 li7Var = (li7) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                long j = this.c;
                if (j != 0) {
                    li7Var.getMessagesStorage().s1(j);
                }
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i = tL_messages_affectedHistory.offset;
                    long j2 = this.f;
                    if (i > 0) {
                        li7Var.W(j2, 0, this.d, this.e, this.g, inputPeer, 0L);
                    }
                    li7Var.X3(tL_messages_affectedHistory.pts, -1, tL_messages_affectedHistory.pts_count);
                    zk7 messagesStorage = li7Var.getMessagesStorage();
                    messagesStorage.a.b(new ak7(messagesStorage, j2, (byte) 4));
                    return;
                }
                return;
            case 1:
                li7 li7Var2 = (li7) obj2;
                po1 po1Var = (po1) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory2 = (TLRPC.TL_messages_affectedHistory) tLObject;
                    li7Var2.X3(tL_messages_affectedHistory2.pts, -1, tL_messages_affectedHistory2.pts_count);
                    li7Var2.getMessagesStorage().a.b(new yg7(li7Var2, this.c, this.d, this.e, this.f, tL_messages_affectedHistory2, this.g, po1Var));
                    return;
                }
                am.f3(new qa7(po1Var, (byte) 3));
                return;
            default:
                VoIPGroupNotification.lambda$request$1(this.d, this.c, this.f, this.e, this.g, (Context) obj2, (String) obj, tLObject, tL_error);
                return;
        }
    }

    public qg7(li7 li7Var, long j, long j2, int i, int i2, boolean z, TLRPC.InputPeer inputPeer) {
        this.b = li7Var;
        this.c = j;
        this.f = j2;
        this.d = i;
        this.e = i2;
        this.g = z;
        this.h = inputPeer;
    }

    public qg7(Context context, int i, long j, String str, long j2, int i2, boolean z) {
        this.d = i;
        this.c = j;
        this.f = j2;
        this.e = i2;
        this.g = z;
        this.b = context;
        this.h = str;
    }
}
