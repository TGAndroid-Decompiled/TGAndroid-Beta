package defpackage;

import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class boc implements Runnable {
    public final byte a;
    public final Object b;

    public boc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        o3d o3dVar;
        TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData;
        q3d q3dVar = (q3d) this.b;
        int i = q3dVar.a;
        long j = q3dVar.c;
        Iterator it = r3d.a.values().iterator();
        while (true) {
            if (it.hasNext()) {
                o3dVar = (o3d) it.next();
                if (o3dVar.b == i && !o3dVar.k && o3dVar.z != 0) {
                    if (j != 0) {
                        if (o3dVar.o && o3dVar.n == j) {
                            break;
                        }
                    } else if (o3dVar.l == q3dVar.b && o3dVar.d > 0) {
                        break;
                    }
                }
            } else {
                o3dVar = null;
                break;
            }
        }
        if (o3dVar == null) {
            r3d.F();
            return;
        }
        int i2 = o3dVar.b;
        if (j != 0) {
            TL_bots.getProfileWidgetPublicData getprofilewidgetpublicdata = new TL_bots.getProfileWidgetPublicData();
            getprofilewidgetpublicdata.bot = ye7.t1(i2).p1(j);
            getprofilewidgetpublicdata.hash = q3dVar.d;
            tL_messages_getWidgetPublicData = getprofilewidgetpublicdata;
        } else {
            TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData2 = new TLRPC.TL_messages_getWidgetPublicData();
            tL_messages_getWidgetPublicData2.peer = ye7.t1(i2).k1(o3dVar.c);
            tL_messages_getWidgetPublicData2.msg_id = o3dVar.d;
            tL_messages_getWidgetPublicData2.hash = q3dVar.d;
            tL_messages_getWidgetPublicData = tL_messages_getWidgetPublicData2;
        }
        q3dVar.f = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWidgetPublicData, new qs9(q3dVar, (byte) 28));
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.boc.b():void");
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.boc.run():void");
    }
}
