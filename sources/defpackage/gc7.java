package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gc7 implements Runnable {
    public final byte a = 0;
    public final gg7 b;
    public final TLObject c;
    public final long d;

    public gc7(gg7 gg7Var, long j, TLObject tLObject) {
        this.b = gg7Var;
        this.d = j;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLObject tLObject = this.c;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                gg7Var.p0.l(j);
                if (tLObject != null) {
                    znd zndVar = (znd) tLObject;
                    nnc nncVar = zndVar.settings;
                    gg7Var.o4(zndVar.users, false);
                    gg7Var.h4(zndVar.chats, false);
                    gg7Var.K4(j, nncVar);
                    return;
                }
                return;
            default:
                jsd jsdVar = (jsd) tLObject;
                s8d b2 = gg7Var.b2(Long.valueOf(gg7Var.getUserConfig().e()));
                if (b2 == null) {
                    b2 = gg7Var.getUserConfig().f();
                    gg7Var.n4(b2, false, false);
                } else {
                    gg7Var.getUserConfig().v(b2);
                }
                if (b2 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(b2);
                    gg7Var.getMessagesStorage().s1(arrayList, null, false, true);
                    if (jsdVar.photo instanceof TLRPC.TL_photo) {
                        ?? tLObject2 = new TLObject();
                        b2.photo = tLObject2;
                        tLObject2.has_video = !jsdVar.photo.video_sizes.isEmpty();
                        q9d q9dVar = b2.photo;
                        TLRPC.Photo photo = jsdVar.photo;
                        q9dVar.photo_id = photo.id;
                        q9dVar.photo_small = le4.y(photo.sizes, 150, false, null, false).location;
                        b2.photo.photo_big = le4.y(jsdVar.photo.sizes, 800, false, null, false).location;
                        b2.photo.dc_id = jsdVar.photo.dc_id;
                    } else {
                        b2.photo = new TLObject();
                    }
                    t8d c2 = gg7Var.c2(j);
                    if (c2 != null) {
                        c2.profile_photo = jsdVar.photo;
                        gg7Var.getMessagesStorage().r2(c2, false);
                    }
                    gg7Var.getUserConfig().f().photo = b2.photo;
                    gg7Var.n4(b2, false, false);
                    gg7Var.getNotificationCenter().k(49, new Object[0]);
                    ws7 notificationCenter = gg7Var.getNotificationCenter();
                    int i = gg7.A5;
                    notificationCenter.k(2, 1050111);
                    gg7Var.getNotificationCenter().k(2, 2);
                    gg7Var.getUserConfig().u(true);
                    return;
                }
                return;
        }
    }

    public gc7(gg7 gg7Var, TLObject tLObject, long j) {
        this.b = gg7Var;
        this.c = tLObject;
        this.d = j;
    }
}
