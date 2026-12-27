package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class gw1 implements vt8 {
    public final r7c a;
    public final ArrayList b;
    public final vh7 c;

    public gw1(r7c r7cVar, ArrayList arrayList, vh7 vh7Var) {
        this.a = r7cVar;
        this.b = arrayList;
        this.c = vh7Var;
    }

    @Override
    public final boolean a(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i);
                if (pageBlock instanceof TL_iv.pageBlockVideo) {
                    TLRPC.Document a = az.a(this.a, ((TL_iv.pageBlockVideo) pageBlock).video_id);
                    if (a != null) {
                        return vh7.W4(a);
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final File b(int i) {
        TLRPC.Document a;
        TLRPC.PhotoSize y;
        if (i >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i);
                boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
                r7c r7cVar = this.a;
                if (z) {
                    TLRPC.Photo e = az.e(r7cVar, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
                    if (e != null && (y = hk4.y(e.sizes, an.b1(false), false, null, false)) != null) {
                        return az.c(y);
                    }
                } else if ((pageBlock instanceof TL_iv.pageBlockVideo) && (a = az.a(r7cVar, ((TL_iv.pageBlockVideo) pageBlock).video_id)) != null) {
                    return az.c(a);
                }
            }
        }
        return null;
    }

    @Override
    public final String c(int i) {
        TLObject d = d(i);
        if (d instanceof TLRPC.Photo) {
            d = hk4.y(((TLRPC.Photo) d).sizes, an.b1(false), false, null, false);
        }
        return hk4.t(null, d);
    }

    @Override
    public final TLObject d(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i);
                boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
                r7c r7cVar = this.a;
                if (z) {
                    return az.e(r7cVar, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
                }
                if (pageBlock instanceof TL_iv.pageBlockVideo) {
                    return az.a(r7cVar, ((TL_iv.pageBlockVideo) pageBlock).video_id);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override
    public final boolean e(int i) {
        return false;
    }

    @Override
    public final TLRPC.PhotoSize f(TLObject tLObject, int[] iArr) {
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.PhotoSize y = hk4.y(((TLRPC.Photo) tLObject).sizes, an.b1(false), false, null, false);
            if (y != null) {
                int i = y.size;
                iArr[0] = i;
                if (i == 0) {
                    iArr[0] = -1;
                }
                return y;
            }
            iArr[0] = -1;
            return null;
        }
        if (tLObject instanceof TLRPC.Document) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            TLRPC.PhotoSize y2 = hk4.y(document.thumbs, 320, false, null, true);
            if (y2 == null) {
                y2 = hk4.y(document.thumbs, 90, false, null, false);
            }
            if (y2 != null) {
                int i2 = y2.size;
                iArr[0] = i2;
                if (i2 == 0) {
                    iArr[0] = -1;
                }
                return y2;
            }
            iArr[0] = -1;
        }
        return null;
    }

    @Override
    public final Object g() {
        return this.c;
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
        m2a m2aVar = this.c.z2;
        if (m2aVar != null) {
            ArrayList arrayList = m2aVar.g;
            if (pageBlock != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    i1a i1aVar = (i1a) arrayList.get(i);
                    if (i1aVar instanceof z1a) {
                        z1a z1aVar = (z1a) i1aVar;
                        ArrayList arrayList2 = z1aVar.d0;
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            if (((c1a) arrayList2.get(i2)).b == pageBlock) {
                                int max = Math.max(0, Math.min(i2, arrayList2.size() - 1));
                                ValueAnimator valueAnimator = z1aVar.q0;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    z1aVar.q0 = null;
                                }
                                if (z1aVar.g0 != max || z1aVar.h0 != 0.0f) {
                                    z1aVar.g0 = max;
                                    z1aVar.h0 = 0.0f;
                                    z1aVar.i0 = false;
                                    z1aVar.j0 = false;
                                    View view = z1aVar.b0;
                                    if (view != null) {
                                        view.invalidate();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                        continue;
                    }
                }
            }
        }
    }

    @Override
    public final CharSequence i(int i) {
        return null;
    }

    @Override
    public final int j() {
        return this.b.size();
    }
}
