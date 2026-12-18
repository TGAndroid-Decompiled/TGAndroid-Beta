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
public final class hmb extends an9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final lmb r;

    public hmb(lmb lmbVar, Context context) {
        this.r = lmbVar;
        this.c = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.h;
    }

    @Override
    public final int d(int i) {
        lmb lmbVar = this.r;
        if (lmbVar.P1 != null) {
            Object obj = this.e.get(i);
            if (obj != null) {
                if (!(obj instanceof TLRPC.Document)) {
                    return 2;
                }
                return 0;
            }
            return 1;
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = lmbVar.L1;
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
        lmb lmbVar = this.r;
        int i4 = 0;
        if (lmbVar.P1 != null) {
            int measuredWidth = lmbVar.l1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = cm.q.x;
            }
            int M = measuredWidth / cm.M(72.0f);
            this.d = M;
            lmbVar.F1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i5 = 0; i5 < lmbVar.P1.size(); i5++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) lmbVar.P1.get(i5);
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
            ArrayList arrayList = lmbVar.R1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = lmbVar.L1;
                if (tL_messages_stickerSet != null) {
                    i4 = tL_messages_stickerSet.documents.size();
                }
                this.h = i4;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = lmbVar.L1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = lmbVar.L1.set;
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
        ArrayList arrayList = this.r.R1;
        if (arrayList != null) {
            this.h = arrayList.size();
        }
        super.s(i);
    }

    @Override
    public final void t(co9 co9Var, int i) {
        View view = co9Var.a;
        lmb lmbVar = this.r;
        ArrayList arrayList = lmbVar.P1;
        if (arrayList != null) {
            int i2 = co9Var.f;
            SparseArray sparseArray = this.e;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        ((sf4) view).c((TLRPC.StickerSetCovered) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
                        return;
                    }
                    return;
                }
                ((n84) view).setHeight(cm.M(82.0f));
                return;
            }
            ((pkb) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (lmbVar.Q1 != null) {
            ((pkb) view).setSticker((goa) lmbVar.R1.get(i));
        } else if (co9Var.f != 3) {
            pkb pkbVar = (pkb) view;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = lmbVar.L1;
            if (tL_messages_stickerSet != null) {
                pkbVar.d(tL_messages_stickerSet.documents.get(i), null, lmbVar.L1, null, lmbVar.a2, lmbVar.K1);
                pkbVar.N.setOnClickListener(new g59(this, pkbVar, (byte) 27));
            }
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        lmb lmbVar = this.r;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        frameLayout = null;
                    } else {
                        f6c f6cVar = lmbVar.K0;
                        ?? frameLayout2 = new FrameLayout(context);
                        frameLayout2.a = f6cVar;
                        View view = new View(context);
                        frameLayout2.c = view;
                        int M = cm.M(28.0f);
                        int i2 = j6c.yf;
                        ShapeDrawable Y = j6c.Y(M, j6c.p1(0.12f, j6c.u0(i2, f6cVar)));
                        frameLayout2.b = Y;
                        Drawable e = y40.e(context, 2131231085);
                        m7c.x(frameLayout2, e, i2, f6cVar, PorterDuff.Mode.MULTIPLY);
                        pq2 pq2Var = new pq2(Y, e);
                        int M2 = cm.M(56.0f);
                        int M3 = cm.M(56.0f);
                        pq2Var.h = M2;
                        pq2Var.n = M3;
                        int M4 = cm.M(24.0f);
                        int M5 = cm.M(24.0f);
                        pq2Var.e = M4;
                        pq2Var.f = M5;
                        view.setBackground(pq2Var);
                        nkf.a(view);
                        frameLayout2.addView(view, zdf.e(56, 56, 17));
                        frameLayout = frameLayout2;
                    }
                } else {
                    frameLayout = new sf4(8, lmbVar.K0, this.c, true, false);
                }
            } else {
                frameLayout = new n84(context);
            }
        } else {
            gmb gmbVar = new gmb(this, context, lmbVar.K0);
            gmbVar.getImageView().l0(7);
            frameLayout = gmbVar;
        }
        return new co9(frameLayout);
    }
}
