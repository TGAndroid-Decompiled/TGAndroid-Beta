package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class bk8 {
    public static void a(TLRPC.Photo photo, TLRPC.User user, boolean z) {
        ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
        boolean z2 = false;
        TLRPC.PhotoSize y = uf4.y(arrayList, 100, false, null, false);
        TLRPC.PhotoSize y2 = uf4.y(arrayList, 1000, false, null, false);
        user.flags |= 32;
        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
        user.photo = tL_userProfilePhoto;
        tL_userProfilePhoto.personal = z;
        tL_userProfilePhoto.photo_id = photo.id;
        ArrayList<TLRPC.VideoSize> arrayList2 = photo.video_sizes;
        if (arrayList2 != null && arrayList2.size() > 0) {
            z2 = true;
        }
        tL_userProfilePhoto.has_video = z2;
        if (y != null) {
            user.photo.photo_small = y.location;
        }
        if (y2 != null) {
            user.photo.photo_big = y2.location;
        }
    }

    public static void b(int i, TLRPC.Photo photo, TLRPC.Photo photo2) {
        TLRPC.PhotoSize y = uf4.y(photo.sizes, 100, false, null, false);
        TLRPC.PhotoSize y2 = uf4.y(photo.sizes, 1000, false, null, false);
        TLRPC.PhotoSize y3 = uf4.y(photo2.sizes, 100, false, null, false);
        TLRPC.PhotoSize y4 = uf4.y(photo2.sizes, 1000, false, null, false);
        if (y3 != null && y != null) {
            uf4.I(i);
            File M = uf4.M(y3, null, true, true);
            uf4.I(i);
            uf4.M(y, null, true, true).renameTo(M);
            StringBuilder sb = new StringBuilder();
            sb.append(y.location.volume_id);
            sb.append("_");
            String l = nu9.l(sb, y.location.local_id, "@50_50");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(y3.location.volume_id);
            sb2.append("_");
            fu5.z().P(l, nu9.l(sb2, y3.location.local_id, "@50_50"), gu5.i(y, photo));
        }
        if (y4 != null && y2 != null) {
            uf4.I(i);
            File M2 = uf4.M(y4, null, true, true);
            uf4.I(i);
            uf4.M(y2, null, true, true).renameTo(M2);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(y2.location.volume_id);
            sb3.append("_");
            String l2 = nu9.l(sb3, y2.location.local_id, "@150_150");
            StringBuilder sb4 = new StringBuilder();
            sb4.append(y4.location.volume_id);
            sb4.append("_");
            fu5.z().P(l2, nu9.l(sb4, y4.location.local_id, "@150_150"), gu5.i(y2, photo));
        }
    }
}
