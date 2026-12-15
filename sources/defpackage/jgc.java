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
public final class jgc extends cg9 {
    public final Context c;
    public boolean r;
    public boolean s;
    public int x;
    public final kgc y;
    public final SparseArray d = new SparseArray();
    public final ArrayList e = new ArrayList();
    public final SparseArray f = new SparseArray();
    public final HashMap h = new HashMap();
    public final ArrayList n = new ArrayList();
    public int w = 5;

    public jgc(kgc kgcVar, Context context) {
        this.y = kgcVar;
        this.c = context;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        if (eh9Var.f == 5) {
            return true;
        }
        return false;
    }

    public final void E(int r19, android.view.View r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jgc.E(int, android.view.View, boolean):void");
    }

    public final void F(org.telegram.tgnet.TLRPC.StickerSetCovered r9, android.widget.FrameLayout r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jgc.F(org.telegram.tgnet.TLRPC$StickerSetCovered, android.widget.FrameLayout):void");
    }

    public final void G() {
        int i;
        int i2;
        kgc kgcVar = this.y;
        int measuredWidth = kgcVar.getMeasuredWidth();
        int i3 = 0;
        if (measuredWidth != 0) {
            int max = Math.max(5, measuredWidth / bm.M(72.0f));
            this.w = max;
            bgc bgcVar = kgcVar.r;
            if (bgcVar.J != max) {
                bgcVar.x1(max);
                kgcVar.K = false;
            }
        }
        if (kgcVar.K) {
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
        py6 d0 = py6.d0(kgcVar.a);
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
            kgcVar.K = true;
            kgcVar.L = d0.Z();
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
    public final void t(eh9 eh9Var, int i) {
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return;
                        }
                    } else {
                        ((ub5) view).setText(hi6.M0(2131747406, null));
                        return;
                    }
                }
                E(i, view, false);
                return;
            }
            ((t54) view).setHeight(bm.M(82.0f));
            return;
        }
        ((ucb) view).d((TLRPC.Document) this.d.get(i), null, this.f.get(i), null, false, false);
    }

    @Override
    public final void u(eh9 eh9Var, int i, List list) {
        if (list.contains(0)) {
            int i2 = eh9Var.f;
            if (i2 != 2 && i2 != 5) {
                return;
            }
            E(i, eh9Var.a, true);
            return;
        }
        t(eh9Var, i);
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        ac4 ac4Var;
        kgc kgcVar = this.y;
        yxb yxbVar = kgcVar.Q;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                ac4Var = null;
                            } else {
                                ac4 ac4Var2 = new ac4(context, yxbVar);
                                ac4Var2.setAddOnClickListener(new View.OnClickListener(this) {
                                    public final jgc b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void onClick(View view) {
                                        byte b = r2;
                                        jgc jgcVar = this.b;
                                        switch (b) {
                                            case 0:
                                                ec4 ec4Var = (ec4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet = ec4Var.getStickerSet();
                                                kgc kgcVar2 = jgcVar.y;
                                                LongSparseArray longSparseArray = kgcVar2.d;
                                                LongSparseArray longSparseArray2 = kgcVar2.e;
                                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                                    if (ec4Var.r) {
                                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                                        kgcVar2.b.h(stickerSet);
                                                        return;
                                                    }
                                                    jgcVar.F(stickerSet, ec4Var);
                                                    return;
                                                }
                                                return;
                                            default:
                                                ac4 ac4Var3 = (ac4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet2 = ac4Var3.getStickerSet();
                                                kgc kgcVar3 = jgcVar.y;
                                                LongSparseArray longSparseArray3 = kgcVar3.d;
                                                LongSparseArray longSparseArray4 = kgcVar3.e;
                                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                                    if (ac4Var3.w) {
                                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                                        kgcVar3.b.h(stickerSet2);
                                                        return;
                                                    }
                                                    jgcVar.F(stickerSet2, ac4Var3);
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                ac4Var2.getImageView().setLayerNum(3);
                                ac4Var = ac4Var2;
                            }
                        } else {
                            ac4Var = new ub5(context, yxbVar);
                        }
                    } else {
                        ac4Var = new View(context);
                    }
                } else {
                    ec4 ec4Var = new ec4(17, kgcVar.Q, this.c, true, true);
                    ec4Var.setAddOnClickListener(new View.OnClickListener(this) {
                        public final jgc b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            jgc jgcVar = this.b;
                            switch (b) {
                                case 0:
                                    ec4 ec4Var2 = (ec4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet = ec4Var2.getStickerSet();
                                    kgc kgcVar2 = jgcVar.y;
                                    LongSparseArray longSparseArray = kgcVar2.d;
                                    LongSparseArray longSparseArray2 = kgcVar2.e;
                                    if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                        if (ec4Var2.r) {
                                            longSparseArray2.put(stickerSet.set.id, stickerSet);
                                            kgcVar2.b.h(stickerSet);
                                            return;
                                        }
                                        jgcVar.F(stickerSet, ec4Var2);
                                        return;
                                    }
                                    return;
                                default:
                                    ac4 ac4Var3 = (ac4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet2 = ac4Var3.getStickerSet();
                                    kgc kgcVar3 = jgcVar.y;
                                    LongSparseArray longSparseArray3 = kgcVar3.d;
                                    LongSparseArray longSparseArray4 = kgcVar3.e;
                                    if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                        if (ac4Var3.w) {
                                            longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                            kgcVar3.b.h(stickerSet2);
                                            return;
                                        }
                                        jgcVar.F(stickerSet2, ac4Var3);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ac4Var = ec4Var;
                }
            } else {
                ac4Var = new t54(context);
            }
        } else {
            f54 f54Var = new f54(context, false, yxbVar, (byte) 3);
            f54Var.getImageView().m0(3);
            ac4Var = f54Var;
        }
        return new eh9(ac4Var);
    }
}
