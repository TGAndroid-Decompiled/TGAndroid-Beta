package defpackage;

import android.view.View;
import java.io.File;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.l;
public final class tx implements kl8 {
    public final j2d a;
    public final List b;
    public final l c;

    public tx(l lVar, j2d j2dVar, List list) {
        this.c = lVar;
        this.a = j2dVar;
        this.b = list;
    }

    @Override
    public final boolean a(int i) {
        if (i < this.b.size() && i >= 0 && ly.g(this.a, get(i))) {
            return true;
        }
        return false;
    }

    @Override
    public final File b(int i) {
        TLRPC.Document b;
        TLRPC.PhotoSize y;
        if (i < this.b.size() && i >= 0) {
            TL_iv.PageBlock pageBlock = get(i);
            boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
            j2d j2dVar = this.a;
            if (z) {
                TLRPC.Photo f = ly.f(j2dVar, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
                if (f != null && (y = og4.y(f.sizes, nm.b1(false), false, null, false)) != null) {
                    return ly.c(y);
                }
            } else if ((pageBlock instanceof TL_iv.pageBlockVideo) && (b = ly.b(j2dVar, ((TL_iv.pageBlockVideo) pageBlock).video_id)) != null) {
                return ly.c(b);
            }
        }
        return null;
    }

    @Override
    public final String c(int i) {
        TLObject d = d(i);
        if (d instanceof TLRPC.Photo) {
            d = og4.y(((TLRPC.Photo) d).sizes, nm.b1(false), false, null, false);
        }
        return og4.t(null, d);
    }

    @Override
    public final TLObject d(int i) {
        if (i < this.b.size() && i >= 0) {
            TL_iv.PageBlock pageBlock = get(i);
            boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
            j2d j2dVar = this.a;
            if (z) {
                return ly.f(j2dVar, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
            }
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                return ly.b(j2dVar, ((TL_iv.pageBlockVideo) pageBlock).video_id);
            }
        }
        return null;
    }

    @Override
    public final boolean e(int i) {
        if (i < this.b.size() && i >= 0 && !ly.g(this.a, get(i))) {
            my myVar = this.c.y0[0].c;
            TL_iv.PageBlock pageBlock = get(i);
            myVar.getClass();
            if (my.I(pageBlock) == 5) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final TLRPC.PhotoSize f(TLObject tLObject, int[] iArr) {
        TLRPC.PhotoSize y;
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.PhotoSize y2 = og4.y(((TLRPC.Photo) tLObject).sizes, nm.b1(false), false, null, false);
            if (y2 != null) {
                int i = y2.size;
                iArr[0] = i;
                if (i == 0) {
                    iArr[0] = -1;
                }
                return y2;
            }
            iArr[0] = -1;
            return null;
        } else if (!(tLObject instanceof TLRPC.Document) || (y = og4.y(((TLRPC.Document) tLObject).thumbs, 90, false, null, false)) == null) {
            return null;
        } else {
            int i2 = y.size;
            iArr[0] = i2;
            if (i2 == 0) {
                iArr[0] = -1;
            }
            return y;
        }
    }

    @Override
    public final Object g() {
        return this.a;
    }

    @Override
    public final TL_iv.PageBlock get(int i) {
        return (TL_iv.PageBlock) this.b.get(i);
    }

    @Override
    public final List getAll() {
        return this.b;
    }

    @Override
    public final void h(TL_iv.PageBlock pageBlock) {
        l lVar = this.c;
        int childCount = lVar.y0[0].b.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = lVar.y0[0].b.getChildAt(i);
            if (childAt instanceof yw) {
                yw ywVar = (yw) childAt;
                int indexOf = ywVar.e.items.indexOf(pageBlock);
                if (indexOf != -1) {
                    ywVar.b.x(indexOf, false);
                    return;
                }
            }
        }
    }

    @Override
    public final java.lang.CharSequence i(int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tx.i(int):java.lang.CharSequence");
    }

    @Override
    public final int j() {
        return this.b.size();
    }
}
