package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class acc extends lc9 {
    public final Context c;
    public boolean r;
    public boolean s;
    public int x;
    public final bcc y;
    public final SparseArray d = new SparseArray();
    public final ArrayList e = new ArrayList();
    public final SparseArray f = new SparseArray();
    public final HashMap h = new HashMap();
    public final ArrayList n = new ArrayList();
    public int w = 5;

    public acc(bcc bccVar, Context context) {
        this.y = bccVar;
        this.c = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f == 5) {
            return true;
        }
        return false;
    }

    public final void E(int r19, android.view.View r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.acc.E(int, android.view.View, boolean):void");
    }

    public final void F(org.telegram.tgnet.TLRPC.StickerSetCovered r9, android.widget.FrameLayout r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.acc.F(org.telegram.tgnet.TLRPC$StickerSetCovered, android.widget.FrameLayout):void");
    }

    public final void G() {
        int i;
        int i2;
        bcc bccVar = this.y;
        int measuredWidth = bccVar.getMeasuredWidth();
        int i3 = 0;
        if (measuredWidth != 0) {
            int max = Math.max(5, measuredWidth / ol.M(72.0f));
            this.w = max;
            sbc sbcVar = bccVar.r;
            if (sbcVar.J != max) {
                sbcVar.x1(max);
                bccVar.K = false;
            }
        }
        if (bccVar.K) {
            return;
        }
        SparseArray sparseArray = this.d;
        sparseArray.clear();
        SparseArray sparseArray2 = this.f;
        sparseArray2.clear();
        HashMap hashMap = this.h;
        hashMap.clear();
        ArrayList arrayList = this.e;
        arrayList.clear();
        this.x = 0;
        hw6 d0 = hw6.d0(bccVar.a);
        ArrayList arrayList2 = new ArrayList(d0.t0[0]);
        int size = arrayList2.size();
        arrayList2.addAll(this.n);
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int i6 = 1;
            if (i4 >= arrayList2.size()) {
                break;
            }
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList2.get(i4);
            if (!stickerSetCovered.covers.isEmpty() || stickerSetCovered.cover != null) {
                if (i4 == size) {
                    int i7 = this.x;
                    this.x = i7 + 1;
                    sparseArray.put(i7, -1);
                }
                arrayList.add(stickerSetCovered);
                sparseArray2.put(this.x, stickerSetCovered);
                hashMap.put(stickerSetCovered, Integer.valueOf(this.x));
                int i8 = this.x;
                this.x = i8 + 1;
                int i9 = i5 + 1;
                sparseArray.put(i8, Integer.valueOf(i5));
                if (!stickerSetCovered.covers.isEmpty()) {
                    i6 = (int) Math.ceil(stickerSetCovered.covers.size() / this.w);
                    for (int i10 = i3; i10 < stickerSetCovered.covers.size(); i10++) {
                        sparseArray.put(this.x + i10, stickerSetCovered.covers.get(i10));
                    }
                } else {
                    sparseArray.put(this.x, stickerSetCovered.cover);
                }
                int i11 = 0;
                while (true) {
                    i = this.w * i6;
                    i2 = this.x;
                    if (i11 >= i) {
                        break;
                    }
                    sparseArray2.put(i2 + i11, stickerSetCovered);
                    i11++;
                }
                this.x = i + i2;
                i5 = i9;
            }
            i4++;
            i3 = 0;
        }
        if (this.x != 0) {
            bccVar.K = true;
            bccVar.L = d0.Z();
        }
        f();
    }

    @Override
    public final int b() {
        return this.x + 1;
    }

    @Override
    public final int d(int i) {
        if (i == this.x) {
            return 3;
        }
        Object obj = this.d.get(i);
        if (obj != null) {
            if (obj instanceof TLRPC.Document) {
                return 0;
            }
            if (obj.equals(-1)) {
                return 4;
            }
            return 2;
        }
        return 1;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return;
                        }
                    } else {
                        ((h95) view).setText(pf6.M0(2131747478, null));
                        return;
                    }
                }
                E(i, view, false);
                return;
            }
            ((w44) view).setHeight(ol.M(82.0f));
            return;
        }
        ((r8b) view).d((TLRPC.Document) this.d.get(i), null, this.f.get(i), null, false, false);
    }

    @Override
    public final void w(pd9 pd9Var, int i, List list) {
        if (list.contains(0)) {
            int i2 = pd9Var.f;
            if (i2 != 2 && i2 != 5) {
                return;
            }
            E(i, pd9Var.a, true);
            return;
        }
        t(pd9Var, i);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        eb4 eb4Var;
        bcc bccVar = this.y;
        stb stbVar = bccVar.Q;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                eb4Var = null;
                            } else {
                                eb4 eb4Var2 = new eb4(context, stbVar);
                                eb4Var2.setAddOnClickListener(new View.OnClickListener(this) {
                                    public final acc b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void onClick(View view) {
                                        byte b = r2;
                                        acc accVar = this.b;
                                        switch (b) {
                                            case 0:
                                                ib4 ib4Var = (ib4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet = ib4Var.getStickerSet();
                                                bcc bccVar2 = accVar.y;
                                                LongSparseArray longSparseArray = bccVar2.d;
                                                LongSparseArray longSparseArray2 = bccVar2.e;
                                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                                    if (ib4Var.r) {
                                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                                        bccVar2.b.h(stickerSet);
                                                        return;
                                                    }
                                                    accVar.F(stickerSet, ib4Var);
                                                    return;
                                                }
                                                return;
                                            default:
                                                eb4 eb4Var3 = (eb4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet2 = eb4Var3.getStickerSet();
                                                bcc bccVar3 = accVar.y;
                                                LongSparseArray longSparseArray3 = bccVar3.d;
                                                LongSparseArray longSparseArray4 = bccVar3.e;
                                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                                    if (eb4Var3.w) {
                                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                                        bccVar3.b.h(stickerSet2);
                                                        return;
                                                    }
                                                    accVar.F(stickerSet2, eb4Var3);
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                eb4Var2.getImageView().setLayerNum(3);
                                eb4Var = eb4Var2;
                            }
                        } else {
                            eb4Var = new h95(context, stbVar);
                        }
                    } else {
                        eb4Var = new View(context);
                    }
                } else {
                    ib4 ib4Var = new ib4(17, bccVar.Q, this.c, true, true);
                    ib4Var.setAddOnClickListener(new View.OnClickListener(this) {
                        public final acc b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            acc accVar = this.b;
                            switch (b) {
                                case 0:
                                    ib4 ib4Var2 = (ib4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet = ib4Var2.getStickerSet();
                                    bcc bccVar2 = accVar.y;
                                    LongSparseArray longSparseArray = bccVar2.d;
                                    LongSparseArray longSparseArray2 = bccVar2.e;
                                    if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                        if (ib4Var2.r) {
                                            longSparseArray2.put(stickerSet.set.id, stickerSet);
                                            bccVar2.b.h(stickerSet);
                                            return;
                                        }
                                        accVar.F(stickerSet, ib4Var2);
                                        return;
                                    }
                                    return;
                                default:
                                    eb4 eb4Var3 = (eb4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet2 = eb4Var3.getStickerSet();
                                    bcc bccVar3 = accVar.y;
                                    LongSparseArray longSparseArray3 = bccVar3.d;
                                    LongSparseArray longSparseArray4 = bccVar3.e;
                                    if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                        if (eb4Var3.w) {
                                            longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                            bccVar3.b.h(stickerSet2);
                                            return;
                                        }
                                        accVar.F(stickerSet2, eb4Var3);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    eb4Var = ib4Var;
                }
            } else {
                eb4Var = new w44(context);
            }
        } else {
            i44 i44Var = new i44(context, false, stbVar, (byte) 3);
            i44Var.getImageView().m0(3);
            eb4Var = i44Var;
        }
        return new pd9(eb4Var);
    }
}
