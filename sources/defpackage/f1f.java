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
public final class f1f extends jf9 {
    public final Context c;
    public boolean r;
    public boolean s;
    public int x;
    public final g1f y;
    public final SparseArray d = new SparseArray();
    public final ArrayList e = new ArrayList();
    public final SparseArray f = new SparseArray();
    public final HashMap h = new HashMap();
    public final ArrayList n = new ArrayList();
    public int w = 5;

    public f1f(g1f g1fVar, Context context) {
        this.y = g1fVar;
        this.c = context;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        if (kg9Var.f == 5) {
            return true;
        }
        return false;
    }

    public final void E(int r19, android.view.View r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f1f.E(int, android.view.View, boolean):void");
    }

    public final void F(defpackage.rrc r9, android.widget.FrameLayout r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f1f.F(rrc, android.widget.FrameLayout):void");
    }

    public final void G() {
        int i;
        int i2;
        g1f g1fVar = this.y;
        int measuredWidth = g1fVar.getMeasuredWidth();
        int i3 = 0;
        if (measuredWidth != 0) {
            int max = Math.max(5, measuredWidth / nm.M(72.0f));
            this.w = max;
            z0f z0fVar = g1fVar.r;
            if (z0fVar.J != max) {
                z0fVar.x1(max);
                g1fVar.N = false;
            }
        }
        if (g1fVar.N) {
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
        sy6 e0 = sy6.e0(g1fVar.a);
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
            rrc rrcVar = (rrc) arrayList2.get(i4);
            if (!rrcVar.covers.isEmpty() || rrcVar.cover != null) {
                if (i4 == size) {
                    int i7 = this.x;
                    this.x = i7 + 1;
                    sparseArray.put(i7, -1);
                }
                arrayList.add(rrcVar);
                sparseArray2.put(this.x, rrcVar);
                hashMap.put(rrcVar, Integer.valueOf(this.x));
                int i8 = this.x;
                this.x = i8 + 1;
                int i9 = i5 + 1;
                sparseArray.put(i8, Integer.valueOf(i5));
                if (!rrcVar.covers.isEmpty()) {
                    i6 = (int) Math.ceil(rrcVar.covers.size() / this.w);
                    for (int i10 = i3; i10 < rrcVar.covers.size(); i10++) {
                        sparseArray.put(this.x + i10, rrcVar.covers.get(i10));
                    }
                } else {
                    sparseArray.put(this.x, rrcVar.cover);
                }
                int i11 = 0;
                while (true) {
                    i = this.w * i6;
                    i2 = this.x;
                    if (i11 >= i) {
                        break;
                    }
                    sparseArray2.put(i2 + i11, rrcVar);
                    i11++;
                }
                this.x = i + i2;
                i5 = i9;
            }
            i4++;
            i3 = 0;
        }
        if (this.x != 0) {
            g1fVar.N = true;
            g1fVar.O = e0.a0();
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
    public final void t(kg9 kg9Var, int i) {
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return;
                        }
                    } else {
                        ((id5) view).setText(ki6.M0(2131747329, null));
                        return;
                    }
                }
                E(i, view, false);
                return;
            }
            ((y54) view).setHeight(nm.M(82.0f));
            return;
        }
        ((xab) view).d((TLRPC.Document) this.d.get(i), null, this.f.get(i), null, false, false);
    }

    @Override
    public final void w(kg9 kg9Var, int i, List list) {
        if (list.contains(0)) {
            int i2 = kg9Var.f;
            if (i2 != 2 && i2 != 5) {
                return;
            }
            E(i, kg9Var.a, true);
            return;
        }
        t(kg9Var, i);
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        uc4 uc4Var;
        g1f g1fVar = this.y;
        wie wieVar = g1fVar.T;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                uc4Var = null;
                            } else {
                                uc4 uc4Var2 = new uc4(context, wieVar);
                                uc4Var2.setAddOnClickListener(new View.OnClickListener(this) {
                                    public final f1f b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void onClick(View view) {
                                        byte b = r2;
                                        f1f f1fVar = this.b;
                                        switch (b) {
                                            case 0:
                                                xc4 xc4Var = (xc4) view.getParent();
                                                rrc stickerSet = xc4Var.getStickerSet();
                                                g1f g1fVar2 = f1fVar.y;
                                                LongSparseArray longSparseArray = g1fVar2.d;
                                                LongSparseArray longSparseArray2 = g1fVar2.e;
                                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                                    if (xc4Var.r) {
                                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                                        g1fVar2.b.h(stickerSet);
                                                        return;
                                                    }
                                                    f1fVar.F(stickerSet, xc4Var);
                                                    return;
                                                }
                                                return;
                                            default:
                                                uc4 uc4Var3 = (uc4) view.getParent();
                                                rrc stickerSet2 = uc4Var3.getStickerSet();
                                                g1f g1fVar3 = f1fVar.y;
                                                LongSparseArray longSparseArray3 = g1fVar3.d;
                                                LongSparseArray longSparseArray4 = g1fVar3.e;
                                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                                    if (uc4Var3.w) {
                                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                                        g1fVar3.b.h(stickerSet2);
                                                        return;
                                                    }
                                                    f1fVar.F(stickerSet2, uc4Var3);
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                uc4Var2.getImageView().setLayerNum(3);
                                uc4Var = uc4Var2;
                            }
                        } else {
                            uc4Var = new id5(context, wieVar);
                        }
                    } else {
                        uc4Var = new View(context);
                    }
                } else {
                    xc4 xc4Var = new xc4(17, g1fVar.T, this.c, true, true);
                    xc4Var.setAddOnClickListener(new View.OnClickListener(this) {
                        public final f1f b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            f1f f1fVar = this.b;
                            switch (b) {
                                case 0:
                                    xc4 xc4Var2 = (xc4) view.getParent();
                                    rrc stickerSet = xc4Var2.getStickerSet();
                                    g1f g1fVar2 = f1fVar.y;
                                    LongSparseArray longSparseArray = g1fVar2.d;
                                    LongSparseArray longSparseArray2 = g1fVar2.e;
                                    if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                        if (xc4Var2.r) {
                                            longSparseArray2.put(stickerSet.set.id, stickerSet);
                                            g1fVar2.b.h(stickerSet);
                                            return;
                                        }
                                        f1fVar.F(stickerSet, xc4Var2);
                                        return;
                                    }
                                    return;
                                default:
                                    uc4 uc4Var3 = (uc4) view.getParent();
                                    rrc stickerSet2 = uc4Var3.getStickerSet();
                                    g1f g1fVar3 = f1fVar.y;
                                    LongSparseArray longSparseArray3 = g1fVar3.d;
                                    LongSparseArray longSparseArray4 = g1fVar3.e;
                                    if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                        if (uc4Var3.w) {
                                            longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                            g1fVar3.b.h(stickerSet2);
                                            return;
                                        }
                                        f1fVar.F(stickerSet2, uc4Var3);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    uc4Var = xc4Var;
                }
            } else {
                uc4Var = new y54(context);
            }
        } else {
            k54 k54Var = new k54(context, false, wieVar, (byte) 3);
            k54Var.getImageView().k0(3);
            uc4Var = k54Var;
        }
        return new kg9(uc4Var);
    }
}
