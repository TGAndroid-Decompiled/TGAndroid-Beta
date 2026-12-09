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
public final class k34 extends gf9 {
    public int E;
    public int F;
    public final a54 G;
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

    public k34(a54 a54Var) {
        this.G = a54Var;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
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
        a54 a54Var = this.G;
        ArrayList arrayList = a54Var.r1;
        int i2 = this.x.get(i);
        if (i2 >= 0 && i2 < arrayList.size()) {
            o34 o34Var = (o34) arrayList.get(i2);
            if (!o34Var.h) {
                if (i2 + 1 == arrayList.size()) {
                    z = true;
                } else {
                    z = false;
                }
                int intValue = ((Integer) this.y.get(i2)).intValue();
                a54Var.p1.add(Long.valueOf(o34Var.b.id));
                if (!njc.h(a54Var.d1).p() && !a54Var.V0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                int i3 = a54Var.R.J * 3;
                if ((o34Var.f && !o34Var.g && (o34Var.e || z2)) || o34Var.h) {
                    min = o34Var.c.size();
                } else {
                    min = Math.min(i3, o34Var.c.size());
                }
                Integer num2 = null;
                if (o34Var.c.size() > i3) {
                    num = Integer.valueOf(intValue + 1 + min);
                } else {
                    num = null;
                }
                o34Var.h = true;
                int size = o34Var.c.size() - min;
                if (size > 0) {
                    num = Integer.valueOf(intValue + 1 + min);
                    num2 = Integer.valueOf(size);
                }
                G(false);
                H();
                if (num != null && num2 != null) {
                    a54Var.s2 = view;
                    a54Var.t2 = num.intValue();
                    a54Var.u2 = num2.intValue() + num.intValue();
                    a54Var.v2 = SystemClock.elapsedRealtime();
                    p(num.intValue(), num2.intValue());
                    g(num.intValue());
                    if (z) {
                        int intValue2 = num.intValue();
                        if (num2.intValue() > i3 / 2) {
                            f = 1.5f;
                        } else {
                            f = 4.0f;
                        }
                        a54Var.post(new j34(this, f, intValue2, (byte) 0));
                    }
                }
            }
        }
    }

    public final void F(boolean z) {
        a54 a54Var = this.G;
        ArrayList arrayList = a54Var.o1;
        if (a54Var.T2) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.n);
        dy6 d0 = dy6.d0(a54Var.d1);
        ArrayList arrayList3 = d0.t0[1];
        arrayList.clear();
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList3.get(i);
            if (!d0.D0(stickerSetCovered.set.id, true) || a54Var.q1.contains(Long.valueOf(stickerSetCovered.set.id))) {
                arrayList.add(stickerSetCovered);
            }
        }
        G(z);
        H();
        y44 y44Var = a54Var.U;
        if (y44Var != null) {
            y44Var.f();
        }
        x58.a(new d72(this, arrayList2, (byte) 2), false).c(this);
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet a0;
        a54 a54Var = this.G;
        ArrayList arrayList2 = a54Var.o1;
        ArrayList arrayList3 = a54Var.p1;
        int i = a54Var.d1;
        ArrayList arrayList4 = a54Var.r1;
        arrayList4.clear();
        if (a54Var.d2) {
            dy6 d0 = dy6.d0(i);
            if (z || (arrayList = this.h) == null) {
                arrayList = new ArrayList(d0.t0(5));
                this.h = arrayList;
            }
            if (!njc.h(i).p() && !a54Var.V0) {
                z2 = false;
            } else {
                z2 = true;
            }
            TLRPC.ChatFull chatFull = a54Var.K1;
            if (chatFull != null && (stickerSet = chatFull.emojiset) != null && (a0 = d0.a0(stickerSet)) != null) {
                o34 o34Var = new o34();
                o34Var.b = a54Var.K1.emojiset;
                o34Var.c = new ArrayList(a0.documents);
                o34Var.e = true;
                o34Var.f = true;
                o34Var.g = false;
                o34Var.h = true;
                o34Var.i = true;
                arrayList4.add(o34Var);
                TLRPC.StickerSet stickerSet2 = o34Var.b;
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
                    if (tL_messages_stickerSet2 != null && !pa7.V3(tL_messages_stickerSet2)) {
                        o34 o34Var2 = new o34();
                        o34Var2.b = tL_messages_stickerSet2.set;
                        o34Var2.c = new ArrayList(tL_messages_stickerSet2.documents);
                        o34Var2.e = true;
                        o34Var2.f = d0.D0(tL_messages_stickerSet2.set.id, true);
                        o34Var2.g = false;
                        o34Var2.h = true;
                        arrayList4.add(o34Var2);
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayList.get(i4);
                if (z2) {
                    o34 o34Var3 = new o34();
                    TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet3.set;
                    o34Var3.b = stickerSet3;
                    o34Var3.c = tL_messages_stickerSet3.documents;
                    o34Var3.e = false;
                    o34Var3.f = d0.D0(stickerSet3.id, true);
                    o34Var3.g = false;
                    o34Var3.h = true;
                    arrayList4.add(o34Var3);
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    if (tL_messages_stickerSet3 != null && tL_messages_stickerSet3.documents != null) {
                        for (int i5 = 0; i5 < tL_messages_stickerSet3.documents.size(); i5++) {
                            boolean n3 = pa7.n3(tL_messages_stickerSet3.documents.get(i5));
                            ArrayList<TLRPC.Document> arrayList7 = tL_messages_stickerSet3.documents;
                            if (n3) {
                                arrayList5.add(arrayList7.get(i5));
                            } else {
                                arrayList6.add(arrayList7.get(i5));
                            }
                        }
                    }
                    if (arrayList5.size() > 0) {
                        o34 o34Var4 = new o34();
                        o34Var4.b = tL_messages_stickerSet3.set;
                        o34Var4.c = new ArrayList(arrayList5);
                        o34Var4.e = true;
                        o34Var4.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        o34Var4.g = false;
                        o34Var4.h = true;
                        arrayList4.add(o34Var4);
                    }
                    if (arrayList6.size() > 0) {
                        o34 o34Var5 = new o34();
                        o34Var5.b = tL_messages_stickerSet3.set;
                        o34Var5.c = new ArrayList(arrayList6);
                        o34Var5.e = false;
                        o34Var5.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        o34Var5.g = false;
                        o34Var5.h = arrayList3.contains(Long.valueOf(o34Var5.b.id));
                        arrayList4.add(o34Var5);
                    }
                }
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList2.get(i6);
                o34 o34Var6 = new o34();
                o34Var6.f = d0.D0(stickerSetCovered.set.id, true);
                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                o34Var6.b = stickerSet4;
                if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                    o34Var6.c = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                    TLRPC.TL_messages_stickerSet m0 = d0.m0(dy6.b0(stickerSet4), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                    if (m0 != null) {
                        o34Var6.c = m0.documents;
                    } else {
                        o34Var6.d = dy6.b0(stickerSetCovered.set);
                    }
                } else {
                    o34Var6.c = stickerSetCovered.covers;
                }
                ArrayList arrayList8 = o34Var6.c;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < o34Var6.c.size()) {
                            if (!pa7.n3((TLRPC.Document) o34Var6.c.get(i7))) {
                                z3 = true;
                                break;
                            }
                            i7++;
                        } else {
                            z3 = false;
                            break;
                        }
                    }
                    o34Var6.e = !z3;
                    o34Var6.h = arrayList3.contains(Long.valueOf(o34Var6.b.id));
                    o34Var6.g = true;
                    arrayList4.add(o34Var6);
                }
            }
            f34 f34Var = a54Var.J;
            if (f34Var != null) {
                f34Var.p(a54Var.getEmojipacks());
            }
        }
    }

    public final void H() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k34.H():void");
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
                char[] cArr = wz3.a;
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
    public final void t(ig9 ig9Var, int i) {
        String str;
        String str2;
        Long l;
        TLRPC.Document document;
        int min;
        int i2;
        Long valueOf;
        o34 o34Var;
        int i3 = i;
        a54 a54Var = this.G;
        String[] strArr = a54Var.b1;
        b34 b34Var = a54Var.R;
        int i4 = a54Var.d1;
        ArrayList arrayList = a54Var.r1;
        int i5 = ig9Var.f;
        View view = ig9Var.a;
        int i6 = 8;
        boolean z = true;
        o34 o34Var2 = null;
        if (i5 != 0) {
            SparseIntArray sparseIntArray = this.r;
            if (i5 != 1) {
                if (i5 != 5) {
                    if (i5 == 6) {
                        q34 q34Var = (q34) view;
                        int i7 = this.x.get(i3);
                        int i8 = b34Var.J * 3;
                        if (i7 >= 0 && i7 < arrayList.size()) {
                            o34Var2 = (o34) arrayList.get(i7);
                        }
                        if (o34Var2 != null) {
                            q34Var.a.setText("+" + ((o34Var2.c.size() - i8) + 1));
                            return;
                        }
                        return;
                    }
                    return;
                }
                s34 s34Var = (s34) view;
                int length = sparseIntArray.get(i3) - strArr.length;
                o34 o34Var3 = (o34) arrayList.get(length);
                int i9 = length - 1;
                if (i9 >= 0) {
                    o34Var = (o34) arrayList.get(i9);
                } else {
                    o34Var = null;
                }
                if (o34Var3 == null || !o34Var3.g || (o34Var != null && !o34Var.e && o34Var.f && !njc.h(i4).p())) {
                    z = false;
                }
                if (o34Var3 != null && o34Var3.d != null) {
                    dy6.d0(i4).n0(o34Var3.d, false);
                    o34Var3.d = null;
                }
                ps8 ps8Var = s34Var.r;
                if (o34Var3 != null) {
                    s34Var.x = o34Var3;
                    s34Var.y = z;
                    s34Var.d.l(o34Var3.b.title, false);
                    TextView textView = s34Var.e;
                    if (o34Var3.i) {
                        i6 = 0;
                    }
                    textView.setVisibility(i6);
                    if (o34Var3.f && !o34Var3.b.official) {
                        ps8Var.b(kh6.M0(2131745745, null), new r34(s34Var, (byte) 5), false);
                    } else {
                        ps8Var.b(kh6.M0(2131743464, null), new r34(s34Var, (byte) 6), false);
                    }
                    s34Var.a(false);
                    return;
                }
                return;
            }
            fcb fcbVar = (fcb) view;
            fcbVar.getClass();
            int i10 = sparseIntArray.get(i3);
            if (i3 == this.c) {
                fcbVar.b(kh6.M0(2131750793, null), 2131232106, kh6.M0(2131754895, null), 0, 0);
                return;
            } else if (i3 == this.f) {
                fcbVar.a(0, kh6.M0(2131746027, null));
                return;
            } else if (i10 >= strArr.length) {
                try {
                    fcbVar.a(0, ((o34) arrayList.get(i10 - strArr.length)).b.title);
                    return;
                } catch (Exception unused) {
                    fcbVar.a(0, "");
                    return;
                }
            } else {
                fcbVar.a(0, strArr[i10]);
                return;
            }
        }
        j44 j44Var = (j44) view;
        j44Var.a = i3;
        j44Var.e = null;
        if (a54Var.e0) {
            i3--;
        }
        if (this.f >= 0) {
            i3--;
        }
        if (this.d >= 0) {
            i3 -= 2;
        }
        int size = a54Var.getRecentEmoji().size();
        if (i3 < size) {
            String str3 = a54Var.getRecentEmoji().get(i3);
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
                String[][] strArr2 = wz3.f;
                if (i11 < 8) {
                    String[] strArr3 = strArr2[i11];
                    int length2 = strArr3.length + 1;
                    int i12 = (i3 - size) - 1;
                    if (i12 >= 0 && i3 < size + length2) {
                        str = strArr3[i12];
                        String str4 = (String) dy3.j.get(str);
                        if (str4 != null) {
                            String a = a54.a(str, str4);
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
                boolean p = njc.h(i4).p();
                int i13 = b34Var.J * 3;
                int i14 = 0;
                while (true) {
                    ArrayList arrayList2 = this.y;
                    if (i14 >= arrayList2.size()) {
                        break;
                    }
                    o34 o34Var4 = (o34) arrayList.get(i14);
                    int intValue = ((Integer) arrayList2.get(i14)).intValue() + 1;
                    if ((o34Var4.f && !o34Var4.g && (o34Var4.e || p)) || o34Var4.h) {
                        min = o34Var4.c.size();
                    } else {
                        min = Math.min(i13, o34Var4.c.size());
                    }
                    int i15 = j44Var.a;
                    if (i15 >= intValue && (i2 = i15 - intValue) < min) {
                        j44Var.e = o34Var4;
                        TLRPC.Document document2 = (TLRPC.Document) o34Var4.c.get(i2);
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
            j44Var.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
            j44Var.a(null, z);
            if (j44Var.getSpan() == null || j44Var.getSpan().getDocumentId() != l.longValue()) {
                if (document != null) {
                    j44Var.setSpan(new bn(document, (Paint.FontMetricsInt) null));
                } else {
                    j44Var.setSpan(new bn(l.longValue(), (Paint.FontMetricsInt) null));
                }
            }
        } else {
            j44Var.setPadding(0, 0, 0, 0);
            j44Var.a(dy3.f(str), z);
            j44Var.setSpan(null);
        }
        j44Var.setTag(str2);
        j44Var.setContentDescription(str);
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        fcb fcbVar;
        a54 a54Var = this.G;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                View view = new View(a54Var.getContext());
                                view.setLayoutParams(new uf9(-1, a54Var.c1));
                                fcbVar = view;
                            } else {
                                Context context = a54Var.getContext();
                                iwb iwbVar = a54Var.a2;
                                ?? frameLayout = new FrameLayout(context);
                                TextView textView = new TextView(context);
                                frameLayout.a = textView;
                                textView.setTextSize(1, 13.0f);
                                lxb.X(textView, nwb.d6, iwbVar);
                                int M = bm.M(11.0f);
                                int i2 = nwb.Lf;
                                ShapeDrawable b0 = nwb.b0(M, vo2.o(nwb.w0(i2, iwbVar), 99));
                                hxb g = lxb.g(i2, 99);
                                textView.setBackground(b0);
                                lxb.j(textView, b0, g, null, iwbVar);
                                textView.setTypeface(bm.o());
                                textView.setPadding(bm.M(6.0f), bm.M(1.66f), bm.M(6.0f), bm.M(2.0f));
                                frameLayout.addView(textView, k1f.e(-2, -2, 17));
                                fcbVar = frameLayout;
                            }
                        } else {
                            fcbVar = new s34(a54Var, a54Var.getContext());
                        }
                    } else {
                        Context context2 = a54Var.getContext();
                        y44 y44Var = new y44(a54Var, true);
                        a54Var.U = y44Var;
                        cv cvVar = new cv(a54Var, context2, y44Var);
                        cvVar.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
                        cvVar.setClipToPadding(false);
                        cvVar.i(new ms1((byte) 2));
                        cvVar.setOnItemClickListener(new u(this, (byte) 24));
                        fcbVar = cvVar;
                    }
                } else {
                    fcbVar = new p34(a54Var, a54Var.getContext());
                }
            } else {
                fcb fcbVar2 = new fcb(a54Var.getContext(), true, false, a54Var.a2, a54Var.j2);
                fcbVar2.setOnIconClickListener(new kh3(this, (byte) 8));
                fcbVar = fcbVar2;
            }
        } else {
            fcbVar = new j44(a54Var.getContext());
        }
        return new ig9(fcbVar);
    }
}
