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
public final class l7b extends t99 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final p7b r;

    public l7b(p7b p7bVar, Context context) {
        this.r = p7bVar;
        this.c = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.h;
    }

    @Override
    public final int d(int i) {
        p7b p7bVar = this.r;
        if (p7bVar.Q1 != null) {
            Object obj = this.e.get(i);
            if (obj != null) {
                if (!(obj instanceof TLRPC.Document)) {
                    return 2;
                }
                return 0;
            }
            return 1;
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = p7bVar.M1;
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
        p7b p7bVar = this.r;
        int i4 = 0;
        if (p7bVar.Q1 != null) {
            int measuredWidth = p7bVar.m1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = hm.q.x;
            }
            int L = measuredWidth / hm.L(72.0f);
            this.d = L;
            p7bVar.G1.x1(L);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i5 = 0; i5 < p7bVar.Q1.size(); i5++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) p7bVar.Q1.get(i5);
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
            ArrayList arrayList = p7bVar.S1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = p7bVar.M1;
                if (tL_messages_stickerSet != null) {
                    i4 = tL_messages_stickerSet.documents.size();
                }
                this.h = i4;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = p7bVar.M1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = p7bVar.M1.set;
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
        ArrayList arrayList = this.r.S1;
        if (arrayList != null) {
            this.h = arrayList.size();
        }
        super.s(i);
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        View view = xa9Var.a;
        p7b p7bVar = this.r;
        ArrayList arrayList = p7bVar.Q1;
        if (arrayList != null) {
            int i2 = xa9Var.f;
            SparseArray sparseArray = this.e;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        ((ka4) view).c((TLRPC.StickerSetCovered) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
                        return;
                    }
                    return;
                }
                ((y34) view).setHeight(hm.L(82.0f));
                return;
            }
            ((t5b) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (p7bVar.R1 != null) {
            ((t5b) view).setSticker((caa) p7bVar.S1.get(i));
        } else if (xa9Var.f != 3) {
            t5b t5bVar = (t5b) view;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = p7bVar.M1;
            if (tL_messages_stickerSet != null) {
                t5bVar.d(tL_messages_stickerSet.documents.get(i), null, p7bVar.M1, null, p7bVar.b2, p7bVar.L1);
                t5bVar.K.setOnClickListener(new y09(this, t5bVar, (byte) 24));
            }
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        p7b p7bVar = this.r;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        frameLayout = null;
                    } else {
                        wqb wqbVar = p7bVar.J0;
                        ?? frameLayout2 = new FrameLayout(context);
                        frameLayout2.a = wqbVar;
                        View view = new View(context);
                        frameLayout2.c = view;
                        int L = hm.L(28.0f);
                        int i2 = brb.Ef;
                        ShapeDrawable b0 = brb.b0(L, brb.p1(0.12f, brb.v0(i2, wqbVar)));
                        frameLayout2.b = b0;
                        Drawable e = b10.e(context, 2131231083);
                        asb.x(frameLayout2, e, i2, wqbVar, PorterDuff.Mode.MULTIPLY);
                        go2 go2Var = new go2(b0, e);
                        int L2 = hm.L(56.0f);
                        int L3 = hm.L(56.0f);
                        go2Var.h = L2;
                        go2Var.n = L3;
                        int L4 = hm.L(24.0f);
                        int L5 = hm.L(24.0f);
                        go2Var.e = L4;
                        go2Var.f = L5;
                        view.setBackground(go2Var);
                        s1f.a(view);
                        frameLayout2.addView(view, dve.e(56, 56, 17));
                        frameLayout = frameLayout2;
                    }
                } else {
                    frameLayout = new ka4(8, p7bVar.J0, this.c, true, false);
                }
            } else {
                frameLayout = new y34(context);
            }
        } else {
            k7b k7bVar = new k7b(this, context, p7bVar.J0);
            k7bVar.getImageView().m0(7);
            frameLayout = k7bVar;
        }
        return new xa9(frameLayout);
    }
}
