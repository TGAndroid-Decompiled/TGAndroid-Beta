package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bm7 implements Runnable {
    public final byte a = 0;
    public final kq7 b;
    public final TLObject c;
    public final long d;

    public bm7(kq7 kq7Var, long j, TLObject tLObject) {
        this.b = kq7Var;
        this.d = j;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLObject tLObject = this.c;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                kq7Var.p0.l(j);
                if (tLObject != null) {
                    omc omcVar = (omc) tLObject;
                    TLRPC.PeerSettings peerSettings = omcVar.settings;
                    kq7Var.q4(omcVar.users, false);
                    kq7Var.j4(omcVar.chats, false);
                    kq7Var.M4(j, peerSettings);
                    return;
                }
                return;
            default:
                lpc lpcVar = (lpc) tLObject;
                TLRPC.User b2 = kq7Var.b2(Long.valueOf(kq7Var.getUserConfig().e()));
                if (b2 == null) {
                    b2 = kq7Var.getUserConfig().f();
                    kq7Var.p4(b2, false, false);
                } else {
                    kq7Var.getUserConfig().v(b2);
                }
                if (b2 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(b2);
                    kq7Var.getMessagesStorage().r1(arrayList, null, false, true);
                    if (lpcVar.photo instanceof TLRPC.TL_photo) {
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        b2.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.has_video = !lpcVar.photo.video_sizes.isEmpty();
                        TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
                        TLRPC.Photo photo = lpcVar.photo;
                        userProfilePhoto.photo_id = photo.id;
                        userProfilePhoto.photo_small = hk4.y(photo.sizes, 150, false, null, false).location;
                        b2.photo.photo_big = hk4.y(lpcVar.photo.sizes, 800, false, null, false).location;
                        b2.photo.dc_id = lpcVar.photo.dc_id;
                    } else {
                        b2.photo = new TLRPC.TL_userProfilePhotoEmpty();
                    }
                    TLRPC.UserFull c2 = kq7Var.c2(j);
                    if (c2 != null) {
                        c2.profile_photo = lpcVar.photo;
                        kq7Var.getMessagesStorage().q2(c2, false);
                    }
                    kq7Var.getUserConfig().f().photo = b2.photo;
                    kq7Var.p4(b2, false, false);
                    kq7Var.getNotificationCenter().k(49, new Object[0]);
                    e38 notificationCenter = kq7Var.getNotificationCenter();
                    int i = kq7.A5;
                    notificationCenter.k(2, 1050111);
                    kq7Var.getNotificationCenter().k(2, 2);
                    kq7Var.getUserConfig().u(true);
                    return;
                }
                return;
        }
    }

    public bm7(kq7 kq7Var, TLObject tLObject, long j) {
        this.b = kq7Var;
        this.c = tLObject;
        this.d = j;
    }
}
