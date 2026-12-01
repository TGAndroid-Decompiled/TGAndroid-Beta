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
public final class ebc extends sb9 {
    public final Context c;
    public boolean r;
    public boolean s;
    public int x;
    public final fbc y;
    public final SparseArray d = new SparseArray();
    public final ArrayList e = new ArrayList();
    public final SparseArray f = new SparseArray();
    public final HashMap h = new HashMap();
    public final ArrayList n = new ArrayList();
    public int w = 5;

    public ebc(fbc fbcVar, Context context) {
        this.y = fbcVar;
        this.c = context;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        if (yc9Var.f == 5) {
            return true;
        }
        return false;
    }

    public final void E(int r19, android.view.View r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ebc.E(int, android.view.View, boolean):void");
    }

    public final void F(org.telegram.tgnet.TLRPC.StickerSetCovered r9, android.widget.FrameLayout r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ebc.F(org.telegram.tgnet.TLRPC$StickerSetCovered, android.widget.FrameLayout):void");
    }

    public final void G() {
        int i;
        int i2;
        fbc fbcVar = this.y;
        int measuredWidth = fbcVar.getMeasuredWidth();
        int i3 = 0;
        if (measuredWidth != 0) {
            int max = Math.max(5, measuredWidth / gl.M(72.0f));
            this.w = max;
            wac wacVar = fbcVar.r;
            if (wacVar.J != max) {
                wacVar.x1(max);
                fbcVar.K = false;
            }
        }
        if (fbcVar.K) {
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
        ov6 d0 = ov6.d0(fbcVar.a);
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
            fbcVar.K = true;
            fbcVar.L = d0.Z();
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
    public final void t(yc9 yc9Var, int i) {
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return;
                        }
                    } else {
                        ((n85) view).setText(ve6.M0(2131747483, null));
                        return;
                    }
                }
                E(i, view, false);
                return;
            }
            ((c44) view).setHeight(gl.M(82.0f));
            return;
        }
        ((x7b) view).d((TLRPC.Document) this.d.get(i), null, this.f.get(i), null, false, false);
    }

    @Override
    public final void v(yc9 yc9Var, int i, List list) {
        if (list.contains(0)) {
            int i2 = yc9Var.f;
            if (i2 != 2 && i2 != 5) {
                return;
            }
            E(i, yc9Var.a, true);
            return;
        }
        t(yc9Var, i);
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        ka4 ka4Var;
        fbc fbcVar = this.y;
        ysb ysbVar = fbcVar.Q;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                ka4Var = null;
                            } else {
                                ka4 ka4Var2 = new ka4(context, ysbVar);
                                ka4Var2.setAddOnClickListener(new View.OnClickListener(this) {
                                    public final ebc b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void onClick(View view) {
                                        byte b = r2;
                                        ebc ebcVar = this.b;
                                        switch (b) {
                                            case 0:
                                                oa4 oa4Var = (oa4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet = oa4Var.getStickerSet();
                                                fbc fbcVar2 = ebcVar.y;
                                                LongSparseArray longSparseArray = fbcVar2.d;
                                                LongSparseArray longSparseArray2 = fbcVar2.e;
                                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                                    if (oa4Var.r) {
                                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                                        fbcVar2.b.h(stickerSet);
                                                        return;
                                                    }
                                                    ebcVar.F(stickerSet, oa4Var);
                                                    return;
                                                }
                                                return;
                                            default:
                                                ka4 ka4Var3 = (ka4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet2 = ka4Var3.getStickerSet();
                                                fbc fbcVar3 = ebcVar.y;
                                                LongSparseArray longSparseArray3 = fbcVar3.d;
                                                LongSparseArray longSparseArray4 = fbcVar3.e;
                                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                                    if (ka4Var3.w) {
                                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                                        fbcVar3.b.h(stickerSet2);
                                                        return;
                                                    }
                                                    ebcVar.F(stickerSet2, ka4Var3);
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                ka4Var2.getImageView().setLayerNum(3);
                                ka4Var = ka4Var2;
                            }
                        } else {
                            ka4Var = new n85(context, ysbVar);
                        }
                    } else {
                        ka4Var = new View(context);
                    }
                } else {
                    oa4 oa4Var = new oa4(17, fbcVar.Q, this.c, true, true);
                    oa4Var.setAddOnClickListener(new View.OnClickListener(this) {
                        public final ebc b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            ebc ebcVar = this.b;
                            switch (b) {
                                case 0:
                                    oa4 oa4Var2 = (oa4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet = oa4Var2.getStickerSet();
                                    fbc fbcVar2 = ebcVar.y;
                                    LongSparseArray longSparseArray = fbcVar2.d;
                                    LongSparseArray longSparseArray2 = fbcVar2.e;
                                    if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                        if (oa4Var2.r) {
                                            longSparseArray2.put(stickerSet.set.id, stickerSet);
                                            fbcVar2.b.h(stickerSet);
                                            return;
                                        }
                                        ebcVar.F(stickerSet, oa4Var2);
                                        return;
                                    }
                                    return;
                                default:
                                    ka4 ka4Var3 = (ka4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet2 = ka4Var3.getStickerSet();
                                    fbc fbcVar3 = ebcVar.y;
                                    LongSparseArray longSparseArray3 = fbcVar3.d;
                                    LongSparseArray longSparseArray4 = fbcVar3.e;
                                    if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                        if (ka4Var3.w) {
                                            longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                            fbcVar3.b.h(stickerSet2);
                                            return;
                                        }
                                        ebcVar.F(stickerSet2, ka4Var3);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ka4Var = oa4Var;
                }
            } else {
                ka4Var = new c44(context);
            }
        } else {
            o34 o34Var = new o34(context, false, ysbVar, (byte) 3);
            o34Var.getImageView().m0(3);
            ka4Var = o34Var;
        }
        return new yc9(ka4Var);
    }
}
