package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class pu1 implements nn8 {
    public final TL_iv.RichMessage a;
    public final ArrayList b;
    public final fc7 c;

    public pu1(TL_iv.RichMessage richMessage, ArrayList arrayList, fc7 fc7Var) {
        this.a = richMessage;
        this.b = arrayList;
        this.c = fc7Var;
    }

    @Override
    public final boolean a(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i);
                if (pageBlock instanceof TL_iv.pageBlockVideo) {
                    TLRPC.Document b = zx.b(this.a, ((TL_iv.pageBlockVideo) pageBlock).video_id);
                    if (b != null) {
                        return fc7.U4(b);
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
        TLRPC.Document b;
        TLRPC.PhotoSize y;
        if (i >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i);
                boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
                TL_iv.RichMessage richMessage = this.a;
                if (z) {
                    TLRPC.Photo f = zx.f(richMessage, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
                    if (f != null && (y = uf4.y(f.sizes, bm.b1(false), false, null, false)) != null) {
                        return zx.c(y);
                    }
                } else if ((pageBlock instanceof TL_iv.pageBlockVideo) && (b = zx.b(richMessage, ((TL_iv.pageBlockVideo) pageBlock).video_id)) != null) {
                    return zx.c(b);
                }
            }
        }
        return null;
    }

    @Override
    public final String c(int i) {
        TLObject d = d(i);
        if (d instanceof TLRPC.Photo) {
            d = uf4.y(((TLRPC.Photo) d).sizes, bm.b1(false), false, null, false);
        }
        return uf4.t(null, d);
    }

    @Override
    public final TLObject d(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i);
                boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
                TL_iv.RichMessage richMessage = this.a;
                if (z) {
                    return zx.f(richMessage, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
                }
                if (pageBlock instanceof TL_iv.pageBlockVideo) {
                    return zx.b(richMessage, ((TL_iv.pageBlockVideo) pageBlock).video_id);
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
            TLRPC.PhotoSize y = uf4.y(((TLRPC.Photo) tLObject).sizes, bm.b1(false), false, null, false);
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
            TLRPC.PhotoSize y2 = uf4.y(document.thumbs, 320, false, null, true);
            if (y2 == null) {
                y2 = uf4.y(document.thumbs, 90, false, null, false);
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
        aw9 aw9Var = this.c.z2;
        if (aw9Var != null) {
            ArrayList arrayList = aw9Var.g;
            if (pageBlock != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    wu9 wu9Var = (wu9) arrayList.get(i);
                    if (wu9Var instanceof nv9) {
                        nv9 nv9Var = (nv9) wu9Var;
                        ArrayList arrayList2 = nv9Var.a0;
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            if (((qu9) arrayList2.get(i2)).b == pageBlock) {
                                int max = Math.max(0, Math.min(i2, arrayList2.size() - 1));
                                ValueAnimator valueAnimator = nv9Var.n0;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    nv9Var.n0 = null;
                                }
                                if (nv9Var.d0 != max || nv9Var.e0 != 0.0f) {
                                    nv9Var.d0 = max;
                                    nv9Var.e0 = 0.0f;
                                    nv9Var.f0 = false;
                                    nv9Var.g0 = false;
                                    View view = nv9Var.Y;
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
