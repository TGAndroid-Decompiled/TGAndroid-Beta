package defpackage;

import java.io.File;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public abstract class ly {
    public static TLRPC.Document a(ylc ylcVar, long j) {
        if (ylcVar == null) {
            return null;
        }
        for (int i = 0; i < ylcVar.documents.size(); i++) {
            TLRPC.Document document = ylcVar.documents.get(i);
            if (document.id == j) {
                return document;
            }
        }
        return null;
    }

    public static TLRPC.Document b(j2d j2dVar, long j) {
        if (j2dVar != null && j2dVar.cached_page != null) {
            TLRPC.Document document = j2dVar.document;
            if (document != null && document.id == j) {
                return document;
            }
            for (int i = 0; i < j2dVar.cached_page.documents.size(); i++) {
                TLRPC.Document document2 = j2dVar.cached_page.documents.get(i);
                if (document2.id == j) {
                    return document2;
                }
            }
        }
        return null;
    }

    public static File c(TLObject tLObject) {
        og4.I(b6f.w0);
        File M = og4.M(tLObject, null, false, true);
        if (M != null && M.exists()) {
            return M;
        }
        File M2 = og4.M(tLObject, null, true, true);
        if (M2 != null && M2.exists()) {
            return M2;
        }
        if (M != null) {
            return M;
        }
        return M2;
    }

    public static TLRPC.Photo d(long j, TLObject tLObject) {
        if (tLObject instanceof ylc) {
            return e((ylc) tLObject, j);
        }
        if (tLObject instanceof fhc) {
            fhc fhcVar = (fhc) tLObject;
            for (int i = 0; i < fhcVar.photos.size(); i++) {
                TLRPC.Photo photo = fhcVar.photos.get(i);
                if (photo.id == j) {
                    return photo;
                }
            }
            return null;
        } else if (!(tLObject instanceof j2d)) {
            return null;
        } else {
            return f((j2d) tLObject, j);
        }
    }

    public static TLRPC.Photo e(ylc ylcVar, long j) {
        if (ylcVar == null) {
            return null;
        }
        for (int i = 0; i < ylcVar.photos.size(); i++) {
            TLRPC.Photo photo = ylcVar.photos.get(i);
            if (photo.id == j) {
                return photo;
            }
        }
        return null;
    }

    public static TLRPC.Photo f(j2d j2dVar, long j) {
        if (j2dVar != null && j2dVar.cached_page != null) {
            TLRPC.Photo photo = j2dVar.photo;
            if (photo != null && photo.id == j) {
                return photo;
            }
            for (int i = 0; i < j2dVar.cached_page.photos.size(); i++) {
                TLRPC.Photo photo2 = j2dVar.cached_page.photos.get(i);
                if (photo2.id == j) {
                    return photo2;
                }
            }
        }
        return null;
    }

    public static boolean g(j2d j2dVar, TL_iv.PageBlock pageBlock) {
        TLRPC.Document b;
        if ((pageBlock instanceof TL_iv.pageBlockVideo) && (b = b(j2dVar, ((TL_iv.pageBlockVideo) pageBlock).video_id)) != null) {
            return xa7.X4(b);
        }
        return false;
    }
}
