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
public final class irc extends to9 {
    public final Context c;
    public boolean r;
    public boolean s;
    public int x;
    public final jrc y;
    public final SparseArray d = new SparseArray();
    public final ArrayList e = new ArrayList();
    public final SparseArray f = new SparseArray();
    public final HashMap h = new HashMap();
    public final ArrayList n = new ArrayList();
    public int w = 5;

    public irc(jrc jrcVar, Context context) {
        this.y = jrcVar;
        this.c = context;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f == 5) {
            return true;
        }
        return false;
    }

    public final void E(int r19, android.view.View r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.irc.E(int, android.view.View, boolean):void");
    }

    public final void F(org.telegram.tgnet.TLRPC.StickerSetCovered r9, android.widget.FrameLayout r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.irc.F(org.telegram.tgnet.TLRPC$StickerSetCovered, android.widget.FrameLayout):void");
    }

    public final void G() {
        int i;
        int i2;
        jrc jrcVar = this.y;
        int measuredWidth = jrcVar.getMeasuredWidth();
        int i3 = 0;
        if (measuredWidth != 0) {
            int max = Math.max(5, measuredWidth / cn.M(72.0f));
            this.w = max;
            arc arcVar = jrcVar.r;
            if (arcVar.J != max) {
                arcVar.x1(max);
                jrcVar.N = false;
            }
        }
        if (jrcVar.N) {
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
        x57 e0 = x57.e0(jrcVar.a);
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
            jrcVar.N = true;
            jrcVar.O = e0.a0();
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
    public final void t(vp9 vp9Var, int i) {
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return;
                        }
                    } else {
                        ((vh5) view).setText(xo6.M0(2131747326, null));
                        return;
                    }
                }
                E(i, view, false);
                return;
            }
            ((u94) view).setHeight(cn.M(82.0f));
            return;
        }
        ((mmb) view).d((TLRPC.Document) this.d.get(i), null, this.f.get(i), null, false, false);
    }

    @Override
    public final void w(vp9 vp9Var, int i, List list) {
        if (list.contains(0)) {
            int i2 = vp9Var.f;
            if (i2 != 2 && i2 != 5) {
                return;
            }
            E(i, vp9Var.a, true);
            return;
        }
        t(vp9Var, i);
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        sg4 sg4Var;
        jrc jrcVar = this.y;
        h8c h8cVar = jrcVar.T;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                sg4Var = null;
                            } else {
                                sg4 sg4Var2 = new sg4(context, h8cVar);
                                sg4Var2.setAddOnClickListener(new View.OnClickListener(this) {
                                    public final irc b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void onClick(View view) {
                                        byte b = r2;
                                        irc ircVar = this.b;
                                        switch (b) {
                                            case 0:
                                                wg4 wg4Var = (wg4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet = wg4Var.getStickerSet();
                                                jrc jrcVar2 = ircVar.y;
                                                LongSparseArray longSparseArray = jrcVar2.d;
                                                LongSparseArray longSparseArray2 = jrcVar2.e;
                                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                                    if (wg4Var.r) {
                                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                                        jrcVar2.b.h(stickerSet);
                                                        return;
                                                    }
                                                    ircVar.F(stickerSet, wg4Var);
                                                    return;
                                                }
                                                return;
                                            default:
                                                sg4 sg4Var3 = (sg4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet2 = sg4Var3.getStickerSet();
                                                jrc jrcVar3 = ircVar.y;
                                                LongSparseArray longSparseArray3 = jrcVar3.d;
                                                LongSparseArray longSparseArray4 = jrcVar3.e;
                                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                                    if (sg4Var3.w) {
                                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                                        jrcVar3.b.h(stickerSet2);
                                                        return;
                                                    }
                                                    ircVar.F(stickerSet2, sg4Var3);
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                sg4Var2.getImageView().setLayerNum(3);
                                sg4Var = sg4Var2;
                            }
                        } else {
                            sg4Var = new vh5(context, h8cVar);
                        }
                    } else {
                        sg4Var = new View(context);
                    }
                } else {
                    wg4 wg4Var = new wg4(17, jrcVar.T, this.c, true, true);
                    wg4Var.setAddOnClickListener(new View.OnClickListener(this) {
                        public final irc b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            irc ircVar = this.b;
                            switch (b) {
                                case 0:
                                    wg4 wg4Var2 = (wg4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet = wg4Var2.getStickerSet();
                                    jrc jrcVar2 = ircVar.y;
                                    LongSparseArray longSparseArray = jrcVar2.d;
                                    LongSparseArray longSparseArray2 = jrcVar2.e;
                                    if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                        if (wg4Var2.r) {
                                            longSparseArray2.put(stickerSet.set.id, stickerSet);
                                            jrcVar2.b.h(stickerSet);
                                            return;
                                        }
                                        ircVar.F(stickerSet, wg4Var2);
                                        return;
                                    }
                                    return;
                                default:
                                    sg4 sg4Var3 = (sg4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet2 = sg4Var3.getStickerSet();
                                    jrc jrcVar3 = ircVar.y;
                                    LongSparseArray longSparseArray3 = jrcVar3.d;
                                    LongSparseArray longSparseArray4 = jrcVar3.e;
                                    if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                        if (sg4Var3.w) {
                                            longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                            jrcVar3.b.h(stickerSet2);
                                            return;
                                        }
                                        ircVar.F(stickerSet2, sg4Var3);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    sg4Var = wg4Var;
                }
            } else {
                sg4Var = new u94(context);
            }
        } else {
            g94 g94Var = new g94(context, false, h8cVar, (byte) 3);
            g94Var.getImageView().l0(3);
            sg4Var = g94Var;
        }
        return new vp9(sg4Var);
    }
}
