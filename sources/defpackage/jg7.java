package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jg7 implements Runnable {
    public final byte a = 0;
    public final pk7 b;
    public final TLObject c;
    public final long d;

    public jg7(pk7 pk7Var, long j, TLObject tLObject) {
        this.b = pk7Var;
        this.d = j;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLObject tLObject = this.c;
        pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                pk7Var.m0.l(j);
                if (tLObject != null) {
                    TLRPC.TL_messages_peerSettings tL_messages_peerSettings = (TLRPC.TL_messages_peerSettings) tLObject;
                    TLRPC.PeerSettings peerSettings = tL_messages_peerSettings.settings;
                    pk7Var.m4(tL_messages_peerSettings.users, false);
                    pk7Var.f4(tL_messages_peerSettings.chats, false);
                    pk7Var.I4(j, peerSettings);
                    return;
                }
                return;
            default:
                TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                TLRPC.User Z1 = pk7Var.Z1(Long.valueOf(pk7Var.getUserConfig().e()));
                if (Z1 == null) {
                    Z1 = pk7Var.getUserConfig().f();
                    pk7Var.l4(Z1, false, false);
                } else {
                    pk7Var.getUserConfig().v(Z1);
                }
                if (Z1 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Z1);
                    pk7Var.getMessagesStorage().q1(arrayList, null, false, true);
                    if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        Z1.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.has_video = !tL_photos_photo.photo.video_sizes.isEmpty();
                        TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                        TLRPC.Photo photo = tL_photos_photo.photo;
                        userProfilePhoto.photo_id = photo.id;
                        userProfilePhoto.photo_small = uf4.y(photo.sizes, 150, false, null, false).location;
                        Z1.photo.photo_big = uf4.y(tL_photos_photo.photo.sizes, 800, false, null, false).location;
                        Z1.photo.dc_id = tL_photos_photo.photo.dc_id;
                    } else {
                        Z1.photo = new TLRPC.TL_userProfilePhotoEmpty();
                    }
                    TLRPC.UserFull a2 = pk7Var.a2(j);
                    if (a2 != null) {
                        a2.profile_photo = tL_photos_photo.photo;
                        pk7Var.getMessagesStorage().p2(a2, false);
                    }
                    pk7Var.getUserConfig().f().photo = Z1.photo;
                    pk7Var.l4(Z1, false, false);
                    pk7Var.getNotificationCenter().k(49, new Object[0]);
                    xw7 notificationCenter = pk7Var.getNotificationCenter();
                    int i = pk7.w5;
                    notificationCenter.k(2, 1050111);
                    pk7Var.getNotificationCenter().k(2, 2);
                    pk7Var.getUserConfig().u(true);
                    return;
                }
                return;
        }
    }

    public jg7(pk7 pk7Var, TLObject tLObject, long j) {
        this.b = pk7Var;
        this.c = tLObject;
        this.d = j;
    }
}
