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
public final class ddf extends qb9 {
    public final Context c;
    public boolean r;
    public boolean s;
    public int x;
    public final edf y;
    public final SparseArray d = new SparseArray();
    public final ArrayList e = new ArrayList();
    public final SparseArray f = new SparseArray();
    public final HashMap h = new HashMap();
    public final ArrayList n = new ArrayList();
    public int w = 5;

    public ddf(edf edfVar, Context context) {
        this.y = edfVar;
        this.c = context;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        if (rc9Var.f == 5) {
            return true;
        }
        return false;
    }

    public final void E(int r19, android.view.View r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ddf.E(int, android.view.View, boolean):void");
    }

    public final void F(defpackage.szc r9, android.widget.FrameLayout r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ddf.F(szc, android.widget.FrameLayout):void");
    }

    public final void G() {
        int i;
        int i2;
        edf edfVar = this.y;
        int measuredWidth = edfVar.getMeasuredWidth();
        int i3 = 0;
        if (measuredWidth != 0) {
            int max = Math.max(5, measuredWidth / pm.M(72.0f));
            this.w = max;
            ycf ycfVar = edfVar.r;
            if (ycfVar.J != max) {
                ycfVar.x1(max);
                edfVar.N = false;
            }
        }
        if (edfVar.N) {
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
        cw6 e0 = cw6.e0(edfVar.a);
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
            szc szcVar = (szc) arrayList2.get(i4);
            if (!szcVar.covers.isEmpty() || szcVar.cover != null) {
                if (i4 == size) {
                    int i7 = this.x;
                    this.x = i7 + 1;
                    sparseArray.put(i7, -1);
                }
                arrayList.add(szcVar);
                sparseArray2.put(this.x, szcVar);
                hashMap.put(szcVar, Integer.valueOf(this.x));
                int i8 = this.x;
                this.x = i8 + 1;
                int i9 = i5 + 1;
                sparseArray.put(i8, Integer.valueOf(i5));
                if (!szcVar.covers.isEmpty()) {
                    i6 = (int) Math.ceil(szcVar.covers.size() / this.w);
                    for (int i10 = i3; i10 < szcVar.covers.size(); i10++) {
                        sparseArray.put(this.x + i10, szcVar.covers.get(i10));
                    }
                } else {
                    sparseArray.put(this.x, szcVar.cover);
                }
                int i11 = 0;
                while (true) {
                    i = this.w * i6;
                    i2 = this.x;
                    if (i11 >= i) {
                        break;
                    }
                    sparseArray2.put(i2 + i11, szcVar);
                    i11++;
                }
                this.x = i + i2;
                i5 = i9;
            }
            i4++;
            i3 = 0;
        }
        if (this.x != 0) {
            edfVar.N = true;
            edfVar.O = e0.a0();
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
    public final void t(rc9 rc9Var, int i) {
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return;
                        }
                    } else {
                        ((qa5) view).setText(rf6.M0(2131747296, null));
                        return;
                    }
                }
                E(i, view, false);
                return;
            }
            ((b44) view).setHeight(pm.M(82.0f));
            return;
        }
        ((p5b) view).d((TLRPC.Document) this.d.get(i), null, this.f.get(i), null, false, false);
    }

    @Override
    public final void w(rc9 rc9Var, int i, List list) {
        if (list.contains(0)) {
            int i2 = rc9Var.f;
            if (i2 != 2 && i2 != 5) {
                return;
            }
            E(i, rc9Var.a, true);
            return;
        }
        t(rc9Var, i);
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        ua4 ua4Var;
        edf edfVar = this.y;
        wue wueVar = edfVar.T;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                ua4Var = null;
                            } else {
                                ua4 ua4Var2 = new ua4(context, wueVar);
                                ua4Var2.setAddOnClickListener(new View.OnClickListener(this) {
                                    public final ddf b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void onClick(View view) {
                                        byte b = r2;
                                        ddf ddfVar = this.b;
                                        switch (b) {
                                            case 0:
                                                xa4 xa4Var = (xa4) view.getParent();
                                                szc stickerSet = xa4Var.getStickerSet();
                                                edf edfVar2 = ddfVar.y;
                                                LongSparseArray longSparseArray = edfVar2.d;
                                                LongSparseArray longSparseArray2 = edfVar2.e;
                                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                                    if (xa4Var.r) {
                                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                                        edfVar2.b.h(stickerSet);
                                                        return;
                                                    }
                                                    ddfVar.F(stickerSet, xa4Var);
                                                    return;
                                                }
                                                return;
                                            default:
                                                ua4 ua4Var3 = (ua4) view.getParent();
                                                szc stickerSet2 = ua4Var3.getStickerSet();
                                                edf edfVar3 = ddfVar.y;
                                                LongSparseArray longSparseArray3 = edfVar3.d;
                                                LongSparseArray longSparseArray4 = edfVar3.e;
                                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                                    if (ua4Var3.w) {
                                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                                        edfVar3.b.h(stickerSet2);
                                                        return;
                                                    }
                                                    ddfVar.F(stickerSet2, ua4Var3);
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                ua4Var2.getImageView().setLayerNum(3);
                                ua4Var = ua4Var2;
                            }
                        } else {
                            ua4Var = new qa5(context, wueVar);
                        }
                    } else {
                        ua4Var = new View(context);
                    }
                } else {
                    xa4 xa4Var = new xa4(17, edfVar.T, this.c, true, true);
                    xa4Var.setAddOnClickListener(new View.OnClickListener(this) {
                        public final ddf b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            ddf ddfVar = this.b;
                            switch (b) {
                                case 0:
                                    xa4 xa4Var2 = (xa4) view.getParent();
                                    szc stickerSet = xa4Var2.getStickerSet();
                                    edf edfVar2 = ddfVar.y;
                                    LongSparseArray longSparseArray = edfVar2.d;
                                    LongSparseArray longSparseArray2 = edfVar2.e;
                                    if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                        if (xa4Var2.r) {
                                            longSparseArray2.put(stickerSet.set.id, stickerSet);
                                            edfVar2.b.h(stickerSet);
                                            return;
                                        }
                                        ddfVar.F(stickerSet, xa4Var2);
                                        return;
                                    }
                                    return;
                                default:
                                    ua4 ua4Var3 = (ua4) view.getParent();
                                    szc stickerSet2 = ua4Var3.getStickerSet();
                                    edf edfVar3 = ddfVar.y;
                                    LongSparseArray longSparseArray3 = edfVar3.d;
                                    LongSparseArray longSparseArray4 = edfVar3.e;
                                    if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                        if (ua4Var3.w) {
                                            longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                            edfVar3.b.h(stickerSet2);
                                            return;
                                        }
                                        ddfVar.F(stickerSet2, ua4Var3);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ua4Var = xa4Var;
                }
            } else {
                ua4Var = new b44(context);
            }
        } else {
            o34 o34Var = new o34(context, false, wueVar, (byte) 3);
            o34Var.getImageView().k0(3);
            ua4Var = o34Var;
        }
        return new rc9(ua4Var);
    }
}
