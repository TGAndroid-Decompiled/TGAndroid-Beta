package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jd7 implements RequestDelegate {
    public final byte a;
    public final gj7 b;
    public final long c;

    public jd7(gj7 gj7Var, long j, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.c;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof m6d) {
                    gj7Var.Z3(j, (m6d) tLObject);
                    return;
                }
                return;
            case 1:
                if (tL_error == null) {
                    gj7Var.f4((ezc) tLObject, false);
                }
                if (j != 0) {
                    gj7Var.getMessagesStorage().v1(j);
                    return;
                }
                return;
            case 2:
                if (tL_error == null) {
                    gj7Var.f4((ezc) tLObject, false);
                }
                if (j != 0) {
                    gj7Var.getMessagesStorage().v1(j);
                    return;
                }
                return;
            case 3:
                if (tL_error == null) {
                    x9d x9dVar = (x9d) tLObject;
                    gj7Var.d4(x9dVar.pts, -1, x9dVar.pts_count);
                }
                if (j != 0) {
                    gj7Var.getMessagesStorage().v1(j);
                    return;
                }
                return;
            case 4:
                if (tL_error == null) {
                    nm.h3(new af7(gj7Var, tLObject, j));
                    return;
                }
                return;
            case 5:
                if (j != 0) {
                    gj7Var.getMessagesStorage().v1(j);
                    return;
                }
                return;
            case 6:
                if (tL_error == null) {
                    x9d x9dVar2 = (x9d) tLObject;
                    gj7Var.d4(x9dVar2.pts, -1, x9dVar2.pts_count);
                }
                if (j != 0) {
                    gj7Var.getMessagesStorage().v1(j);
                    return;
                }
                return;
            case 7:
                if (j != 0) {
                    gj7Var.getMessagesStorage().v1(j);
                    return;
                } else {
                    gj7Var.getClass();
                    return;
                }
            case 8:
                if (j != 0) {
                    gj7Var.getMessagesStorage().v1(j);
                    return;
                } else {
                    gj7Var.getClass();
                    return;
                }
            case 9:
                gj7Var.getMessagesStorage().v1(j);
                return;
            case 10:
                if (j != 0) {
                    gj7Var.getMessagesStorage().v1(j);
                    return;
                }
                return;
            case 11:
                if (tL_error == null) {
                    gj7Var.f4((ezc) tLObject, false);
                }
                if (j != 0) {
                    gj7Var.getMessagesStorage().v1(j);
                    return;
                }
                return;
            case 12:
                if (tLObject != null) {
                    kwb kwbVar = (kwb) tLObject;
                    gj7 gj7Var2 = this.b;
                    xl7 messagesStorage = gj7Var2.getMessagesStorage();
                    int i = kwbVar.onlines;
                    is3 is3Var = messagesStorage.a;
                    long j2 = this.c;
                    is3Var.b(new wj7(messagesStorage, i, j2, (byte) 7));
                    nm.h3(new ti6(gj7Var2, j2, kwbVar, (byte) 9));
                    return;
                }
                return;
            case 13:
                if (j != 0) {
                    gj7Var.getMessagesStorage().v1(j);
                }
                if (tLObject != null) {
                    gj7Var.f4((ezc) tLObject, false);
                    return;
                }
                return;
            case 14:
                if (tL_error == null) {
                    gj7Var.getMessagesController().f4((ezc) tLObject, false);
                    nm.i3(new fh7(gj7Var, j, (byte) 21), 1000L);
                    return;
                }
                return;
            case 15:
                if (tL_error == null) {
                    gj7Var.getMessagesController().f4((ezc) tLObject, false);
                    nm.i3(new fh7(gj7Var, j, (byte) 19), 1000L);
                    return;
                }
                gj7Var.getClass();
                return;
            case 16:
                if (emb.d(hqb.boolTrue, tLObject)) {
                    long j3 = -j;
                    if (gj7Var.P0(j3) == null) {
                        gj7Var.j3(0, j3, true);
                        return;
                    }
                    return;
                } else if (tL_error != null && tL_error.code == 400) {
                    gj7Var.j3(0, -j, true);
                    return;
                } else {
                    return;
                }
            default:
                nm.h3(new af7(gj7Var, j, tLObject));
                return;
        }
    }
}
