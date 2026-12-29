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
public final class ieb extends bh9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final meb r;

    public ieb(meb mebVar, Context context) {
        this.r = mebVar;
        this.c = context;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.h;
    }

    @Override
    public final int d(int i) {
        meb mebVar = this.r;
        if (mebVar.P1 != null) {
            Object obj = this.e.get(i);
            if (obj != null) {
                if (!(obj instanceof TLRPC.Document)) {
                    return 2;
                }
                return 0;
            }
            return 1;
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = mebVar.L1;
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
        meb mebVar = this.r;
        int i4 = 0;
        if (mebVar.P1 != null) {
            int measuredWidth = mebVar.l1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = nm.q.x;
            }
            int M = measuredWidth / nm.M(72.0f);
            this.d = M;
            mebVar.F1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i5 = 0; i5 < mebVar.P1.size(); i5++) {
                juc jucVar = (juc) mebVar.P1.get(i5);
                if (jucVar instanceof luc) {
                    list = ((luc) jucVar).documents;
                } else {
                    list = jucVar.covers;
                }
                if (list != null) {
                    list = list.subList(0, Math.min(list.size(), this.d));
                }
                if (list != null && (!list.isEmpty() || jucVar.cover != null)) {
                    this.n++;
                    sparseArray2.put(this.h, jucVar);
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
                        sparseArray.put(this.h, jucVar.cover);
                        i = 1;
                    }
                    int i9 = 0;
                    while (true) {
                        i2 = this.d * i;
                        i3 = this.h;
                        if (i9 >= i2) {
                            break;
                        }
                        sparseArray2.put(i3 + i9, jucVar);
                        i9++;
                    }
                    this.h = i2 + i3;
                }
            }
        } else {
            ArrayList arrayList = mebVar.R1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = mebVar.L1;
                if (tL_messages_stickerSet != null) {
                    i4 = tL_messages_stickerSet.documents.size();
                }
                this.h = i4;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = mebVar.L1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = mebVar.L1.set;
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
    public final void t(ci9 ci9Var, int i) {
        View view = ci9Var.a;
        meb mebVar = this.r;
        ArrayList arrayList = mebVar.P1;
        if (arrayList != null) {
            int i2 = ci9Var.f;
            SparseArray sparseArray = this.e;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        ((yc4) view).c((juc) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
                        return;
                    }
                    return;
                }
                ((z54) view).setHeight(nm.M(82.0f));
                return;
            }
            ((qcb) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (mebVar.Q1 != null) {
            ((qcb) view).setSticker((hha) mebVar.R1.get(i));
        } else if (ci9Var.f != 3) {
            qcb qcbVar = (qcb) view;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = mebVar.L1;
            if (tL_messages_stickerSet != null) {
                qcbVar.d(tL_messages_stickerSet.documents.get(i), null, mebVar.L1, null, mebVar.a2, mebVar.K1);
                qcbVar.N.setOnClickListener(new rz8(this, qcbVar, (byte) 27));
            }
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        meb mebVar = this.r;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        frameLayout = null;
                    } else {
                        ule uleVar = mebVar.K0;
                        ?? frameLayout2 = new FrameLayout(context);
                        frameLayout2.a = uleVar;
                        View view = new View(context);
                        frameLayout2.c = view;
                        int M = nm.M(28.0f);
                        int i2 = yle.yf;
                        ShapeDrawable Z = yle.Z(M, yle.q1(0.12f, yle.u0(i2, uleVar)));
                        frameLayout2.b = Z;
                        Drawable e = h50.e(context, 2131231086);
                        ane.x(frameLayout2, e, i2, uleVar, PorterDuff.Mode.MULTIPLY);
                        wo2 wo2Var = new wo2(Z, e);
                        int M2 = nm.M(56.0f);
                        int M3 = nm.M(56.0f);
                        wo2Var.h = M2;
                        wo2Var.n = M3;
                        int M4 = nm.M(24.0f);
                        int M5 = nm.M(24.0f);
                        wo2Var.e = M4;
                        wo2Var.f = M5;
                        view.setBackground(wo2Var);
                        u0i.a(view);
                        frameLayout2.addView(view, euh.e(56, 56, 17));
                        frameLayout = frameLayout2;
                    }
                } else {
                    frameLayout = new yc4(8, mebVar.K0, this.c, true, false);
                }
            } else {
                frameLayout = new z54(context);
            }
        } else {
            heb hebVar = new heb(this, context, mebVar.K0);
            hebVar.getImageView().k0(7);
            frameLayout = hebVar;
        }
        return new ci9(frameLayout);
    }
}
