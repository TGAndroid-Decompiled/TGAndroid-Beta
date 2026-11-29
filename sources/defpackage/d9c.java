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
public final class d9c extends t99 {
    public final Context c;
    public boolean r;
    public boolean s;
    public int x;
    public final e9c y;
    public final SparseArray d = new SparseArray();
    public final ArrayList e = new ArrayList();
    public final SparseArray f = new SparseArray();
    public final HashMap h = new HashMap();
    public final ArrayList n = new ArrayList();
    public int w = 5;

    public d9c(e9c e9cVar, Context context) {
        this.y = e9cVar;
        this.c = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f == 5) {
            return true;
        }
        return false;
    }

    public final void E(int r19, android.view.View r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d9c.E(int, android.view.View, boolean):void");
    }

    public final void F(org.telegram.tgnet.TLRPC.StickerSetCovered r9, android.widget.FrameLayout r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d9c.F(org.telegram.tgnet.TLRPC$StickerSetCovered, android.widget.FrameLayout):void");
    }

    public final void G() {
        int i;
        int i2;
        e9c e9cVar = this.y;
        int measuredWidth = e9cVar.getMeasuredWidth();
        int i3 = 0;
        if (measuredWidth != 0) {
            int max = Math.max(5, measuredWidth / hm.L(72.0f));
            this.w = max;
            u8c u8cVar = e9cVar.r;
            if (u8cVar.J != max) {
                u8cVar.x1(max);
                e9cVar.K = false;
            }
        }
        if (e9cVar.K) {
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
        iu6 d0 = iu6.d0(e9cVar.a);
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
            e9cVar.K = true;
            e9cVar.L = d0.Z();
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
    public final void t(xa9 xa9Var, int i) {
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return;
                        }
                    } else {
                        ((h75) view).setText(nd6.M0(2131747459, null));
                        return;
                    }
                }
                E(i, view, false);
                return;
            }
            ((y34) view).setHeight(hm.L(82.0f));
            return;
        }
        ((t5b) view).d((TLRPC.Document) this.d.get(i), null, this.f.get(i), null, false, false);
    }

    @Override
    public final void w(xa9 xa9Var, int i, List list) {
        if (list.contains(0)) {
            int i2 = xa9Var.f;
            if (i2 != 2 && i2 != 5) {
                return;
            }
            E(i, xa9Var.a, true);
            return;
        }
        t(xa9Var, i);
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        ga4 ga4Var;
        e9c e9cVar = this.y;
        wqb wqbVar = e9cVar.Q;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                ga4Var = null;
                            } else {
                                ga4 ga4Var2 = new ga4(context, wqbVar);
                                ga4Var2.setAddOnClickListener(new View.OnClickListener(this) {
                                    public final d9c b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void onClick(View view) {
                                        byte b = r2;
                                        d9c d9cVar = this.b;
                                        switch (b) {
                                            case 0:
                                                ka4 ka4Var = (ka4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet = ka4Var.getStickerSet();
                                                e9c e9cVar2 = d9cVar.y;
                                                LongSparseArray longSparseArray = e9cVar2.d;
                                                LongSparseArray longSparseArray2 = e9cVar2.e;
                                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                                    if (ka4Var.r) {
                                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                                        e9cVar2.b.h(stickerSet);
                                                        return;
                                                    }
                                                    d9cVar.F(stickerSet, ka4Var);
                                                    return;
                                                }
                                                return;
                                            default:
                                                ga4 ga4Var3 = (ga4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet2 = ga4Var3.getStickerSet();
                                                e9c e9cVar3 = d9cVar.y;
                                                LongSparseArray longSparseArray3 = e9cVar3.d;
                                                LongSparseArray longSparseArray4 = e9cVar3.e;
                                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                                    if (ga4Var3.w) {
                                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                                        e9cVar3.b.h(stickerSet2);
                                                        return;
                                                    }
                                                    d9cVar.F(stickerSet2, ga4Var3);
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                ga4Var2.getImageView().setLayerNum(3);
                                ga4Var = ga4Var2;
                            }
                        } else {
                            ga4Var = new h75(context, wqbVar);
                        }
                    } else {
                        ga4Var = new View(context);
                    }
                } else {
                    ka4 ka4Var = new ka4(17, e9cVar.Q, this.c, true, true);
                    ka4Var.setAddOnClickListener(new View.OnClickListener(this) {
                        public final d9c b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            d9c d9cVar = this.b;
                            switch (b) {
                                case 0:
                                    ka4 ka4Var2 = (ka4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet = ka4Var2.getStickerSet();
                                    e9c e9cVar2 = d9cVar.y;
                                    LongSparseArray longSparseArray = e9cVar2.d;
                                    LongSparseArray longSparseArray2 = e9cVar2.e;
                                    if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                        if (ka4Var2.r) {
                                            longSparseArray2.put(stickerSet.set.id, stickerSet);
                                            e9cVar2.b.h(stickerSet);
                                            return;
                                        }
                                        d9cVar.F(stickerSet, ka4Var2);
                                        return;
                                    }
                                    return;
                                default:
                                    ga4 ga4Var3 = (ga4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet2 = ga4Var3.getStickerSet();
                                    e9c e9cVar3 = d9cVar.y;
                                    LongSparseArray longSparseArray3 = e9cVar3.d;
                                    LongSparseArray longSparseArray4 = e9cVar3.e;
                                    if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                        if (ga4Var3.w) {
                                            longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                            e9cVar3.b.h(stickerSet2);
                                            return;
                                        }
                                        d9cVar.F(stickerSet2, ga4Var3);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ga4Var = ka4Var;
                }
            } else {
                ga4Var = new y34(context);
            }
        } else {
            k34 k34Var = new k34(context, false, wqbVar, (byte) 3);
            k34Var.getImageView().m0(3);
            ga4Var = k34Var;
        }
        return new xa9(ga4Var);
    }
}
