package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.ui.m;
public final class ka1 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;

    public ka1(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ojc ojcVar;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                za1 za1Var = (za1) obj;
                if (tLObject != null) {
                    v9d v9dVar = (v9d) tLObject;
                    juc jucVar = new juc();
                    jucVar.messages = v9dVar.messages;
                    jucVar.pts = v9dVar.pts;
                    jucVar.pts_count = v9dVar.pts_count;
                    ezc ezcVar = new ezc();
                    ezcVar.updates.add(jucVar);
                    za1Var.getMessagesController().f4(ezcVar, false);
                    if (v9dVar.offset != 0) {
                        ?? tLMethod = new TLMethod();
                        tLMethod.revoke = z;
                        za1Var.getConnectionsManager().sendRequest(tLMethod, new ka1(za1Var, z, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                nm.h3(new eg7((kv1) obj, tLObject, z, (byte) 10));
                return;
            case 2:
                ab2 ab2Var = (ab2) obj;
                if (tLObject instanceof ezc) {
                    ab2Var.getMessagesController().f4((ezc) tLObject, false);
                    nm.h3(new a6f(ab2Var, z, (byte) 11));
                    return;
                }
                nm.h3(new ta2(ab2Var, (byte) 4));
                return;
            case 3:
                nm.h3(new di((nb2) obj, tL_error, tLObject, this.b, (byte) 9));
                return;
            case 4:
                nm.h3(new eg7((bz4) obj, tLObject, z, (byte) 22));
                return;
            case 5:
                nm.h3(new di((rj5) obj, tL_error, tLObject, this.b, (byte) 21));
                return;
            case 6:
                gj7 gj7Var = (gj7) obj;
                if (tL_error == null) {
                    ezc ezcVar2 = (ezc) tLObject;
                    if (z) {
                        for (int i = 0; i < ezcVar2.updates.size(); i++) {
                            zsc zscVar = ezcVar2.updates.get(i);
                            if ((zscVar instanceof vvc) && (ojcVar = ((vvc) zscVar).poll) != null && !ojcVar.closed) {
                                gj7Var.I0 = System.currentTimeMillis() - 4000;
                            }
                        }
                    }
                    gj7Var.f4(ezcVar2, false);
                    return;
                }
                return;
            case 7:
                nm.h3(new ki7((Object) ((l98) obj), (Object) tL_error, (Object) tLObject, this.b, (byte) 8));
                return;
            case 8:
                m mVar = (m) obj;
                mVar.getClass();
                nm.h3(new ki7((Object) mVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 10));
                return;
            case 9:
                nm.h3(new o28((jf8) obj, tL_error, tLObject, z));
                return;
            case 10:
                sh8 sh8Var = (sh8) obj;
                if (tLObject != null) {
                    nm.h3(new dy6(sh8Var, tLObject, z, (byte) 12));
                    return;
                }
                return;
            case 11:
                q2f q2fVar = (q2f) obj;
                q2fVar.getClass();
                nm.h3(new ki7((Object) q2fVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 19));
                return;
            case 12:
                ((VoIPService) obj).lambda$acknowledgeCall$13(z, tLObject, tL_error);
                return;
            default:
                nm.h3(new c2f((WallpapersListActivity) obj, tLObject, z, (byte) 6));
                return;
        }
    }
}
