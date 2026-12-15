package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cf7 implements Runnable {
    public final byte a = 0;
    public final mj7 b;
    public final TLObject c;
    public final long d;

    public cf7(mj7 mj7Var, long j, TLObject tLObject) {
        this.b = mj7Var;
        this.d = j;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLObject tLObject = this.c;
        mj7 mj7Var = this.b;
        switch (b) {
            case 0:
                mj7Var.m0.l(j);
                if (tLObject != null) {
                    TLRPC.TL_messages_peerSettings tL_messages_peerSettings = (TLRPC.TL_messages_peerSettings) tLObject;
                    TLRPC.PeerSettings peerSettings = tL_messages_peerSettings.settings;
                    mj7Var.k4(tL_messages_peerSettings.users, false);
                    mj7Var.d4(tL_messages_peerSettings.chats, false);
                    mj7Var.G4(j, peerSettings);
                    return;
                }
                return;
            default:
                TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                TLRPC.User X1 = mj7Var.X1(Long.valueOf(mj7Var.getUserConfig().e()));
                if (X1 == null) {
                    X1 = mj7Var.getUserConfig().f();
                    mj7Var.j4(X1, false, false);
                } else {
                    mj7Var.getUserConfig().v(X1);
                }
                if (X1 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(X1);
                    mj7Var.getMessagesStorage().q1(arrayList, null, false, true);
                    if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        X1.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.has_video = !tL_photos_photo.photo.video_sizes.isEmpty();
                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                        TLRPC.Photo photo = tL_photos_photo.photo;
                        userProfilePhoto.photo_id = photo.id;
                        userProfilePhoto.photo_small = xf4.x(photo.sizes, 150, false, null, false).location;
                        X1.photo.photo_big = xf4.x(tL_photos_photo.photo.sizes, 800, false, null, false).location;
                        X1.photo.dc_id = tL_photos_photo.photo.dc_id;
                    } else {
                        X1.photo = new TLRPC.TL_userProfilePhotoEmpty();
                    }
                    TLRPC.UserFull Y1 = mj7Var.Y1(j);
                    if (Y1 != null) {
                        Y1.profile_photo = tL_photos_photo.photo;
                        mj7Var.getMessagesStorage().p2(Y1, false);
                    }
                    mj7Var.getUserConfig().f().photo = X1.photo;
                    mj7Var.j4(X1, false, false);
                    mj7Var.getNotificationCenter().k(49, new Object[0]);
                    sv7 notificationCenter = mj7Var.getNotificationCenter();
                    int i = mj7.w5;
                    notificationCenter.k(2, 1050111);
                    mj7Var.getNotificationCenter().k(2, 2);
                    mj7Var.getUserConfig().u(true);
                    return;
                }
                return;
        }
    }

    public cf7(mj7 mj7Var, TLObject tLObject, long j) {
        this.b = mj7Var;
        this.c = tLObject;
        this.d = j;
    }
}
