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
public final class d24 extends t99 {
    public int E;
    public int F;
    public final t34 G;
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

    public d24(t34 t34Var) {
        this.G = t34Var;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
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
        t34 t34Var = this.G;
        ArrayList arrayList = t34Var.r1;
        int i2 = this.x.get(i);
        if (i2 >= 0 && i2 < arrayList.size()) {
            h24 h24Var = (h24) arrayList.get(i2);
            if (!h24Var.h) {
                if (i2 + 1 == arrayList.size()) {
                    z = true;
                } else {
                    z = false;
                }
                int intValue = ((Integer) this.y.get(i2)).intValue();
                t34Var.p1.add(Long.valueOf(h24Var.b.id));
                if (!aec.h(t34Var.d1).p() && !t34Var.V0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                int i3 = t34Var.R.J * 3;
                if ((h24Var.f && !h24Var.g && (h24Var.e || z2)) || h24Var.h) {
                    min = h24Var.c.size();
                } else {
                    min = Math.min(i3, h24Var.c.size());
                }
                Integer num2 = null;
                if (h24Var.c.size() > i3) {
                    num = Integer.valueOf(intValue + 1 + min);
                } else {
                    num = null;
                }
                h24Var.h = true;
                int size = h24Var.c.size() - min;
                if (size > 0) {
                    num = Integer.valueOf(intValue + 1 + min);
                    num2 = Integer.valueOf(size);
                }
                G(false);
                H();
                if (num != null && num2 != null) {
                    t34Var.s2 = view;
                    t34Var.t2 = num.intValue();
                    t34Var.u2 = num2.intValue() + num.intValue();
                    t34Var.v2 = SystemClock.elapsedRealtime();
                    p(num.intValue(), num2.intValue());
                    g(num.intValue());
                    if (z) {
                        int intValue2 = num.intValue();
                        if (num2.intValue() > i3 / 2) {
                            f = 1.5f;
                        } else {
                            f = 4.0f;
                        }
                        t34Var.post(new c24(this, f, intValue2, (byte) 0));
                    }
                }
            }
        }
    }

    public final void F(boolean z) {
        t34 t34Var = this.G;
        ArrayList arrayList = t34Var.o1;
        if (t34Var.T2) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.n);
        iu6 d0 = iu6.d0(t34Var.d1);
        ArrayList arrayList3 = d0.t0[1];
        arrayList.clear();
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList3.get(i);
            if (!d0.D0(stickerSetCovered.set.id, true) || t34Var.q1.contains(Long.valueOf(stickerSetCovered.set.id))) {
                arrayList.add(stickerSetCovered);
            }
        }
        G(z);
        H();
        r34 r34Var = t34Var.U;
        if (r34Var != null) {
            r34Var.f();
        }
        l08.a(new l62(this, arrayList2, (byte) 2), false).c(this);
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet a0;
        t34 t34Var = this.G;
        ArrayList arrayList2 = t34Var.o1;
        ArrayList arrayList3 = t34Var.p1;
        int i = t34Var.d1;
        ArrayList arrayList4 = t34Var.r1;
        arrayList4.clear();
        if (t34Var.d2) {
            iu6 d0 = iu6.d0(i);
            if (z || (arrayList = this.h) == null) {
                arrayList = new ArrayList(d0.t0(5));
                this.h = arrayList;
            }
            if (!aec.h(i).p() && !t34Var.V0) {
                z2 = false;
            } else {
                z2 = true;
            }
            TLRPC.ChatFull chatFull = t34Var.K1;
            if (chatFull != null && (stickerSet = chatFull.emojiset) != null && (a0 = d0.a0(stickerSet)) != null) {
                h24 h24Var = new h24();
                h24Var.b = t34Var.K1.emojiset;
                h24Var.c = new ArrayList(a0.documents);
                h24Var.e = true;
                h24Var.f = true;
                h24Var.g = false;
                h24Var.h = true;
                h24Var.i = true;
                arrayList4.add(h24Var);
                TLRPC.StickerSet stickerSet2 = h24Var.b;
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
                    if (tL_messages_stickerSet2 != null && !s67.U3(tL_messages_stickerSet2)) {
                        h24 h24Var2 = new h24();
                        h24Var2.b = tL_messages_stickerSet2.set;
                        h24Var2.c = new ArrayList(tL_messages_stickerSet2.documents);
                        h24Var2.e = true;
                        h24Var2.f = d0.D0(tL_messages_stickerSet2.set.id, true);
                        h24Var2.g = false;
                        h24Var2.h = true;
                        arrayList4.add(h24Var2);
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayList.get(i4);
                if (z2) {
                    h24 h24Var3 = new h24();
                    TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet3.set;
                    h24Var3.b = stickerSet3;
                    h24Var3.c = tL_messages_stickerSet3.documents;
                    h24Var3.e = false;
                    h24Var3.f = d0.D0(stickerSet3.id, true);
                    h24Var3.g = false;
                    h24Var3.h = true;
                    arrayList4.add(h24Var3);
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    if (tL_messages_stickerSet3 != null && tL_messages_stickerSet3.documents != null) {
                        for (int i5 = 0; i5 < tL_messages_stickerSet3.documents.size(); i5++) {
                            boolean m3 = s67.m3(tL_messages_stickerSet3.documents.get(i5));
                            ArrayList<TLRPC.Document> arrayList7 = tL_messages_stickerSet3.documents;
                            if (m3) {
                                arrayList5.add(arrayList7.get(i5));
                            } else {
                                arrayList6.add(arrayList7.get(i5));
                            }
                        }
                    }
                    if (arrayList5.size() > 0) {
                        h24 h24Var4 = new h24();
                        h24Var4.b = tL_messages_stickerSet3.set;
                        h24Var4.c = new ArrayList(arrayList5);
                        h24Var4.e = true;
                        h24Var4.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        h24Var4.g = false;
                        h24Var4.h = true;
                        arrayList4.add(h24Var4);
                    }
                    if (arrayList6.size() > 0) {
                        h24 h24Var5 = new h24();
                        h24Var5.b = tL_messages_stickerSet3.set;
                        h24Var5.c = new ArrayList(arrayList6);
                        h24Var5.e = false;
                        h24Var5.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        h24Var5.g = false;
                        h24Var5.h = arrayList3.contains(Long.valueOf(h24Var5.b.id));
                        arrayList4.add(h24Var5);
                    }
                }
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList2.get(i6);
                h24 h24Var6 = new h24();
                h24Var6.f = d0.D0(stickerSetCovered.set.id, true);
                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                h24Var6.b = stickerSet4;
                if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                    h24Var6.c = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                    TLRPC.TL_messages_stickerSet m0 = d0.m0(iu6.b0(stickerSet4), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                    if (m0 != null) {
                        h24Var6.c = m0.documents;
                    } else {
                        h24Var6.d = iu6.b0(stickerSetCovered.set);
                    }
                } else {
                    h24Var6.c = stickerSetCovered.covers;
                }
                ArrayList arrayList8 = h24Var6.c;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < h24Var6.c.size()) {
                            if (!s67.m3((TLRPC.Document) h24Var6.c.get(i7))) {
                                z3 = true;
                                break;
                            }
                            i7++;
                        } else {
                            z3 = false;
                            break;
                        }
                    }
                    h24Var6.e = !z3;
                    h24Var6.h = arrayList3.contains(Long.valueOf(h24Var6.b.id));
                    h24Var6.g = true;
                    arrayList4.add(h24Var6);
                }
            }
            y14 y14Var = t34Var.J;
            if (y14Var != null) {
                y14Var.p(t34Var.getEmojipacks());
            }
        }
    }

    public final void H() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d24.H():void");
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
                char[] cArr = py3.a;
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
    public final void t(xa9 xa9Var, int i) {
        String str;
        String str2;
        Long l;
        TLRPC.Document document;
        int min;
        int i2;
        Long valueOf;
        h24 h24Var;
        int i3 = i;
        t34 t34Var = this.G;
        String[] strArr = t34Var.b1;
        u14 u14Var = t34Var.R;
        int i4 = t34Var.d1;
        ArrayList arrayList = t34Var.r1;
        int i5 = xa9Var.f;
        View view = xa9Var.a;
        int i6 = 8;
        boolean z = true;
        h24 h24Var2 = null;
        if (i5 != 0) {
            SparseIntArray sparseIntArray = this.r;
            if (i5 != 1) {
                if (i5 != 5) {
                    if (i5 == 6) {
                        j24 j24Var = (j24) view;
                        int i7 = this.x.get(i3);
                        int i8 = u14Var.J * 3;
                        if (i7 >= 0 && i7 < arrayList.size()) {
                            h24Var2 = (h24) arrayList.get(i7);
                        }
                        if (h24Var2 != null) {
                            j24Var.a.setText("+" + ((h24Var2.c.size() - i8) + 1));
                            return;
                        }
                        return;
                    }
                    return;
                }
                l24 l24Var = (l24) view;
                int length = sparseIntArray.get(i3) - strArr.length;
                h24 h24Var3 = (h24) arrayList.get(length);
                int i9 = length - 1;
                if (i9 >= 0) {
                    h24Var = (h24) arrayList.get(i9);
                } else {
                    h24Var = null;
                }
                if (h24Var3 == null || !h24Var3.g || (h24Var != null && !h24Var.e && h24Var.f && !aec.h(i4).p())) {
                    z = false;
                }
                if (h24Var3 != null && h24Var3.d != null) {
                    iu6.d0(i4).n0(h24Var3.d, false);
                    h24Var3.d = null;
                }
                an8 an8Var = l24Var.r;
                if (h24Var3 != null) {
                    l24Var.x = h24Var3;
                    l24Var.y = z;
                    l24Var.d.l(h24Var3.b.title, false);
                    TextView textView = l24Var.e;
                    if (h24Var3.i) {
                        i6 = 0;
                    }
                    textView.setVisibility(i6);
                    if (h24Var3.f && !h24Var3.b.official) {
                        an8Var.b(nd6.M0(2131745777, null), new k24(l24Var, (byte) 5), false);
                    } else {
                        an8Var.b(nd6.M0(2131743499, null), new k24(l24Var, (byte) 6), false);
                    }
                    l24Var.a(false);
                    return;
                }
                return;
            }
            q6b q6bVar = (q6b) view;
            q6bVar.getClass();
            int i10 = sparseIntArray.get(i3);
            if (i3 == this.c) {
                q6bVar.b(nd6.M0(2131750768, null), 2131232102, nd6.M0(2131754895, null), 0, 0);
                return;
            } else if (i3 == this.f) {
                q6bVar.a(0, nd6.M0(2131746056, null));
                return;
            } else if (i10 >= strArr.length) {
                try {
                    q6bVar.a(0, ((h24) arrayList.get(i10 - strArr.length)).b.title);
                    return;
                } catch (Exception unused) {
                    q6bVar.a(0, "");
                    return;
                }
            } else {
                q6bVar.a(0, strArr[i10]);
                return;
            }
        }
        c34 c34Var = (c34) view;
        c34Var.a = i3;
        c34Var.e = null;
        if (t34Var.e0) {
            i3--;
        }
        if (this.f >= 0) {
            i3--;
        }
        if (this.d >= 0) {
            i3 -= 2;
        }
        int size = t34Var.getRecentEmoji().size();
        if (i3 < size) {
            String str3 = t34Var.getRecentEmoji().get(i3);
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
                String[][] strArr2 = py3.f;
                if (i11 < 8) {
                    String[] strArr3 = strArr2[i11];
                    int length2 = strArr3.length + 1;
                    int i12 = (i3 - size) - 1;
                    if (i12 >= 0 && i3 < size + length2) {
                        str = strArr3[i12];
                        String str4 = (String) uw3.j.get(str);
                        if (str4 != null) {
                            String c = t34.c(str, str4);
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
                boolean p = aec.h(i4).p();
                int i13 = u14Var.J * 3;
                int i14 = 0;
                while (true) {
                    ArrayList arrayList2 = this.y;
                    if (i14 >= arrayList2.size()) {
                        break;
                    }
                    h24 h24Var4 = (h24) arrayList.get(i14);
                    int intValue = ((Integer) arrayList2.get(i14)).intValue() + 1;
                    if ((h24Var4.f && !h24Var4.g && (h24Var4.e || p)) || h24Var4.h) {
                        min = h24Var4.c.size();
                    } else {
                        min = Math.min(i13, h24Var4.c.size());
                    }
                    int i15 = c34Var.a;
                    if (i15 >= intValue && (i2 = i15 - intValue) < min) {
                        c34Var.e = h24Var4;
                        TLRPC.Document document2 = (TLRPC.Document) h24Var4.c.get(i2);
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
            c34Var.setPadding(hm.L(3.0f), hm.L(3.0f), hm.L(3.0f), hm.L(3.0f));
            c34Var.a(null, z);
            if (c34Var.getSpan() == null || c34Var.getSpan().getDocumentId() != l.longValue()) {
                if (document != null) {
                    c34Var.setSpan(new hn(document, (Paint.FontMetricsInt) null));
                } else {
                    c34Var.setSpan(new hn(l.longValue(), (Paint.FontMetricsInt) null));
                }
            }
        } else {
            c34Var.setPadding(0, 0, 0, 0);
            c34Var.a(uw3.f(str), z);
            c34Var.setSpan(null);
        }
        c34Var.setTag(str2);
        c34Var.setContentDescription(str);
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        q6b q6bVar;
        t34 t34Var = this.G;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                View view = new View(t34Var.getContext());
                                view.setLayoutParams(new ja9(-1, t34Var.c1));
                                q6bVar = view;
                            } else {
                                Context context = t34Var.getContext();
                                wqb wqbVar = t34Var.a2;
                                ?? frameLayout = new FrameLayout(context);
                                TextView textView = new TextView(context);
                                frameLayout.a = textView;
                                textView.setTextSize(1, 13.0f);
                                asb.X(textView, brb.d6, wqbVar);
                                int L = hm.L(11.0f);
                                int i2 = brb.Lf;
                                ShapeDrawable b0 = brb.b0(L, co2.p(brb.v0(i2, wqbVar), 99));
                                wrb g = asb.g(i2, 99);
                                textView.setBackground(b0);
                                asb.j(textView, b0, g, null, wqbVar);
                                textView.setTypeface(hm.o());
                                textView.setPadding(hm.L(6.0f), hm.L(1.66f), hm.L(6.0f), hm.L(2.0f));
                                frameLayout.addView(textView, dve.e(-2, -2, 17));
                                q6bVar = frameLayout;
                            }
                        } else {
                            q6bVar = new l24(t34Var, t34Var.getContext());
                        }
                    } else {
                        Context context2 = t34Var.getContext();
                        r34 r34Var = new r34(t34Var, true);
                        t34Var.U = r34Var;
                        fv fvVar = new fv(t34Var, context2, r34Var);
                        fvVar.setPadding(hm.L(8.0f), hm.L(4.0f), hm.L(8.0f), 0);
                        fvVar.setClipToPadding(false);
                        fvVar.i(new bs1((byte) 2));
                        fvVar.setOnItemClickListener(new u(this, (byte) 25));
                        q6bVar = fvVar;
                    }
                } else {
                    q6bVar = new i24(t34Var, t34Var.getContext());
                }
            } else {
                q6b q6bVar2 = new q6b(t34Var.getContext(), true, false, t34Var.a2, t34Var.j2);
                q6bVar2.setOnIconClickListener(new jg3(this, (byte) 8));
                q6bVar = q6bVar2;
            }
        } else {
            q6bVar = new c34(t34Var.getContext());
        }
        return new xa9(q6bVar);
    }
}
