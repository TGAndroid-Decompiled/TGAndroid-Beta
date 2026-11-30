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
public final class s8c extends k99 {
    public final Context c;
    public boolean r;
    public boolean s;
    public int x;
    public final t8c y;
    public final SparseArray d = new SparseArray();
    public final ArrayList e = new ArrayList();
    public final SparseArray f = new SparseArray();
    public final HashMap h = new HashMap();
    public final ArrayList n = new ArrayList();
    public int w = 5;

    public s8c(t8c t8cVar, Context context) {
        this.y = t8cVar;
        this.c = context;
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.f == 5) {
            return true;
        }
        return false;
    }

    public final void E(int r19, android.view.View r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s8c.E(int, android.view.View, boolean):void");
    }

    public final void F(org.telegram.tgnet.TLRPC.StickerSetCovered r9, android.widget.FrameLayout r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s8c.F(org.telegram.tgnet.TLRPC$StickerSetCovered, android.widget.FrameLayout):void");
    }

    public final void G() {
        int i;
        int i2;
        t8c t8cVar = this.y;
        int measuredWidth = t8cVar.getMeasuredWidth();
        int i3 = 0;
        if (measuredWidth != 0) {
            int max = Math.max(5, measuredWidth / gl.M(72.0f));
            this.w = max;
            k8c k8cVar = t8cVar.r;
            if (k8cVar.J != max) {
                k8cVar.x1(max);
                t8cVar.K = false;
            }
        }
        if (t8cVar.K) {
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
        ot6 d0 = ot6.d0(t8cVar.a);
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
            t8cVar.K = true;
            t8cVar.L = d0.Z();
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
    public final void t(na9 na9Var, int i) {
        int i2 = na9Var.f;
        View view = na9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return;
                        }
                    } else {
                        ((m65) view).setText(sc6.M0(2131747483, null));
                        return;
                    }
                }
                E(i, view, false);
                return;
            }
            ((c34) view).setHeight(gl.M(82.0f));
            return;
        }
        ((m5b) view).d((TLRPC.Document) this.d.get(i), null, this.f.get(i), null, false, false);
    }

    @Override
    public final void u(na9 na9Var, int i, List list) {
        if (list.contains(0)) {
            int i2 = na9Var.f;
            if (i2 != 2 && i2 != 5) {
                return;
            }
            E(i, na9Var.a, true);
            return;
        }
        t(na9Var, i);
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        m94 m94Var;
        t8c t8cVar = this.y;
        kqb kqbVar = t8cVar.Q;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                m94Var = null;
                            } else {
                                m94 m94Var2 = new m94(context, kqbVar);
                                m94Var2.setAddOnClickListener(new View.OnClickListener(this) {
                                    public final s8c b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void onClick(View view) {
                                        byte b = r2;
                                        s8c s8cVar = this.b;
                                        switch (b) {
                                            case 0:
                                                q94 q94Var = (q94) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet = q94Var.getStickerSet();
                                                t8c t8cVar2 = s8cVar.y;
                                                LongSparseArray longSparseArray = t8cVar2.d;
                                                LongSparseArray longSparseArray2 = t8cVar2.e;
                                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                                    if (q94Var.r) {
                                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                                        t8cVar2.b.h(stickerSet);
                                                        return;
                                                    }
                                                    s8cVar.F(stickerSet, q94Var);
                                                    return;
                                                }
                                                return;
                                            default:
                                                m94 m94Var3 = (m94) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet2 = m94Var3.getStickerSet();
                                                t8c t8cVar3 = s8cVar.y;
                                                LongSparseArray longSparseArray3 = t8cVar3.d;
                                                LongSparseArray longSparseArray4 = t8cVar3.e;
                                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                                    if (m94Var3.w) {
                                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                                        t8cVar3.b.h(stickerSet2);
                                                        return;
                                                    }
                                                    s8cVar.F(stickerSet2, m94Var3);
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                m94Var2.getImageView().setLayerNum(3);
                                m94Var = m94Var2;
                            }
                        } else {
                            m94Var = new m65(context, kqbVar);
                        }
                    } else {
                        m94Var = new View(context);
                    }
                } else {
                    q94 q94Var = new q94(17, t8cVar.Q, this.c, true, true);
                    q94Var.setAddOnClickListener(new View.OnClickListener(this) {
                        public final s8c b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            s8c s8cVar = this.b;
                            switch (b) {
                                case 0:
                                    q94 q94Var2 = (q94) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet = q94Var2.getStickerSet();
                                    t8c t8cVar2 = s8cVar.y;
                                    LongSparseArray longSparseArray = t8cVar2.d;
                                    LongSparseArray longSparseArray2 = t8cVar2.e;
                                    if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                        if (q94Var2.r) {
                                            longSparseArray2.put(stickerSet.set.id, stickerSet);
                                            t8cVar2.b.h(stickerSet);
                                            return;
                                        }
                                        s8cVar.F(stickerSet, q94Var2);
                                        return;
                                    }
                                    return;
                                default:
                                    m94 m94Var3 = (m94) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet2 = m94Var3.getStickerSet();
                                    t8c t8cVar3 = s8cVar.y;
                                    LongSparseArray longSparseArray3 = t8cVar3.d;
                                    LongSparseArray longSparseArray4 = t8cVar3.e;
                                    if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                        if (m94Var3.w) {
                                            longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                            t8cVar3.b.h(stickerSet2);
                                            return;
                                        }
                                        s8cVar.F(stickerSet2, m94Var3);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    m94Var = q94Var;
                }
            } else {
                m94Var = new c34(context);
            }
        } else {
            o24 o24Var = new o24(context, false, kqbVar, (byte) 3);
            o24Var.getImageView().m0(3);
            m94Var = o24Var;
        }
        return new na9(m94Var);
    }
}
