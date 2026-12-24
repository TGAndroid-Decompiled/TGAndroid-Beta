package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jm7 implements Runnable {
    public final byte a = 0;
    public final pq7 b;
    public final TLObject c;
    public final long d;

    public jm7(pq7 pq7Var, long j, TLObject tLObject) {
        this.b = pq7Var;
        this.d = j;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLObject tLObject = this.c;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                pq7Var.p0.l(j);
                if (tLObject != null) {
                    TLRPC.TL_messages_peerSettings tL_messages_peerSettings = (TLRPC.TL_messages_peerSettings) tLObject;
                    TLRPC.PeerSettings peerSettings = tL_messages_peerSettings.settings;
                    pq7Var.o4(tL_messages_peerSettings.users, false);
                    pq7Var.h4(tL_messages_peerSettings.chats, false);
                    pq7Var.K4(j, peerSettings);
                    return;
                }
                return;
            default:
                TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                TLRPC.User a2 = pq7Var.a2(Long.valueOf(pq7Var.getUserConfig().e()));
                if (a2 == null) {
                    a2 = pq7Var.getUserConfig().f();
                    pq7Var.n4(a2, false, false);
                } else {
                    pq7Var.getUserConfig().v(a2);
                }
                if (a2 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(a2);
                    pq7Var.getMessagesStorage().q1(arrayList, null, false, true);
                    if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        a2.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.has_video = !tL_photos_photo.photo.video_sizes.isEmpty();
                        TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                        TLRPC.Photo photo = tL_photos_photo.photo;
                        userProfilePhoto.photo_id = photo.id;
                        userProfilePhoto.photo_small = ok4.y(photo.sizes, 150, false, null, false).location;
                        a2.photo.photo_big = ok4.y(tL_photos_photo.photo.sizes, 800, false, null, false).location;
                        a2.photo.dc_id = tL_photos_photo.photo.dc_id;
                    } else {
                        a2.photo = new TLRPC.TL_userProfilePhotoEmpty();
                    }
                    TLRPC.UserFull b2 = pq7Var.b2(j);
                    if (b2 != null) {
                        b2.profile_photo = tL_photos_photo.photo;
                        pq7Var.getMessagesStorage().p2(b2, false);
                    }
                    pq7Var.getUserConfig().f().photo = a2.photo;
                    pq7Var.n4(a2, false, false);
                    pq7Var.getNotificationCenter().k(49, new Object[0]);
                    j38 notificationCenter = pq7Var.getNotificationCenter();
                    int i = pq7.A5;
                    notificationCenter.k(2, 1050111);
                    pq7Var.getNotificationCenter().k(2, 2);
                    pq7Var.getUserConfig().u(true);
                    return;
                }
                return;
        }
    }

    public jm7(pq7 pq7Var, TLObject tLObject, long j) {
        this.b = pq7Var;
        this.c = tLObject;
        this.d = j;
    }
}
