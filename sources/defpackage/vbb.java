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
public final class vbb extends sd9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final zbb r;

    public vbb(zbb zbbVar, Context context) {
        this.r = zbbVar;
        this.c = context;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.h;
    }

    @Override
    public final int d(int i) {
        zbb zbbVar = this.r;
        if (zbbVar.M1 != null) {
            Object obj = this.e.get(i);
            if (obj != null) {
                if (!(obj instanceof TLRPC.Document)) {
                    return 2;
                }
                return 0;
            }
            return 1;
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = zbbVar.I1;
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
        zbb zbbVar = this.r;
        int i4 = 0;
        if (zbbVar.M1 != null) {
            int measuredWidth = zbbVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = pl.q.x;
            }
            int M = measuredWidth / pl.M(72.0f);
            this.d = M;
            zbbVar.C1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i5 = 0; i5 < zbbVar.M1.size(); i5++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) zbbVar.M1.get(i5);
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
            ArrayList arrayList = zbbVar.O1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = zbbVar.I1;
                if (tL_messages_stickerSet != null) {
                    i4 = tL_messages_stickerSet.documents.size();
                }
                this.h = i4;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = zbbVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = zbbVar.I1.set;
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
    public final void t(ue9 ue9Var, int i) {
        View view = ue9Var.a;
        zbb zbbVar = this.r;
        ArrayList arrayList = zbbVar.M1;
        if (arrayList != null) {
            int i2 = ue9Var.f;
            SparseArray sparseArray = this.e;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        ((hb4) view).c((TLRPC.StickerSetCovered) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
                        return;
                    }
                    return;
                }
                ((x44) view).setHeight(pl.M(82.0f));
                return;
            }
            ((eab) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (zbbVar.N1 != null) {
            ((eab) view).setSticker((dea) zbbVar.O1.get(i));
        } else if (ue9Var.f != 3) {
            eab eabVar = (eab) view;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = zbbVar.I1;
            if (tL_messages_stickerSet != null) {
                eabVar.d(tL_messages_stickerSet.documents.get(i), null, zbbVar.I1, null, zbbVar.X1, zbbVar.H1);
                eabVar.K.setOnClickListener(new o39(this, eabVar, (byte) 27));
            }
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        zbb zbbVar = this.r;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        frameLayout = null;
                    } else {
                        hvb hvbVar = zbbVar.H0;
                        ?? frameLayout2 = new FrameLayout(context);
                        frameLayout2.a = hvbVar;
                        View view = new View(context);
                        frameLayout2.c = view;
                        int M = pl.M(28.0f);
                        int i2 = lvb.Ef;
                        ShapeDrawable b0 = lvb.b0(M, lvb.p1(0.12f, lvb.v0(i2, hvbVar)));
                        frameLayout2.b = b0;
                        Drawable e = a10.e(context, 2131231085);
                        jwb.x(frameLayout2, e, i2, hvbVar, PorterDuff.Mode.MULTIPLY);
                        qo2 qo2Var = new qo2(b0, e);
                        int M2 = pl.M(56.0f);
                        int M3 = pl.M(56.0f);
                        qo2Var.h = M2;
                        qo2Var.n = M3;
                        int M4 = pl.M(24.0f);
                        int M5 = pl.M(24.0f);
                        qo2Var.e = M4;
                        qo2Var.f = M5;
                        view.setBackground(qo2Var);
                        x6f.a(view);
                        frameLayout2.addView(view, j0f.e(56, 56, 17));
                        frameLayout = frameLayout2;
                    }
                } else {
                    frameLayout = new hb4(8, zbbVar.H0, this.c, true, false);
                }
            } else {
                frameLayout = new x44(context);
            }
        } else {
            ubb ubbVar = new ubb(this, context, zbbVar.H0);
            ubbVar.getImageView().m0(7);
            frameLayout = ubbVar;
        }
        return new ue9(frameLayout);
    }
}
