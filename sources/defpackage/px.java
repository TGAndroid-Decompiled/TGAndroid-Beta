package defpackage;

import android.view.View;
import java.io.File;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.l;
public final class px implements hi8 {
    public final tcd a;
    public final List b;
    public final l c;

    public px(l lVar, tcd tcdVar, List list) {
        this.c = lVar;
        this.a = tcdVar;
        this.b = list;
    }

    @Override
    public final boolean a(int i) {
        if (i < this.b.size() && i >= 0 && hy.g(this.a, get(i))) {
            return true;
        }
        return false;
    }

    @Override
    public final File b(int i) {
        TLRPC.Document b;
        TLRPC.PhotoSize y;
        if (i < this.b.size() && i >= 0) {
            wjc wjcVar = get(i);
            boolean z = wjcVar instanceof jlc;
            tcd tcdVar = this.a;
            if (z) {
                TLRPC.Photo f = hy.f(tcdVar, ((jlc) wjcVar).photo_id);
                if (f != null && (y = le4.y(f.sizes, pm.b1(false), false, null, false)) != null) {
                    return hy.c(y);
                }
            } else if ((wjcVar instanceof wlc) && (b = hy.b(tcdVar, ((wlc) wjcVar).video_id)) != null) {
                return hy.c(b);
            }
        }
        return null;
    }

    @Override
    public final String c(int i) {
        TLObject d = d(i);
        if (d instanceof TLRPC.Photo) {
            d = le4.y(((TLRPC.Photo) d).sizes, pm.b1(false), false, null, false);
        }
        return le4.t(null, d);
    }

    @Override
    public final TLObject d(int i) {
        if (i < this.b.size() && i >= 0) {
            wjc wjcVar = get(i);
            boolean z = wjcVar instanceof jlc;
            tcd tcdVar = this.a;
            if (z) {
                return hy.f(tcdVar, ((jlc) wjcVar).photo_id);
            }
            if (wjcVar instanceof wlc) {
                return hy.b(tcdVar, ((wlc) wjcVar).video_id);
            }
        }
        return null;
    }

    @Override
    public final boolean e(int i) {
        if (i < this.b.size() && i >= 0 && !hy.g(this.a, get(i))) {
            iy iyVar = this.c.y0[0].c;
            wjc wjcVar = get(i);
            iyVar.getClass();
            if (iy.I(wjcVar) == 5) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final TLRPC.PhotoSize f(TLObject tLObject, int[] iArr) {
        TLRPC.PhotoSize y;
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.PhotoSize y2 = le4.y(((TLRPC.Photo) tLObject).sizes, pm.b1(false), false, null, false);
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
        } else if (!(tLObject instanceof TLRPC.Document) || (y = le4.y(((TLRPC.Document) tLObject).thumbs, 90, false, null, false)) == null) {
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
    public final wjc get(int i) {
        return (wjc) this.b.get(i);
    }

    @Override
    public final List getAll() {
        return this.b;
    }

    @Override
    public final void h(wjc wjcVar) {
        l lVar = this.c;
        int childCount = lVar.y0[0].b.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = lVar.y0[0].b.getChildAt(i);
            if (childAt instanceof vw) {
                vw vwVar = (vw) childAt;
                int indexOf = vwVar.e.items.indexOf(wjcVar);
                if (indexOf != -1) {
                    vwVar.b.x(indexOf, false);
                    return;
                }
            }
        }
    }

    @Override
    public final java.lang.CharSequence i(int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.px.i(int):java.lang.CharSequence");
    }

    @Override
    public final int j() {
        return this.b.size();
    }
}
