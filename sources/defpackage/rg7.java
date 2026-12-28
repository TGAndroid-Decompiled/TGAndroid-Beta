package defpackage;

import android.content.Context;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rg7 implements RequestDelegate {
    public final byte a = 2;
    public final Object b;
    public final long c;
    public final int d;
    public final int e;
    public final long f;
    public final boolean g;
    public final Object h;

    public rg7(gj7 gj7Var, long j, int i, int i2, long j2, boolean z, qo1 qo1Var) {
        this.b = gj7Var;
        this.c = j;
        this.d = i;
        this.e = i2;
        this.f = j2;
        this.g = z;
        this.h = qo1Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                gj7 gj7Var = (gj7) obj2;
                p5c p5cVar = (p5c) obj;
                long j = this.c;
                if (j != 0) {
                    gj7Var.getMessagesStorage().v1(j);
                }
                if (tL_error == null) {
                    w9d w9dVar = (w9d) tLObject;
                    int i = w9dVar.offset;
                    long j2 = this.f;
                    if (i > 0) {
                        gj7Var.W(j2, 0, this.d, this.e, this.g, p5cVar, 0L);
                    }
                    gj7Var.d4(w9dVar.pts, -1, w9dVar.pts_count);
                    xl7 messagesStorage = gj7Var.getMessagesStorage();
                    messagesStorage.a.b(new wk7(messagesStorage, j2, (byte) 4));
                    return;
                }
                return;
            case 1:
                gj7 gj7Var2 = (gj7) obj2;
                qo1 qo1Var = (qo1) obj;
                if (tL_error == null) {
                    w9d w9dVar2 = (w9d) tLObject;
                    gj7Var2.d4(w9dVar2.pts, -1, w9dVar2.pts_count);
                    gj7Var2.getMessagesStorage().a.b(new vh7(gj7Var2, this.c, this.d, this.e, this.f, w9dVar2, this.g, qo1Var));
                    return;
                }
                nm.h3(new av6(qo1Var, (byte) 12));
                return;
            default:
                VoIPGroupNotification.lambda$request$1(this.d, this.c, this.f, this.e, this.g, (Context) obj2, (String) obj, tLObject, tL_error);
                return;
        }
    }

    public rg7(gj7 gj7Var, long j, long j2, int i, int i2, boolean z, p5c p5cVar) {
        this.b = gj7Var;
        this.c = j;
        this.f = j2;
        this.d = i;
        this.e = i2;
        this.g = z;
        this.h = p5cVar;
    }

    public rg7(Context context, int i, long j, String str, long j2, int i2, boolean z) {
        this.d = i;
        this.c = j;
        this.f = j2;
        this.e = i2;
        this.g = z;
        this.b = context;
        this.h = str;
    }
}
