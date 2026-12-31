package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ut1 implements hi8 {
    public final trc a;
    public final ArrayList b;
    public final z77 c;

    public ut1(trc trcVar, ArrayList arrayList, z77 z77Var) {
        this.a = trcVar;
        this.b = arrayList;
        this.c = z77Var;
    }

    @Override
    public final boolean a(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                wjc wjcVar = (wjc) arrayList.get(i);
                if (wjcVar instanceof wlc) {
                    TLRPC.Document a = hy.a(this.a, ((wlc) wjcVar).video_id);
                    if (a != null) {
                        return z77.Y4(a);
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
                wjc wjcVar = (wjc) arrayList.get(i);
                boolean z = wjcVar instanceof jlc;
                trc trcVar = this.a;
                if (z) {
                    TLRPC.Photo e = hy.e(trcVar, ((jlc) wjcVar).photo_id);
                    if (e != null && (y = le4.y(e.sizes, pm.b1(false), false, null, false)) != null) {
                        return hy.c(y);
                    }
                } else if ((wjcVar instanceof wlc) && (a = hy.a(trcVar, ((wlc) wjcVar).video_id)) != null) {
                    return hy.c(a);
                }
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
        if (i >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                wjc wjcVar = (wjc) arrayList.get(i);
                boolean z = wjcVar instanceof jlc;
                trc trcVar = this.a;
                if (z) {
                    return hy.e(trcVar, ((jlc) wjcVar).photo_id);
                }
                if (wjcVar instanceof wlc) {
                    return hy.a(trcVar, ((wlc) wjcVar).video_id);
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
            TLRPC.PhotoSize y = le4.y(((TLRPC.Photo) tLObject).sizes, pm.b1(false), false, null, false);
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
            TLRPC.PhotoSize y2 = le4.y(document.thumbs, 320, false, null, true);
            if (y2 == null) {
                y2 = le4.y(document.thumbs, 90, false, null, false);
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
    public final wjc get(int i) {
        return (wjc) this.b.get(i);
    }

    @Override
    public final List getAll() {
        return this.b;
    }

    @Override
    public final void h(wjc wjcVar) {
        fp9 fp9Var = this.c.z2;
        if (fp9Var != null) {
            ArrayList arrayList = fp9Var.g;
            if (wjcVar != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    bo9 bo9Var = (bo9) arrayList.get(i);
                    if (bo9Var instanceof so9) {
                        so9 so9Var = (so9) bo9Var;
                        ArrayList arrayList2 = so9Var.d0;
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            if (((vn9) arrayList2.get(i2)).b == wjcVar) {
                                int max = Math.max(0, Math.min(i2, arrayList2.size() - 1));
                                ValueAnimator valueAnimator = so9Var.q0;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    so9Var.q0 = null;
                                }
                                if (so9Var.g0 != max || so9Var.h0 != 0.0f) {
                                    so9Var.g0 = max;
                                    so9Var.h0 = 0.0f;
                                    so9Var.i0 = false;
                                    so9Var.j0 = false;
                                    View view = so9Var.b0;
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
