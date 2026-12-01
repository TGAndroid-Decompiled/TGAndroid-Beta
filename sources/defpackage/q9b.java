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
public final class q9b extends tb9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final u9b r;

    public q9b(u9b u9bVar, Context context) {
        this.r = u9bVar;
        this.c = context;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.h;
    }

    @Override
    public final int d(int i) {
        u9b u9bVar = this.r;
        if (u9bVar.M1 != null) {
            Object obj = this.e.get(i);
            if (obj != null) {
                if (!(obj instanceof TLRPC.Document)) {
                    return 2;
                }
                return 0;
            }
            return 1;
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = u9bVar.I1;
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
        u9b u9bVar = this.r;
        int i4 = 0;
        if (u9bVar.M1 != null) {
            int measuredWidth = u9bVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = gl.q.x;
            }
            int M = measuredWidth / gl.M(72.0f);
            this.d = M;
            u9bVar.C1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i5 = 0; i5 < u9bVar.M1.size(); i5++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) u9bVar.M1.get(i5);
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
            ArrayList arrayList = u9bVar.O1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = u9bVar.I1;
                if (tL_messages_stickerSet != null) {
                    i4 = tL_messages_stickerSet.documents.size();
                }
                this.h = i4;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = u9bVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = u9bVar.I1.set;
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
    public final void t(zc9 zc9Var, int i) {
        View view = zc9Var.a;
        u9b u9bVar = this.r;
        ArrayList arrayList = u9bVar.M1;
        if (arrayList != null) {
            int i2 = zc9Var.f;
            SparseArray sparseArray = this.e;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        ((na4) view).c((TLRPC.StickerSetCovered) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
                        return;
                    }
                    return;
                }
                ((b44) view).setHeight(gl.M(82.0f));
                return;
            }
            ((y7b) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (u9bVar.N1 != null) {
            ((y7b) view).setSticker((hca) u9bVar.O1.get(i));
        } else if (zc9Var.f != 3) {
            y7b y7bVar = (y7b) view;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = u9bVar.I1;
            if (tL_messages_stickerSet != null) {
                y7bVar.d(tL_messages_stickerSet.documents.get(i), null, u9bVar.I1, null, u9bVar.X1, u9bVar.H1);
                y7bVar.K.setOnClickListener(new f29(this, y7bVar, (byte) 26));
            }
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        u9b u9bVar = this.r;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        frameLayout = null;
                    } else {
                        atb atbVar = u9bVar.H0;
                        ?? frameLayout2 = new FrameLayout(context);
                        frameLayout2.a = atbVar;
                        View view = new View(context);
                        frameLayout2.c = view;
                        int M = gl.M(28.0f);
                        int i2 = etb.Ef;
                        ShapeDrawable b0 = etb.b0(M, etb.p1(0.12f, etb.v0(i2, atbVar)));
                        frameLayout2.b = b0;
                        Drawable e = m00.e(context, 2131231085);
                        cub.x(frameLayout2, e, i2, atbVar, PorterDuff.Mode.MULTIPLY);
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
                        g4f.a(view);
                        frameLayout2.addView(view, vxe.e(56, 56, 17));
                        frameLayout = frameLayout2;
                    }
                } else {
                    frameLayout = new na4(8, u9bVar.H0, this.c, true, false);
                }
            } else {
                frameLayout = new b44(context);
            }
        } else {
            p9b p9bVar = new p9b(this, context, u9bVar.H0);
            p9bVar.getImageView().m0(7);
            frameLayout = p9bVar;
        }
        return new zc9(frameLayout);
    }
}
