package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.os.SystemClock;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class h14 extends k99 {
    public int E;
    public int F;
    public final x24 G;
    public ArrayList h;
    public int c = -1;
    public int d = -1;
    public int e = -1;
    public int f = -1;
    public final ArrayList n = new ArrayList();
    public final SparseIntArray r = new SparseIntArray();
    public final SparseIntArray s = new SparseIntArray();
    public final SparseIntArray w = new SparseIntArray();
    public final SparseIntArray x = new SparseIntArray();
    public final ArrayList y = new ArrayList();

    public h14(x24 x24Var) {
        this.G = x24Var;
    }

    @Override
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        if (i != 0 && i != 4 && i != 3 && i != 6) {
            return false;
        }
        return true;
    }

    public final void E(int i, View view) {
        boolean z;
        boolean z2;
        int min;
        Integer num;
        float f;
        x24 x24Var = this.G;
        ArrayList arrayList = x24Var.r1;
        int i2 = this.x.get(i);
        if (i2 >= 0 && i2 < arrayList.size()) {
            l14 l14Var = (l14) arrayList.get(i2);
            if (!l14Var.h) {
                if (i2 + 1 == arrayList.size()) {
                    z = true;
                } else {
                    z = false;
                }
                int intValue = ((Integer) this.y.get(i2)).intValue();
                x24Var.p1.add(Long.valueOf(l14Var.b.id));
                if (!pdc.h(x24Var.d1).p() && !x24Var.V0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                int i3 = x24Var.R.J * 3;
                if ((l14Var.f && !l14Var.g && (l14Var.e || z2)) || l14Var.h) {
                    min = l14Var.c.size();
                } else {
                    min = Math.min(i3, l14Var.c.size());
                }
                Integer num2 = null;
                if (l14Var.c.size() > i3) {
                    num = Integer.valueOf(intValue + 1 + min);
                } else {
                    num = null;
                }
                l14Var.h = true;
                int size = l14Var.c.size() - min;
                if (size > 0) {
                    num = Integer.valueOf(intValue + 1 + min);
                    num2 = Integer.valueOf(size);
                }
                G(false);
                H();
                if (num != null && num2 != null) {
                    x24Var.s2 = view;
                    x24Var.t2 = num.intValue();
                    x24Var.u2 = num2.intValue() + num.intValue();
                    x24Var.v2 = SystemClock.elapsedRealtime();
                    p(num.intValue(), num2.intValue());
                    g(num.intValue());
                    if (z) {
                        int intValue2 = num.intValue();
                        if (num2.intValue() > i3 / 2) {
                            f = 1.5f;
                        } else {
                            f = 4.0f;
                        }
                        x24Var.post(new g14(this, f, intValue2, (byte) 0));
                    }
                }
            }
        }
    }

    public final void F(boolean z) {
        x24 x24Var = this.G;
        ArrayList arrayList = x24Var.o1;
        if (x24Var.T2) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.n);
        ot6 d0 = ot6.d0(x24Var.d1);
        ArrayList arrayList3 = d0.t0[1];
        arrayList.clear();
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList3.get(i);
            if (!d0.D0(stickerSetCovered.set.id, true) || x24Var.q1.contains(Long.valueOf(stickerSetCovered.set.id))) {
                arrayList.add(stickerSetCovered);
            }
        }
        G(z);
        H();
        v24 v24Var = x24Var.U;
        if (v24Var != null) {
            v24Var.f();
        }
        zz7.a(new jk3(this, arrayList2, (byte) 1), false).c(this);
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet a0;
        x24 x24Var = this.G;
        ArrayList arrayList2 = x24Var.o1;
        ArrayList arrayList3 = x24Var.p1;
        int i = x24Var.d1;
        ArrayList arrayList4 = x24Var.r1;
        arrayList4.clear();
        if (x24Var.d2) {
            ot6 d0 = ot6.d0(i);
            if (z || (arrayList = this.h) == null) {
                arrayList = new ArrayList(d0.t0(5));
                this.h = arrayList;
            }
            if (!pdc.h(i).p() && !x24Var.V0) {
                z2 = false;
            } else {
                z2 = true;
            }
            TLRPC.ChatFull chatFull = x24Var.K1;
            if (chatFull != null && (stickerSet = chatFull.emojiset) != null && (a0 = d0.a0(stickerSet)) != null) {
                l14 l14Var = new l14();
                l14Var.b = x24Var.K1.emojiset;
                l14Var.c = new ArrayList(a0.documents);
                l14Var.e = true;
                l14Var.f = true;
                l14Var.g = false;
                l14Var.h = true;
                l14Var.i = true;
                arrayList4.add(l14Var);
                TLRPC.StickerSet stickerSet2 = l14Var.b;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i2);
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set.id == stickerSet2.id) {
                        arrayList.remove(i2);
                        break;
                    }
                    i2++;
                }
            }
            if (!z2) {
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
                    if (tL_messages_stickerSet2 != null && !y57.U3(tL_messages_stickerSet2)) {
                        l14 l14Var2 = new l14();
                        l14Var2.b = tL_messages_stickerSet2.set;
                        l14Var2.c = new ArrayList(tL_messages_stickerSet2.documents);
                        l14Var2.e = true;
                        l14Var2.f = d0.D0(tL_messages_stickerSet2.set.id, true);
                        l14Var2.g = false;
                        l14Var2.h = true;
                        arrayList4.add(l14Var2);
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayList.get(i4);
                if (z2) {
                    l14 l14Var3 = new l14();
                    TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet3.set;
                    l14Var3.b = stickerSet3;
                    l14Var3.c = tL_messages_stickerSet3.documents;
                    l14Var3.e = false;
                    l14Var3.f = d0.D0(stickerSet3.id, true);
                    l14Var3.g = false;
                    l14Var3.h = true;
                    arrayList4.add(l14Var3);
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    if (tL_messages_stickerSet3 != null && tL_messages_stickerSet3.documents != null) {
                        for (int i5 = 0; i5 < tL_messages_stickerSet3.documents.size(); i5++) {
                            boolean m3 = y57.m3(tL_messages_stickerSet3.documents.get(i5));
                            ArrayList<TLRPC.Document> arrayList7 = tL_messages_stickerSet3.documents;
                            if (m3) {
                                arrayList5.add(arrayList7.get(i5));
                            } else {
                                arrayList6.add(arrayList7.get(i5));
                            }
                        }
                    }
                    if (arrayList5.size() > 0) {
                        l14 l14Var4 = new l14();
                        l14Var4.b = tL_messages_stickerSet3.set;
                        l14Var4.c = new ArrayList(arrayList5);
                        l14Var4.e = true;
                        l14Var4.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        l14Var4.g = false;
                        l14Var4.h = true;
                        arrayList4.add(l14Var4);
                    }
                    if (arrayList6.size() > 0) {
                        l14 l14Var5 = new l14();
                        l14Var5.b = tL_messages_stickerSet3.set;
                        l14Var5.c = new ArrayList(arrayList6);
                        l14Var5.e = false;
                        l14Var5.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        l14Var5.g = false;
                        l14Var5.h = arrayList3.contains(Long.valueOf(l14Var5.b.id));
                        arrayList4.add(l14Var5);
                    }
                }
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList2.get(i6);
                l14 l14Var6 = new l14();
                l14Var6.f = d0.D0(stickerSetCovered.set.id, true);
                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                l14Var6.b = stickerSet4;
                if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                    l14Var6.c = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                    TLRPC.TL_messages_stickerSet m0 = d0.m0(ot6.b0(stickerSet4), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                    if (m0 != null) {
                        l14Var6.c = m0.documents;
                    } else {
                        l14Var6.d = ot6.b0(stickerSetCovered.set);
                    }
                } else {
                    l14Var6.c = stickerSetCovered.covers;
                }
                ArrayList arrayList8 = l14Var6.c;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < l14Var6.c.size()) {
                            if (!y57.m3((TLRPC.Document) l14Var6.c.get(i7))) {
                                z3 = true;
                                break;
                            }
                            i7++;
                        } else {
                            z3 = false;
                            break;
                        }
                    }
                    l14Var6.e = !z3;
                    l14Var6.h = arrayList3.contains(Long.valueOf(l14Var6.b.id));
                    l14Var6.g = true;
                    arrayList4.add(l14Var6);
                }
            }
            c14 c14Var = x24Var.J;
            if (c14Var != null) {
                c14Var.p(x24Var.getEmojipacks());
            }
        }
    }

    public final void H() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h14.H():void");
    }

    @Override
    public final int b() {
        return this.E;
    }

    @Override
    public final long c(int i) {
        return i;
    }

    @Override
    public final int d(int i) {
        if (i == this.d) {
            return 4;
        }
        if (i != this.c && i != this.f) {
            SparseIntArray sparseIntArray = this.r;
            if (sparseIntArray.indexOfKey(i) >= 0) {
                int i2 = sparseIntArray.get(i);
                char[] cArr = sx3.a;
                if (i2 >= 8) {
                    return 5;
                }
                return 1;
            } else if (this.G.e0 && i == 0) {
                return 2;
            } else {
                if (this.w.indexOfKey(i) >= 0) {
                    return 3;
                }
                if (this.x.indexOfKey(i) >= 0) {
                    return 6;
                }
                return 0;
            }
        }
        return 1;
    }

    @Override
    public final void f() {
        F(false);
    }

    @Override
    public final void t(na9 na9Var, int i) {
        String str;
        String str2;
        Long l;
        TLRPC.Document document;
        int min;
        int i2;
        Long valueOf;
        l14 l14Var;
        int i3 = i;
        x24 x24Var = this.G;
        String[] strArr = x24Var.b1;
        y04 y04Var = x24Var.R;
        int i4 = x24Var.d1;
        ArrayList arrayList = x24Var.r1;
        int i5 = na9Var.f;
        View view = na9Var.a;
        int i6 = 8;
        boolean z = true;
        l14 l14Var2 = null;
        if (i5 != 0) {
            SparseIntArray sparseIntArray = this.r;
            if (i5 != 1) {
                if (i5 != 5) {
                    if (i5 == 6) {
                        n14 n14Var = (n14) view;
                        int i7 = this.x.get(i3);
                        int i8 = y04Var.J * 3;
                        if (i7 >= 0 && i7 < arrayList.size()) {
                            l14Var2 = (l14) arrayList.get(i7);
                        }
                        if (l14Var2 != null) {
                            n14Var.a.setText("+" + ((l14Var2.c.size() - i8) + 1));
                            return;
                        }
                        return;
                    }
                    return;
                }
                p14 p14Var = (p14) view;
                int length = sparseIntArray.get(i3) - strArr.length;
                l14 l14Var3 = (l14) arrayList.get(length);
                int i9 = length - 1;
                if (i9 >= 0) {
                    l14Var = (l14) arrayList.get(i9);
                } else {
                    l14Var = null;
                }
                if (l14Var3 == null || !l14Var3.g || (l14Var != null && !l14Var.e && l14Var.f && !pdc.h(i4).p())) {
                    z = false;
                }
                if (l14Var3 != null && l14Var3.d != null) {
                    ot6.d0(i4).n0(l14Var3.d, false);
                    l14Var3.d = null;
                }
                rm8 rm8Var = p14Var.r;
                if (l14Var3 != null) {
                    p14Var.x = l14Var3;
                    p14Var.y = z;
                    p14Var.d.l(l14Var3.b.title, false);
                    TextView textView = p14Var.e;
                    if (l14Var3.i) {
                        i6 = 0;
                    }
                    textView.setVisibility(i6);
                    if (l14Var3.f && !l14Var3.b.official) {
                        rm8Var.b(sc6.M0(2131745801, null), new o14(p14Var, (byte) 5), false);
                    } else {
                        rm8Var.b(sc6.M0(2131743523, null), new o14(p14Var, (byte) 6), false);
                    }
                    p14Var.a(false);
                    return;
                }
                return;
            }
            j6b j6bVar = (j6b) view;
            j6bVar.getClass();
            int i10 = sparseIntArray.get(i3);
            if (i3 == this.c) {
                j6bVar.b(sc6.M0(2131750792, null), 2131232104, sc6.M0(2131754895, null), 0, 0);
                return;
            } else if (i3 == this.f) {
                j6bVar.a(0, sc6.M0(2131746080, null));
                return;
            } else if (i10 >= strArr.length) {
                try {
                    j6bVar.a(0, ((l14) arrayList.get(i10 - strArr.length)).b.title);
                    return;
                } catch (Exception unused) {
                    j6bVar.a(0, "");
                    return;
                }
            } else {
                j6bVar.a(0, strArr[i10]);
                return;
            }
        }
        g24 g24Var = (g24) view;
        g24Var.a = i3;
        g24Var.e = null;
        if (x24Var.e0) {
            i3--;
        }
        if (this.f >= 0) {
            i3--;
        }
        if (this.d >= 0) {
            i3 -= 2;
        }
        int size = x24Var.getRecentEmoji().size();
        if (i3 < size) {
            String str3 = x24Var.getRecentEmoji().get(i3);
            if (str3 != null && str3.startsWith("animated_")) {
                try {
                    l = Long.valueOf(Long.parseLong(str3.substring(9)));
                    str = null;
                } catch (Exception unused2) {
                }
                str2 = str;
                document = null;
            }
            str = str3;
            l = null;
            str2 = str;
            document = null;
        } else {
            int i11 = 0;
            while (true) {
                String[][] strArr2 = sx3.f;
                if (i11 < 8) {
                    String[] strArr3 = strArr2[i11];
                    int length2 = strArr3.length + 1;
                    int i12 = (i3 - size) - 1;
                    if (i12 >= 0 && i3 < size + length2) {
                        str = strArr3[i12];
                        String str4 = (String) yv3.j.get(str);
                        if (str4 != null) {
                            String c = x24.c(str, str4);
                            str2 = str;
                            str = c;
                        }
                    } else {
                        size += length2;
                        i11++;
                    }
                } else {
                    str = null;
                    break;
                }
            }
            str2 = str;
            if (str2 == null) {
                boolean p = pdc.h(i4).p();
                int i13 = y04Var.J * 3;
                int i14 = 0;
                while (true) {
                    ArrayList arrayList2 = this.y;
                    if (i14 >= arrayList2.size()) {
                        break;
                    }
                    l14 l14Var4 = (l14) arrayList.get(i14);
                    int intValue = ((Integer) arrayList2.get(i14)).intValue() + 1;
                    if ((l14Var4.f && !l14Var4.g && (l14Var4.e || p)) || l14Var4.h) {
                        min = l14Var4.c.size();
                    } else {
                        min = Math.min(i13, l14Var4.c.size());
                    }
                    int i15 = g24Var.a;
                    if (i15 >= intValue && (i2 = i15 - intValue) < min) {
                        g24Var.e = l14Var4;
                        TLRPC.Document document2 = (TLRPC.Document) l14Var4.c.get(i2);
                        if (document2 == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(document2.id);
                        }
                        Long l2 = valueOf;
                        document = document2;
                        l = l2;
                    } else {
                        i14++;
                    }
                }
            }
            l = null;
            document = null;
            z = false;
        }
        if (l != null) {
            g24Var.setPadding(gl.M(3.0f), gl.M(3.0f), gl.M(3.0f), gl.M(3.0f));
            g24Var.a(null, z);
            if (g24Var.getSpan() == null || g24Var.getSpan().getDocumentId() != l.longValue()) {
                if (document != null) {
                    g24Var.setSpan(new gm(document, (Paint.FontMetricsInt) null));
                } else {
                    g24Var.setSpan(new gm(l.longValue(), (Paint.FontMetricsInt) null));
                }
            }
        } else {
            g24Var.setPadding(0, 0, 0, 0);
            g24Var.a(yv3.f(str), z);
            g24Var.setSpan(null);
        }
        g24Var.setTag(str2);
        g24Var.setContentDescription(str);
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        j6b j6bVar;
        x24 x24Var = this.G;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                View view = new View(x24Var.getContext());
                                view.setLayoutParams(new z99(-1, x24Var.c1));
                                j6bVar = view;
                            } else {
                                Context context = x24Var.getContext();
                                kqb kqbVar = x24Var.a2;
                                ?? frameLayout = new FrameLayout(context);
                                TextView textView = new TextView(context);
                                frameLayout.a = textView;
                                textView.setTextSize(1, 13.0f);
                                nrb.X(textView, pqb.d6, kqbVar);
                                int M = gl.M(11.0f);
                                int i2 = pqb.Lf;
                                ShapeDrawable b0 = pqb.b0(M, en2.o(pqb.v0(i2, kqbVar), 99));
                                jrb g = nrb.g(i2, 99);
                                textView.setBackground(b0);
                                nrb.j(textView, b0, g, null, kqbVar);
                                textView.setTypeface(gl.o());
                                textView.setPadding(gl.M(6.0f), gl.M(1.66f), gl.M(6.0f), gl.M(2.0f));
                                frameLayout.addView(textView, que.e(-2, -2, 17));
                                j6bVar = frameLayout;
                            }
                        } else {
                            j6bVar = new p14(x24Var, x24Var.getContext());
                        }
                    } else {
                        Context context2 = x24Var.getContext();
                        v24 v24Var = new v24(x24Var, true);
                        x24Var.U = v24Var;
                        fu fuVar = new fu(x24Var, context2, v24Var);
                        fuVar.setPadding(gl.M(8.0f), gl.M(4.0f), gl.M(8.0f), 0);
                        fuVar.setClipToPadding(false);
                        fuVar.i(new dr1((byte) 2));
                        fuVar.setOnItemClickListener(new u(this, (byte) 24));
                        j6bVar = fuVar;
                    }
                } else {
                    j6bVar = new m14(x24Var, x24Var.getContext());
                }
            } else {
                j6b j6bVar2 = new j6b(x24Var.getContext(), true, false, x24Var.a2, x24Var.j2);
                j6bVar2.setOnIconClickListener(new vh3(this, (byte) 7));
                j6bVar = j6bVar2;
            }
        } else {
            j6bVar = new g24(x24Var.getContext());
        }
        return new na9(j6bVar);
    }
}
