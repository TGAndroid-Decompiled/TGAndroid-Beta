package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.ui.p;
public final class pb1 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;

    public pb1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.Poll poll;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                gc1 gc1Var = (gc1) obj;
                if (tLObject != null) {
                    tkc tkcVar = (tkc) tLObject;
                    hbc hbcVar = new hbc();
                    hbcVar.messages = tkcVar.messages;
                    hbcVar.pts = tkcVar.pts;
                    hbcVar.pts_count = tkcVar.pts_count;
                    TLRPC.TL_updates tL_updates = new TLRPC.TL_updates();
                    tL_updates.updates.add(hbcVar);
                    gc1Var.getMessagesController().f4(tL_updates, false);
                    if (tkcVar.offset != 0) {
                        ?? tLMethod = new TLMethod();
                        tLMethod.revoke = z;
                        gc1Var.getConnectionsManager().sendRequest(tLMethod, new pb1((byte) 0, gc1Var, z));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                an.h3(new pn7((bx1) obj, tLObject, z, (byte) 10));
                return;
            case 2:
                cd2 cd2Var = (cd2) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    cd2Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    an.h3(new lfe((byte) 11, cd2Var, z));
                    return;
                }
                an.h3(new vc2(cd2Var, (byte) 4));
                return;
            case 3:
                an.h3(new fi((qd2) obj, tL_error, tLObject, this.b, (byte) 9));
                return;
            case 4:
                an.h3(new pn7((b35) obj, tLObject, z, (byte) 22));
                return;
            case 5:
                an.h3(new fi((fp5) obj, tL_error, tLObject, this.b, (byte) 21));
                return;
            case 6:
                kq7 kq7Var = (kq7) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (z) {
                        for (int i = 0; i < updates.updates.size(); i++) {
                            x9c x9cVar = updates.updates.get(i);
                            if ((x9cVar instanceof tcc) && (poll = ((tcc) x9cVar).poll) != null && !poll.closed) {
                                kq7Var.I0 = System.currentTimeMillis() - 4000;
                            }
                        }
                    }
                    kq7Var.f4(updates, false);
                    return;
                }
                return;
            case 7:
                an.h3(new np7((Object) ((hh8) obj), (Object) tL_error, (Object) tLObject, this.b, (byte) 8));
                return;
            case 8:
                p pVar = (p) obj;
                pVar.getClass();
                an.h3(new np7((Object) pVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 10));
                return;
            case 9:
                an.h3(new m98((nn8) obj, tL_error, tLObject, z));
                return;
            case 10:
                bq8 bq8Var = (bq8) obj;
                if (tLObject != null) {
                    an.h3(new y47(bq8Var, tLObject, z, (byte) 12));
                    return;
                }
                return;
            case 11:
                ybe ybeVar = (ybe) obj;
                ybeVar.getClass();
                an.h3(new np7((Object) ybeVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 19));
                return;
            case 12:
                ((VoIPService) obj).lambda$acknowledgeCall$13(z, tLObject, tL_error);
                return;
            default:
                an.h3(new jbe((WallpapersListActivity) obj, tLObject, z, (byte) 6));
                return;
        }
    }
}
