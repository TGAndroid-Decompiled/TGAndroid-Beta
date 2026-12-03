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
public final class iab extends kc9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final mab r;

    public iab(mab mabVar, Context context) {
        this.r = mabVar;
        this.c = context;
    }

    @Override
    public final boolean D(od9 od9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.h;
    }

    @Override
    public final int d(int i) {
        mab mabVar = this.r;
        if (mabVar.M1 != null) {
            Object obj = this.e.get(i);
            if (obj != null) {
                if (!(obj instanceof TLRPC.Document)) {
                    return 2;
                }
                return 0;
            }
            return 1;
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = mabVar.I1;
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
        mab mabVar = this.r;
        int i4 = 0;
        if (mabVar.M1 != null) {
            int measuredWidth = mabVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = ol.q.x;
            }
            int M = measuredWidth / ol.M(72.0f);
            this.d = M;
            mabVar.C1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i5 = 0; i5 < mabVar.M1.size(); i5++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) mabVar.M1.get(i5);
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
            ArrayList arrayList = mabVar.O1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = mabVar.I1;
                if (tL_messages_stickerSet != null) {
                    i4 = tL_messages_stickerSet.documents.size();
                }
                this.h = i4;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = mabVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = mabVar.I1.set;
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
    public final void t(od9 od9Var, int i) {
        View view = od9Var.a;
        mab mabVar = this.r;
        ArrayList arrayList = mabVar.M1;
        if (arrayList != null) {
            int i2 = od9Var.f;
            SparseArray sparseArray = this.e;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        ((hb4) view).c((TLRPC.StickerSetCovered) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
                        return;
                    }
                    return;
                }
                ((w44) view).setHeight(ol.M(82.0f));
                return;
            }
            ((q8b) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (mabVar.N1 != null) {
            ((q8b) view).setSticker((vca) mabVar.O1.get(i));
        } else if (od9Var.f != 3) {
            q8b q8bVar = (q8b) view;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = mabVar.I1;
            if (tL_messages_stickerSet != null) {
                q8bVar.d(tL_messages_stickerSet.documents.get(i), null, mabVar.I1, null, mabVar.X1, mabVar.H1);
                q8bVar.K.setOnClickListener(new v29(this, q8bVar, (byte) 26));
            }
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        mab mabVar = this.r;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        frameLayout = null;
                    } else {
                        rtb rtbVar = mabVar.H0;
                        ?? frameLayout2 = new FrameLayout(context);
                        frameLayout2.a = rtbVar;
                        View view = new View(context);
                        frameLayout2.c = view;
                        int M = ol.M(28.0f);
                        int i2 = wtb.Ef;
                        ShapeDrawable b0 = wtb.b0(M, wtb.p1(0.12f, wtb.v0(i2, rtbVar)));
                        frameLayout2.b = b0;
                        Drawable e = z00.e(context, 2131231085);
                        uub.x(frameLayout2, e, i2, rtbVar, PorterDuff.Mode.MULTIPLY);
                        po2 po2Var = new po2(b0, e);
                        int M2 = ol.M(56.0f);
                        int M3 = ol.M(56.0f);
                        po2Var.h = M2;
                        po2Var.n = M3;
                        int M4 = ol.M(24.0f);
                        int M5 = ol.M(24.0f);
                        po2Var.e = M4;
                        po2Var.f = M5;
                        view.setBackground(po2Var);
                        d5f.a(view);
                        frameLayout2.addView(view, sye.e(56, 56, 17));
                        frameLayout = frameLayout2;
                    }
                } else {
                    frameLayout = new hb4(8, mabVar.H0, this.c, true, false);
                }
            } else {
                frameLayout = new w44(context);
            }
        } else {
            hab habVar = new hab(this, context, mabVar.H0);
            habVar.getImageView().m0(7);
            frameLayout = habVar;
        }
        return new od9(frameLayout);
    }
}
