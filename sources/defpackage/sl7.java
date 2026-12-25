package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sl7 implements Runnable {
    public final byte a = 0;
    public final cq7 b;
    public final TLObject c;
    public final long d;

    public sl7(cq7 cq7Var, long j, TLObject tLObject) {
        this.b = cq7Var;
        this.d = j;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLObject tLObject = this.c;
        cq7 cq7Var = this.b;
        switch (b) {
            case 0:
                cq7Var.p0.l(j);
                if (tLObject != null) {
                    TLRPC.TL_messages_peerSettings tL_messages_peerSettings = (TLRPC.TL_messages_peerSettings) tLObject;
                    TLRPC.PeerSettings peerSettings = tL_messages_peerSettings.settings;
                    cq7Var.p4(tL_messages_peerSettings.users, false);
                    cq7Var.i4(tL_messages_peerSettings.chats, false);
                    cq7Var.L4(j, peerSettings);
                    return;
                }
                return;
            default:
                TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                TLRPC.User b2 = cq7Var.b2(Long.valueOf(cq7Var.getUserConfig().e()));
                if (b2 == null) {
                    b2 = cq7Var.getUserConfig().f();
                    cq7Var.o4(b2, false, false);
                } else {
                    cq7Var.getUserConfig().v(b2);
                }
                if (b2 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(b2);
                    cq7Var.getMessagesStorage().q1(arrayList, null, false, true);
                    if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        b2.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.has_video = !tL_photos_photo.photo.video_sizes.isEmpty();
                        TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
                        TLRPC.Photo photo = tL_photos_photo.photo;
                        userProfilePhoto.photo_id = photo.id;
                        userProfilePhoto.photo_small = mk4.y(photo.sizes, 150, false, null, false).location;
                        b2.photo.photo_big = mk4.y(tL_photos_photo.photo.sizes, 800, false, null, false).location;
                        b2.photo.dc_id = tL_photos_photo.photo.dc_id;
                    } else {
                        b2.photo = new TLRPC.TL_userProfilePhotoEmpty();
                    }
                    TLRPC.UserFull c2 = cq7Var.c2(j);
                    if (c2 != null) {
                        c2.profile_photo = tL_photos_photo.photo;
                        cq7Var.getMessagesStorage().p2(c2, false);
                    }
                    cq7Var.getUserConfig().f().photo = b2.photo;
                    cq7Var.o4(b2, false, false);
                    cq7Var.getNotificationCenter().k(49, new Object[0]);
                    v28 notificationCenter = cq7Var.getNotificationCenter();
                    int i = cq7.A5;
                    notificationCenter.k(2, 1050111);
                    cq7Var.getNotificationCenter().k(2, 2);
                    cq7Var.getUserConfig().u(true);
                    return;
                }
                return;
        }
    }

    public sl7(cq7 cq7Var, TLObject tLObject, long j) {
        this.b = cq7Var;
        this.c = tLObject;
        this.d = j;
    }
}
