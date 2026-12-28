package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class af7 implements Runnable {
    public final byte a = 0;
    public final gj7 b;
    public final TLObject c;
    public final long d;

    public af7(gj7 gj7Var, long j, TLObject tLObject) {
        this.b = gj7Var;
        this.d = j;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLObject tLObject = this.c;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                gj7Var.p0.l(j);
                if (tLObject != null) {
                    wcd wcdVar = (wcd) tLObject;
                    kic kicVar = wcdVar.settings;
                    gj7Var.q4(wcdVar.users, false);
                    gj7Var.j4(wcdVar.chats, false);
                    gj7Var.M4(j, kicVar);
                    return;
                }
                return;
            default:
                vgd vgdVar = (vgd) tLObject;
                qzc b2 = gj7Var.b2(Long.valueOf(gj7Var.getUserConfig().e()));
                if (b2 == null) {
                    b2 = gj7Var.getUserConfig().f();
                    gj7Var.p4(b2, false, false);
                } else {
                    gj7Var.getUserConfig().v(b2);
                }
                if (b2 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(b2);
                    gj7Var.getMessagesStorage().r1(arrayList, null, false, true);
                    if (vgdVar.photo instanceof TLRPC.TL_photo) {
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        b2.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.has_video = !vgdVar.photo.video_sizes.isEmpty();
                        TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
                        TLRPC.Photo photo = vgdVar.photo;
                        userProfilePhoto.photo_id = photo.id;
                        userProfilePhoto.photo_small = og4.y(photo.sizes, 150, false, null, false).location;
                        b2.photo.photo_big = og4.y(vgdVar.photo.sizes, 800, false, null, false).location;
                        b2.photo.dc_id = vgdVar.photo.dc_id;
                    } else {
                        b2.photo = new TLRPC.TL_userProfilePhotoEmpty();
                    }
                    rzc c2 = gj7Var.c2(j);
                    if (c2 != null) {
                        c2.profile_photo = vgdVar.photo;
                        gj7Var.getMessagesStorage().q2(c2, false);
                    }
                    gj7Var.getUserConfig().f().photo = b2.photo;
                    gj7Var.p4(b2, false, false);
                    gj7Var.getNotificationCenter().k(49, new Object[0]);
                    yv7 notificationCenter = gj7Var.getNotificationCenter();
                    int i = gj7.A5;
                    notificationCenter.k(2, 1050111);
                    gj7Var.getNotificationCenter().k(2, 2);
                    gj7Var.getUserConfig().u(true);
                    return;
                }
                return;
        }
    }

    public af7(gj7 gj7Var, TLObject tLObject, long j) {
        this.b = gj7Var;
        this.c = tLObject;
        this.d = j;
    }
}
