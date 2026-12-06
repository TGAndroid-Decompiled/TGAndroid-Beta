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
public final class udc extends be9 {
    public final Context c;
    public boolean r;
    public boolean s;
    public int x;
    public final vdc y;
    public final SparseArray d = new SparseArray();
    public final ArrayList e = new ArrayList();
    public final SparseArray f = new SparseArray();
    public final HashMap h = new HashMap();
    public final ArrayList n = new ArrayList();
    public int w = 5;

    public udc(vdc vdcVar, Context context) {
        this.y = vdcVar;
        this.c = context;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.f == 5) {
            return true;
        }
        return false;
    }

    public final void E(int r19, android.view.View r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.udc.E(int, android.view.View, boolean):void");
    }

    public final void F(org.telegram.tgnet.TLRPC.StickerSetCovered r9, android.widget.FrameLayout r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.udc.F(org.telegram.tgnet.TLRPC$StickerSetCovered, android.widget.FrameLayout):void");
    }

    public final void G() {
        int i;
        int i2;
        vdc vdcVar = this.y;
        int measuredWidth = vdcVar.getMeasuredWidth();
        int i3 = 0;
        if (measuredWidth != 0) {
            int max = Math.max(5, measuredWidth / ul.M(72.0f));
            this.w = max;
            mdc mdcVar = vdcVar.r;
            if (mdcVar.J != max) {
                mdcVar.x1(max);
                vdcVar.K = false;
            }
        }
        if (vdcVar.K) {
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
        yw6 d0 = yw6.d0(vdcVar.a);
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
            vdcVar.K = true;
            vdcVar.L = d0.Z();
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
    public final void t(ef9 ef9Var, int i) {
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return;
                        }
                    } else {
                        ((w95) view).setText(fg6.M0(2131747439, null));
                        return;
                    }
                }
                E(i, view, false);
                return;
            }
            ((b54) view).setHeight(ul.M(82.0f));
            return;
        }
        ((nab) view).d((TLRPC.Document) this.d.get(i), null, this.f.get(i), null, false, false);
    }

    @Override
    public final void u(ef9 ef9Var, int i, List list) {
        if (list.contains(0)) {
            int i2 = ef9Var.f;
            if (i2 != 2 && i2 != 5) {
                return;
            }
            E(i, ef9Var.a, true);
            return;
        }
        t(ef9Var, i);
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        hb4 hb4Var;
        vdc vdcVar = this.y;
        nvb nvbVar = vdcVar.Q;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                hb4Var = null;
                            } else {
                                hb4 hb4Var2 = new hb4(context, nvbVar);
                                hb4Var2.setAddOnClickListener(new View.OnClickListener(this) {
                                    public final udc b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void onClick(View view) {
                                        byte b = r2;
                                        udc udcVar = this.b;
                                        switch (b) {
                                            case 0:
                                                lb4 lb4Var = (lb4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet = lb4Var.getStickerSet();
                                                vdc vdcVar2 = udcVar.y;
                                                LongSparseArray longSparseArray = vdcVar2.d;
                                                LongSparseArray longSparseArray2 = vdcVar2.e;
                                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                                    if (lb4Var.r) {
                                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                                        vdcVar2.b.h(stickerSet);
                                                        return;
                                                    }
                                                    udcVar.F(stickerSet, lb4Var);
                                                    return;
                                                }
                                                return;
                                            default:
                                                hb4 hb4Var3 = (hb4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet2 = hb4Var3.getStickerSet();
                                                vdc vdcVar3 = udcVar.y;
                                                LongSparseArray longSparseArray3 = vdcVar3.d;
                                                LongSparseArray longSparseArray4 = vdcVar3.e;
                                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                                    if (hb4Var3.w) {
                                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                                        vdcVar3.b.h(stickerSet2);
                                                        return;
                                                    }
                                                    udcVar.F(stickerSet2, hb4Var3);
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                hb4Var2.getImageView().setLayerNum(3);
                                hb4Var = hb4Var2;
                            }
                        } else {
                            hb4Var = new w95(context, nvbVar);
                        }
                    } else {
                        hb4Var = new View(context);
                    }
                } else {
                    lb4 lb4Var = new lb4(17, vdcVar.Q, this.c, true, true);
                    lb4Var.setAddOnClickListener(new View.OnClickListener(this) {
                        public final udc b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            udc udcVar = this.b;
                            switch (b) {
                                case 0:
                                    lb4 lb4Var2 = (lb4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet = lb4Var2.getStickerSet();
                                    vdc vdcVar2 = udcVar.y;
                                    LongSparseArray longSparseArray = vdcVar2.d;
                                    LongSparseArray longSparseArray2 = vdcVar2.e;
                                    if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                        if (lb4Var2.r) {
                                            longSparseArray2.put(stickerSet.set.id, stickerSet);
                                            vdcVar2.b.h(stickerSet);
                                            return;
                                        }
                                        udcVar.F(stickerSet, lb4Var2);
                                        return;
                                    }
                                    return;
                                default:
                                    hb4 hb4Var3 = (hb4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet2 = hb4Var3.getStickerSet();
                                    vdc vdcVar3 = udcVar.y;
                                    LongSparseArray longSparseArray3 = vdcVar3.d;
                                    LongSparseArray longSparseArray4 = vdcVar3.e;
                                    if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                        if (hb4Var3.w) {
                                            longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                            vdcVar3.b.h(stickerSet2);
                                            return;
                                        }
                                        udcVar.F(stickerSet2, hb4Var3);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    hb4Var = lb4Var;
                }
            } else {
                hb4Var = new b54(context);
            }
        } else {
            n44 n44Var = new n44(context, false, nvbVar, (byte) 3);
            n44Var.getImageView().m0(3);
            hb4Var = n44Var;
        }
        return new ef9(hb4Var);
    }
}
