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
public final class dpc extends an9 {
    public final Context c;
    public boolean r;
    public boolean s;
    public int x;
    public final epc y;
    public final SparseArray d = new SparseArray();
    public final ArrayList e = new ArrayList();
    public final SparseArray f = new SparseArray();
    public final HashMap h = new HashMap();
    public final ArrayList n = new ArrayList();
    public int w = 5;

    public dpc(epc epcVar, Context context) {
        this.y = epcVar;
        this.c = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (co9Var.f == 5) {
            return true;
        }
        return false;
    }

    public final void E(int r19, android.view.View r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dpc.E(int, android.view.View, boolean):void");
    }

    public final void F(org.telegram.tgnet.TLRPC.StickerSetCovered r9, android.widget.FrameLayout r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dpc.F(org.telegram.tgnet.TLRPC$StickerSetCovered, android.widget.FrameLayout):void");
    }

    public final void G() {
        int i;
        int i2;
        epc epcVar = this.y;
        int measuredWidth = epcVar.getMeasuredWidth();
        int i3 = 0;
        if (measuredWidth != 0) {
            int max = Math.max(5, measuredWidth / cm.M(72.0f));
            this.w = max;
            voc vocVar = epcVar.r;
            if (vocVar.J != max) {
                vocVar.x1(max);
                epcVar.N = false;
            }
        }
        if (epcVar.N) {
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
        l47 d0 = l47.d0(epcVar.a);
        ArrayList arrayList2 = new ArrayList(d0.w0[0]);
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
            epcVar.N = true;
            epcVar.O = d0.Z();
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
    public final void t(co9 co9Var, int i) {
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return;
                        }
                    } else {
                        ((og5) view).setText(on6.M0(2131747370, null));
                        return;
                    }
                }
                E(i, view, false);
                return;
            }
            ((n84) view).setHeight(cm.M(82.0f));
            return;
        }
        ((pkb) view).d((TLRPC.Document) this.d.get(i), null, this.f.get(i), null, false, false);
    }

    @Override
    public final void w(co9 co9Var, int i, List list) {
        if (list.contains(0)) {
            int i2 = co9Var.f;
            if (i2 != 2 && i2 != 5) {
                return;
            }
            E(i, co9Var.a, true);
            return;
        }
        t(co9Var, i);
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        of4 of4Var;
        epc epcVar = this.y;
        f6c f6cVar = epcVar.T;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                of4Var = null;
                            } else {
                                of4 of4Var2 = new of4(context, f6cVar);
                                of4Var2.setAddOnClickListener(new View.OnClickListener(this) {
                                    public final dpc b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void onClick(View view) {
                                        byte b = r2;
                                        dpc dpcVar = this.b;
                                        switch (b) {
                                            case 0:
                                                sf4 sf4Var = (sf4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet = sf4Var.getStickerSet();
                                                epc epcVar2 = dpcVar.y;
                                                LongSparseArray longSparseArray = epcVar2.d;
                                                LongSparseArray longSparseArray2 = epcVar2.e;
                                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                                    if (sf4Var.r) {
                                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                                        epcVar2.b.h(stickerSet);
                                                        return;
                                                    }
                                                    dpcVar.F(stickerSet, sf4Var);
                                                    return;
                                                }
                                                return;
                                            default:
                                                of4 of4Var3 = (of4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet2 = of4Var3.getStickerSet();
                                                epc epcVar3 = dpcVar.y;
                                                LongSparseArray longSparseArray3 = epcVar3.d;
                                                LongSparseArray longSparseArray4 = epcVar3.e;
                                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                                    if (of4Var3.w) {
                                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                                        epcVar3.b.h(stickerSet2);
                                                        return;
                                                    }
                                                    dpcVar.F(stickerSet2, of4Var3);
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                of4Var2.getImageView().setLayerNum(3);
                                of4Var = of4Var2;
                            }
                        } else {
                            of4Var = new og5(context, f6cVar);
                        }
                    } else {
                        of4Var = new View(context);
                    }
                } else {
                    sf4 sf4Var = new sf4(17, epcVar.T, this.c, true, true);
                    sf4Var.setAddOnClickListener(new View.OnClickListener(this) {
                        public final dpc b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            dpc dpcVar = this.b;
                            switch (b) {
                                case 0:
                                    sf4 sf4Var2 = (sf4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet = sf4Var2.getStickerSet();
                                    epc epcVar2 = dpcVar.y;
                                    LongSparseArray longSparseArray = epcVar2.d;
                                    LongSparseArray longSparseArray2 = epcVar2.e;
                                    if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                        if (sf4Var2.r) {
                                            longSparseArray2.put(stickerSet.set.id, stickerSet);
                                            epcVar2.b.h(stickerSet);
                                            return;
                                        }
                                        dpcVar.F(stickerSet, sf4Var2);
                                        return;
                                    }
                                    return;
                                default:
                                    of4 of4Var3 = (of4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet2 = of4Var3.getStickerSet();
                                    epc epcVar3 = dpcVar.y;
                                    LongSparseArray longSparseArray3 = epcVar3.d;
                                    LongSparseArray longSparseArray4 = epcVar3.e;
                                    if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                        if (of4Var3.w) {
                                            longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                            epcVar3.b.h(stickerSet2);
                                            return;
                                        }
                                        dpcVar.F(stickerSet2, of4Var3);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    of4Var = sf4Var;
                }
            } else {
                of4Var = new n84(context);
            }
        } else {
            z74 z74Var = new z74(context, false, f6cVar, (byte) 3);
            z74Var.getImageView().l0(3);
            of4Var = z74Var;
        }
        return new co9(of4Var);
    }
}
