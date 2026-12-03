package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class te8 {
    public static void a(TLRPC.Photo photo, TLRPC.User user, boolean z) {
        ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
        boolean z2 = false;
        TLRPC.PhotoSize x = pe4.x(arrayList, 100, false, null, false);
        TLRPC.PhotoSize x2 = pe4.x(arrayList, 1000, false, null, false);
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
        if (x != null) {
            user.photo.photo_small = x.location;
        }
        if (x2 != null) {
            user.photo.photo_big = x2.location;
        }
    }

    public static void b(int i, TLRPC.Photo photo, TLRPC.Photo photo2) {
        TLRPC.PhotoSize x = pe4.x(photo.sizes, 100, false, null, false);
        TLRPC.PhotoSize x2 = pe4.x(photo.sizes, 1000, false, null, false);
        TLRPC.PhotoSize x3 = pe4.x(photo2.sizes, 100, false, null, false);
        TLRPC.PhotoSize x4 = pe4.x(photo2.sizes, 1000, false, null, false);
        if (x3 != null && x != null) {
            pe4.H(i);
            File L = pe4.L(x3, null, true, true);
            pe4.H(i);
            pe4.L(x, null, true, true).renameTo(L);
            StringBuilder sb = new StringBuilder();
            sb.append(x.location.volume_id);
            sb.append("_");
            String l = cn9.l(sb, x.location.local_id, "@50_50");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(x3.location.volume_id);
            sb2.append("_");
            br5.z().P(l, cn9.l(sb2, x3.location.local_id, "@50_50"), cr5.i(x, photo));
        }
        if (x4 != null && x2 != null) {
            pe4.H(i);
            File L2 = pe4.L(x4, null, true, true);
            pe4.H(i);
            pe4.L(x2, null, true, true).renameTo(L2);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(x2.location.volume_id);
            sb3.append("_");
            String l2 = cn9.l(sb3, x2.location.local_id, "@150_150");
            StringBuilder sb4 = new StringBuilder();
            sb4.append(x4.location.volume_id);
            sb4.append("_");
            br5.z().P(l2, cn9.l(sb4, x4.location.local_id, "@150_150"), cr5.i(x2, photo));
        }
    }
}
