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
public final class fnb extends tn9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final jnb r;

    public fnb(jnb jnbVar, Context context) {
        this.r = jnbVar;
        this.c = context;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.h;
    }

    @Override
    public final int d(int i) {
        jnb jnbVar = this.r;
        if (jnbVar.P1 != null) {
            Object obj = this.e.get(i);
            if (obj != null) {
                if (!(obj instanceof TLRPC.Document)) {
                    return 2;
                }
                return 0;
            }
            return 1;
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = jnbVar.L1;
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
        jnb jnbVar = this.r;
        int i4 = 0;
        if (jnbVar.P1 != null) {
            int measuredWidth = jnbVar.l1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = cn.q.x;
            }
            int M = measuredWidth / cn.M(72.0f);
            this.d = M;
            jnbVar.F1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i5 = 0; i5 < jnbVar.P1.size(); i5++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) jnbVar.P1.get(i5);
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
            ArrayList arrayList = jnbVar.R1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = jnbVar.L1;
                if (tL_messages_stickerSet != null) {
                    i4 = tL_messages_stickerSet.documents.size();
                }
                this.h = i4;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = jnbVar.L1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = jnbVar.L1.set;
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
    public final void t(vo9 vo9Var, int i) {
        View view = vo9Var.a;
        jnb jnbVar = this.r;
        ArrayList arrayList = jnbVar.P1;
        if (arrayList != null) {
            int i2 = vo9Var.f;
            SparseArray sparseArray = this.e;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        ((ug4) view).c((TLRPC.StickerSetCovered) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
                        return;
                    }
                    return;
                }
                ((s94) view).setHeight(cn.M(82.0f));
                return;
            }
            ((nlb) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (jnbVar.Q1 != null) {
            ((nlb) view).setSticker((xoa) jnbVar.R1.get(i));
        } else if (vo9Var.f != 3) {
            nlb nlbVar = (nlb) view;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = jnbVar.L1;
            if (tL_messages_stickerSet != null) {
                nlbVar.d(tL_messages_stickerSet.documents.get(i), null, jnbVar.L1, null, jnbVar.a2, jnbVar.K1);
                nlbVar.N.setOnClickListener(new t59(this, nlbVar, (byte) 27));
            }
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        jnb jnbVar = this.r;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        frameLayout = null;
                    } else {
                        z6c z6cVar = jnbVar.K0;
                        ?? frameLayout2 = new FrameLayout(context);
                        frameLayout2.a = z6cVar;
                        View view = new View(context);
                        frameLayout2.c = view;
                        int M = cn.M(28.0f);
                        int i2 = d7c.yf;
                        ShapeDrawable Z = d7c.Z(M, d7c.q1(0.12f, d7c.u0(i2, z6cVar)));
                        frameLayout2.b = Z;
                        Drawable e = y50.e(context, 2131231086);
                        f8c.x(frameLayout2, e, i2, z6cVar, PorterDuff.Mode.MULTIPLY);
                        qr2 qr2Var = new qr2(Z, e);
                        int M2 = cn.M(56.0f);
                        int M3 = cn.M(56.0f);
                        qr2Var.h = M2;
                        qr2Var.n = M3;
                        int M4 = cn.M(24.0f);
                        int M5 = cn.M(24.0f);
                        qr2Var.e = M4;
                        qr2Var.f = M5;
                        view.setBackground(qr2Var);
                        slf.a(view);
                        frameLayout2.addView(view, eff.e(56, 56, 17));
                        frameLayout = frameLayout2;
                    }
                } else {
                    frameLayout = new ug4(8, jnbVar.K0, this.c, true, false);
                }
            } else {
                frameLayout = new s94(context);
            }
        } else {
            enb enbVar = new enb(this, context, jnbVar.K0);
            enbVar.getImageView().l0(7);
            frameLayout = enbVar;
        }
        return new vo9(frameLayout);
    }
}
