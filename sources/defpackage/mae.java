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
public final class mae extends no9 {
    public final Context c;
    public boolean r;
    public boolean s;
    public int x;
    public final nae y;
    public final SparseArray d = new SparseArray();
    public final ArrayList e = new ArrayList();
    public final SparseArray f = new SparseArray();
    public final HashMap h = new HashMap();
    public final ArrayList n = new ArrayList();
    public int w = 5;

    public mae(nae naeVar, Context context) {
        this.y = naeVar;
        this.c = context;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        if (pp9Var.f == 5) {
            return true;
        }
        return false;
    }

    public final void E(int r19, android.view.View r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mae.E(int, android.view.View, boolean):void");
    }

    public final void F(org.telegram.tgnet.TLRPC.StickerSetCovered r9, android.widget.FrameLayout r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mae.F(org.telegram.tgnet.TLRPC$StickerSetCovered, android.widget.FrameLayout):void");
    }

    public final void G() {
        int i;
        int i2;
        nae naeVar = this.y;
        int measuredWidth = naeVar.getMeasuredWidth();
        int i3 = 0;
        if (measuredWidth != 0) {
            int max = Math.max(5, measuredWidth / an.M(72.0f));
            this.w = max;
            eae eaeVar = naeVar.r;
            if (eaeVar.J != max) {
                eaeVar.x1(max);
                naeVar.N = false;
            }
        }
        if (naeVar.N) {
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
        q57 e0 = q57.e0(naeVar.a);
        ArrayList arrayList2 = new ArrayList(e0.w0[0]);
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
            naeVar.N = true;
            naeVar.O = e0.a0();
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
    public final void t(pp9 pp9Var, int i) {
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return;
                        }
                    } else {
                        ((mh5) view).setText(qo6.M0(2131747329, null));
                        return;
                    }
                }
                E(i, view, false);
                return;
            }
            ((o94) view).setHeight(an.M(82.0f));
            return;
        }
        ((fmb) view).d((TLRPC.Document) this.d.get(i), null, this.f.get(i), null, false, false);
    }

    @Override
    public final void w(pp9 pp9Var, int i, List list) {
        if (list.contains(0)) {
            int i2 = pp9Var.f;
            if (i2 != 2 && i2 != 5) {
                return;
            }
            E(i, pp9Var.a, true);
            return;
        }
        t(pp9Var, i);
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        lg4 lg4Var;
        nae naeVar = this.y;
        krd krdVar = naeVar.T;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                lg4Var = null;
                            } else {
                                lg4 lg4Var2 = new lg4(context, krdVar);
                                lg4Var2.setAddOnClickListener(new View.OnClickListener(this) {
                                    public final mae b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void onClick(View view) {
                                        byte b = r2;
                                        mae maeVar = this.b;
                                        switch (b) {
                                            case 0:
                                                pg4 pg4Var = (pg4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet = pg4Var.getStickerSet();
                                                nae naeVar2 = maeVar.y;
                                                LongSparseArray longSparseArray = naeVar2.d;
                                                LongSparseArray longSparseArray2 = naeVar2.e;
                                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                                    if (pg4Var.r) {
                                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                                        naeVar2.b.h(stickerSet);
                                                        return;
                                                    }
                                                    maeVar.F(stickerSet, pg4Var);
                                                    return;
                                                }
                                                return;
                                            default:
                                                lg4 lg4Var3 = (lg4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet2 = lg4Var3.getStickerSet();
                                                nae naeVar3 = maeVar.y;
                                                LongSparseArray longSparseArray3 = naeVar3.d;
                                                LongSparseArray longSparseArray4 = naeVar3.e;
                                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                                    if (lg4Var3.w) {
                                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                                        naeVar3.b.h(stickerSet2);
                                                        return;
                                                    }
                                                    maeVar.F(stickerSet2, lg4Var3);
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                lg4Var2.getImageView().setLayerNum(3);
                                lg4Var = lg4Var2;
                            }
                        } else {
                            lg4Var = new mh5(context, krdVar);
                        }
                    } else {
                        lg4Var = new View(context);
                    }
                } else {
                    pg4 pg4Var = new pg4(17, naeVar.T, this.c, true, true);
                    pg4Var.setAddOnClickListener(new View.OnClickListener(this) {
                        public final mae b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            mae maeVar = this.b;
                            switch (b) {
                                case 0:
                                    pg4 pg4Var2 = (pg4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet = pg4Var2.getStickerSet();
                                    nae naeVar2 = maeVar.y;
                                    LongSparseArray longSparseArray = naeVar2.d;
                                    LongSparseArray longSparseArray2 = naeVar2.e;
                                    if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                        if (pg4Var2.r) {
                                            longSparseArray2.put(stickerSet.set.id, stickerSet);
                                            naeVar2.b.h(stickerSet);
                                            return;
                                        }
                                        maeVar.F(stickerSet, pg4Var2);
                                        return;
                                    }
                                    return;
                                default:
                                    lg4 lg4Var3 = (lg4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet2 = lg4Var3.getStickerSet();
                                    nae naeVar3 = maeVar.y;
                                    LongSparseArray longSparseArray3 = naeVar3.d;
                                    LongSparseArray longSparseArray4 = naeVar3.e;
                                    if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                        if (lg4Var3.w) {
                                            longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                            naeVar3.b.h(stickerSet2);
                                            return;
                                        }
                                        maeVar.F(stickerSet2, lg4Var3);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    lg4Var = pg4Var;
                }
            } else {
                lg4Var = new o94(context);
            }
        } else {
            a94 a94Var = new a94(context, false, krdVar, (byte) 3);
            a94Var.getImageView().l0(3);
            lg4Var = a94Var;
        }
        return new pp9(lg4Var);
    }
}
