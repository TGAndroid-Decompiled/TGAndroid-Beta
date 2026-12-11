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
public final class i34 extends xe9 {
    public int E;
    public int F;
    public final y44 G;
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

    public i34(y44 y44Var) {
        this.G = y44Var;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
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
        y44 y44Var = this.G;
        ArrayList arrayList = y44Var.r1;
        int i2 = this.x.get(i);
        if (i2 >= 0 && i2 < arrayList.size()) {
            m34 m34Var = (m34) arrayList.get(i2);
            if (!m34Var.h) {
                if (i2 + 1 == arrayList.size()) {
                    z = true;
                } else {
                    z = false;
                }
                int intValue = ((Integer) this.y.get(i2)).intValue();
                y44Var.p1.add(Long.valueOf(m34Var.b.id));
                if (!djc.h(y44Var.d1).p() && !y44Var.V0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                int i3 = y44Var.R.J * 3;
                if ((m34Var.f && !m34Var.g && (m34Var.e || z2)) || m34Var.h) {
                    min = m34Var.c.size();
                } else {
                    min = Math.min(i3, m34Var.c.size());
                }
                Integer num2 = null;
                if (m34Var.c.size() > i3) {
                    num = Integer.valueOf(intValue + 1 + min);
                } else {
                    num = null;
                }
                m34Var.h = true;
                int size = m34Var.c.size() - min;
                if (size > 0) {
                    num = Integer.valueOf(intValue + 1 + min);
                    num2 = Integer.valueOf(size);
                }
                G(false);
                H();
                if (num != null && num2 != null) {
                    y44Var.s2 = view;
                    y44Var.t2 = num.intValue();
                    y44Var.u2 = num2.intValue() + num.intValue();
                    y44Var.v2 = SystemClock.elapsedRealtime();
                    p(num.intValue(), num2.intValue());
                    g(num.intValue());
                    if (z) {
                        int intValue2 = num.intValue();
                        if (num2.intValue() > i3 / 2) {
                            f = 1.5f;
                        } else {
                            f = 4.0f;
                        }
                        y44Var.post(new h34(this, f, intValue2, (byte) 0));
                    }
                }
            }
        }
    }

    public final void F(boolean z) {
        y44 y44Var = this.G;
        ArrayList arrayList = y44Var.o1;
        if (y44Var.T2) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.n);
        rx6 d0 = rx6.d0(y44Var.d1);
        ArrayList arrayList3 = d0.t0[1];
        arrayList.clear();
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList3.get(i);
            if (!d0.D0(stickerSetCovered.set.id, true) || y44Var.q1.contains(Long.valueOf(stickerSetCovered.set.id))) {
                arrayList.add(stickerSetCovered);
            }
        }
        G(z);
        H();
        w44 w44Var = y44Var.U;
        if (w44Var != null) {
            w44Var.f();
        }
        m58.a(new a72(this, arrayList2, (byte) 2), false).c(this);
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet a0;
        y44 y44Var = this.G;
        ArrayList arrayList2 = y44Var.o1;
        ArrayList arrayList3 = y44Var.p1;
        int i = y44Var.d1;
        ArrayList arrayList4 = y44Var.r1;
        arrayList4.clear();
        if (y44Var.d2) {
            rx6 d0 = rx6.d0(i);
            if (z || (arrayList = this.h) == null) {
                arrayList = new ArrayList(d0.t0(5));
                this.h = arrayList;
            }
            if (!djc.h(i).p() && !y44Var.V0) {
                z2 = false;
            } else {
                z2 = true;
            }
            TLRPC.ChatFull chatFull = y44Var.K1;
            if (chatFull != null && (stickerSet = chatFull.emojiset) != null && (a0 = d0.a0(stickerSet)) != null) {
                m34 m34Var = new m34();
                m34Var.b = y44Var.K1.emojiset;
                m34Var.c = new ArrayList(a0.documents);
                m34Var.e = true;
                m34Var.f = true;
                m34Var.g = false;
                m34Var.h = true;
                m34Var.i = true;
                arrayList4.add(m34Var);
                TLRPC.StickerSet stickerSet2 = m34Var.b;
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
                    if (tL_messages_stickerSet2 != null && !ca7.V3(tL_messages_stickerSet2)) {
                        m34 m34Var2 = new m34();
                        m34Var2.b = tL_messages_stickerSet2.set;
                        m34Var2.c = new ArrayList(tL_messages_stickerSet2.documents);
                        m34Var2.e = true;
                        m34Var2.f = d0.D0(tL_messages_stickerSet2.set.id, true);
                        m34Var2.g = false;
                        m34Var2.h = true;
                        arrayList4.add(m34Var2);
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayList.get(i4);
                if (z2) {
                    m34 m34Var3 = new m34();
                    TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet3.set;
                    m34Var3.b = stickerSet3;
                    m34Var3.c = tL_messages_stickerSet3.documents;
                    m34Var3.e = false;
                    m34Var3.f = d0.D0(stickerSet3.id, true);
                    m34Var3.g = false;
                    m34Var3.h = true;
                    arrayList4.add(m34Var3);
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    if (tL_messages_stickerSet3 != null && tL_messages_stickerSet3.documents != null) {
                        for (int i5 = 0; i5 < tL_messages_stickerSet3.documents.size(); i5++) {
                            boolean n3 = ca7.n3(tL_messages_stickerSet3.documents.get(i5));
                            ArrayList<TLRPC.Document> arrayList7 = tL_messages_stickerSet3.documents;
                            if (n3) {
                                arrayList5.add(arrayList7.get(i5));
                            } else {
                                arrayList6.add(arrayList7.get(i5));
                            }
                        }
                    }
                    if (arrayList5.size() > 0) {
                        m34 m34Var4 = new m34();
                        m34Var4.b = tL_messages_stickerSet3.set;
                        m34Var4.c = new ArrayList(arrayList5);
                        m34Var4.e = true;
                        m34Var4.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        m34Var4.g = false;
                        m34Var4.h = true;
                        arrayList4.add(m34Var4);
                    }
                    if (arrayList6.size() > 0) {
                        m34 m34Var5 = new m34();
                        m34Var5.b = tL_messages_stickerSet3.set;
                        m34Var5.c = new ArrayList(arrayList6);
                        m34Var5.e = false;
                        m34Var5.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        m34Var5.g = false;
                        m34Var5.h = arrayList3.contains(Long.valueOf(m34Var5.b.id));
                        arrayList4.add(m34Var5);
                    }
                }
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList2.get(i6);
                m34 m34Var6 = new m34();
                m34Var6.f = d0.D0(stickerSetCovered.set.id, true);
                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                m34Var6.b = stickerSet4;
                if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                    m34Var6.c = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                    TLRPC.TL_messages_stickerSet m0 = d0.m0(rx6.b0(stickerSet4), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                    if (m0 != null) {
                        m34Var6.c = m0.documents;
                    } else {
                        m34Var6.d = rx6.b0(stickerSetCovered.set);
                    }
                } else {
                    m34Var6.c = stickerSetCovered.covers;
                }
                ArrayList arrayList8 = m34Var6.c;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < m34Var6.c.size()) {
                            if (!ca7.n3((TLRPC.Document) m34Var6.c.get(i7))) {
                                z3 = true;
                                break;
                            }
                            i7++;
                        } else {
                            z3 = false;
                            break;
                        }
                    }
                    m34Var6.e = !z3;
                    m34Var6.h = arrayList3.contains(Long.valueOf(m34Var6.b.id));
                    m34Var6.g = true;
                    arrayList4.add(m34Var6);
                }
            }
            d34 d34Var = y44Var.J;
            if (d34Var != null) {
                d34Var.p(y44Var.getEmojipacks());
            }
        }
    }

    public final void H() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i34.H():void");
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
                char[] cArr = uz3.a;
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
    public final void t(zf9 zf9Var, int i) {
        String str;
        String str2;
        Long l;
        TLRPC.Document document;
        int min;
        int i2;
        Long valueOf;
        m34 m34Var;
        int i3 = i;
        y44 y44Var = this.G;
        String[] strArr = y44Var.b1;
        z24 z24Var = y44Var.R;
        int i4 = y44Var.d1;
        ArrayList arrayList = y44Var.r1;
        int i5 = zf9Var.f;
        View view = zf9Var.a;
        int i6 = 8;
        boolean z = true;
        m34 m34Var2 = null;
        if (i5 != 0) {
            SparseIntArray sparseIntArray = this.r;
            if (i5 != 1) {
                if (i5 != 5) {
                    if (i5 == 6) {
                        o34 o34Var = (o34) view;
                        int i7 = this.x.get(i3);
                        int i8 = z24Var.J * 3;
                        if (i7 >= 0 && i7 < arrayList.size()) {
                            m34Var2 = (m34) arrayList.get(i7);
                        }
                        if (m34Var2 != null) {
                            o34Var.a.setText("+" + ((m34Var2.c.size() - i8) + 1));
                            return;
                        }
                        return;
                    }
                    return;
                }
                q34 q34Var = (q34) view;
                int length = sparseIntArray.get(i3) - strArr.length;
                m34 m34Var3 = (m34) arrayList.get(length);
                int i9 = length - 1;
                if (i9 >= 0) {
                    m34Var = (m34) arrayList.get(i9);
                } else {
                    m34Var = null;
                }
                if (m34Var3 == null || !m34Var3.g || (m34Var != null && !m34Var.e && m34Var.f && !djc.h(i4).p())) {
                    z = false;
                }
                if (m34Var3 != null && m34Var3.d != null) {
                    rx6.d0(i4).n0(m34Var3.d, false);
                    m34Var3.d = null;
                }
                fs8 fs8Var = q34Var.r;
                if (m34Var3 != null) {
                    q34Var.x = m34Var3;
                    q34Var.y = z;
                    q34Var.d.l(m34Var3.b.title, false);
                    TextView textView = q34Var.e;
                    if (m34Var3.i) {
                        i6 = 0;
                    }
                    textView.setVisibility(i6);
                    if (m34Var3.f && !m34Var3.b.official) {
                        fs8Var.b(jh6.M0(2131745737, null), new p34(q34Var, (byte) 5), false);
                    } else {
                        fs8Var.b(jh6.M0(2131743450, null), new p34(q34Var, (byte) 6), false);
                    }
                    q34Var.a(false);
                    return;
                }
                return;
            }
            bcb bcbVar = (bcb) view;
            bcbVar.getClass();
            int i10 = sparseIntArray.get(i3);
            if (i3 == this.c) {
                bcbVar.b(jh6.M0(2131750794, null), 2131232106, jh6.M0(2131754895, null), 0, 0);
                return;
            } else if (i3 == this.f) {
                bcbVar.a(0, jh6.M0(2131746019, null));
                return;
            } else if (i10 >= strArr.length) {
                try {
                    bcbVar.a(0, ((m34) arrayList.get(i10 - strArr.length)).b.title);
                    return;
                } catch (Exception unused) {
                    bcbVar.a(0, "");
                    return;
                }
            } else {
                bcbVar.a(0, strArr[i10]);
                return;
            }
        }
        h44 h44Var = (h44) view;
        h44Var.a = i3;
        h44Var.e = null;
        if (y44Var.e0) {
            i3--;
        }
        if (this.f >= 0) {
            i3--;
        }
        if (this.d >= 0) {
            i3 -= 2;
        }
        int size = y44Var.getRecentEmoji().size();
        if (i3 < size) {
            String str3 = y44Var.getRecentEmoji().get(i3);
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
                String[][] strArr2 = uz3.e;
                if (i11 < 8) {
                    String[] strArr3 = strArr2[i11];
                    int length2 = strArr3.length + 1;
                    int i12 = (i3 - size) - 1;
                    if (i12 >= 0 && i3 < size + length2) {
                        str = strArr3[i12];
                        String str4 = (String) ay3.j.get(str);
                        if (str4 != null) {
                            String a = y44.a(str, str4);
                            str2 = str;
                            str = a;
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
                boolean p = djc.h(i4).p();
                int i13 = z24Var.J * 3;
                int i14 = 0;
                while (true) {
                    ArrayList arrayList2 = this.y;
                    if (i14 >= arrayList2.size()) {
                        break;
                    }
                    m34 m34Var4 = (m34) arrayList.get(i14);
                    int intValue = ((Integer) arrayList2.get(i14)).intValue() + 1;
                    if ((m34Var4.f && !m34Var4.g && (m34Var4.e || p)) || m34Var4.h) {
                        min = m34Var4.c.size();
                    } else {
                        min = Math.min(i13, m34Var4.c.size());
                    }
                    int i15 = h44Var.a;
                    if (i15 >= intValue && (i2 = i15 - intValue) < min) {
                        h44Var.e = m34Var4;
                        TLRPC.Document document2 = (TLRPC.Document) m34Var4.c.get(i2);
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
            h44Var.setPadding(am.M(3.0f), am.M(3.0f), am.M(3.0f), am.M(3.0f));
            h44Var.a(null, z);
            if (h44Var.getSpan() == null || h44Var.getSpan().getDocumentId() != l.longValue()) {
                if (document != null) {
                    h44Var.setSpan(new an(document, (Paint.FontMetricsInt) null));
                } else {
                    h44Var.setSpan(new an(l.longValue(), (Paint.FontMetricsInt) null));
                }
            }
        } else {
            h44Var.setPadding(0, 0, 0, 0);
            h44Var.a(ay3.f(str), z);
            h44Var.setSpan(null);
        }
        h44Var.setTag(str2);
        h44Var.setContentDescription(str);
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        bcb bcbVar;
        y44 y44Var = this.G;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                View view = new View(y44Var.getContext());
                                view.setLayoutParams(new lf9(-1, y44Var.c1));
                                bcbVar = view;
                            } else {
                                Context context = y44Var.getContext();
                                ewb ewbVar = y44Var.a2;
                                ?? frameLayout = new FrameLayout(context);
                                TextView textView = new TextView(context);
                                frameLayout.a = textView;
                                textView.setTextSize(1, 13.0f);
                                hxb.X(textView, jwb.d6, ewbVar);
                                int M = am.M(11.0f);
                                int i2 = jwb.Lf;
                                ShapeDrawable b0 = jwb.b0(M, vo2.o(jwb.w0(i2, ewbVar), 99));
                                dxb g = hxb.g(i2, 99);
                                textView.setBackground(b0);
                                hxb.j(textView, b0, g, null, ewbVar);
                                textView.setTypeface(am.o());
                                textView.setPadding(am.M(6.0f), am.M(1.66f), am.M(6.0f), am.M(2.0f));
                                frameLayout.addView(textView, b1f.e(-2, -2, 17));
                                bcbVar = frameLayout;
                            }
                        } else {
                            bcbVar = new q34(y44Var, y44Var.getContext());
                        }
                    } else {
                        Context context2 = y44Var.getContext();
                        w44 w44Var = new w44(y44Var, true);
                        y44Var.U = w44Var;
                        bv bvVar = new bv(y44Var, context2, w44Var);
                        bvVar.setPadding(am.M(8.0f), am.M(4.0f), am.M(8.0f), 0);
                        bvVar.setClipToPadding(false);
                        bvVar.i(new ks1((byte) 2));
                        bvVar.setOnItemClickListener(new u(this, (byte) 24));
                        bcbVar = bvVar;
                    }
                } else {
                    bcbVar = new n34(y44Var, y44Var.getContext());
                }
            } else {
                bcb bcbVar2 = new bcb(y44Var.getContext(), true, false, y44Var.a2, y44Var.j2);
                bcbVar2.setOnIconClickListener(new jh3(this, (byte) 8));
                bcbVar = bcbVar2;
            }
        } else {
            bcbVar = new h44(y44Var.getContext());
        }
        return new zf9(bcbVar);
    }
}
