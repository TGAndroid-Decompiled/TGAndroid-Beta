package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.ui.m;
public final class la1 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;

    public la1(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gmc gmcVar;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ab1 ab1Var = (ab1) obj;
                if (tLObject != null) {
                    pcd pcdVar = (pcd) tLObject;
                    bxc bxcVar = new bxc();
                    bxcVar.messages = pcdVar.messages;
                    bxcVar.pts = pcdVar.pts;
                    bxcVar.pts_count = pcdVar.pts_count;
                    y1d y1dVar = new y1d();
                    y1dVar.updates.add(bxcVar);
                    ab1Var.getMessagesController().d4(y1dVar, false);
                    if (pcdVar.offset != 0) {
                        ?? tLMethod = new TLMethod();
                        tLMethod.revoke = z;
                        ab1Var.getConnectionsManager().sendRequest(tLMethod, new la1(ab1Var, z, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                nm.h3(new lh7((kv1) obj, tLObject, z, (byte) 10));
                return;
            case 2:
                bb2 bb2Var = (bb2) obj;
                if (tLObject instanceof y1d) {
                    bb2Var.getMessagesController().d4((y1d) tLObject, false);
                    nm.h3(new s9f(bb2Var, z, (byte) 11));
                    return;
                }
                nm.h3(new ua2(bb2Var, (byte) 4));
                return;
            case 3:
                nm.h3(new di((ob2) obj, tL_error, tLObject, this.b, (byte) 9));
                return;
            case 4:
                nm.h3(new lh7((cz4) obj, tLObject, z, (byte) 22));
                return;
            case 5:
                nm.h3(new di((tj5) obj, tL_error, tLObject, this.b, (byte) 21));
                return;
            case 6:
                mk7 mk7Var = (mk7) obj;
                if (tL_error == null) {
                    y1d y1dVar2 = (y1d) tLObject;
                    if (z) {
                        for (int i = 0; i < y1dVar2.updates.size(); i++) {
                            rvc rvcVar = y1dVar2.updates.get(i);
                            if ((rvcVar instanceof oyc) && (gmcVar = ((oyc) rvcVar).poll) != null && !gmcVar.closed) {
                                mk7Var.I0 = System.currentTimeMillis() - 4000;
                            }
                        }
                    }
                    mk7Var.d4(y1dVar2, false);
                    return;
                }
                return;
            case 7:
                nm.h3(new pj7((Object) ((db8) obj), (Object) tL_error, (Object) tLObject, this.b, (byte) 8));
                return;
            case 8:
                m mVar = (m) obj;
                mVar.getClass();
                nm.h3(new pj7((Object) mVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 10));
                return;
            case 9:
                nm.h3(new s28((bh8) obj, tL_error, tLObject, z));
                return;
            case 10:
                kj8 kj8Var = (kj8) obj;
                if (tLObject != null) {
                    nm.h3(new kz6(kj8Var, tLObject, z, (byte) 12));
                    return;
                }
                return;
            case 11:
                i6f i6fVar = (i6f) obj;
                i6fVar.getClass();
                nm.h3(new pj7((Object) i6fVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 19));
                return;
            case 12:
                ((VoIPService) obj).lambda$acknowledgeCall$13(z, tLObject, tL_error);
                return;
            default:
                nm.h3(new u5f((WallpapersListActivity) obj, tLObject, z, (byte) 6));
                return;
        }
    }
}
