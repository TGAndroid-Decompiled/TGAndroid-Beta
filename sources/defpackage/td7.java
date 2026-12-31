package defpackage;

import android.content.Context;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class td7 implements RequestDelegate {
    public final byte a = 2;
    public final Object b;
    public final long c;
    public final int d;
    public final int e;
    public final long f;
    public final boolean g;
    public final Object h;

    public td7(gg7 gg7Var, long j, int i, int i2, long j2, boolean z, zn1 zn1Var) {
        this.b = gg7Var;
        this.c = j;
        this.d = i;
        this.e = i2;
        this.f = j2;
        this.g = z;
        this.h = zn1Var;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                gg7 gg7Var = (gg7) obj2;
                h4c h4cVar = (h4c) obj;
                long j = this.c;
                if (j != 0) {
                    gg7Var.getMessagesStorage().w1(j);
                }
                if (jxbVar == null) {
                    wkd wkdVar = (wkd) tLObject;
                    int i = wkdVar.offset;
                    long j2 = this.f;
                    if (i > 0) {
                        gg7Var.W(j2, 0, this.d, this.e, this.g, h4cVar, 0L);
                    }
                    gg7Var.b4(wkdVar.pts, -1, wkdVar.pts_count);
                    wi7 messagesStorage = gg7Var.getMessagesStorage();
                    messagesStorage.a.b(new yh7(messagesStorage, j2, (byte) 4));
                    return;
                }
                return;
            case 1:
                gg7 gg7Var2 = (gg7) obj2;
                zn1 zn1Var = (zn1) obj;
                if (jxbVar == null) {
                    wkd wkdVar2 = (wkd) tLObject;
                    gg7Var2.b4(wkdVar2.pts, -1, wkdVar2.pts_count);
                    gg7Var2.getMessagesStorage().a.b(new we7(gg7Var2, this.c, this.d, this.e, this.f, wkdVar2, this.g, zn1Var));
                    return;
                }
                pm.h3(new pt6(zn1Var, (byte) 11));
                return;
            default:
                VoIPGroupNotification.lambda$request$1(this.d, this.c, this.f, this.e, this.g, (Context) obj2, (String) obj, tLObject, jxbVar);
                return;
        }
    }

    public td7(gg7 gg7Var, long j, long j2, int i, int i2, boolean z, h4c h4cVar) {
        this.b = gg7Var;
        this.c = j;
        this.f = j2;
        this.d = i;
        this.e = i2;
        this.g = z;
        this.h = h4cVar;
    }

    public td7(Context context, int i, long j, String str, long j2, int i2, boolean z) {
        this.d = i;
        this.c = j;
        this.f = j2;
        this.e = i2;
        this.g = z;
        this.b = context;
        this.h = str;
    }
}
