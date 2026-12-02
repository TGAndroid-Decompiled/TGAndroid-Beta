package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class ru1 implements ei8 {
    public final TL_iv.RichMessage a;
    public final ArrayList b;
    public final t87 c;

    public ru1(TL_iv.RichMessage richMessage, ArrayList arrayList, t87 t87Var) {
        this.a = richMessage;
        this.b = arrayList;
        this.c = t87Var;
    }

    @Override
    public final boolean a(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i);
                if (pageBlock instanceof TL_iv.pageBlockVideo) {
                    TLRPC.Document b = ox.b(this.a, ((TL_iv.pageBlockVideo) pageBlock).video_id);
                    if (b != null) {
                        return t87.J4(b);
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
        TLRPC.PhotoSize x;
        if (i >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i);
                boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
                TL_iv.RichMessage richMessage = this.a;
                if (z) {
                    TLRPC.Photo f = ox.f(richMessage, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
                    if (f != null && (x = qe4.x(f.sizes, ol.Z0(false), false, null, false)) != null) {
                        return ox.c(x);
                    }
                } else if ((pageBlock instanceof TL_iv.pageBlockVideo) && (b = ox.b(richMessage, ((TL_iv.pageBlockVideo) pageBlock).video_id)) != null) {
                    return ox.c(b);
                }
            }
        }
        return null;
    }

    @Override
    public final String c(int i) {
        TLObject d = d(i);
        if (d instanceof TLRPC.Photo) {
            d = qe4.x(((TLRPC.Photo) d).sizes, ol.Z0(false), false, null, false);
        }
        return qe4.s(null, d);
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
                    return ox.f(richMessage, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
                }
                if (pageBlock instanceof TL_iv.pageBlockVideo) {
                    return ox.b(richMessage, ((TL_iv.pageBlockVideo) pageBlock).video_id);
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
            TLRPC.PhotoSize x = qe4.x(((TLRPC.Photo) tLObject).sizes, ol.Z0(false), false, null, false);
            if (x != null) {
                int i = x.size;
                iArr[0] = i;
                if (i == 0) {
                    iArr[0] = -1;
                }
                return x;
            }
            iArr[0] = -1;
            return null;
        }
        if (tLObject instanceof TLRPC.Document) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            TLRPC.PhotoSize x2 = qe4.x(document.thumbs, 320, false, null, true);
            if (x2 == null) {
                x2 = qe4.x(document.thumbs, 90, false, null, false);
            }
            if (x2 != null) {
                int i2 = x2.size;
                iArr[0] = i2;
                if (i2 == 0) {
                    iArr[0] = -1;
                }
                return x2;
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
        rq9 rq9Var = this.c.y2;
        if (rq9Var != null) {
            ArrayList arrayList = rq9Var.g;
            if (pageBlock != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    np9 np9Var = (np9) arrayList.get(i);
                    if (np9Var instanceof eq9) {
                        eq9 eq9Var = (eq9) np9Var;
                        ArrayList arrayList2 = eq9Var.a0;
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            if (((hp9) arrayList2.get(i2)).b == pageBlock) {
                                int max = Math.max(0, Math.min(i2, arrayList2.size() - 1));
                                ValueAnimator valueAnimator = eq9Var.n0;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    eq9Var.n0 = null;
                                }
                                if (eq9Var.d0 != max || eq9Var.e0 != 0.0f) {
                                    eq9Var.d0 = max;
                                    eq9Var.e0 = 0.0f;
                                    eq9Var.f0 = false;
                                    eq9Var.g0 = false;
                                    View view = eq9Var.Y;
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
