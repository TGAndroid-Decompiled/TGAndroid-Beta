package defpackage;

import android.content.Context;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ef7 implements RequestDelegate {
    public final byte a = 2;
    public final Object b;
    public final long c;
    public final int d;
    public final int e;
    public final long f;
    public final boolean g;
    public final Object h;

    public ef7(yg7 yg7Var, long j, int i, int i2, long j2, boolean z, ho1 ho1Var) {
        this.b = yg7Var;
        this.c = j;
        this.d = i;
        this.e = i2;
        this.f = j2;
        this.g = z;
        this.h = ho1Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                yg7 yg7Var = (yg7) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                long j = this.c;
                if (j != 0) {
                    yg7Var.getMessagesStorage().r1(j);
                }
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i = tL_messages_affectedHistory.offset;
                    long j2 = this.f;
                    if (i > 0) {
                        yg7Var.W(j2, 0, this.d, this.e, this.g, inputPeer, 0L);
                    }
                    yg7Var.V3(tL_messages_affectedHistory.pts, -1, tL_messages_affectedHistory.pts_count);
                    oj7 messagesStorage = yg7Var.getMessagesStorage();
                    messagesStorage.a.c(new qi7(messagesStorage, j2, (byte) 4));
                    return;
                }
                return;
            case 1:
                yg7 yg7Var2 = (yg7) obj2;
                ho1 ho1Var = (ho1) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory2 = (TLRPC.TL_messages_affectedHistory) tLObject;
                    yg7Var2.V3(tL_messages_affectedHistory2.pts, -1, tL_messages_affectedHistory2.pts_count);
                    yg7Var2.getMessagesStorage().a.c(new mf7(yg7Var2, this.c, this.d, this.e, this.f, tL_messages_affectedHistory2, this.g, ho1Var));
                    return;
                }
                ol.d3(new nf7(ho1Var, (byte) 0));
                return;
            default:
                VoIPGroupNotification.lambda$request$1(this.d, this.c, this.f, this.e, this.g, (Context) obj2, (String) obj, tLObject, tL_error);
                return;
        }
    }

    public ef7(yg7 yg7Var, long j, long j2, int i, int i2, boolean z, TLRPC.InputPeer inputPeer) {
        this.b = yg7Var;
        this.c = j;
        this.f = j2;
        this.d = i;
        this.e = i2;
        this.g = z;
        this.h = inputPeer;
    }

    public ef7(Context context, int i, long j, String str, long j2, int i2, boolean z) {
        this.d = i;
        this.c = j;
        this.f = j2;
        this.e = i2;
        this.g = z;
        this.b = context;
        this.h = str;
    }
}
