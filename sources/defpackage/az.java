package defpackage;

import java.io.File;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public abstract class az {
    public static TLRPC.Document a(r7c r7cVar, long j) {
        if (r7cVar == null) {
            return null;
        }
        for (int i = 0; i < r7cVar.documents.size(); i++) {
            TLRPC.Document document = r7cVar.documents.get(i);
            if (document.id == j) {
                return document;
            }
        }
        return null;
    }

    public static TLRPC.Document b(TLRPC.WebPage webPage, long j) {
        if (webPage != null && webPage.cached_page != null) {
            TLRPC.Document document = webPage.document;
            if (document != null && document.id == j) {
                return document;
            }
            for (int i = 0; i < webPage.cached_page.documents.size(); i++) {
                TLRPC.Document document2 = webPage.cached_page.documents.get(i);
                if (document2.id == j) {
                    return document2;
                }
            }
        }
        return null;
    }

    public static File c(TLObject tLObject) {
        hk4.I(mfe.w0);
        File M = hk4.M(tLObject, null, false, true);
        if (M != null && M.exists()) {
            return M;
        }
        File M2 = hk4.M(tLObject, null, true, true);
        if (M2 != null && M2.exists()) {
            return M2;
        }
        if (M != null) {
            return M;
        }
        return M2;
    }

    public static TLRPC.Photo d(long j, TLObject tLObject) {
        if (tLObject instanceof r7c) {
            return e((r7c) tLObject, j);
        }
        if (tLObject instanceof TL_iv.Page) {
            TL_iv.Page page = (TL_iv.Page) tLObject;
            for (int i = 0; i < page.photos.size(); i++) {
                TLRPC.Photo photo = page.photos.get(i);
                if (photo.id == j) {
                    return photo;
                }
            }
            return null;
        } else if (!(tLObject instanceof TLRPC.WebPage)) {
            return null;
        } else {
            return f((TLRPC.WebPage) tLObject, j);
        }
    }

    public static TLRPC.Photo e(r7c r7cVar, long j) {
        if (r7cVar == null) {
            return null;
        }
        for (int i = 0; i < r7cVar.photos.size(); i++) {
            TLRPC.Photo photo = r7cVar.photos.get(i);
            if (photo.id == j) {
                return photo;
            }
        }
        return null;
    }

    public static TLRPC.Photo f(TLRPC.WebPage webPage, long j) {
        if (webPage != null && webPage.cached_page != null) {
            TLRPC.Photo photo = webPage.photo;
            if (photo != null && photo.id == j) {
                return photo;
            }
            for (int i = 0; i < webPage.cached_page.photos.size(); i++) {
                TLRPC.Photo photo2 = webPage.cached_page.photos.get(i);
                if (photo2.id == j) {
                    return photo2;
                }
            }
        }
        return null;
    }

    public static boolean g(TLRPC.WebPage webPage, TL_iv.PageBlock pageBlock) {
        TLRPC.Document b;
        if ((pageBlock instanceof TL_iv.pageBlockVideo) && (b = b(webPage, ((TL_iv.pageBlockVideo) pageBlock).video_id)) != null) {
            return vh7.W4(b);
        }
        return false;
    }
}
