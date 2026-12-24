package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class jgb extends ai9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final ngb r;

    public jgb(ngb ngbVar, Context context) {
        this.r = ngbVar;
        this.c = context;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.h;
    }

    @Override
    public final int d(int i) {
        ngb ngbVar = this.r;
        if (ngbVar.M1 != null) {
            Object obj = this.e.get(i);
            if (obj != null) {
                if (!(obj instanceof TLRPC.Document)) {
                    return 2;
                }
                return 0;
            }
            return 1;
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = ngbVar.I1;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() == i) {
            return 3;
        }
        return 0;
    }

    @Override
    public final void f() {
        List list;
        int i;
        int i2;
        int i3;
        ngb ngbVar = this.r;
        int i4 = 0;
        if (ngbVar.M1 != null) {
            int measuredWidth = ngbVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = bm.q.x;
            }
            int M = measuredWidth / bm.M(72.0f);
            this.d = M;
            ngbVar.C1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i5 = 0; i5 < ngbVar.M1.size(); i5++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) ngbVar.M1.get(i5);
                if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                    list = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                } else {
                    list = stickerSetCovered.covers;
                }
                if (list != null) {
                    list = list.subList(0, Math.min(list.size(), this.d));
                }
                if (list != null && (!list.isEmpty() || stickerSetCovered.cover != null)) {
                    this.n++;
                    sparseArray2.put(this.h, stickerSetCovered);
                    int i6 = this.h;
                    this.h = i6 + 1;
                    sparseArray.put(i6, Integer.valueOf(i5));
                    int i7 = this.h / this.d;
                    if (!list.isEmpty()) {
                        i = (int) Math.ceil(list.size() / this.d);
                        for (int i8 = 0; i8 < list.size(); i8++) {
                            sparseArray.put(this.h + i8, list.get(i8));
                        }
                    } else {
                        sparseArray.put(this.h, stickerSetCovered.cover);
                        i = 1;
                    }
                    int i9 = 0;
                    while (true) {
                        i2 = this.d * i;
                        i3 = this.h;
                        if (i9 >= i2) {
                            break;
                        }
                        sparseArray2.put(i3 + i9, stickerSetCovered);
                        i9++;
                    }
                    this.h = i2 + i3;
                }
            }
        } else {
            ArrayList arrayList = ngbVar.O1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = ngbVar.I1;
                if (tL_messages_stickerSet != null) {
                    i4 = tL_messages_stickerSet.documents.size();
                }
                this.h = i4;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = ngbVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = ngbVar.I1.set;
                    if (!stickerSet.masks && !stickerSet.emojis) {
                        this.h++;
                    }
                }
            }
        }
        super.f();
    }

    @Override
    public final void s(int i) {
        ArrayList arrayList = this.r.O1;
        if (arrayList != null) {
            this.h = arrayList.size();
        }
        super.s(i);
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        View view = cj9Var.a;
        ngb ngbVar = this.r;
        ArrayList arrayList = ngbVar.M1;
        if (arrayList != null) {
            int i2 = cj9Var.f;
            SparseArray sparseArray = this.e;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        ((cc4) view).c((TLRPC.StickerSetCovered) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
                        return;
                    }
                    return;
                }
                ((s54) view).setHeight(bm.M(82.0f));
                return;
            }
            ((reb) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (ngbVar.N1 != null) {
            ((reb) view).setSticker((iia) ngbVar.O1.get(i));
        } else if (cj9Var.f != 3) {
            reb rebVar = (reb) view;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = ngbVar.I1;
            if (tL_messages_stickerSet != null) {
                rebVar.d(tL_messages_stickerSet.documents.get(i), null, ngbVar.I1, null, ngbVar.X1, ngbVar.H1);
                rebVar.K.setOnClickListener(new b09(this, rebVar, (byte) 27));
            }
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        ngb ngbVar = this.r;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        frameLayout = null;
                    } else {
                        k0c k0cVar = ngbVar.H0;
                        ?? frameLayout2 = new FrameLayout(context);
                        frameLayout2.a = k0cVar;
                        View view = new View(context);
                        frameLayout2.c = view;
                        int M = bm.M(28.0f);
                        int i2 = p0c.yf;
                        ShapeDrawable Z = p0c.Z(M, p0c.p1(0.12f, p0c.u0(i2, k0cVar)));
                        frameLayout2.b = Z;
                        Drawable e = o40.e(context, 2131231085);
                        r1c.x(frameLayout2, e, i2, k0cVar, PorterDuff.Mode.MULTIPLY);
                        jp2 jp2Var = new jp2(Z, e);
                        int M2 = bm.M(56.0f);
                        int M3 = bm.M(56.0f);
                        jp2Var.h = M2;
                        jp2Var.n = M3;
                        int M4 = bm.M(24.0f);
                        int M5 = bm.M(24.0f);
                        jp2Var.e = M4;
                        jp2Var.f = M5;
                        view.setBackground(jp2Var);
                        bdf.a(view);
                        frameLayout2.addView(view, n6f.e(56, 56, 17));
                        frameLayout = frameLayout2;
                    }
                } else {
                    frameLayout = new cc4(8, ngbVar.H0, this.c, true, false);
                }
            } else {
                frameLayout = new s54(context);
            }
        } else {
            igb igbVar = new igb(this, context, ngbVar.H0);
            igbVar.getImageView().k0(7);
            frameLayout = igbVar;
        }
        return new cj9(frameLayout);
    }
}
