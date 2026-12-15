package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bf7 implements Runnable {
    public final byte a = 0;
    public final lj7 b;
    public final TLObject c;
    public final long d;

    public bf7(lj7 lj7Var, long j, TLObject tLObject) {
        this.b = lj7Var;
        this.d = j;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLObject tLObject = this.c;
        lj7 lj7Var = this.b;
        switch (b) {
            case 0:
                lj7Var.m0.l(j);
                if (tLObject != null) {
                    TLRPC.TL_messages_peerSettings tL_messages_peerSettings = (TLRPC.TL_messages_peerSettings) tLObject;
                    TLRPC.PeerSettings peerSettings = tL_messages_peerSettings.settings;
                    lj7Var.k4(tL_messages_peerSettings.users, false);
                    lj7Var.d4(tL_messages_peerSettings.chats, false);
                    lj7Var.G4(j, peerSettings);
                    return;
                }
                return;
            default:
                TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                TLRPC.User X1 = lj7Var.X1(Long.valueOf(lj7Var.getUserConfig().e()));
                if (X1 == null) {
                    X1 = lj7Var.getUserConfig().f();
                    lj7Var.j4(X1, false, false);
                } else {
                    lj7Var.getUserConfig().v(X1);
                }
                if (X1 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(X1);
                    lj7Var.getMessagesStorage().q1(arrayList, null, false, true);
                    if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        X1.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.has_video = !tL_photos_photo.photo.video_sizes.isEmpty();
                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                        TLRPC.Photo photo = tL_photos_photo.photo;
                        userProfilePhoto.photo_id = photo.id;
                        userProfilePhoto.photo_small = wf4.x(photo.sizes, 150, false, null, false).location;
                        X1.photo.photo_big = wf4.x(tL_photos_photo.photo.sizes, 800, false, null, false).location;
                        X1.photo.dc_id = tL_photos_photo.photo.dc_id;
                    } else {
                        X1.photo = new TLRPC.TL_userProfilePhotoEmpty();
                    }
                    TLRPC.UserFull Y1 = lj7Var.Y1(j);
                    if (Y1 != null) {
                        Y1.profile_photo = tL_photos_photo.photo;
                        lj7Var.getMessagesStorage().p2(Y1, false);
                    }
                    lj7Var.getUserConfig().f().photo = X1.photo;
                    lj7Var.j4(X1, false, false);
                    lj7Var.getNotificationCenter().k(49, new Object[0]);
                    rv7 notificationCenter = lj7Var.getNotificationCenter();
                    int i = lj7.w5;
                    notificationCenter.k(2, 1050111);
                    lj7Var.getNotificationCenter().k(2, 2);
                    lj7Var.getUserConfig().u(true);
                    return;
                }
                return;
        }
    }

    public bf7(lj7 lj7Var, TLObject tLObject, long j) {
        this.b = lj7Var;
        this.c = tLObject;
        this.d = j;
    }
}
