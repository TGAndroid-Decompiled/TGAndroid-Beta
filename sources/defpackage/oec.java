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
public final class oec extends gf9 {
    public final Context c;
    public boolean r;
    public boolean s;
    public int x;
    public final pec y;
    public final SparseArray d = new SparseArray();
    public final ArrayList e = new ArrayList();
    public final SparseArray f = new SparseArray();
    public final HashMap h = new HashMap();
    public final ArrayList n = new ArrayList();
    public int w = 5;

    public oec(pec pecVar, Context context) {
        this.y = pecVar;
        this.c = context;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.f == 5) {
            return true;
        }
        return false;
    }

    public final void E(int r19, android.view.View r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oec.E(int, android.view.View, boolean):void");
    }

    public final void F(org.telegram.tgnet.TLRPC.StickerSetCovered r9, android.widget.FrameLayout r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oec.F(org.telegram.tgnet.TLRPC$StickerSetCovered, android.widget.FrameLayout):void");
    }

    public final void G() {
        int i;
        int i2;
        pec pecVar = this.y;
        int measuredWidth = pecVar.getMeasuredWidth();
        int i3 = 0;
        if (measuredWidth != 0) {
            int max = Math.max(5, measuredWidth / bm.M(72.0f));
            this.w = max;
            gec gecVar = pecVar.r;
            if (gecVar.J != max) {
                gecVar.x1(max);
                pecVar.K = false;
            }
        }
        if (pecVar.K) {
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
        dy6 d0 = dy6.d0(pecVar.a);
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
            pecVar.K = true;
            pecVar.L = d0.Z();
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
    public final void t(ig9 ig9Var, int i) {
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return;
                        }
                    } else {
                        ((bb5) view).setText(kh6.M0(2131747430, null));
                        return;
                    }
                }
                E(i, view, false);
                return;
            }
            ((f54) view).setHeight(bm.M(82.0f));
            return;
        }
        ((ibb) view).d((TLRPC.Document) this.d.get(i), null, this.f.get(i), null, false, false);
    }

    @Override
    public final void u(ig9 ig9Var, int i, List list) {
        if (list.contains(0)) {
            int i2 = ig9Var.f;
            if (i2 != 2 && i2 != 5) {
                return;
            }
            E(i, ig9Var.a, true);
            return;
        }
        t(ig9Var, i);
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        lb4 lb4Var;
        pec pecVar = this.y;
        iwb iwbVar = pecVar.Q;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                lb4Var = null;
                            } else {
                                lb4 lb4Var2 = new lb4(context, iwbVar);
                                lb4Var2.setAddOnClickListener(new View.OnClickListener(this) {
                                    public final oec b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void onClick(View view) {
                                        byte b = r2;
                                        oec oecVar = this.b;
                                        switch (b) {
                                            case 0:
                                                pb4 pb4Var = (pb4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet = pb4Var.getStickerSet();
                                                pec pecVar2 = oecVar.y;
                                                LongSparseArray longSparseArray = pecVar2.d;
                                                LongSparseArray longSparseArray2 = pecVar2.e;
                                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                                    if (pb4Var.r) {
                                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                                        pecVar2.b.h(stickerSet);
                                                        return;
                                                    }
                                                    oecVar.F(stickerSet, pb4Var);
                                                    return;
                                                }
                                                return;
                                            default:
                                                lb4 lb4Var3 = (lb4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet2 = lb4Var3.getStickerSet();
                                                pec pecVar3 = oecVar.y;
                                                LongSparseArray longSparseArray3 = pecVar3.d;
                                                LongSparseArray longSparseArray4 = pecVar3.e;
                                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                                    if (lb4Var3.w) {
                                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                                        pecVar3.b.h(stickerSet2);
                                                        return;
                                                    }
                                                    oecVar.F(stickerSet2, lb4Var3);
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                lb4Var2.getImageView().setLayerNum(3);
                                lb4Var = lb4Var2;
                            }
                        } else {
                            lb4Var = new bb5(context, iwbVar);
                        }
                    } else {
                        lb4Var = new View(context);
                    }
                } else {
                    pb4 pb4Var = new pb4(17, pecVar.Q, this.c, true, true);
                    pb4Var.setAddOnClickListener(new View.OnClickListener(this) {
                        public final oec b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            oec oecVar = this.b;
                            switch (b) {
                                case 0:
                                    pb4 pb4Var2 = (pb4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet = pb4Var2.getStickerSet();
                                    pec pecVar2 = oecVar.y;
                                    LongSparseArray longSparseArray = pecVar2.d;
                                    LongSparseArray longSparseArray2 = pecVar2.e;
                                    if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                        if (pb4Var2.r) {
                                            longSparseArray2.put(stickerSet.set.id, stickerSet);
                                            pecVar2.b.h(stickerSet);
                                            return;
                                        }
                                        oecVar.F(stickerSet, pb4Var2);
                                        return;
                                    }
                                    return;
                                default:
                                    lb4 lb4Var3 = (lb4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet2 = lb4Var3.getStickerSet();
                                    pec pecVar3 = oecVar.y;
                                    LongSparseArray longSparseArray3 = pecVar3.d;
                                    LongSparseArray longSparseArray4 = pecVar3.e;
                                    if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                        if (lb4Var3.w) {
                                            longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                            pecVar3.b.h(stickerSet2);
                                            return;
                                        }
                                        oecVar.F(stickerSet2, lb4Var3);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    lb4Var = pb4Var;
                }
            } else {
                lb4Var = new f54(context);
            }
        } else {
            r44 r44Var = new r44(context, false, iwbVar, (byte) 3);
            r44Var.getImageView().m0(3);
            lb4Var = r44Var;
        }
        return new ig9(lb4Var);
    }
}
