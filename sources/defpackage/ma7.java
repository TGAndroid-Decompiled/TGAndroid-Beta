package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class ma7 implements RequestDelegate {
    public final byte a;
    public final gg7 b;
    public final long c;

    public ma7(gg7 gg7Var, long j, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = j;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        long j = this.c;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof ihd) {
                    gg7Var.X3(j, (ihd) tLObject);
                    return;
                }
                return;
            case 1:
                if (jxbVar == null) {
                    gg7Var.d4((g8d) tLObject, false);
                }
                if (j != 0) {
                    gg7Var.getMessagesStorage().w1(j);
                    return;
                }
                return;
            case 2:
                if (jxbVar == null) {
                    gg7Var.d4((g8d) tLObject, false);
                }
                if (j != 0) {
                    gg7Var.getMessagesStorage().w1(j);
                    return;
                }
                return;
            case 3:
                if (jxbVar == null) {
                    xkd xkdVar = (xkd) tLObject;
                    gg7Var.b4(xkdVar.pts, -1, xkdVar.pts_count);
                }
                if (j != 0) {
                    gg7Var.getMessagesStorage().w1(j);
                    return;
                }
                return;
            case 4:
                if (jxbVar == null) {
                    pm.h3(new gc7(gg7Var, tLObject, j));
                    return;
                }
                return;
            case 5:
                if (j != 0) {
                    gg7Var.getMessagesStorage().w1(j);
                    return;
                }
                return;
            case 6:
                if (jxbVar == null) {
                    xkd xkdVar2 = (xkd) tLObject;
                    gg7Var.b4(xkdVar2.pts, -1, xkdVar2.pts_count);
                }
                if (j != 0) {
                    gg7Var.getMessagesStorage().w1(j);
                    return;
                }
                return;
            case 7:
                if (j != 0) {
                    gg7Var.getMessagesStorage().w1(j);
                    return;
                } else {
                    gg7Var.getClass();
                    return;
                }
            case 8:
                if (j != 0) {
                    gg7Var.getMessagesStorage().w1(j);
                    return;
                } else {
                    gg7Var.getClass();
                    return;
                }
            case 9:
                gg7Var.getMessagesStorage().w1(j);
                return;
            case 10:
                if (j != 0) {
                    gg7Var.getMessagesStorage().w1(j);
                    return;
                }
                return;
            case 11:
                if (tLObject != null) {
                    jsb jsbVar = (jsb) tLObject;
                    gg7 gg7Var2 = this.b;
                    wi7 messagesStorage = gg7Var2.getMessagesStorage();
                    int i = jsbVar.onlines;
                    tq3 tq3Var = messagesStorage.a;
                    long j2 = this.c;
                    tq3Var.b(new xg7(messagesStorage, i, j2, (byte) 7));
                    pm.h3(new ag6(gg7Var2, j2, jsbVar, (byte) 9));
                    return;
                }
                return;
            case 12:
                if (jxbVar == null) {
                    gg7Var.d4((g8d) tLObject, false);
                }
                if (j != 0) {
                    gg7Var.getMessagesStorage().w1(j);
                    return;
                }
                return;
            case 13:
                if (j != 0) {
                    gg7Var.getMessagesStorage().w1(j);
                }
                if (tLObject != null) {
                    gg7Var.d4((g8d) tLObject, false);
                    return;
                }
                return;
            case 14:
                if (jxbVar == null) {
                    gg7Var.getMessagesController().d4((g8d) tLObject, false);
                    pm.i3(new ce7(gg7Var, j, (byte) 20), 1000L);
                    return;
                }
                return;
            case 15:
                if (jxbVar == null) {
                    gg7Var.getMessagesController().d4((g8d) tLObject, false);
                    pm.i3(new ce7(gg7Var, j, (byte) 19), 1000L);
                    return;
                }
                gg7Var.getClass();
                return;
            case 16:
                if (loa.d(flb.boolTrue, tLObject)) {
                    long j3 = -j;
                    if (gg7Var.P0(j3) == null) {
                        gg7Var.h3(0, j3, true);
                        return;
                    }
                    return;
                } else if (jxbVar != null && jxbVar.code == 400) {
                    gg7Var.h3(0, -j, true);
                    return;
                } else {
                    return;
                }
            default:
                pm.h3(new gc7(gg7Var, j, tLObject));
                return;
        }
    }
}
