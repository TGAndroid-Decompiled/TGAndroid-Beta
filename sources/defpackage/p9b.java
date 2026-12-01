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
public final class p9b extends sb9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final t9b r;

    public p9b(t9b t9bVar, Context context) {
        this.r = t9bVar;
        this.c = context;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.h;
    }

    @Override
    public final int d(int i) {
        t9b t9bVar = this.r;
        if (t9bVar.M1 != null) {
            Object obj = this.e.get(i);
            if (obj != null) {
                if (!(obj instanceof TLRPC.Document)) {
                    return 2;
                }
                return 0;
            }
            return 1;
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = t9bVar.I1;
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
        t9b t9bVar = this.r;
        int i4 = 0;
        if (t9bVar.M1 != null) {
            int measuredWidth = t9bVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = gl.q.x;
            }
            int M = measuredWidth / gl.M(72.0f);
            this.d = M;
            t9bVar.C1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i5 = 0; i5 < t9bVar.M1.size(); i5++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) t9bVar.M1.get(i5);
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
            ArrayList arrayList = t9bVar.O1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = t9bVar.I1;
                if (tL_messages_stickerSet != null) {
                    i4 = tL_messages_stickerSet.documents.size();
                }
                this.h = i4;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = t9bVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = t9bVar.I1.set;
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
    public final void t(yc9 yc9Var, int i) {
        View view = yc9Var.a;
        t9b t9bVar = this.r;
        ArrayList arrayList = t9bVar.M1;
        if (arrayList != null) {
            int i2 = yc9Var.f;
            SparseArray sparseArray = this.e;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        ((oa4) view).c((TLRPC.StickerSetCovered) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
                        return;
                    }
                    return;
                }
                ((c44) view).setHeight(gl.M(82.0f));
                return;
            }
            ((x7b) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (t9bVar.N1 != null) {
            ((x7b) view).setSticker((gca) t9bVar.O1.get(i));
        } else if (yc9Var.f != 3) {
            x7b x7bVar = (x7b) view;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = t9bVar.I1;
            if (tL_messages_stickerSet != null) {
                x7bVar.d(tL_messages_stickerSet.documents.get(i), null, t9bVar.I1, null, t9bVar.X1, t9bVar.H1);
                x7bVar.K.setOnClickListener(new e29(this, x7bVar, (byte) 26));
            }
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        t9b t9bVar = this.r;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        frameLayout = null;
                    } else {
                        ysb ysbVar = t9bVar.H0;
                        ?? frameLayout2 = new FrameLayout(context);
                        frameLayout2.a = ysbVar;
                        View view = new View(context);
                        frameLayout2.c = view;
                        int M = gl.M(28.0f);
                        int i2 = ctb.Ef;
                        ShapeDrawable b0 = ctb.b0(M, ctb.p1(0.12f, ctb.v0(i2, ysbVar)));
                        frameLayout2.b = b0;
                        Drawable e = m00.e(context, 2131231085);
                        aub.x(frameLayout2, e, i2, ysbVar, PorterDuff.Mode.MULTIPLY);
                        co2 co2Var = new co2(b0, e);
                        int M2 = gl.M(56.0f);
                        int M3 = gl.M(56.0f);
                        co2Var.h = M2;
                        co2Var.n = M3;
                        int M4 = gl.M(24.0f);
                        int M5 = gl.M(24.0f);
                        co2Var.e = M4;
                        co2Var.f = M5;
                        view.setBackground(co2Var);
                        f4f.a(view);
                        frameLayout2.addView(view, uxe.e(56, 56, 17));
                        frameLayout = frameLayout2;
                    }
                } else {
                    frameLayout = new oa4(8, t9bVar.H0, this.c, true, false);
                }
            } else {
                frameLayout = new c44(context);
            }
        } else {
            o9b o9bVar = new o9b(this, context, t9bVar.H0);
            o9bVar.getImageView().m0(7);
            frameLayout = o9bVar;
        }
        return new yc9(frameLayout);
    }
}
