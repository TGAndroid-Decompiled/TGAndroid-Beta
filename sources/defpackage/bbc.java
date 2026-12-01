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
public final class bbc extends pb9 {
    public final Context c;
    public boolean r;
    public boolean s;
    public int x;
    public final cbc y;
    public final SparseArray d = new SparseArray();
    public final ArrayList e = new ArrayList();
    public final SparseArray f = new SparseArray();
    public final HashMap h = new HashMap();
    public final ArrayList n = new ArrayList();
    public int w = 5;

    public bbc(cbc cbcVar, Context context) {
        this.y = cbcVar;
        this.c = context;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        if (vc9Var.f == 5) {
            return true;
        }
        return false;
    }

    public final void E(int r19, android.view.View r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bbc.E(int, android.view.View, boolean):void");
    }

    public final void F(org.telegram.tgnet.TLRPC.StickerSetCovered r9, android.widget.FrameLayout r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bbc.F(org.telegram.tgnet.TLRPC$StickerSetCovered, android.widget.FrameLayout):void");
    }

    public final void G() {
        int i;
        int i2;
        cbc cbcVar = this.y;
        int measuredWidth = cbcVar.getMeasuredWidth();
        int i3 = 0;
        if (measuredWidth != 0) {
            int max = Math.max(5, measuredWidth / gl.M(72.0f));
            this.w = max;
            tac tacVar = cbcVar.r;
            if (tacVar.J != max) {
                tacVar.x1(max);
                cbcVar.K = false;
            }
        }
        if (cbcVar.K) {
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
        nv6 d0 = nv6.d0(cbcVar.a);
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
            cbcVar.K = true;
            cbcVar.L = d0.Z();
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
    public final void t(vc9 vc9Var, int i) {
        int i2 = vc9Var.f;
        View view = vc9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return;
                        }
                    } else {
                        ((m85) view).setText(ue6.M0(2131747483, null));
                        return;
                    }
                }
                E(i, view, false);
                return;
            }
            ((b44) view).setHeight(gl.M(82.0f));
            return;
        }
        ((u7b) view).d((TLRPC.Document) this.d.get(i), null, this.f.get(i), null, false, false);
    }

    @Override
    public final void v(vc9 vc9Var, int i, List list) {
        if (list.contains(0)) {
            int i2 = vc9Var.f;
            if (i2 != 2 && i2 != 5) {
                return;
            }
            E(i, vc9Var.a, true);
            return;
        }
        t(vc9Var, i);
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        ja4 ja4Var;
        cbc cbcVar = this.y;
        vsb vsbVar = cbcVar.Q;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                ja4Var = null;
                            } else {
                                ja4 ja4Var2 = new ja4(context, vsbVar);
                                ja4Var2.setAddOnClickListener(new View.OnClickListener(this) {
                                    public final bbc b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void onClick(View view) {
                                        byte b = r2;
                                        bbc bbcVar = this.b;
                                        switch (b) {
                                            case 0:
                                                na4 na4Var = (na4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet = na4Var.getStickerSet();
                                                cbc cbcVar2 = bbcVar.y;
                                                LongSparseArray longSparseArray = cbcVar2.d;
                                                LongSparseArray longSparseArray2 = cbcVar2.e;
                                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                                    if (na4Var.r) {
                                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                                        cbcVar2.b.h(stickerSet);
                                                        return;
                                                    }
                                                    bbcVar.F(stickerSet, na4Var);
                                                    return;
                                                }
                                                return;
                                            default:
                                                ja4 ja4Var3 = (ja4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet2 = ja4Var3.getStickerSet();
                                                cbc cbcVar3 = bbcVar.y;
                                                LongSparseArray longSparseArray3 = cbcVar3.d;
                                                LongSparseArray longSparseArray4 = cbcVar3.e;
                                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                                    if (ja4Var3.w) {
                                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                                        cbcVar3.b.h(stickerSet2);
                                                        return;
                                                    }
                                                    bbcVar.F(stickerSet2, ja4Var3);
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                ja4Var2.getImageView().setLayerNum(3);
                                ja4Var = ja4Var2;
                            }
                        } else {
                            ja4Var = new m85(context, vsbVar);
                        }
                    } else {
                        ja4Var = new View(context);
                    }
                } else {
                    na4 na4Var = new na4(17, cbcVar.Q, this.c, true, true);
                    na4Var.setAddOnClickListener(new View.OnClickListener(this) {
                        public final bbc b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            bbc bbcVar = this.b;
                            switch (b) {
                                case 0:
                                    na4 na4Var2 = (na4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet = na4Var2.getStickerSet();
                                    cbc cbcVar2 = bbcVar.y;
                                    LongSparseArray longSparseArray = cbcVar2.d;
                                    LongSparseArray longSparseArray2 = cbcVar2.e;
                                    if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                        if (na4Var2.r) {
                                            longSparseArray2.put(stickerSet.set.id, stickerSet);
                                            cbcVar2.b.h(stickerSet);
                                            return;
                                        }
                                        bbcVar.F(stickerSet, na4Var2);
                                        return;
                                    }
                                    return;
                                default:
                                    ja4 ja4Var3 = (ja4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet2 = ja4Var3.getStickerSet();
                                    cbc cbcVar3 = bbcVar.y;
                                    LongSparseArray longSparseArray3 = cbcVar3.d;
                                    LongSparseArray longSparseArray4 = cbcVar3.e;
                                    if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                        if (ja4Var3.w) {
                                            longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                            cbcVar3.b.h(stickerSet2);
                                            return;
                                        }
                                        bbcVar.F(stickerSet2, ja4Var3);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ja4Var = na4Var;
                }
            } else {
                ja4Var = new b44(context);
            }
        } else {
            n34 n34Var = new n34(context, false, vsbVar, (byte) 3);
            n34Var.getImageView().m0(3);
            ja4Var = n34Var;
        }
        return new vc9(ja4Var);
    }
}
