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
public final class c34 extends lc9 {
    public int E;
    public int F;
    public final s44 G;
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

    public c34(s44 s44Var) {
        this.G = s44Var;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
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
        s44 s44Var = this.G;
        ArrayList arrayList = s44Var.r1;
        int i2 = this.x.get(i);
        if (i2 >= 0 && i2 < arrayList.size()) {
            g34 g34Var = (g34) arrayList.get(i2);
            if (!g34Var.h) {
                if (i2 + 1 == arrayList.size()) {
                    z = true;
                } else {
                    z = false;
                }
                int intValue = ((Integer) this.y.get(i2)).intValue();
                s44Var.p1.add(Long.valueOf(g34Var.b.id));
                if (!ygc.h(s44Var.d1).p() && !s44Var.V0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                int i3 = s44Var.R.J * 3;
                if ((g34Var.f && !g34Var.g && (g34Var.e || z2)) || g34Var.h) {
                    min = g34Var.c.size();
                } else {
                    min = Math.min(i3, g34Var.c.size());
                }
                Integer num2 = null;
                if (g34Var.c.size() > i3) {
                    num = Integer.valueOf(intValue + 1 + min);
                } else {
                    num = null;
                }
                g34Var.h = true;
                int size = g34Var.c.size() - min;
                if (size > 0) {
                    num = Integer.valueOf(intValue + 1 + min);
                    num2 = Integer.valueOf(size);
                }
                G(false);
                H();
                if (num != null && num2 != null) {
                    s44Var.s2 = view;
                    s44Var.t2 = num.intValue();
                    s44Var.u2 = num2.intValue() + num.intValue();
                    s44Var.v2 = SystemClock.elapsedRealtime();
                    p(num.intValue(), num2.intValue());
                    g(num.intValue());
                    if (z) {
                        int intValue2 = num.intValue();
                        if (num2.intValue() > i3 / 2) {
                            f = 1.5f;
                        } else {
                            f = 4.0f;
                        }
                        s44Var.post(new b34(this, f, intValue2, (byte) 0));
                    }
                }
            }
        }
    }

    public final void F(boolean z) {
        s44 s44Var = this.G;
        ArrayList arrayList = s44Var.o1;
        if (s44Var.T2) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.n);
        iw6 d0 = iw6.d0(s44Var.d1);
        ArrayList arrayList3 = d0.t0[1];
        arrayList.clear();
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList3.get(i);
            if (!d0.D0(stickerSetCovered.set.id, true) || s44Var.q1.contains(Long.valueOf(stickerSetCovered.set.id))) {
                arrayList.add(stickerSetCovered);
            }
        }
        G(z);
        H();
        q44 q44Var = s44Var.U;
        if (q44Var != null) {
            q44Var.f();
        }
        b38.a(new v62(this, arrayList2, (byte) 2), false).c(this);
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet a0;
        s44 s44Var = this.G;
        ArrayList arrayList2 = s44Var.o1;
        ArrayList arrayList3 = s44Var.p1;
        int i = s44Var.d1;
        ArrayList arrayList4 = s44Var.r1;
        arrayList4.clear();
        if (s44Var.d2) {
            iw6 d0 = iw6.d0(i);
            if (z || (arrayList = this.h) == null) {
                arrayList = new ArrayList(d0.t0(5));
                this.h = arrayList;
            }
            if (!ygc.h(i).p() && !s44Var.V0) {
                z2 = false;
            } else {
                z2 = true;
            }
            TLRPC.ChatFull chatFull = s44Var.K1;
            if (chatFull != null && (stickerSet = chatFull.emojiset) != null && (a0 = d0.a0(stickerSet)) != null) {
                g34 g34Var = new g34();
                g34Var.b = s44Var.K1.emojiset;
                g34Var.c = new ArrayList(a0.documents);
                g34Var.e = true;
                g34Var.f = true;
                g34Var.g = false;
                g34Var.h = true;
                g34Var.i = true;
                arrayList4.add(g34Var);
                TLRPC.StickerSet stickerSet2 = g34Var.b;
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
                    if (tL_messages_stickerSet2 != null && !u87.V3(tL_messages_stickerSet2)) {
                        g34 g34Var2 = new g34();
                        g34Var2.b = tL_messages_stickerSet2.set;
                        g34Var2.c = new ArrayList(tL_messages_stickerSet2.documents);
                        g34Var2.e = true;
                        g34Var2.f = d0.D0(tL_messages_stickerSet2.set.id, true);
                        g34Var2.g = false;
                        g34Var2.h = true;
                        arrayList4.add(g34Var2);
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayList.get(i4);
                if (z2) {
                    g34 g34Var3 = new g34();
                    TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet3.set;
                    g34Var3.b = stickerSet3;
                    g34Var3.c = tL_messages_stickerSet3.documents;
                    g34Var3.e = false;
                    g34Var3.f = d0.D0(stickerSet3.id, true);
                    g34Var3.g = false;
                    g34Var3.h = true;
                    arrayList4.add(g34Var3);
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    if (tL_messages_stickerSet3 != null && tL_messages_stickerSet3.documents != null) {
                        for (int i5 = 0; i5 < tL_messages_stickerSet3.documents.size(); i5++) {
                            boolean n3 = u87.n3(tL_messages_stickerSet3.documents.get(i5));
                            ArrayList<TLRPC.Document> arrayList7 = tL_messages_stickerSet3.documents;
                            if (n3) {
                                arrayList5.add(arrayList7.get(i5));
                            } else {
                                arrayList6.add(arrayList7.get(i5));
                            }
                        }
                    }
                    if (arrayList5.size() > 0) {
                        g34 g34Var4 = new g34();
                        g34Var4.b = tL_messages_stickerSet3.set;
                        g34Var4.c = new ArrayList(arrayList5);
                        g34Var4.e = true;
                        g34Var4.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        g34Var4.g = false;
                        g34Var4.h = true;
                        arrayList4.add(g34Var4);
                    }
                    if (arrayList6.size() > 0) {
                        g34 g34Var5 = new g34();
                        g34Var5.b = tL_messages_stickerSet3.set;
                        g34Var5.c = new ArrayList(arrayList6);
                        g34Var5.e = false;
                        g34Var5.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        g34Var5.g = false;
                        g34Var5.h = arrayList3.contains(Long.valueOf(g34Var5.b.id));
                        arrayList4.add(g34Var5);
                    }
                }
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList2.get(i6);
                g34 g34Var6 = new g34();
                g34Var6.f = d0.D0(stickerSetCovered.set.id, true);
                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                g34Var6.b = stickerSet4;
                if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                    g34Var6.c = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                    TLRPC.TL_messages_stickerSet m0 = d0.m0(iw6.b0(stickerSet4), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                    if (m0 != null) {
                        g34Var6.c = m0.documents;
                    } else {
                        g34Var6.d = iw6.b0(stickerSetCovered.set);
                    }
                } else {
                    g34Var6.c = stickerSetCovered.covers;
                }
                ArrayList arrayList8 = g34Var6.c;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < g34Var6.c.size()) {
                            if (!u87.n3((TLRPC.Document) g34Var6.c.get(i7))) {
                                z3 = true;
                                break;
                            }
                            i7++;
                        } else {
                            z3 = false;
                            break;
                        }
                    }
                    g34Var6.e = !z3;
                    g34Var6.h = arrayList3.contains(Long.valueOf(g34Var6.b.id));
                    g34Var6.g = true;
                    arrayList4.add(g34Var6);
                }
            }
            x24 x24Var = s44Var.J;
            if (x24Var != null) {
                x24Var.p(s44Var.getEmojipacks());
            }
        }
    }

    public final void H() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c34.H():void");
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
                char[] cArr = nz3.a;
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
    public final void t(pd9 pd9Var, int i) {
        String str;
        String str2;
        Long l;
        TLRPC.Document document;
        int min;
        int i2;
        Long valueOf;
        g34 g34Var;
        int i3 = i;
        s44 s44Var = this.G;
        String[] strArr = s44Var.b1;
        t24 t24Var = s44Var.R;
        int i4 = s44Var.d1;
        ArrayList arrayList = s44Var.r1;
        int i5 = pd9Var.f;
        View view = pd9Var.a;
        int i6 = 8;
        boolean z = true;
        g34 g34Var2 = null;
        if (i5 != 0) {
            SparseIntArray sparseIntArray = this.r;
            if (i5 != 1) {
                if (i5 != 5) {
                    if (i5 == 6) {
                        i34 i34Var = (i34) view;
                        int i7 = this.x.get(i3);
                        int i8 = t24Var.J * 3;
                        if (i7 >= 0 && i7 < arrayList.size()) {
                            g34Var2 = (g34) arrayList.get(i7);
                        }
                        if (g34Var2 != null) {
                            i34Var.a.setText("+" + ((g34Var2.c.size() - i8) + 1));
                            return;
                        }
                        return;
                    }
                    return;
                }
                k34 k34Var = (k34) view;
                int length = sparseIntArray.get(i3) - strArr.length;
                g34 g34Var3 = (g34) arrayList.get(length);
                int i9 = length - 1;
                if (i9 >= 0) {
                    g34Var = (g34) arrayList.get(i9);
                } else {
                    g34Var = null;
                }
                if (g34Var3 == null || !g34Var3.g || (g34Var != null && !g34Var.e && g34Var.f && !ygc.h(i4).p())) {
                    z = false;
                }
                if (g34Var3 != null && g34Var3.d != null) {
                    iw6.d0(i4).n0(g34Var3.d, false);
                    g34Var3.d = null;
                }
                up8 up8Var = k34Var.r;
                if (g34Var3 != null) {
                    k34Var.x = g34Var3;
                    k34Var.y = z;
                    k34Var.d.l(g34Var3.b.title, false);
                    TextView textView = k34Var.e;
                    if (g34Var3.i) {
                        i6 = 0;
                    }
                    textView.setVisibility(i6);
                    if (g34Var3.f && !g34Var3.b.official) {
                        up8Var.b(qf6.M0(2131745793, null), new j34(k34Var, (byte) 5), false);
                    } else {
                        up8Var.b(qf6.M0(2131743514, null), new j34(k34Var, (byte) 6), false);
                    }
                    k34Var.a(false);
                    return;
                }
                return;
            }
            o9b o9bVar = (o9b) view;
            o9bVar.getClass();
            int i10 = sparseIntArray.get(i3);
            if (i3 == this.c) {
                o9bVar.b(qf6.M0(2131750792, null), 2131232104, qf6.M0(2131754895, null), 0, 0);
                return;
            } else if (i3 == this.f) {
                o9bVar.a(0, qf6.M0(2131746075, null));
                return;
            } else if (i10 >= strArr.length) {
                try {
                    o9bVar.a(0, ((g34) arrayList.get(i10 - strArr.length)).b.title);
                    return;
                } catch (Exception unused) {
                    o9bVar.a(0, "");
                    return;
                }
            } else {
                o9bVar.a(0, strArr[i10]);
                return;
            }
        }
        b44 b44Var = (b44) view;
        b44Var.a = i3;
        b44Var.e = null;
        if (s44Var.e0) {
            i3--;
        }
        if (this.f >= 0) {
            i3--;
        }
        if (this.d >= 0) {
            i3 -= 2;
        }
        int size = s44Var.getRecentEmoji().size();
        if (i3 < size) {
            String str3 = s44Var.getRecentEmoji().get(i3);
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
                String[][] strArr2 = nz3.f;
                if (i11 < 8) {
                    String[] strArr3 = strArr2[i11];
                    int length2 = strArr3.length + 1;
                    int i12 = (i3 - size) - 1;
                    if (i12 >= 0 && i3 < size + length2) {
                        str = strArr3[i12];
                        String str4 = (String) tx3.j.get(str);
                        if (str4 != null) {
                            String c = s44.c(str, str4);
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
                boolean p = ygc.h(i4).p();
                int i13 = t24Var.J * 3;
                int i14 = 0;
                while (true) {
                    ArrayList arrayList2 = this.y;
                    if (i14 >= arrayList2.size()) {
                        break;
                    }
                    g34 g34Var4 = (g34) arrayList.get(i14);
                    int intValue = ((Integer) arrayList2.get(i14)).intValue() + 1;
                    if ((g34Var4.f && !g34Var4.g && (g34Var4.e || p)) || g34Var4.h) {
                        min = g34Var4.c.size();
                    } else {
                        min = Math.min(i13, g34Var4.c.size());
                    }
                    int i15 = b44Var.a;
                    if (i15 >= intValue && (i2 = i15 - intValue) < min) {
                        b44Var.e = g34Var4;
                        TLRPC.Document document2 = (TLRPC.Document) g34Var4.c.get(i2);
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
            b44Var.setPadding(pl.M(3.0f), pl.M(3.0f), pl.M(3.0f), pl.M(3.0f));
            b44Var.a(null, z);
            if (b44Var.getSpan() == null || b44Var.getSpan().getDocumentId() != l.longValue()) {
                if (document != null) {
                    b44Var.setSpan(new pm(document, (Paint.FontMetricsInt) null));
                } else {
                    b44Var.setSpan(new pm(l.longValue(), (Paint.FontMetricsInt) null));
                }
            }
        } else {
            b44Var.setPadding(0, 0, 0, 0);
            b44Var.a(tx3.f(str), z);
            b44Var.setSpan(null);
        }
        b44Var.setTag(str2);
        b44Var.setContentDescription(str);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        o9b o9bVar;
        s44 s44Var = this.G;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                View view = new View(s44Var.getContext());
                                view.setLayoutParams(new bd9(-1, s44Var.c1));
                                o9bVar = view;
                            } else {
                                Context context = s44Var.getContext();
                                stb stbVar = s44Var.a2;
                                ?? frameLayout = new FrameLayout(context);
                                TextView textView = new TextView(context);
                                frameLayout.a = textView;
                                textView.setTextSize(1, 13.0f);
                                uub.X(textView, wtb.d6, stbVar);
                                int M = pl.M(11.0f);
                                int i2 = wtb.Lf;
                                ShapeDrawable b0 = wtb.b0(M, mo2.o(wtb.v0(i2, stbVar), 99));
                                qub g = uub.g(i2, 99);
                                textView.setBackground(b0);
                                uub.j(textView, b0, g, null, stbVar);
                                textView.setTypeface(pl.o());
                                textView.setPadding(pl.M(6.0f), pl.M(1.66f), pl.M(6.0f), pl.M(2.0f));
                                frameLayout.addView(textView, sye.e(-2, -2, 17));
                                o9bVar = frameLayout;
                            }
                        } else {
                            o9bVar = new k34(s44Var, s44Var.getContext());
                        }
                    } else {
                        Context context2 = s44Var.getContext();
                        q44 q44Var = new q44(s44Var, true);
                        s44Var.U = q44Var;
                        su suVar = new su(s44Var, context2, q44Var);
                        suVar.setPadding(pl.M(8.0f), pl.M(4.0f), pl.M(8.0f), 0);
                        suVar.setClipToPadding(false);
                        suVar.i(new cs1((byte) 2));
                        suVar.setOnItemClickListener(new u(this, (byte) 24));
                        o9bVar = suVar;
                    }
                } else {
                    o9bVar = new h34(s44Var, s44Var.getContext());
                }
            } else {
                o9b o9bVar2 = new o9b(s44Var.getContext(), true, false, s44Var.a2, s44Var.j2);
                o9bVar2.setOnIconClickListener(new lj3(this, (byte) 7));
                o9bVar = o9bVar2;
            }
        } else {
            o9bVar = new b44(s44Var.getContext());
        }
        return new pd9(o9bVar);
    }
}
