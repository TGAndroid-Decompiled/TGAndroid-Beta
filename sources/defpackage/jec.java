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
public final class jec extends xe9 {
    public final Context c;
    public boolean r;
    public boolean s;
    public int x;
    public final kec y;
    public final SparseArray d = new SparseArray();
    public final ArrayList e = new ArrayList();
    public final SparseArray f = new SparseArray();
    public final HashMap h = new HashMap();
    public final ArrayList n = new ArrayList();
    public int w = 5;

    public jec(kec kecVar, Context context) {
        this.y = kecVar;
        this.c = context;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        if (zf9Var.f == 5) {
            return true;
        }
        return false;
    }

    public final void E(int r19, android.view.View r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jec.E(int, android.view.View, boolean):void");
    }

    public final void F(org.telegram.tgnet.TLRPC.StickerSetCovered r9, android.widget.FrameLayout r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jec.F(org.telegram.tgnet.TLRPC$StickerSetCovered, android.widget.FrameLayout):void");
    }

    public final void G() {
        int i;
        int i2;
        kec kecVar = this.y;
        int measuredWidth = kecVar.getMeasuredWidth();
        int i3 = 0;
        if (measuredWidth != 0) {
            int max = Math.max(5, measuredWidth / am.M(72.0f));
            this.w = max;
            bec becVar = kecVar.r;
            if (becVar.J != max) {
                becVar.x1(max);
                kecVar.K = false;
            }
        }
        if (kecVar.K) {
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
        rx6 d0 = rx6.d0(kecVar.a);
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
            kecVar.K = true;
            kecVar.L = d0.Z();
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
    public final void t(zf9 zf9Var, int i) {
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return;
                        }
                    } else {
                        ((ab5) view).setText(jh6.M0(2131747422, null));
                        return;
                    }
                }
                E(i, view, false);
                return;
            }
            ((d54) view).setHeight(am.M(82.0f));
            return;
        }
        ((ebb) view).d((TLRPC.Document) this.d.get(i), null, this.f.get(i), null, false, false);
    }

    @Override
    public final void u(zf9 zf9Var, int i, List list) {
        if (list.contains(0)) {
            int i2 = zf9Var.f;
            if (i2 != 2 && i2 != 5) {
                return;
            }
            E(i, zf9Var.a, true);
            return;
        }
        t(zf9Var, i);
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        kb4 kb4Var;
        kec kecVar = this.y;
        ewb ewbVar = kecVar.Q;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                kb4Var = null;
                            } else {
                                kb4 kb4Var2 = new kb4(context, ewbVar);
                                kb4Var2.setAddOnClickListener(new View.OnClickListener(this) {
                                    public final jec b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void onClick(View view) {
                                        byte b = r2;
                                        jec jecVar = this.b;
                                        switch (b) {
                                            case 0:
                                                ob4 ob4Var = (ob4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet = ob4Var.getStickerSet();
                                                kec kecVar2 = jecVar.y;
                                                LongSparseArray longSparseArray = kecVar2.d;
                                                LongSparseArray longSparseArray2 = kecVar2.e;
                                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                                    if (ob4Var.r) {
                                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                                        kecVar2.b.h(stickerSet);
                                                        return;
                                                    }
                                                    jecVar.F(stickerSet, ob4Var);
                                                    return;
                                                }
                                                return;
                                            default:
                                                kb4 kb4Var3 = (kb4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet2 = kb4Var3.getStickerSet();
                                                kec kecVar3 = jecVar.y;
                                                LongSparseArray longSparseArray3 = kecVar3.d;
                                                LongSparseArray longSparseArray4 = kecVar3.e;
                                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                                    if (kb4Var3.w) {
                                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                                        kecVar3.b.h(stickerSet2);
                                                        return;
                                                    }
                                                    jecVar.F(stickerSet2, kb4Var3);
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                kb4Var2.getImageView().setLayerNum(3);
                                kb4Var = kb4Var2;
                            }
                        } else {
                            kb4Var = new ab5(context, ewbVar);
                        }
                    } else {
                        kb4Var = new View(context);
                    }
                } else {
                    ob4 ob4Var = new ob4(17, kecVar.Q, this.c, true, true);
                    ob4Var.setAddOnClickListener(new View.OnClickListener(this) {
                        public final jec b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            jec jecVar = this.b;
                            switch (b) {
                                case 0:
                                    ob4 ob4Var2 = (ob4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet = ob4Var2.getStickerSet();
                                    kec kecVar2 = jecVar.y;
                                    LongSparseArray longSparseArray = kecVar2.d;
                                    LongSparseArray longSparseArray2 = kecVar2.e;
                                    if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                        if (ob4Var2.r) {
                                            longSparseArray2.put(stickerSet.set.id, stickerSet);
                                            kecVar2.b.h(stickerSet);
                                            return;
                                        }
                                        jecVar.F(stickerSet, ob4Var2);
                                        return;
                                    }
                                    return;
                                default:
                                    kb4 kb4Var3 = (kb4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet2 = kb4Var3.getStickerSet();
                                    kec kecVar3 = jecVar.y;
                                    LongSparseArray longSparseArray3 = kecVar3.d;
                                    LongSparseArray longSparseArray4 = kecVar3.e;
                                    if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                        if (kb4Var3.w) {
                                            longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                            kecVar3.b.h(stickerSet2);
                                            return;
                                        }
                                        jecVar.F(stickerSet2, kb4Var3);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    kb4Var = ob4Var;
                }
            } else {
                kb4Var = new d54(context);
            }
        } else {
            p44 p44Var = new p44(context, false, ewbVar, (byte) 3);
            p44Var.getImageView().m0(3);
            kb4Var = p44Var;
        }
        return new zf9(kb4Var);
    }
}
