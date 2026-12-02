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
public final class jab extends lc9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final nab r;

    public jab(nab nabVar, Context context) {
        this.r = nabVar;
        this.c = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.h;
    }

    @Override
    public final int d(int i) {
        nab nabVar = this.r;
        if (nabVar.M1 != null) {
            Object obj = this.e.get(i);
            if (obj != null) {
                if (!(obj instanceof TLRPC.Document)) {
                    return 2;
                }
                return 0;
            }
            return 1;
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = nabVar.I1;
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
        nab nabVar = this.r;
        int i4 = 0;
        if (nabVar.M1 != null) {
            int measuredWidth = nabVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = ol.q.x;
            }
            int M = measuredWidth / ol.M(72.0f);
            this.d = M;
            nabVar.C1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i5 = 0; i5 < nabVar.M1.size(); i5++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) nabVar.M1.get(i5);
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
            ArrayList arrayList = nabVar.O1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = nabVar.I1;
                if (tL_messages_stickerSet != null) {
                    i4 = tL_messages_stickerSet.documents.size();
                }
                this.h = i4;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = nabVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = nabVar.I1.set;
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
    public final void t(pd9 pd9Var, int i) {
        View view = pd9Var.a;
        nab nabVar = this.r;
        ArrayList arrayList = nabVar.M1;
        if (arrayList != null) {
            int i2 = pd9Var.f;
            SparseArray sparseArray = this.e;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        ((ib4) view).c((TLRPC.StickerSetCovered) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
                        return;
                    }
                    return;
                }
                ((w44) view).setHeight(ol.M(82.0f));
                return;
            }
            ((r8b) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (nabVar.N1 != null) {
            ((r8b) view).setSticker((wca) nabVar.O1.get(i));
        } else if (pd9Var.f != 3) {
            r8b r8bVar = (r8b) view;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = nabVar.I1;
            if (tL_messages_stickerSet != null) {
                r8bVar.d(tL_messages_stickerSet.documents.get(i), null, nabVar.I1, null, nabVar.X1, nabVar.H1);
                r8bVar.K.setOnClickListener(new w29(this, r8bVar, (byte) 26));
            }
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        nab nabVar = this.r;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        frameLayout = null;
                    } else {
                        stb stbVar = nabVar.H0;
                        ?? frameLayout2 = new FrameLayout(context);
                        frameLayout2.a = stbVar;
                        View view = new View(context);
                        frameLayout2.c = view;
                        int M = ol.M(28.0f);
                        int i2 = xtb.Ef;
                        ShapeDrawable b0 = xtb.b0(M, xtb.p1(0.12f, xtb.v0(i2, stbVar)));
                        frameLayout2.b = b0;
                        Drawable e = z00.e(context, 2131231085);
                        vub.x(frameLayout2, e, i2, stbVar, PorterDuff.Mode.MULTIPLY);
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
                        e5f.a(view);
                        frameLayout2.addView(view, tye.e(56, 56, 17));
                        frameLayout = frameLayout2;
                    }
                } else {
                    frameLayout = new ib4(8, nabVar.H0, this.c, true, false);
                }
            } else {
                frameLayout = new w44(context);
            }
        } else {
            iab iabVar = new iab(this, context, nabVar.H0);
            iabVar.getImageView().m0(7);
            frameLayout = iabVar;
        }
        return new pd9(frameLayout);
    }
}
