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
public final class cjc extends ai9 {
    public final Context c;
    public boolean r;
    public boolean s;
    public int x;
    public final djc y;
    public final SparseArray d = new SparseArray();
    public final ArrayList e = new ArrayList();
    public final SparseArray f = new SparseArray();
    public final HashMap h = new HashMap();
    public final ArrayList n = new ArrayList();
    public int w = 5;

    public cjc(djc djcVar, Context context) {
        this.y = djcVar;
        this.c = context;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        if (cj9Var.f == 5) {
            return true;
        }
        return false;
    }

    public final void E(int r19, android.view.View r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cjc.E(int, android.view.View, boolean):void");
    }

    public final void F(org.telegram.tgnet.TLRPC.StickerSetCovered r9, android.widget.FrameLayout r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cjc.F(org.telegram.tgnet.TLRPC$StickerSetCovered, android.widget.FrameLayout):void");
    }

    public final void G() {
        int i;
        int i2;
        djc djcVar = this.y;
        int measuredWidth = djcVar.getMeasuredWidth();
        int i3 = 0;
        if (measuredWidth != 0) {
            int max = Math.max(5, measuredWidth / bm.M(72.0f));
            this.w = max;
            uic uicVar = djcVar.r;
            if (uicVar.J != max) {
                uicVar.x1(max);
                djcVar.K = false;
            }
        }
        if (djcVar.K) {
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
        uz6 e0 = uz6.e0(djcVar.a);
        ArrayList arrayList2 = new ArrayList(e0.t0[0]);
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
            djcVar.K = true;
            djcVar.L = e0.a0();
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
    public final void t(cj9 cj9Var, int i) {
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return;
                        }
                    } else {
                        ((ec5) view).setText(wi6.M0(2131747357, null));
                        return;
                    }
                }
                E(i, view, false);
                return;
            }
            ((s54) view).setHeight(bm.M(82.0f));
            return;
        }
        ((reb) view).d((TLRPC.Document) this.d.get(i), null, this.f.get(i), null, false, false);
    }

    @Override
    public final void w(cj9 cj9Var, int i, List list) {
        if (list.contains(0)) {
            int i2 = cj9Var.f;
            if (i2 != 2 && i2 != 5) {
                return;
            }
            E(i, cj9Var.a, true);
            return;
        }
        t(cj9Var, i);
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        yb4 yb4Var;
        djc djcVar = this.y;
        k0c k0cVar = djcVar.Q;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                yb4Var = null;
                            } else {
                                yb4 yb4Var2 = new yb4(context, k0cVar);
                                yb4Var2.setAddOnClickListener(new View.OnClickListener(this) {
                                    public final cjc b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void onClick(View view) {
                                        byte b = r2;
                                        cjc cjcVar = this.b;
                                        switch (b) {
                                            case 0:
                                                cc4 cc4Var = (cc4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet = cc4Var.getStickerSet();
                                                djc djcVar2 = cjcVar.y;
                                                LongSparseArray longSparseArray = djcVar2.d;
                                                LongSparseArray longSparseArray2 = djcVar2.e;
                                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                                    if (cc4Var.r) {
                                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                                        djcVar2.b.h(stickerSet);
                                                        return;
                                                    }
                                                    cjcVar.F(stickerSet, cc4Var);
                                                    return;
                                                }
                                                return;
                                            default:
                                                yb4 yb4Var3 = (yb4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet2 = yb4Var3.getStickerSet();
                                                djc djcVar3 = cjcVar.y;
                                                LongSparseArray longSparseArray3 = djcVar3.d;
                                                LongSparseArray longSparseArray4 = djcVar3.e;
                                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                                    if (yb4Var3.w) {
                                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                                        djcVar3.b.h(stickerSet2);
                                                        return;
                                                    }
                                                    cjcVar.F(stickerSet2, yb4Var3);
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                yb4Var2.getImageView().setLayerNum(3);
                                yb4Var = yb4Var2;
                            }
                        } else {
                            yb4Var = new ec5(context, k0cVar);
                        }
                    } else {
                        yb4Var = new View(context);
                    }
                } else {
                    cc4 cc4Var = new cc4(17, djcVar.Q, this.c, true, true);
                    cc4Var.setAddOnClickListener(new View.OnClickListener(this) {
                        public final cjc b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            cjc cjcVar = this.b;
                            switch (b) {
                                case 0:
                                    cc4 cc4Var2 = (cc4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet = cc4Var2.getStickerSet();
                                    djc djcVar2 = cjcVar.y;
                                    LongSparseArray longSparseArray = djcVar2.d;
                                    LongSparseArray longSparseArray2 = djcVar2.e;
                                    if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                        if (cc4Var2.r) {
                                            longSparseArray2.put(stickerSet.set.id, stickerSet);
                                            djcVar2.b.h(stickerSet);
                                            return;
                                        }
                                        cjcVar.F(stickerSet, cc4Var2);
                                        return;
                                    }
                                    return;
                                default:
                                    yb4 yb4Var3 = (yb4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet2 = yb4Var3.getStickerSet();
                                    djc djcVar3 = cjcVar.y;
                                    LongSparseArray longSparseArray3 = djcVar3.d;
                                    LongSparseArray longSparseArray4 = djcVar3.e;
                                    if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                        if (yb4Var3.w) {
                                            longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                            djcVar3.b.h(stickerSet2);
                                            return;
                                        }
                                        cjcVar.F(stickerSet2, yb4Var3);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    yb4Var = cc4Var;
                }
            } else {
                yb4Var = new s54(context);
            }
        } else {
            e54 e54Var = new e54(context, false, k0cVar, (byte) 3);
            e54Var.getImageView().k0(3);
            yb4Var = e54Var;
        }
        return new cj9(yb4Var);
    }
}
