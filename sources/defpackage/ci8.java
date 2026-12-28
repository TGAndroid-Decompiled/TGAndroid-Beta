package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class ci8 {
    public static void a(TLRPC.Photo photo, qzc qzcVar, boolean z) {
        ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
        boolean z2 = false;
        TLRPC.PhotoSize y = og4.y(arrayList, 100, false, null, false);
        TLRPC.PhotoSize y2 = og4.y(arrayList, 1000, false, null, false);
        qzcVar.flags |= 32;
        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
        qzcVar.photo = tL_userProfilePhoto;
        tL_userProfilePhoto.personal = z;
        tL_userProfilePhoto.photo_id = photo.id;
        ArrayList<TLRPC.VideoSize> arrayList2 = photo.video_sizes;
        if (arrayList2 != null && arrayList2.size() > 0) {
            z2 = true;
        }
        tL_userProfilePhoto.has_video = z2;
        if (y != null) {
            qzcVar.photo.photo_small = y.location;
        }
        if (y2 != null) {
            qzcVar.photo.photo_big = y2.location;
        }
    }

    public static void b(int i, TLRPC.Photo photo, TLRPC.Photo photo2) {
        TLRPC.PhotoSize y = og4.y(photo.sizes, 100, false, null, false);
        TLRPC.PhotoSize y2 = og4.y(photo.sizes, 1000, false, null, false);
        TLRPC.PhotoSize y3 = og4.y(photo2.sizes, 100, false, null, false);
        TLRPC.PhotoSize y4 = og4.y(photo2.sizes, 1000, false, null, false);
        if (y3 != null && y != null) {
            og4.I(i);
            File M = og4.M(y3, null, true, true);
            og4.I(i);
            og4.M(y, null, true, true).renameTo(M);
            StringBuilder sb = new StringBuilder();
            sb.append(y.location.volume_id);
            sb.append("_");
            String k = emb.k(sb, y.location.local_id, "@50_50");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(y3.location.volume_id);
            sb2.append("_");
            xt5.z().P(k, emb.k(sb2, y3.location.local_id, "@50_50"), yt5.i(y, photo));
        }
        if (y4 != null && y2 != null) {
            og4.I(i);
            File M2 = og4.M(y4, null, true, true);
            og4.I(i);
            og4.M(y2, null, true, true).renameTo(M2);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(y2.location.volume_id);
            sb3.append("_");
            String k2 = emb.k(sb3, y2.location.local_id, "@150_150");
            StringBuilder sb4 = new StringBuilder();
            sb4.append(y4.location.volume_id);
            sb4.append("_");
            xt5.z().P(k2, emb.k(sb4, y4.location.local_id, "@150_150"), yt5.i(y2, photo));
        }
    }
}
