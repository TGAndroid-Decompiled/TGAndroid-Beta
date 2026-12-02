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
public final class b34 extends lc9 {
    public int E;
    public int F;
    public final r44 G;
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

    public b34(r44 r44Var) {
        this.G = r44Var;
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
        r44 r44Var = this.G;
        ArrayList arrayList = r44Var.r1;
        int i2 = this.x.get(i);
        if (i2 >= 0 && i2 < arrayList.size()) {
            f34 f34Var = (f34) arrayList.get(i2);
            if (!f34Var.h) {
                if (i2 + 1 == arrayList.size()) {
                    z = true;
                } else {
                    z = false;
                }
                int intValue = ((Integer) this.y.get(i2)).intValue();
                r44Var.p1.add(Long.valueOf(f34Var.b.id));
                if (!ygc.h(r44Var.d1).p() && !r44Var.V0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                int i3 = r44Var.R.J * 3;
                if ((f34Var.f && !f34Var.g && (f34Var.e || z2)) || f34Var.h) {
                    min = f34Var.c.size();
                } else {
                    min = Math.min(i3, f34Var.c.size());
                }
                Integer num2 = null;
                if (f34Var.c.size() > i3) {
                    num = Integer.valueOf(intValue + 1 + min);
                } else {
                    num = null;
                }
                f34Var.h = true;
                int size = f34Var.c.size() - min;
                if (size > 0) {
                    num = Integer.valueOf(intValue + 1 + min);
                    num2 = Integer.valueOf(size);
                }
                G(false);
                H();
                if (num != null && num2 != null) {
                    r44Var.s2 = view;
                    r44Var.t2 = num.intValue();
                    r44Var.u2 = num2.intValue() + num.intValue();
                    r44Var.v2 = SystemClock.elapsedRealtime();
                    p(num.intValue(), num2.intValue());
                    g(num.intValue());
                    if (z) {
                        int intValue2 = num.intValue();
                        if (num2.intValue() > i3 / 2) {
                            f = 1.5f;
                        } else {
                            f = 4.0f;
                        }
                        r44Var.post(new a34(this, f, intValue2, (byte) 0));
                    }
                }
            }
        }
    }

    public final void F(boolean z) {
        r44 r44Var = this.G;
        ArrayList arrayList = r44Var.o1;
        if (r44Var.T2) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.n);
        hw6 d0 = hw6.d0(r44Var.d1);
        ArrayList arrayList3 = d0.t0[1];
        arrayList.clear();
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList3.get(i);
            if (!d0.D0(stickerSetCovered.set.id, true) || r44Var.q1.contains(Long.valueOf(stickerSetCovered.set.id))) {
                arrayList.add(stickerSetCovered);
            }
        }
        G(z);
        H();
        p44 p44Var = r44Var.U;
        if (p44Var != null) {
            p44Var.f();
        }
        b38.a(new u62(this, arrayList2, (byte) 2), false).c(this);
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet a0;
        r44 r44Var = this.G;
        ArrayList arrayList2 = r44Var.o1;
        ArrayList arrayList3 = r44Var.p1;
        int i = r44Var.d1;
        ArrayList arrayList4 = r44Var.r1;
        arrayList4.clear();
        if (r44Var.d2) {
            hw6 d0 = hw6.d0(i);
            if (z || (arrayList = this.h) == null) {
                arrayList = new ArrayList(d0.t0(5));
                this.h = arrayList;
            }
            if (!ygc.h(i).p() && !r44Var.V0) {
                z2 = false;
            } else {
                z2 = true;
            }
            TLRPC.ChatFull chatFull = r44Var.K1;
            if (chatFull != null && (stickerSet = chatFull.emojiset) != null && (a0 = d0.a0(stickerSet)) != null) {
                f34 f34Var = new f34();
                f34Var.b = r44Var.K1.emojiset;
                f34Var.c = new ArrayList(a0.documents);
                f34Var.e = true;
                f34Var.f = true;
                f34Var.g = false;
                f34Var.h = true;
                f34Var.i = true;
                arrayList4.add(f34Var);
                TLRPC.StickerSet stickerSet2 = f34Var.b;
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
                    if (tL_messages_stickerSet2 != null && !t87.U3(tL_messages_stickerSet2)) {
                        f34 f34Var2 = new f34();
                        f34Var2.b = tL_messages_stickerSet2.set;
                        f34Var2.c = new ArrayList(tL_messages_stickerSet2.documents);
                        f34Var2.e = true;
                        f34Var2.f = d0.D0(tL_messages_stickerSet2.set.id, true);
                        f34Var2.g = false;
                        f34Var2.h = true;
                        arrayList4.add(f34Var2);
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayList.get(i4);
                if (z2) {
                    f34 f34Var3 = new f34();
                    TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet3.set;
                    f34Var3.b = stickerSet3;
                    f34Var3.c = tL_messages_stickerSet3.documents;
                    f34Var3.e = false;
                    f34Var3.f = d0.D0(stickerSet3.id, true);
                    f34Var3.g = false;
                    f34Var3.h = true;
                    arrayList4.add(f34Var3);
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    if (tL_messages_stickerSet3 != null && tL_messages_stickerSet3.documents != null) {
                        for (int i5 = 0; i5 < tL_messages_stickerSet3.documents.size(); i5++) {
                            boolean m3 = t87.m3(tL_messages_stickerSet3.documents.get(i5));
                            ArrayList<TLRPC.Document> arrayList7 = tL_messages_stickerSet3.documents;
                            if (m3) {
                                arrayList5.add(arrayList7.get(i5));
                            } else {
                                arrayList6.add(arrayList7.get(i5));
                            }
                        }
                    }
                    if (arrayList5.size() > 0) {
                        f34 f34Var4 = new f34();
                        f34Var4.b = tL_messages_stickerSet3.set;
                        f34Var4.c = new ArrayList(arrayList5);
                        f34Var4.e = true;
                        f34Var4.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        f34Var4.g = false;
                        f34Var4.h = true;
                        arrayList4.add(f34Var4);
                    }
                    if (arrayList6.size() > 0) {
                        f34 f34Var5 = new f34();
                        f34Var5.b = tL_messages_stickerSet3.set;
                        f34Var5.c = new ArrayList(arrayList6);
                        f34Var5.e = false;
                        f34Var5.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        f34Var5.g = false;
                        f34Var5.h = arrayList3.contains(Long.valueOf(f34Var5.b.id));
                        arrayList4.add(f34Var5);
                    }
                }
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList2.get(i6);
                f34 f34Var6 = new f34();
                f34Var6.f = d0.D0(stickerSetCovered.set.id, true);
                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                f34Var6.b = stickerSet4;
                if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                    f34Var6.c = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                    TLRPC.TL_messages_stickerSet m0 = d0.m0(hw6.b0(stickerSet4), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                    if (m0 != null) {
                        f34Var6.c = m0.documents;
                    } else {
                        f34Var6.d = hw6.b0(stickerSetCovered.set);
                    }
                } else {
                    f34Var6.c = stickerSetCovered.covers;
                }
                ArrayList arrayList8 = f34Var6.c;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < f34Var6.c.size()) {
                            if (!t87.m3((TLRPC.Document) f34Var6.c.get(i7))) {
                                z3 = true;
                                break;
                            }
                            i7++;
                        } else {
                            z3 = false;
                            break;
                        }
                    }
                    f34Var6.e = !z3;
                    f34Var6.h = arrayList3.contains(Long.valueOf(f34Var6.b.id));
                    f34Var6.g = true;
                    arrayList4.add(f34Var6);
                }
            }
            w24 w24Var = r44Var.J;
            if (w24Var != null) {
                w24Var.p(r44Var.getEmojipacks());
            }
        }
    }

    public final void H() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b34.H():void");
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
                char[] cArr = mz3.a;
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
        f34 f34Var;
        int i3 = i;
        r44 r44Var = this.G;
        String[] strArr = r44Var.b1;
        s24 s24Var = r44Var.R;
        int i4 = r44Var.d1;
        ArrayList arrayList = r44Var.r1;
        int i5 = pd9Var.f;
        View view = pd9Var.a;
        int i6 = 8;
        boolean z = true;
        f34 f34Var2 = null;
        if (i5 != 0) {
            SparseIntArray sparseIntArray = this.r;
            if (i5 != 1) {
                if (i5 != 5) {
                    if (i5 == 6) {
                        h34 h34Var = (h34) view;
                        int i7 = this.x.get(i3);
                        int i8 = s24Var.J * 3;
                        if (i7 >= 0 && i7 < arrayList.size()) {
                            f34Var2 = (f34) arrayList.get(i7);
                        }
                        if (f34Var2 != null) {
                            h34Var.a.setText("+" + ((f34Var2.c.size() - i8) + 1));
                            return;
                        }
                        return;
                    }
                    return;
                }
                j34 j34Var = (j34) view;
                int length = sparseIntArray.get(i3) - strArr.length;
                f34 f34Var3 = (f34) arrayList.get(length);
                int i9 = length - 1;
                if (i9 >= 0) {
                    f34Var = (f34) arrayList.get(i9);
                } else {
                    f34Var = null;
                }
                if (f34Var3 == null || !f34Var3.g || (f34Var != null && !f34Var.e && f34Var.f && !ygc.h(i4).p())) {
                    z = false;
                }
                if (f34Var3 != null && f34Var3.d != null) {
                    hw6.d0(i4).n0(f34Var3.d, false);
                    f34Var3.d = null;
                }
                up8 up8Var = j34Var.r;
                if (f34Var3 != null) {
                    j34Var.x = f34Var3;
                    j34Var.y = z;
                    j34Var.d.l(f34Var3.b.title, false);
                    TextView textView = j34Var.e;
                    if (f34Var3.i) {
                        i6 = 0;
                    }
                    textView.setVisibility(i6);
                    if (f34Var3.f && !f34Var3.b.official) {
                        up8Var.b(pf6.M0(2131745796, null), new i34(j34Var, (byte) 5), false);
                    } else {
                        up8Var.b(pf6.M0(2131743517, null), new i34(j34Var, (byte) 6), false);
                    }
                    j34Var.a(false);
                    return;
                }
                return;
            }
            o9b o9bVar = (o9b) view;
            o9bVar.getClass();
            int i10 = sparseIntArray.get(i3);
            if (i3 == this.c) {
                o9bVar.b(pf6.M0(2131750792, null), 2131232104, pf6.M0(2131754895, null), 0, 0);
                return;
            } else if (i3 == this.f) {
                o9bVar.a(0, pf6.M0(2131746075, null));
                return;
            } else if (i10 >= strArr.length) {
                try {
                    o9bVar.a(0, ((f34) arrayList.get(i10 - strArr.length)).b.title);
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
        a44 a44Var = (a44) view;
        a44Var.a = i3;
        a44Var.e = null;
        if (r44Var.e0) {
            i3--;
        }
        if (this.f >= 0) {
            i3--;
        }
        if (this.d >= 0) {
            i3 -= 2;
        }
        int size = r44Var.getRecentEmoji().size();
        if (i3 < size) {
            String str3 = r44Var.getRecentEmoji().get(i3);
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
                String[][] strArr2 = mz3.f;
                if (i11 < 8) {
                    String[] strArr3 = strArr2[i11];
                    int length2 = strArr3.length + 1;
                    int i12 = (i3 - size) - 1;
                    if (i12 >= 0 && i3 < size + length2) {
                        str = strArr3[i12];
                        String str4 = (String) sx3.j.get(str);
                        if (str4 != null) {
                            String c = r44.c(str, str4);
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
                int i13 = s24Var.J * 3;
                int i14 = 0;
                while (true) {
                    ArrayList arrayList2 = this.y;
                    if (i14 >= arrayList2.size()) {
                        break;
                    }
                    f34 f34Var4 = (f34) arrayList.get(i14);
                    int intValue = ((Integer) arrayList2.get(i14)).intValue() + 1;
                    if ((f34Var4.f && !f34Var4.g && (f34Var4.e || p)) || f34Var4.h) {
                        min = f34Var4.c.size();
                    } else {
                        min = Math.min(i13, f34Var4.c.size());
                    }
                    int i15 = a44Var.a;
                    if (i15 >= intValue && (i2 = i15 - intValue) < min) {
                        a44Var.e = f34Var4;
                        TLRPC.Document document2 = (TLRPC.Document) f34Var4.c.get(i2);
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
            a44Var.setPadding(ol.M(3.0f), ol.M(3.0f), ol.M(3.0f), ol.M(3.0f));
            a44Var.a(null, z);
            if (a44Var.getSpan() == null || a44Var.getSpan().getDocumentId() != l.longValue()) {
                if (document != null) {
                    a44Var.setSpan(new om(document, (Paint.FontMetricsInt) null));
                } else {
                    a44Var.setSpan(new om(l.longValue(), (Paint.FontMetricsInt) null));
                }
            }
        } else {
            a44Var.setPadding(0, 0, 0, 0);
            a44Var.a(sx3.f(str), z);
            a44Var.setSpan(null);
        }
        a44Var.setTag(str2);
        a44Var.setContentDescription(str);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        o9b o9bVar;
        r44 r44Var = this.G;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                View view = new View(r44Var.getContext());
                                view.setLayoutParams(new bd9(-1, r44Var.c1));
                                o9bVar = view;
                            } else {
                                Context context = r44Var.getContext();
                                stb stbVar = r44Var.a2;
                                ?? frameLayout = new FrameLayout(context);
                                TextView textView = new TextView(context);
                                frameLayout.a = textView;
                                textView.setTextSize(1, 13.0f);
                                vub.X(textView, xtb.d6, stbVar);
                                int M = ol.M(11.0f);
                                int i2 = xtb.Lf;
                                ShapeDrawable b0 = xtb.b0(M, lo2.o(xtb.v0(i2, stbVar), 99));
                                rub g = vub.g(i2, 99);
                                textView.setBackground(b0);
                                vub.j(textView, b0, g, null, stbVar);
                                textView.setTypeface(ol.o());
                                textView.setPadding(ol.M(6.0f), ol.M(1.66f), ol.M(6.0f), ol.M(2.0f));
                                frameLayout.addView(textView, tye.e(-2, -2, 17));
                                o9bVar = frameLayout;
                            }
                        } else {
                            o9bVar = new j34(r44Var, r44Var.getContext());
                        }
                    } else {
                        Context context2 = r44Var.getContext();
                        p44 p44Var = new p44(r44Var, true);
                        r44Var.U = p44Var;
                        ru ruVar = new ru(r44Var, context2, p44Var);
                        ruVar.setPadding(ol.M(8.0f), ol.M(4.0f), ol.M(8.0f), 0);
                        ruVar.setClipToPadding(false);
                        ruVar.i(new bs1((byte) 2));
                        ruVar.setOnItemClickListener(new u(this, (byte) 24));
                        o9bVar = ruVar;
                    }
                } else {
                    o9bVar = new g34(r44Var, r44Var.getContext());
                }
            } else {
                o9b o9bVar2 = new o9b(r44Var.getContext(), true, false, r44Var.a2, r44Var.j2);
                o9bVar2.setOnIconClickListener(new kj3(this, (byte) 7));
                o9bVar = o9bVar2;
            }
        } else {
            o9bVar = new a44(r44Var.getContext());
        }
        return new pd9(o9bVar);
    }
}
