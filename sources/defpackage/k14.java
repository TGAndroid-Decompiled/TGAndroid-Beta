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
public final class k14 extends qa9 {
    public int E;
    public int F;
    public final a34 G;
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

    public k14(a34 a34Var) {
        this.G = a34Var;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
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
        a34 a34Var = this.G;
        ArrayList arrayList = a34Var.r1;
        int i2 = this.x.get(i);
        if (i2 >= 0 && i2 < arrayList.size()) {
            o14 o14Var = (o14) arrayList.get(i2);
            if (!o14Var.h) {
                if (i2 + 1 == arrayList.size()) {
                    z = true;
                } else {
                    z = false;
                }
                int intValue = ((Integer) this.y.get(i2)).intValue();
                a34Var.p1.add(Long.valueOf(o14Var.b.id));
                if (!wec.h(a34Var.d1).p() && !a34Var.V0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                int i3 = a34Var.R.J * 3;
                if ((o14Var.f && !o14Var.g && (o14Var.e || z2)) || o14Var.h) {
                    min = o14Var.c.size();
                } else {
                    min = Math.min(i3, o14Var.c.size());
                }
                Integer num2 = null;
                if (o14Var.c.size() > i3) {
                    num = Integer.valueOf(intValue + 1 + min);
                } else {
                    num = null;
                }
                o14Var.h = true;
                int size = o14Var.c.size() - min;
                if (size > 0) {
                    num = Integer.valueOf(intValue + 1 + min);
                    num2 = Integer.valueOf(size);
                }
                G(false);
                H();
                if (num != null && num2 != null) {
                    a34Var.s2 = view;
                    a34Var.t2 = num.intValue();
                    a34Var.u2 = num2.intValue() + num.intValue();
                    a34Var.v2 = SystemClock.elapsedRealtime();
                    p(num.intValue(), num2.intValue());
                    g(num.intValue());
                    if (z) {
                        int intValue2 = num.intValue();
                        if (num2.intValue() > i3 / 2) {
                            f = 1.5f;
                        } else {
                            f = 4.0f;
                        }
                        a34Var.post(new j14(this, f, intValue2, (byte) 0));
                    }
                }
            }
        }
    }

    public final void F(boolean z) {
        a34 a34Var = this.G;
        ArrayList arrayList = a34Var.o1;
        if (a34Var.T2) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.n);
        qu6 d0 = qu6.d0(a34Var.d1);
        ArrayList arrayList3 = d0.t0[1];
        arrayList.clear();
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList3.get(i);
            if (!d0.D0(stickerSetCovered.set.id, true) || a34Var.q1.contains(Long.valueOf(stickerSetCovered.set.id))) {
                arrayList.add(stickerSetCovered);
            }
        }
        G(z);
        H();
        y24 y24Var = a34Var.U;
        if (y24Var != null) {
            y24Var.f();
        }
        g18.a(new p52(this, arrayList2, (byte) 2), false).c(this);
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet a0;
        a34 a34Var = this.G;
        ArrayList arrayList2 = a34Var.o1;
        ArrayList arrayList3 = a34Var.p1;
        int i = a34Var.d1;
        ArrayList arrayList4 = a34Var.r1;
        arrayList4.clear();
        if (a34Var.d2) {
            qu6 d0 = qu6.d0(i);
            if (z || (arrayList = this.h) == null) {
                arrayList = new ArrayList(d0.t0(5));
                this.h = arrayList;
            }
            if (!wec.h(i).p() && !a34Var.V0) {
                z2 = false;
            } else {
                z2 = true;
            }
            TLRPC.ChatFull chatFull = a34Var.K1;
            if (chatFull != null && (stickerSet = chatFull.emojiset) != null && (a0 = d0.a0(stickerSet)) != null) {
                o14 o14Var = new o14();
                o14Var.b = a34Var.K1.emojiset;
                o14Var.c = new ArrayList(a0.documents);
                o14Var.e = true;
                o14Var.f = true;
                o14Var.g = false;
                o14Var.h = true;
                o14Var.i = true;
                arrayList4.add(o14Var);
                TLRPC.StickerSet stickerSet2 = o14Var.b;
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
                    if (tL_messages_stickerSet2 != null && !a77.U3(tL_messages_stickerSet2)) {
                        o14 o14Var2 = new o14();
                        o14Var2.b = tL_messages_stickerSet2.set;
                        o14Var2.c = new ArrayList(tL_messages_stickerSet2.documents);
                        o14Var2.e = true;
                        o14Var2.f = d0.D0(tL_messages_stickerSet2.set.id, true);
                        o14Var2.g = false;
                        o14Var2.h = true;
                        arrayList4.add(o14Var2);
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayList.get(i4);
                if (z2) {
                    o14 o14Var3 = new o14();
                    TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet3.set;
                    o14Var3.b = stickerSet3;
                    o14Var3.c = tL_messages_stickerSet3.documents;
                    o14Var3.e = false;
                    o14Var3.f = d0.D0(stickerSet3.id, true);
                    o14Var3.g = false;
                    o14Var3.h = true;
                    arrayList4.add(o14Var3);
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    if (tL_messages_stickerSet3 != null && tL_messages_stickerSet3.documents != null) {
                        for (int i5 = 0; i5 < tL_messages_stickerSet3.documents.size(); i5++) {
                            boolean m3 = a77.m3(tL_messages_stickerSet3.documents.get(i5));
                            ArrayList<TLRPC.Document> arrayList7 = tL_messages_stickerSet3.documents;
                            if (m3) {
                                arrayList5.add(arrayList7.get(i5));
                            } else {
                                arrayList6.add(arrayList7.get(i5));
                            }
                        }
                    }
                    if (arrayList5.size() > 0) {
                        o14 o14Var4 = new o14();
                        o14Var4.b = tL_messages_stickerSet3.set;
                        o14Var4.c = new ArrayList(arrayList5);
                        o14Var4.e = true;
                        o14Var4.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        o14Var4.g = false;
                        o14Var4.h = true;
                        arrayList4.add(o14Var4);
                    }
                    if (arrayList6.size() > 0) {
                        o14 o14Var5 = new o14();
                        o14Var5.b = tL_messages_stickerSet3.set;
                        o14Var5.c = new ArrayList(arrayList6);
                        o14Var5.e = false;
                        o14Var5.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        o14Var5.g = false;
                        o14Var5.h = arrayList3.contains(Long.valueOf(o14Var5.b.id));
                        arrayList4.add(o14Var5);
                    }
                }
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList2.get(i6);
                o14 o14Var6 = new o14();
                o14Var6.f = d0.D0(stickerSetCovered.set.id, true);
                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                o14Var6.b = stickerSet4;
                if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                    o14Var6.c = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                    TLRPC.TL_messages_stickerSet m0 = d0.m0(qu6.b0(stickerSet4), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                    if (m0 != null) {
                        o14Var6.c = m0.documents;
                    } else {
                        o14Var6.d = qu6.b0(stickerSetCovered.set);
                    }
                } else {
                    o14Var6.c = stickerSetCovered.covers;
                }
                ArrayList arrayList8 = o14Var6.c;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < o14Var6.c.size()) {
                            if (!a77.m3((TLRPC.Document) o14Var6.c.get(i7))) {
                                z3 = true;
                                break;
                            }
                            i7++;
                        } else {
                            z3 = false;
                            break;
                        }
                    }
                    o14Var6.e = !z3;
                    o14Var6.h = arrayList3.contains(Long.valueOf(o14Var6.b.id));
                    o14Var6.g = true;
                    arrayList4.add(o14Var6);
                }
            }
            f14 f14Var = a34Var.J;
            if (f14Var != null) {
                f14Var.p(a34Var.getEmojipacks());
            }
        }
    }

    public final void H() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k14.H():void");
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
                char[] cArr = vx3.a;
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
    public final void t(ub9 ub9Var, int i) {
        String str;
        String str2;
        Long l;
        TLRPC.Document document;
        int min;
        int i2;
        Long valueOf;
        o14 o14Var;
        int i3 = i;
        a34 a34Var = this.G;
        String[] strArr = a34Var.b1;
        b14 b14Var = a34Var.R;
        int i4 = a34Var.d1;
        ArrayList arrayList = a34Var.r1;
        int i5 = ub9Var.f;
        View view = ub9Var.a;
        int i6 = 8;
        boolean z = true;
        o14 o14Var2 = null;
        if (i5 != 0) {
            SparseIntArray sparseIntArray = this.r;
            if (i5 != 1) {
                if (i5 != 5) {
                    if (i5 == 6) {
                        q14 q14Var = (q14) view;
                        int i7 = this.x.get(i3);
                        int i8 = b14Var.J * 3;
                        if (i7 >= 0 && i7 < arrayList.size()) {
                            o14Var2 = (o14) arrayList.get(i7);
                        }
                        if (o14Var2 != null) {
                            q14Var.a.setText("+" + ((o14Var2.c.size() - i8) + 1));
                            return;
                        }
                        return;
                    }
                    return;
                }
                s14 s14Var = (s14) view;
                int length = sparseIntArray.get(i3) - strArr.length;
                o14 o14Var3 = (o14) arrayList.get(length);
                int i9 = length - 1;
                if (i9 >= 0) {
                    o14Var = (o14) arrayList.get(i9);
                } else {
                    o14Var = null;
                }
                if (o14Var3 == null || !o14Var3.g || (o14Var != null && !o14Var.e && o14Var.f && !wec.h(i4).p())) {
                    z = false;
                }
                if (o14Var3 != null && o14Var3.d != null) {
                    qu6.d0(i4).n0(o14Var3.d, false);
                    o14Var3.d = null;
                }
                zn8 zn8Var = s14Var.r;
                if (o14Var3 != null) {
                    s14Var.x = o14Var3;
                    s14Var.y = z;
                    s14Var.d.l(o14Var3.b.title, false);
                    TextView textView = s14Var.e;
                    if (o14Var3.i) {
                        i6 = 0;
                    }
                    textView.setVisibility(i6);
                    if (o14Var3.f && !o14Var3.b.official) {
                        zn8Var.b(xd6.M0(2131745801, null), new r14(s14Var, (byte) 5), false);
                    } else {
                        zn8Var.b(xd6.M0(2131743523, null), new r14(s14Var, (byte) 6), false);
                    }
                    s14Var.a(false);
                    return;
                }
                return;
            }
            p7b p7bVar = (p7b) view;
            p7bVar.getClass();
            int i10 = sparseIntArray.get(i3);
            if (i3 == this.c) {
                p7bVar.b(xd6.M0(2131750792, null), 2131232104, xd6.M0(2131754895, null), 0, 0);
                return;
            } else if (i3 == this.f) {
                p7bVar.a(0, xd6.M0(2131746080, null));
                return;
            } else if (i10 >= strArr.length) {
                try {
                    p7bVar.a(0, ((o14) arrayList.get(i10 - strArr.length)).b.title);
                    return;
                } catch (Exception unused) {
                    p7bVar.a(0, "");
                    return;
                }
            } else {
                p7bVar.a(0, strArr[i10]);
                return;
            }
        }
        j24 j24Var = (j24) view;
        j24Var.a = i3;
        j24Var.e = null;
        if (a34Var.e0) {
            i3--;
        }
        if (this.f >= 0) {
            i3--;
        }
        if (this.d >= 0) {
            i3 -= 2;
        }
        int size = a34Var.getRecentEmoji().size();
        if (i3 < size) {
            String str3 = a34Var.getRecentEmoji().get(i3);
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
                String[][] strArr2 = vx3.f;
                if (i11 < 8) {
                    String[] strArr3 = strArr2[i11];
                    int length2 = strArr3.length + 1;
                    int i12 = (i3 - size) - 1;
                    if (i12 >= 0 && i3 < size + length2) {
                        str = strArr3[i12];
                        String str4 = (String) bw3.j.get(str);
                        if (str4 != null) {
                            String c = a34.c(str, str4);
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
                boolean p = wec.h(i4).p();
                int i13 = b14Var.J * 3;
                int i14 = 0;
                while (true) {
                    ArrayList arrayList2 = this.y;
                    if (i14 >= arrayList2.size()) {
                        break;
                    }
                    o14 o14Var4 = (o14) arrayList.get(i14);
                    int intValue = ((Integer) arrayList2.get(i14)).intValue() + 1;
                    if ((o14Var4.f && !o14Var4.g && (o14Var4.e || p)) || o14Var4.h) {
                        min = o14Var4.c.size();
                    } else {
                        min = Math.min(i13, o14Var4.c.size());
                    }
                    int i15 = j24Var.a;
                    if (i15 >= intValue && (i2 = i15 - intValue) < min) {
                        j24Var.e = o14Var4;
                        TLRPC.Document document2 = (TLRPC.Document) o14Var4.c.get(i2);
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
            j24Var.setPadding(hl.M(3.0f), hl.M(3.0f), hl.M(3.0f), hl.M(3.0f));
            j24Var.a(null, z);
            if (j24Var.getSpan() == null || j24Var.getSpan().getDocumentId() != l.longValue()) {
                if (document != null) {
                    j24Var.setSpan(new hm(document, (Paint.FontMetricsInt) null));
                } else {
                    j24Var.setSpan(new hm(l.longValue(), (Paint.FontMetricsInt) null));
                }
            }
        } else {
            j24Var.setPadding(0, 0, 0, 0);
            j24Var.a(bw3.f(str), z);
            j24Var.setSpan(null);
        }
        j24Var.setTag(str2);
        j24Var.setContentDescription(str);
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        p7b p7bVar;
        a34 a34Var = this.G;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                View view = new View(a34Var.getContext());
                                view.setLayoutParams(new gb9(-1, a34Var.c1));
                                p7bVar = view;
                            } else {
                                Context context = a34Var.getContext();
                                trb trbVar = a34Var.a2;
                                ?? frameLayout = new FrameLayout(context);
                                TextView textView = new TextView(context);
                                frameLayout.a = textView;
                                textView.setTextSize(1, 13.0f);
                                vsb.X(textView, xrb.d6, trbVar);
                                int M = hl.M(11.0f);
                                int i2 = xrb.Lf;
                                ShapeDrawable b0 = xrb.b0(M, fn2.o(xrb.v0(i2, trbVar), 99));
                                rsb g = vsb.g(i2, 99);
                                textView.setBackground(b0);
                                vsb.j(textView, b0, g, null, trbVar);
                                textView.setTypeface(hl.o());
                                textView.setPadding(hl.M(6.0f), hl.M(1.66f), hl.M(6.0f), hl.M(2.0f));
                                frameLayout.addView(textView, rwe.e(-2, -2, 17));
                                p7bVar = frameLayout;
                            }
                        } else {
                            p7bVar = new s14(a34Var, a34Var.getContext());
                        }
                    } else {
                        Context context2 = a34Var.getContext();
                        y24 y24Var = new y24(a34Var, true);
                        a34Var.U = y24Var;
                        fu fuVar = new fu(a34Var, context2, y24Var);
                        fuVar.setPadding(hl.M(8.0f), hl.M(4.0f), hl.M(8.0f), 0);
                        fuVar.setClipToPadding(false);
                        fuVar.i(new dr1((byte) 2));
                        fuVar.setOnItemClickListener(new u(this, (byte) 24));
                        p7bVar = fuVar;
                    }
                } else {
                    p7bVar = new p14(a34Var, a34Var.getContext());
                }
            } else {
                p7b p7bVar2 = new p7b(a34Var.getContext(), true, false, a34Var.a2, a34Var.j2);
                p7bVar2.setOnIconClickListener(new yh3(this, (byte) 7));
                p7bVar = p7bVar2;
            }
        } else {
            p7bVar = new j24(a34Var.getContext());
        }
        return new ub9(p7bVar);
    }
}
