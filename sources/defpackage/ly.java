package defpackage;

import java.io.File;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public abstract class ly {
    public static TLRPC.Document a(qoc qocVar, long j) {
        if (qocVar == null) {
            return null;
        }
        for (int i = 0; i < qocVar.documents.size(); i++) {
            TLRPC.Document document = qocVar.documents.get(i);
            if (document.id == j) {
                return document;
            }
        }
        return null;
    }

    public static TLRPC.Document b(d5d d5dVar, long j) {
        if (d5dVar != null && d5dVar.cached_page != null) {
            TLRPC.Document document = d5dVar.document;
            if (document != null && document.id == j) {
                return document;
            }
            for (int i = 0; i < d5dVar.cached_page.documents.size(); i++) {
                TLRPC.Document document2 = d5dVar.cached_page.documents.get(i);
                if (document2.id == j) {
                    return document2;
                }
            }
        }
        return null;
    }

    public static File c(TLObject tLObject) {
        pg4.I(t9f.w0);
        File M = pg4.M(tLObject, null, false, true);
        if (M != null && M.exists()) {
            return M;
        }
        File M2 = pg4.M(tLObject, null, true, true);
        if (M2 != null && M2.exists()) {
            return M2;
        }
        if (M != null) {
            return M;
        }
        return M2;
    }

    public static TLRPC.Photo d(long j, TLObject tLObject) {
        if (tLObject instanceof qoc) {
            return e((qoc) tLObject, j);
        }
        if (tLObject instanceof xjc) {
            xjc xjcVar = (xjc) tLObject;
            for (int i = 0; i < xjcVar.photos.size(); i++) {
                TLRPC.Photo photo = xjcVar.photos.get(i);
                if (photo.id == j) {
                    return photo;
                }
            }
            return null;
        } else if (!(tLObject instanceof d5d)) {
            return null;
        } else {
            return f((d5d) tLObject, j);
        }
    }

    public static TLRPC.Photo e(qoc qocVar, long j) {
        if (qocVar == null) {
            return null;
        }
        for (int i = 0; i < qocVar.photos.size(); i++) {
            TLRPC.Photo photo = qocVar.photos.get(i);
            if (photo.id == j) {
                return photo;
            }
        }
        return null;
    }

    public static TLRPC.Photo f(d5d d5dVar, long j) {
        if (d5dVar != null && d5dVar.cached_page != null) {
            TLRPC.Photo photo = d5dVar.photo;
            if (photo != null && photo.id == j) {
                return photo;
            }
            for (int i = 0; i < d5dVar.cached_page.photos.size(); i++) {
                TLRPC.Photo photo2 = d5dVar.cached_page.photos.get(i);
                if (photo2.id == j) {
                    return photo2;
                }
            }
        }
        return null;
    }

    public static boolean g(d5d d5dVar, TL_iv.PageBlock pageBlock) {
        TLRPC.Document b;
        if ((pageBlock instanceof TL_iv.pageBlockVideo) && (b = b(d5dVar, ((TL_iv.pageBlockVideo) pageBlock).video_id)) != null) {
            return dc7.Y4(b);
        }
        return false;
    }
}
