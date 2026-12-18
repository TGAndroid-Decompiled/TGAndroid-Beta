package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class pv1 implements ms8 {
    public final TL_iv.RichMessage a;
    public final ArrayList b;
    public final ug7 c;

    public pv1(TL_iv.RichMessage richMessage, ArrayList arrayList, ug7 ug7Var) {
        this.a = richMessage;
        this.b = arrayList;
        this.c = ug7Var;
    }

    @Override
    public final boolean a(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i);
                if (pageBlock instanceof TL_iv.pageBlockVideo) {
                    TLRPC.Document b = cy.b(this.a, ((TL_iv.pageBlockVideo) pageBlock).video_id);
                    if (b != null) {
                        return ug7.P4(b);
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
                    TLRPC.Photo f = cy.f(richMessage, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
                    if (f != null && (x = kj4.x(f.sizes, cm.a1(false), false, null, false)) != null) {
                        return cy.c(x);
                    }
                } else if ((pageBlock instanceof TL_iv.pageBlockVideo) && (b = cy.b(richMessage, ((TL_iv.pageBlockVideo) pageBlock).video_id)) != null) {
                    return cy.c(b);
                }
            }
        }
        return null;
    }

    @Override
    public final String c(int i) {
        TLObject d = d(i);
        if (d instanceof TLRPC.Photo) {
            d = kj4.x(((TLRPC.Photo) d).sizes, cm.a1(false), false, null, false);
        }
        return kj4.s(null, d);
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
                    return cy.f(richMessage, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
                }
                if (pageBlock instanceof TL_iv.pageBlockVideo) {
                    return cy.b(richMessage, ((TL_iv.pageBlockVideo) pageBlock).video_id);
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
            TLRPC.PhotoSize x = kj4.x(((TLRPC.Photo) tLObject).sizes, cm.a1(false), false, null, false);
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
            TLRPC.PhotoSize x2 = kj4.x(document.thumbs, 320, false, null, true);
            if (x2 == null) {
                x2 = kj4.x(document.thumbs, 90, false, null, false);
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
        d1a d1aVar = this.c.y2;
        if (d1aVar != null) {
            ArrayList arrayList = d1aVar.g;
            if (pageBlock != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    yz9 yz9Var = (yz9) arrayList.get(i);
                    if (yz9Var instanceof p0a) {
                        p0a p0aVar = (p0a) yz9Var;
                        ArrayList arrayList2 = p0aVar.d0;
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            if (((sz9) arrayList2.get(i2)).b == pageBlock) {
                                int max = Math.max(0, Math.min(i2, arrayList2.size() - 1));
                                ValueAnimator valueAnimator = p0aVar.q0;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    p0aVar.q0 = null;
                                }
                                if (p0aVar.g0 != max || p0aVar.h0 != 0.0f) {
                                    p0aVar.g0 = max;
                                    p0aVar.h0 = 0.0f;
                                    p0aVar.i0 = false;
                                    p0aVar.j0 = false;
                                    View view = p0aVar.b0;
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
