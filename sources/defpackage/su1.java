package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class su1 implements cn8 {
    public final qoc a;
    public final ArrayList b;
    public final dc7 c;

    public su1(qoc qocVar, ArrayList arrayList, dc7 dc7Var) {
        this.a = qocVar;
        this.b = arrayList;
        this.c = dc7Var;
    }

    @Override
    public final boolean a(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i);
                if (pageBlock instanceof TL_iv.pageBlockVideo) {
                    TLRPC.Document a = ly.a(this.a, ((TL_iv.pageBlockVideo) pageBlock).video_id);
                    if (a != null) {
                        return dc7.Y4(a);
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
                qoc qocVar = this.a;
                if (z) {
                    TLRPC.Photo e = ly.e(qocVar, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
                    if (e != null && (y = pg4.y(e.sizes, nm.b1(false), false, null, false)) != null) {
                        return ly.c(y);
                    }
                } else if ((pageBlock instanceof TL_iv.pageBlockVideo) && (a = ly.a(qocVar, ((TL_iv.pageBlockVideo) pageBlock).video_id)) != null) {
                    return ly.c(a);
                }
            }
        }
        return null;
    }

    @Override
    public final String c(int i) {
        TLObject d = d(i);
        if (d instanceof TLRPC.Photo) {
            d = pg4.y(((TLRPC.Photo) d).sizes, nm.b1(false), false, null, false);
        }
        return pg4.t(null, d);
    }

    @Override
    public final TLObject d(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i);
                boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
                qoc qocVar = this.a;
                if (z) {
                    return ly.e(qocVar, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
                }
                if (pageBlock instanceof TL_iv.pageBlockVideo) {
                    return ly.a(qocVar, ((TL_iv.pageBlockVideo) pageBlock).video_id);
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
            TLRPC.PhotoSize y = pg4.y(((TLRPC.Photo) tLObject).sizes, nm.b1(false), false, null, false);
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
            TLRPC.PhotoSize y2 = pg4.y(document.thumbs, 320, false, null, true);
            if (y2 == null) {
                y2 = pg4.y(document.thumbs, 90, false, null, false);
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
        xu9 xu9Var = this.c.z2;
        if (xu9Var != null) {
            ArrayList arrayList = xu9Var.g;
            if (pageBlock != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    tt9 tt9Var = (tt9) arrayList.get(i);
                    if (tt9Var instanceof ku9) {
                        ku9 ku9Var = (ku9) tt9Var;
                        ArrayList arrayList2 = ku9Var.d0;
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            if (((nt9) arrayList2.get(i2)).b == pageBlock) {
                                int max = Math.max(0, Math.min(i2, arrayList2.size() - 1));
                                ValueAnimator valueAnimator = ku9Var.q0;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    ku9Var.q0 = null;
                                }
                                if (ku9Var.g0 != max || ku9Var.h0 != 0.0f) {
                                    ku9Var.g0 = max;
                                    ku9Var.h0 = 0.0f;
                                    ku9Var.i0 = false;
                                    ku9Var.j0 = false;
                                    View view = ku9Var.b0;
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
