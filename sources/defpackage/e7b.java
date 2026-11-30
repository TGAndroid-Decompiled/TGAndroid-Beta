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
public final class e7b extends k99 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final i7b r;

    public e7b(i7b i7bVar, Context context) {
        this.r = i7bVar;
        this.c = context;
    }

    @Override
    public final boolean D(na9 na9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.h;
    }

    @Override
    public final int d(int i) {
        i7b i7bVar = this.r;
        if (i7bVar.Q1 != null) {
            Object obj = this.e.get(i);
            if (obj != null) {
                if (!(obj instanceof TLRPC.Document)) {
                    return 2;
                }
                return 0;
            }
            return 1;
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = i7bVar.M1;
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
        i7b i7bVar = this.r;
        int i4 = 0;
        if (i7bVar.Q1 != null) {
            int measuredWidth = i7bVar.m1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = gl.q.x;
            }
            int M = measuredWidth / gl.M(72.0f);
            this.d = M;
            i7bVar.G1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i5 = 0; i5 < i7bVar.Q1.size(); i5++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) i7bVar.Q1.get(i5);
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
            ArrayList arrayList = i7bVar.S1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = i7bVar.M1;
                if (tL_messages_stickerSet != null) {
                    i4 = tL_messages_stickerSet.documents.size();
                }
                this.h = i4;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = i7bVar.M1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = i7bVar.M1.set;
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
    public final void t(na9 na9Var, int i) {
        View view = na9Var.a;
        i7b i7bVar = this.r;
        ArrayList arrayList = i7bVar.Q1;
        if (arrayList != null) {
            int i2 = na9Var.f;
            SparseArray sparseArray = this.e;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        ((q94) view).c((TLRPC.StickerSetCovered) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
                        return;
                    }
                    return;
                }
                ((c34) view).setHeight(gl.M(82.0f));
                return;
            }
            ((m5b) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (i7bVar.R1 != null) {
            ((m5b) view).setSticker((w9a) i7bVar.S1.get(i));
        } else if (na9Var.f != 3) {
            m5b m5bVar = (m5b) view;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = i7bVar.M1;
            if (tL_messages_stickerSet != null) {
                m5bVar.d(tL_messages_stickerSet.documents.get(i), null, i7bVar.M1, null, i7bVar.b2, i7bVar.L1);
                m5bVar.K.setOnClickListener(new sz8(this, m5bVar, (byte) 25));
            }
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        i7b i7bVar = this.r;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        frameLayout = null;
                    } else {
                        kqb kqbVar = i7bVar.J0;
                        ?? frameLayout2 = new FrameLayout(context);
                        frameLayout2.a = kqbVar;
                        View view = new View(context);
                        frameLayout2.c = view;
                        int M = gl.M(28.0f);
                        int i2 = pqb.Ef;
                        ShapeDrawable b0 = pqb.b0(M, pqb.p1(0.12f, pqb.v0(i2, kqbVar)));
                        frameLayout2.b = b0;
                        Drawable e = b00.e(context, 2131231085);
                        nrb.x(frameLayout2, e, i2, kqbVar, PorterDuff.Mode.MULTIPLY);
                        in2 in2Var = new in2(b0, e);
                        int M2 = gl.M(56.0f);
                        int M3 = gl.M(56.0f);
                        in2Var.h = M2;
                        in2Var.n = M3;
                        int M4 = gl.M(24.0f);
                        int M5 = gl.M(24.0f);
                        in2Var.e = M4;
                        in2Var.f = M5;
                        view.setBackground(in2Var);
                        g1f.a(view);
                        frameLayout2.addView(view, que.e(56, 56, 17));
                        frameLayout = frameLayout2;
                    }
                } else {
                    frameLayout = new q94(8, i7bVar.J0, this.c, true, false);
                }
            } else {
                frameLayout = new c34(context);
            }
        } else {
            d7b d7bVar = new d7b(this, context, i7bVar.J0);
            d7bVar.getImageView().m0(7);
            frameLayout = d7bVar;
        }
        return new na9(frameLayout);
    }
}
