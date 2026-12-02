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
public final class hbc extends tb9 {
    public final Context c;
    public boolean r;
    public boolean s;
    public int x;
    public final ibc y;
    public final SparseArray d = new SparseArray();
    public final ArrayList e = new ArrayList();
    public final SparseArray f = new SparseArray();
    public final HashMap h = new HashMap();
    public final ArrayList n = new ArrayList();
    public int w = 5;

    public hbc(ibc ibcVar, Context context) {
        this.y = ibcVar;
        this.c = context;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        if (zc9Var.f == 5) {
            return true;
        }
        return false;
    }

    public final void E(int r19, android.view.View r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hbc.E(int, android.view.View, boolean):void");
    }

    public final void F(org.telegram.tgnet.TLRPC.StickerSetCovered r9, android.widget.FrameLayout r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hbc.F(org.telegram.tgnet.TLRPC$StickerSetCovered, android.widget.FrameLayout):void");
    }

    public final void G() {
        int i;
        int i2;
        ibc ibcVar = this.y;
        int measuredWidth = ibcVar.getMeasuredWidth();
        int i3 = 0;
        if (measuredWidth != 0) {
            int max = Math.max(5, measuredWidth / gl.M(72.0f));
            this.w = max;
            zac zacVar = ibcVar.r;
            if (zacVar.J != max) {
                zacVar.x1(max);
                ibcVar.K = false;
            }
        }
        if (ibcVar.K) {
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
        nv6 d0 = nv6.d0(ibcVar.a);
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
            ibcVar.K = true;
            ibcVar.L = d0.Z();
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
    public final void t(zc9 zc9Var, int i) {
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return;
                        }
                    } else {
                        ((m85) view).setText(ue6.M0(2131747478, null));
                        return;
                    }
                }
                E(i, view, false);
                return;
            }
            ((b44) view).setHeight(gl.M(82.0f));
            return;
        }
        ((y7b) view).d((TLRPC.Document) this.d.get(i), null, this.f.get(i), null, false, false);
    }

    @Override
    public final void v(zc9 zc9Var, int i, List list) {
        if (list.contains(0)) {
            int i2 = zc9Var.f;
            if (i2 != 2 && i2 != 5) {
                return;
            }
            E(i, zc9Var.a, true);
            return;
        }
        t(zc9Var, i);
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        ja4 ja4Var;
        ibc ibcVar = this.y;
        atb atbVar = ibcVar.Q;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                ja4Var = null;
                            } else {
                                ja4 ja4Var2 = new ja4(context, atbVar);
                                ja4Var2.setAddOnClickListener(new View.OnClickListener(this) {
                                    public final hbc b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void onClick(View view) {
                                        byte b = r2;
                                        hbc hbcVar = this.b;
                                        switch (b) {
                                            case 0:
                                                na4 na4Var = (na4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet = na4Var.getStickerSet();
                                                ibc ibcVar2 = hbcVar.y;
                                                LongSparseArray longSparseArray = ibcVar2.d;
                                                LongSparseArray longSparseArray2 = ibcVar2.e;
                                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                                    if (na4Var.r) {
                                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                                        ibcVar2.b.h(stickerSet);
                                                        return;
                                                    }
                                                    hbcVar.F(stickerSet, na4Var);
                                                    return;
                                                }
                                                return;
                                            default:
                                                ja4 ja4Var3 = (ja4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet2 = ja4Var3.getStickerSet();
                                                ibc ibcVar3 = hbcVar.y;
                                                LongSparseArray longSparseArray3 = ibcVar3.d;
                                                LongSparseArray longSparseArray4 = ibcVar3.e;
                                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                                    if (ja4Var3.w) {
                                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                                        ibcVar3.b.h(stickerSet2);
                                                        return;
                                                    }
                                                    hbcVar.F(stickerSet2, ja4Var3);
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
                            ja4Var = new m85(context, atbVar);
                        }
                    } else {
                        ja4Var = new View(context);
                    }
                } else {
                    na4 na4Var = new na4(17, ibcVar.Q, this.c, true, true);
                    na4Var.setAddOnClickListener(new View.OnClickListener(this) {
                        public final hbc b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            hbc hbcVar = this.b;
                            switch (b) {
                                case 0:
                                    na4 na4Var2 = (na4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet = na4Var2.getStickerSet();
                                    ibc ibcVar2 = hbcVar.y;
                                    LongSparseArray longSparseArray = ibcVar2.d;
                                    LongSparseArray longSparseArray2 = ibcVar2.e;
                                    if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                        if (na4Var2.r) {
                                            longSparseArray2.put(stickerSet.set.id, stickerSet);
                                            ibcVar2.b.h(stickerSet);
                                            return;
                                        }
                                        hbcVar.F(stickerSet, na4Var2);
                                        return;
                                    }
                                    return;
                                default:
                                    ja4 ja4Var3 = (ja4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet2 = ja4Var3.getStickerSet();
                                    ibc ibcVar3 = hbcVar.y;
                                    LongSparseArray longSparseArray3 = ibcVar3.d;
                                    LongSparseArray longSparseArray4 = ibcVar3.e;
                                    if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                        if (ja4Var3.w) {
                                            longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                            ibcVar3.b.h(stickerSet2);
                                            return;
                                        }
                                        hbcVar.F(stickerSet2, ja4Var3);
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
            n34 n34Var = new n34(context, false, atbVar, (byte) 3);
            n34Var.getImageView().m0(3);
            ja4Var = n34Var;
        }
        return new zc9(ja4Var);
    }
}
