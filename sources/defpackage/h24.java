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
public final class h24 extends sb9 {
    public int E;
    public int F;
    public final x34 G;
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

    public h24(x34 x34Var) {
        this.G = x34Var;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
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
        x34 x34Var = this.G;
        ArrayList arrayList = x34Var.r1;
        int i2 = this.x.get(i);
        if (i2 >= 0 && i2 < arrayList.size()) {
            l24 l24Var = (l24) arrayList.get(i2);
            if (!l24Var.h) {
                if (i2 + 1 == arrayList.size()) {
                    z = true;
                } else {
                    z = false;
                }
                int intValue = ((Integer) this.y.get(i2)).intValue();
                x34Var.p1.add(Long.valueOf(l24Var.b.id));
                if (!bgc.h(x34Var.d1).p() && !x34Var.V0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                int i3 = x34Var.R.J * 3;
                if ((l24Var.f && !l24Var.g && (l24Var.e || z2)) || l24Var.h) {
                    min = l24Var.c.size();
                } else {
                    min = Math.min(i3, l24Var.c.size());
                }
                Integer num2 = null;
                if (l24Var.c.size() > i3) {
                    num = Integer.valueOf(intValue + 1 + min);
                } else {
                    num = null;
                }
                l24Var.h = true;
                int size = l24Var.c.size() - min;
                if (size > 0) {
                    num = Integer.valueOf(intValue + 1 + min);
                    num2 = Integer.valueOf(size);
                }
                G(false);
                H();
                if (num != null && num2 != null) {
                    x34Var.s2 = view;
                    x34Var.t2 = num.intValue();
                    x34Var.u2 = num2.intValue() + num.intValue();
                    x34Var.v2 = SystemClock.elapsedRealtime();
                    p(num.intValue(), num2.intValue());
                    g(num.intValue());
                    if (z) {
                        int intValue2 = num.intValue();
                        if (num2.intValue() > i3 / 2) {
                            f = 1.5f;
                        } else {
                            f = 4.0f;
                        }
                        x34Var.post(new g24(this, f, intValue2, (byte) 0));
                    }
                }
            }
        }
    }

    public final void F(boolean z) {
        x34 x34Var = this.G;
        ArrayList arrayList = x34Var.o1;
        if (x34Var.T2) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.n);
        ov6 d0 = ov6.d0(x34Var.d1);
        ArrayList arrayList3 = d0.t0[1];
        arrayList.clear();
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList3.get(i);
            if (!d0.D0(stickerSetCovered.set.id, true) || x34Var.q1.contains(Long.valueOf(stickerSetCovered.set.id))) {
                arrayList.add(stickerSetCovered);
            }
        }
        G(z);
        H();
        v34 v34Var = x34Var.U;
        if (v34Var != null) {
            v34Var.f();
        }
        k28.a(new h62(this, arrayList2, (byte) 2), false).c(this);
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet a0;
        x34 x34Var = this.G;
        ArrayList arrayList2 = x34Var.o1;
        ArrayList arrayList3 = x34Var.p1;
        int i = x34Var.d1;
        ArrayList arrayList4 = x34Var.r1;
        arrayList4.clear();
        if (x34Var.d2) {
            ov6 d0 = ov6.d0(i);
            if (z || (arrayList = this.h) == null) {
                arrayList = new ArrayList(d0.t0(5));
                this.h = arrayList;
            }
            if (!bgc.h(i).p() && !x34Var.V0) {
                z2 = false;
            } else {
                z2 = true;
            }
            TLRPC.ChatFull chatFull = x34Var.K1;
            if (chatFull != null && (stickerSet = chatFull.emojiset) != null && (a0 = d0.a0(stickerSet)) != null) {
                l24 l24Var = new l24();
                l24Var.b = x34Var.K1.emojiset;
                l24Var.c = new ArrayList(a0.documents);
                l24Var.e = true;
                l24Var.f = true;
                l24Var.g = false;
                l24Var.h = true;
                l24Var.i = true;
                arrayList4.add(l24Var);
                TLRPC.StickerSet stickerSet2 = l24Var.b;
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
                    if (tL_messages_stickerSet2 != null && !a87.U3(tL_messages_stickerSet2)) {
                        l24 l24Var2 = new l24();
                        l24Var2.b = tL_messages_stickerSet2.set;
                        l24Var2.c = new ArrayList(tL_messages_stickerSet2.documents);
                        l24Var2.e = true;
                        l24Var2.f = d0.D0(tL_messages_stickerSet2.set.id, true);
                        l24Var2.g = false;
                        l24Var2.h = true;
                        arrayList4.add(l24Var2);
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayList.get(i4);
                if (z2) {
                    l24 l24Var3 = new l24();
                    TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet3.set;
                    l24Var3.b = stickerSet3;
                    l24Var3.c = tL_messages_stickerSet3.documents;
                    l24Var3.e = false;
                    l24Var3.f = d0.D0(stickerSet3.id, true);
                    l24Var3.g = false;
                    l24Var3.h = true;
                    arrayList4.add(l24Var3);
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    if (tL_messages_stickerSet3 != null && tL_messages_stickerSet3.documents != null) {
                        for (int i5 = 0; i5 < tL_messages_stickerSet3.documents.size(); i5++) {
                            boolean m3 = a87.m3(tL_messages_stickerSet3.documents.get(i5));
                            ArrayList<TLRPC.Document> arrayList7 = tL_messages_stickerSet3.documents;
                            if (m3) {
                                arrayList5.add(arrayList7.get(i5));
                            } else {
                                arrayList6.add(arrayList7.get(i5));
                            }
                        }
                    }
                    if (arrayList5.size() > 0) {
                        l24 l24Var4 = new l24();
                        l24Var4.b = tL_messages_stickerSet3.set;
                        l24Var4.c = new ArrayList(arrayList5);
                        l24Var4.e = true;
                        l24Var4.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        l24Var4.g = false;
                        l24Var4.h = true;
                        arrayList4.add(l24Var4);
                    }
                    if (arrayList6.size() > 0) {
                        l24 l24Var5 = new l24();
                        l24Var5.b = tL_messages_stickerSet3.set;
                        l24Var5.c = new ArrayList(arrayList6);
                        l24Var5.e = false;
                        l24Var5.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        l24Var5.g = false;
                        l24Var5.h = arrayList3.contains(Long.valueOf(l24Var5.b.id));
                        arrayList4.add(l24Var5);
                    }
                }
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList2.get(i6);
                l24 l24Var6 = new l24();
                l24Var6.f = d0.D0(stickerSetCovered.set.id, true);
                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                l24Var6.b = stickerSet4;
                if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                    l24Var6.c = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                    TLRPC.TL_messages_stickerSet m0 = d0.m0(ov6.b0(stickerSet4), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                    if (m0 != null) {
                        l24Var6.c = m0.documents;
                    } else {
                        l24Var6.d = ov6.b0(stickerSetCovered.set);
                    }
                } else {
                    l24Var6.c = stickerSetCovered.covers;
                }
                ArrayList arrayList8 = l24Var6.c;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < l24Var6.c.size()) {
                            if (!a87.m3((TLRPC.Document) l24Var6.c.get(i7))) {
                                z3 = true;
                                break;
                            }
                            i7++;
                        } else {
                            z3 = false;
                            break;
                        }
                    }
                    l24Var6.e = !z3;
                    l24Var6.h = arrayList3.contains(Long.valueOf(l24Var6.b.id));
                    l24Var6.g = true;
                    arrayList4.add(l24Var6);
                }
            }
            c24 c24Var = x34Var.J;
            if (c24Var != null) {
                c24Var.p(x34Var.getEmojipacks());
            }
        }
    }

    public final void H() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h24.H():void");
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
                char[] cArr = ty3.a;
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
    public final void t(yc9 yc9Var, int i) {
        String str;
        String str2;
        Long l;
        TLRPC.Document document;
        int min;
        int i2;
        Long valueOf;
        l24 l24Var;
        int i3 = i;
        x34 x34Var = this.G;
        String[] strArr = x34Var.b1;
        y14 y14Var = x34Var.R;
        int i4 = x34Var.d1;
        ArrayList arrayList = x34Var.r1;
        int i5 = yc9Var.f;
        View view = yc9Var.a;
        int i6 = 8;
        boolean z = true;
        l24 l24Var2 = null;
        if (i5 != 0) {
            SparseIntArray sparseIntArray = this.r;
            if (i5 != 1) {
                if (i5 != 5) {
                    if (i5 == 6) {
                        n24 n24Var = (n24) view;
                        int i7 = this.x.get(i3);
                        int i8 = y14Var.J * 3;
                        if (i7 >= 0 && i7 < arrayList.size()) {
                            l24Var2 = (l24) arrayList.get(i7);
                        }
                        if (l24Var2 != null) {
                            n24Var.a.setText("+" + ((l24Var2.c.size() - i8) + 1));
                            return;
                        }
                        return;
                    }
                    return;
                }
                p24 p24Var = (p24) view;
                int length = sparseIntArray.get(i3) - strArr.length;
                l24 l24Var3 = (l24) arrayList.get(length);
                int i9 = length - 1;
                if (i9 >= 0) {
                    l24Var = (l24) arrayList.get(i9);
                } else {
                    l24Var = null;
                }
                if (l24Var3 == null || !l24Var3.g || (l24Var != null && !l24Var.e && l24Var.f && !bgc.h(i4).p())) {
                    z = false;
                }
                if (l24Var3 != null && l24Var3.d != null) {
                    ov6.d0(i4).n0(l24Var3.d, false);
                    l24Var3.d = null;
                }
                ep8 ep8Var = p24Var.r;
                if (l24Var3 != null) {
                    p24Var.x = l24Var3;
                    p24Var.y = z;
                    p24Var.d.l(l24Var3.b.title, false);
                    TextView textView = p24Var.e;
                    if (l24Var3.i) {
                        i6 = 0;
                    }
                    textView.setVisibility(i6);
                    if (l24Var3.f && !l24Var3.b.official) {
                        ep8Var.b(ve6.M0(2131745801, null), new o24(p24Var, (byte) 5), false);
                    } else {
                        ep8Var.b(ve6.M0(2131743523, null), new o24(p24Var, (byte) 6), false);
                    }
                    p24Var.a(false);
                    return;
                }
                return;
            }
            u8b u8bVar = (u8b) view;
            u8bVar.getClass();
            int i10 = sparseIntArray.get(i3);
            if (i3 == this.c) {
                u8bVar.b(ve6.M0(2131750792, null), 2131232104, ve6.M0(2131754895, null), 0, 0);
                return;
            } else if (i3 == this.f) {
                u8bVar.a(0, ve6.M0(2131746080, null));
                return;
            } else if (i10 >= strArr.length) {
                try {
                    u8bVar.a(0, ((l24) arrayList.get(i10 - strArr.length)).b.title);
                    return;
                } catch (Exception unused) {
                    u8bVar.a(0, "");
                    return;
                }
            } else {
                u8bVar.a(0, strArr[i10]);
                return;
            }
        }
        g34 g34Var = (g34) view;
        g34Var.a = i3;
        g34Var.e = null;
        if (x34Var.e0) {
            i3--;
        }
        if (this.f >= 0) {
            i3--;
        }
        if (this.d >= 0) {
            i3 -= 2;
        }
        int size = x34Var.getRecentEmoji().size();
        if (i3 < size) {
            String str3 = x34Var.getRecentEmoji().get(i3);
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
                String[][] strArr2 = ty3.f;
                if (i11 < 8) {
                    String[] strArr3 = strArr2[i11];
                    int length2 = strArr3.length + 1;
                    int i12 = (i3 - size) - 1;
                    if (i12 >= 0 && i3 < size + length2) {
                        str = strArr3[i12];
                        String str4 = (String) zw3.j.get(str);
                        if (str4 != null) {
                            String c = x34.c(str, str4);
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
                boolean p = bgc.h(i4).p();
                int i13 = y14Var.J * 3;
                int i14 = 0;
                while (true) {
                    ArrayList arrayList2 = this.y;
                    if (i14 >= arrayList2.size()) {
                        break;
                    }
                    l24 l24Var4 = (l24) arrayList.get(i14);
                    int intValue = ((Integer) arrayList2.get(i14)).intValue() + 1;
                    if ((l24Var4.f && !l24Var4.g && (l24Var4.e || p)) || l24Var4.h) {
                        min = l24Var4.c.size();
                    } else {
                        min = Math.min(i13, l24Var4.c.size());
                    }
                    int i15 = g34Var.a;
                    if (i15 >= intValue && (i2 = i15 - intValue) < min) {
                        g34Var.e = l24Var4;
                        TLRPC.Document document2 = (TLRPC.Document) l24Var4.c.get(i2);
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
            g34Var.setPadding(gl.M(3.0f), gl.M(3.0f), gl.M(3.0f), gl.M(3.0f));
            g34Var.a(null, z);
            if (g34Var.getSpan() == null || g34Var.getSpan().getDocumentId() != l.longValue()) {
                if (document != null) {
                    g34Var.setSpan(new gm(document, (Paint.FontMetricsInt) null));
                } else {
                    g34Var.setSpan(new gm(l.longValue(), (Paint.FontMetricsInt) null));
                }
            }
        } else {
            g34Var.setPadding(0, 0, 0, 0);
            g34Var.a(zw3.f(str), z);
            g34Var.setSpan(null);
        }
        g34Var.setTag(str2);
        g34Var.setContentDescription(str);
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        u8b u8bVar;
        x34 x34Var = this.G;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                View view = new View(x34Var.getContext());
                                view.setLayoutParams(new kc9(-1, x34Var.c1));
                                u8bVar = view;
                            } else {
                                Context context = x34Var.getContext();
                                ysb ysbVar = x34Var.a2;
                                ?? frameLayout = new FrameLayout(context);
                                TextView textView = new TextView(context);
                                frameLayout.a = textView;
                                textView.setTextSize(1, 13.0f);
                                aub.X(textView, ctb.d6, ysbVar);
                                int M = gl.M(11.0f);
                                int i2 = ctb.Lf;
                                ShapeDrawable b0 = ctb.b0(M, yn2.o(ctb.v0(i2, ysbVar), 99));
                                wtb g = aub.g(i2, 99);
                                textView.setBackground(b0);
                                aub.j(textView, b0, g, null, ysbVar);
                                textView.setTypeface(gl.o());
                                textView.setPadding(gl.M(6.0f), gl.M(1.66f), gl.M(6.0f), gl.M(2.0f));
                                frameLayout.addView(textView, uxe.e(-2, -2, 17));
                                u8bVar = frameLayout;
                            }
                        } else {
                            u8bVar = new p24(x34Var, x34Var.getContext());
                        }
                    } else {
                        Context context2 = x34Var.getContext();
                        v34 v34Var = new v34(x34Var, true);
                        x34Var.U = v34Var;
                        eu euVar = new eu(x34Var, context2, v34Var);
                        euVar.setPadding(gl.M(8.0f), gl.M(4.0f), gl.M(8.0f), 0);
                        euVar.setClipToPadding(false);
                        euVar.i(new or1((byte) 2));
                        euVar.setOnItemClickListener(new u(this, (byte) 24));
                        u8bVar = euVar;
                    }
                } else {
                    u8bVar = new m24(x34Var, x34Var.getContext());
                }
            } else {
                u8b u8bVar2 = new u8b(x34Var.getContext(), true, false, x34Var.a2, x34Var.j2);
                u8bVar2.setOnIconClickListener(new ri3(this, (byte) 7));
                u8bVar = u8bVar2;
            }
        } else {
            u8bVar = new g34(x34Var.getContext());
        }
        return new yc9(u8bVar);
    }
}
