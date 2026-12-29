package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hg7 implements Runnable {
    public final byte a = 0;
    public final mk7 b;
    public final TLObject c;
    public final long d;

    public hg7(mk7 mk7Var, long j, TLObject tLObject) {
        this.b = mk7Var;
        this.d = j;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLObject tLObject = this.c;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                mk7Var.p0.l(j);
                if (tLObject != null) {
                    pfd pfdVar = (pfd) tLObject;
                    clc clcVar = pfdVar.settings;
                    mk7Var.o4(pfdVar.users, false);
                    mk7Var.h4(pfdVar.chats, false);
                    mk7Var.K4(j, clcVar);
                    return;
                }
                return;
            default:
                pjd pjdVar = (pjd) tLObject;
                k2d b2 = mk7Var.b2(Long.valueOf(mk7Var.getUserConfig().e()));
                if (b2 == null) {
                    b2 = mk7Var.getUserConfig().f();
                    mk7Var.n4(b2, false, false);
                } else {
                    mk7Var.getUserConfig().v(b2);
                }
                if (b2 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(b2);
                    mk7Var.getMessagesStorage().s1(arrayList, null, false, true);
                    if (pjdVar.photo instanceof TLRPC.TL_photo) {
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        b2.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.has_video = !pjdVar.photo.video_sizes.isEmpty();
                        TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
                        TLRPC.Photo photo = pjdVar.photo;
                        userProfilePhoto.photo_id = photo.id;
                        userProfilePhoto.photo_small = pg4.y(photo.sizes, 150, false, null, false).location;
                        b2.photo.photo_big = pg4.y(pjdVar.photo.sizes, 800, false, null, false).location;
                        b2.photo.dc_id = pjdVar.photo.dc_id;
                    } else {
                        b2.photo = new TLRPC.TL_userProfilePhotoEmpty();
                    }
                    l2d c2 = mk7Var.c2(j);
                    if (c2 != null) {
                        c2.profile_photo = pjdVar.photo;
                        mk7Var.getMessagesStorage().r2(c2, false);
                    }
                    mk7Var.getUserConfig().f().photo = b2.photo;
                    mk7Var.n4(b2, false, false);
                    mk7Var.getNotificationCenter().k(49, new Object[0]);
                    ex7 notificationCenter = mk7Var.getNotificationCenter();
                    int i = mk7.A5;
                    notificationCenter.k(2, 1050111);
                    mk7Var.getNotificationCenter().k(2, 2);
                    mk7Var.getUserConfig().u(true);
                    return;
                }
                return;
        }
    }

    public hg7(mk7 mk7Var, TLObject tLObject, long j) {
        this.b = mk7Var;
        this.c = tLObject;
        this.d = j;
    }
}
