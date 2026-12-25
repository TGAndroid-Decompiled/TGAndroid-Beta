package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class lw1 implements zs8 {
    public final TL_iv.RichMessage a;
    public final ArrayList b;
    public final qh7 c;

    public lw1(TL_iv.RichMessage richMessage, ArrayList arrayList, qh7 qh7Var) {
        this.a = richMessage;
        this.b = arrayList;
        this.c = qh7Var;
    }

    @Override
    public final boolean a(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i);
                if (pageBlock instanceof TL_iv.pageBlockVideo) {
                    TLRPC.Document b = cz.b(this.a, ((TL_iv.pageBlockVideo) pageBlock).video_id);
                    if (b != null) {
                        return qh7.W4(b);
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
                    TLRPC.Photo f = cz.f(richMessage, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
                    if (f != null && (y = mk4.y(f.sizes, cn.b1(false), false, null, false)) != null) {
                        return cz.c(y);
                    }
                } else if ((pageBlock instanceof TL_iv.pageBlockVideo) && (b = cz.b(richMessage, ((TL_iv.pageBlockVideo) pageBlock).video_id)) != null) {
                    return cz.c(b);
                }
            }
        }
        return null;
    }

    @Override
    public final String c(int i) {
        TLObject d = d(i);
        if (d instanceof TLRPC.Photo) {
            d = mk4.y(((TLRPC.Photo) d).sizes, cn.b1(false), false, null, false);
        }
        return mk4.t(null, d);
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
                    return cz.f(richMessage, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
                }
                if (pageBlock instanceof TL_iv.pageBlockVideo) {
                    return cz.b(richMessage, ((TL_iv.pageBlockVideo) pageBlock).video_id);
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
            TLRPC.PhotoSize y = mk4.y(((TLRPC.Photo) tLObject).sizes, cn.b1(false), false, null, false);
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
            TLRPC.PhotoSize y2 = mk4.y(document.thumbs, 320, false, null, true);
            if (y2 == null) {
                y2 = mk4.y(document.thumbs, 90, false, null, false);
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
        s1a s1aVar = this.c.z2;
        if (s1aVar != null) {
            ArrayList arrayList = s1aVar.g;
            if (pageBlock != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    o0a o0aVar = (o0a) arrayList.get(i);
                    if (o0aVar instanceof f1a) {
                        f1a f1aVar = (f1a) o0aVar;
                        ArrayList arrayList2 = f1aVar.d0;
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            if (((i0a) arrayList2.get(i2)).b == pageBlock) {
                                int max = Math.max(0, Math.min(i2, arrayList2.size() - 1));
                                ValueAnimator valueAnimator = f1aVar.q0;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    f1aVar.q0 = null;
                                }
                                if (f1aVar.g0 != max || f1aVar.h0 != 0.0f) {
                                    f1aVar.g0 = max;
                                    f1aVar.h0 = 0.0f;
                                    f1aVar.i0 = false;
                                    f1aVar.j0 = false;
                                    View view = f1aVar.b0;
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
