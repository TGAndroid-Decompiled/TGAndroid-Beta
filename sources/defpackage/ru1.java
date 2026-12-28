package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class ru1 implements kl8 {
    public final ylc a;
    public final ArrayList b;
    public final xa7 c;

    public ru1(ylc ylcVar, ArrayList arrayList, xa7 xa7Var) {
        this.a = ylcVar;
        this.b = arrayList;
        this.c = xa7Var;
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
                        return xa7.X4(a);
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
                ylc ylcVar = this.a;
                if (z) {
                    TLRPC.Photo e = ly.e(ylcVar, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
                    if (e != null && (y = og4.y(e.sizes, nm.b1(false), false, null, false)) != null) {
                        return ly.c(y);
                    }
                } else if ((pageBlock instanceof TL_iv.pageBlockVideo) && (a = ly.a(ylcVar, ((TL_iv.pageBlockVideo) pageBlock).video_id)) != null) {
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
            d = og4.y(((TLRPC.Photo) d).sizes, nm.b1(false), false, null, false);
        }
        return og4.t(null, d);
    }

    @Override
    public final TLObject d(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i);
                boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
                ylc ylcVar = this.a;
                if (z) {
                    return ly.e(ylcVar, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
                }
                if (pageBlock instanceof TL_iv.pageBlockVideo) {
                    return ly.a(ylcVar, ((TL_iv.pageBlockVideo) pageBlock).video_id);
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
            TLRPC.PhotoSize y = og4.y(((TLRPC.Photo) tLObject).sizes, nm.b1(false), false, null, false);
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
            TLRPC.PhotoSize y2 = og4.y(document.thumbs, 320, false, null, true);
            if (y2 == null) {
                y2 = og4.y(document.thumbs, 90, false, null, false);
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
        ft9 ft9Var = this.c.z2;
        if (ft9Var != null) {
            ArrayList arrayList = ft9Var.g;
            if (pageBlock != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    bs9 bs9Var = (bs9) arrayList.get(i);
                    if (bs9Var instanceof ss9) {
                        ss9 ss9Var = (ss9) bs9Var;
                        ArrayList arrayList2 = ss9Var.d0;
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            if (((vr9) arrayList2.get(i2)).b == pageBlock) {
                                int max = Math.max(0, Math.min(i2, arrayList2.size() - 1));
                                ValueAnimator valueAnimator = ss9Var.q0;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    ss9Var.q0 = null;
                                }
                                if (ss9Var.g0 != max || ss9Var.h0 != 0.0f) {
                                    ss9Var.g0 = max;
                                    ss9Var.h0 = 0.0f;
                                    ss9Var.i0 = false;
                                    ss9Var.j0 = false;
                                    View view = ss9Var.b0;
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
