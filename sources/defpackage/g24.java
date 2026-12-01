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
public final class g24 extends tb9 {
    public int E;
    public int F;
    public final w34 G;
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

    public g24(w34 w34Var) {
        this.G = w34Var;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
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
        w34 w34Var = this.G;
        ArrayList arrayList = w34Var.r1;
        int i2 = this.x.get(i);
        if (i2 >= 0 && i2 < arrayList.size()) {
            k24 k24Var = (k24) arrayList.get(i2);
            if (!k24Var.h) {
                if (i2 + 1 == arrayList.size()) {
                    z = true;
                } else {
                    z = false;
                }
                int intValue = ((Integer) this.y.get(i2)).intValue();
                w34Var.p1.add(Long.valueOf(k24Var.b.id));
                if (!dgc.h(w34Var.d1).p() && !w34Var.V0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                int i3 = w34Var.R.J * 3;
                if ((k24Var.f && !k24Var.g && (k24Var.e || z2)) || k24Var.h) {
                    min = k24Var.c.size();
                } else {
                    min = Math.min(i3, k24Var.c.size());
                }
                Integer num2 = null;
                if (k24Var.c.size() > i3) {
                    num = Integer.valueOf(intValue + 1 + min);
                } else {
                    num = null;
                }
                k24Var.h = true;
                int size = k24Var.c.size() - min;
                if (size > 0) {
                    num = Integer.valueOf(intValue + 1 + min);
                    num2 = Integer.valueOf(size);
                }
                G(false);
                H();
                if (num != null && num2 != null) {
                    w34Var.s2 = view;
                    w34Var.t2 = num.intValue();
                    w34Var.u2 = num2.intValue() + num.intValue();
                    w34Var.v2 = SystemClock.elapsedRealtime();
                    p(num.intValue(), num2.intValue());
                    g(num.intValue());
                    if (z) {
                        int intValue2 = num.intValue();
                        if (num2.intValue() > i3 / 2) {
                            f = 1.5f;
                        } else {
                            f = 4.0f;
                        }
                        w34Var.post(new f24(this, f, intValue2, (byte) 0));
                    }
                }
            }
        }
    }

    public final void F(boolean z) {
        w34 w34Var = this.G;
        ArrayList arrayList = w34Var.o1;
        if (w34Var.T2) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.n);
        nv6 d0 = nv6.d0(w34Var.d1);
        ArrayList arrayList3 = d0.t0[1];
        arrayList.clear();
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList3.get(i);
            if (!d0.D0(stickerSetCovered.set.id, true) || w34Var.q1.contains(Long.valueOf(stickerSetCovered.set.id))) {
                arrayList.add(stickerSetCovered);
            }
        }
        G(z);
        H();
        u34 u34Var = w34Var.U;
        if (u34Var != null) {
            u34Var.f();
        }
        l28.a(new h62(this, arrayList2, (byte) 2), false).c(this);
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet a0;
        w34 w34Var = this.G;
        ArrayList arrayList2 = w34Var.o1;
        ArrayList arrayList3 = w34Var.p1;
        int i = w34Var.d1;
        ArrayList arrayList4 = w34Var.r1;
        arrayList4.clear();
        if (w34Var.d2) {
            nv6 d0 = nv6.d0(i);
            if (z || (arrayList = this.h) == null) {
                arrayList = new ArrayList(d0.t0(5));
                this.h = arrayList;
            }
            if (!dgc.h(i).p() && !w34Var.V0) {
                z2 = false;
            } else {
                z2 = true;
            }
            TLRPC.ChatFull chatFull = w34Var.K1;
            if (chatFull != null && (stickerSet = chatFull.emojiset) != null && (a0 = d0.a0(stickerSet)) != null) {
                k24 k24Var = new k24();
                k24Var.b = w34Var.K1.emojiset;
                k24Var.c = new ArrayList(a0.documents);
                k24Var.e = true;
                k24Var.f = true;
                k24Var.g = false;
                k24Var.h = true;
                k24Var.i = true;
                arrayList4.add(k24Var);
                TLRPC.StickerSet stickerSet2 = k24Var.b;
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
                    if (tL_messages_stickerSet2 != null && !z77.U3(tL_messages_stickerSet2)) {
                        k24 k24Var2 = new k24();
                        k24Var2.b = tL_messages_stickerSet2.set;
                        k24Var2.c = new ArrayList(tL_messages_stickerSet2.documents);
                        k24Var2.e = true;
                        k24Var2.f = d0.D0(tL_messages_stickerSet2.set.id, true);
                        k24Var2.g = false;
                        k24Var2.h = true;
                        arrayList4.add(k24Var2);
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayList.get(i4);
                if (z2) {
                    k24 k24Var3 = new k24();
                    TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet3.set;
                    k24Var3.b = stickerSet3;
                    k24Var3.c = tL_messages_stickerSet3.documents;
                    k24Var3.e = false;
                    k24Var3.f = d0.D0(stickerSet3.id, true);
                    k24Var3.g = false;
                    k24Var3.h = true;
                    arrayList4.add(k24Var3);
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    if (tL_messages_stickerSet3 != null && tL_messages_stickerSet3.documents != null) {
                        for (int i5 = 0; i5 < tL_messages_stickerSet3.documents.size(); i5++) {
                            boolean m3 = z77.m3(tL_messages_stickerSet3.documents.get(i5));
                            ArrayList<TLRPC.Document> arrayList7 = tL_messages_stickerSet3.documents;
                            if (m3) {
                                arrayList5.add(arrayList7.get(i5));
                            } else {
                                arrayList6.add(arrayList7.get(i5));
                            }
                        }
                    }
                    if (arrayList5.size() > 0) {
                        k24 k24Var4 = new k24();
                        k24Var4.b = tL_messages_stickerSet3.set;
                        k24Var4.c = new ArrayList(arrayList5);
                        k24Var4.e = true;
                        k24Var4.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        k24Var4.g = false;
                        k24Var4.h = true;
                        arrayList4.add(k24Var4);
                    }
                    if (arrayList6.size() > 0) {
                        k24 k24Var5 = new k24();
                        k24Var5.b = tL_messages_stickerSet3.set;
                        k24Var5.c = new ArrayList(arrayList6);
                        k24Var5.e = false;
                        k24Var5.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        k24Var5.g = false;
                        k24Var5.h = arrayList3.contains(Long.valueOf(k24Var5.b.id));
                        arrayList4.add(k24Var5);
                    }
                }
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList2.get(i6);
                k24 k24Var6 = new k24();
                k24Var6.f = d0.D0(stickerSetCovered.set.id, true);
                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                k24Var6.b = stickerSet4;
                if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                    k24Var6.c = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                    TLRPC.TL_messages_stickerSet m0 = d0.m0(nv6.b0(stickerSet4), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                    if (m0 != null) {
                        k24Var6.c = m0.documents;
                    } else {
                        k24Var6.d = nv6.b0(stickerSetCovered.set);
                    }
                } else {
                    k24Var6.c = stickerSetCovered.covers;
                }
                ArrayList arrayList8 = k24Var6.c;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < k24Var6.c.size()) {
                            if (!z77.m3((TLRPC.Document) k24Var6.c.get(i7))) {
                                z3 = true;
                                break;
                            }
                            i7++;
                        } else {
                            z3 = false;
                            break;
                        }
                    }
                    k24Var6.e = !z3;
                    k24Var6.h = arrayList3.contains(Long.valueOf(k24Var6.b.id));
                    k24Var6.g = true;
                    arrayList4.add(k24Var6);
                }
            }
            b24 b24Var = w34Var.J;
            if (b24Var != null) {
                b24Var.p(w34Var.getEmojipacks());
            }
        }
    }

    public final void H() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g24.H():void");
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
                char[] cArr = sy3.a;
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
    public final void t(zc9 zc9Var, int i) {
        String str;
        String str2;
        Long l;
        TLRPC.Document document;
        int min;
        int i2;
        Long valueOf;
        k24 k24Var;
        int i3 = i;
        w34 w34Var = this.G;
        String[] strArr = w34Var.b1;
        x14 x14Var = w34Var.R;
        int i4 = w34Var.d1;
        ArrayList arrayList = w34Var.r1;
        int i5 = zc9Var.f;
        View view = zc9Var.a;
        int i6 = 8;
        boolean z = true;
        k24 k24Var2 = null;
        if (i5 != 0) {
            SparseIntArray sparseIntArray = this.r;
            if (i5 != 1) {
                if (i5 != 5) {
                    if (i5 == 6) {
                        m24 m24Var = (m24) view;
                        int i7 = this.x.get(i3);
                        int i8 = x14Var.J * 3;
                        if (i7 >= 0 && i7 < arrayList.size()) {
                            k24Var2 = (k24) arrayList.get(i7);
                        }
                        if (k24Var2 != null) {
                            m24Var.a.setText("+" + ((k24Var2.c.size() - i8) + 1));
                            return;
                        }
                        return;
                    }
                    return;
                }
                o24 o24Var = (o24) view;
                int length = sparseIntArray.get(i3) - strArr.length;
                k24 k24Var3 = (k24) arrayList.get(length);
                int i9 = length - 1;
                if (i9 >= 0) {
                    k24Var = (k24) arrayList.get(i9);
                } else {
                    k24Var = null;
                }
                if (k24Var3 == null || !k24Var3.g || (k24Var != null && !k24Var.e && k24Var.f && !dgc.h(i4).p())) {
                    z = false;
                }
                if (k24Var3 != null && k24Var3.d != null) {
                    nv6.d0(i4).n0(k24Var3.d, false);
                    k24Var3.d = null;
                }
                fp8 fp8Var = o24Var.r;
                if (k24Var3 != null) {
                    o24Var.x = k24Var3;
                    o24Var.y = z;
                    o24Var.d.l(k24Var3.b.title, false);
                    TextView textView = o24Var.e;
                    if (k24Var3.i) {
                        i6 = 0;
                    }
                    textView.setVisibility(i6);
                    if (k24Var3.f && !k24Var3.b.official) {
                        fp8Var.b(ue6.M0(2131745799, null), new n24(o24Var, (byte) 5), false);
                    } else {
                        fp8Var.b(ue6.M0(2131743521, null), new n24(o24Var, (byte) 6), false);
                    }
                    o24Var.a(false);
                    return;
                }
                return;
            }
            v8b v8bVar = (v8b) view;
            v8bVar.getClass();
            int i10 = sparseIntArray.get(i3);
            if (i3 == this.c) {
                v8bVar.b(ue6.M0(2131750792, null), 2131232104, ue6.M0(2131754895, null), 0, 0);
                return;
            } else if (i3 == this.f) {
                v8bVar.a(0, ue6.M0(2131746078, null));
                return;
            } else if (i10 >= strArr.length) {
                try {
                    v8bVar.a(0, ((k24) arrayList.get(i10 - strArr.length)).b.title);
                    return;
                } catch (Exception unused) {
                    v8bVar.a(0, "");
                    return;
                }
            } else {
                v8bVar.a(0, strArr[i10]);
                return;
            }
        }
        f34 f34Var = (f34) view;
        f34Var.a = i3;
        f34Var.e = null;
        if (w34Var.e0) {
            i3--;
        }
        if (this.f >= 0) {
            i3--;
        }
        if (this.d >= 0) {
            i3 -= 2;
        }
        int size = w34Var.getRecentEmoji().size();
        if (i3 < size) {
            String str3 = w34Var.getRecentEmoji().get(i3);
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
                String[][] strArr2 = sy3.f;
                if (i11 < 8) {
                    String[] strArr3 = strArr2[i11];
                    int length2 = strArr3.length + 1;
                    int i12 = (i3 - size) - 1;
                    if (i12 >= 0 && i3 < size + length2) {
                        str = strArr3[i12];
                        String str4 = (String) yw3.j.get(str);
                        if (str4 != null) {
                            String c = w34.c(str, str4);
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
                boolean p = dgc.h(i4).p();
                int i13 = x14Var.J * 3;
                int i14 = 0;
                while (true) {
                    ArrayList arrayList2 = this.y;
                    if (i14 >= arrayList2.size()) {
                        break;
                    }
                    k24 k24Var4 = (k24) arrayList.get(i14);
                    int intValue = ((Integer) arrayList2.get(i14)).intValue() + 1;
                    if ((k24Var4.f && !k24Var4.g && (k24Var4.e || p)) || k24Var4.h) {
                        min = k24Var4.c.size();
                    } else {
                        min = Math.min(i13, k24Var4.c.size());
                    }
                    int i15 = f34Var.a;
                    if (i15 >= intValue && (i2 = i15 - intValue) < min) {
                        f34Var.e = k24Var4;
                        TLRPC.Document document2 = (TLRPC.Document) k24Var4.c.get(i2);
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
            f34Var.setPadding(gl.M(3.0f), gl.M(3.0f), gl.M(3.0f), gl.M(3.0f));
            f34Var.a(null, z);
            if (f34Var.getSpan() == null || f34Var.getSpan().getDocumentId() != l.longValue()) {
                if (document != null) {
                    f34Var.setSpan(new gm(document, (Paint.FontMetricsInt) null));
                } else {
                    f34Var.setSpan(new gm(l.longValue(), (Paint.FontMetricsInt) null));
                }
            }
        } else {
            f34Var.setPadding(0, 0, 0, 0);
            f34Var.a(yw3.f(str), z);
            f34Var.setSpan(null);
        }
        f34Var.setTag(str2);
        f34Var.setContentDescription(str);
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        v8b v8bVar;
        w34 w34Var = this.G;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                View view = new View(w34Var.getContext());
                                view.setLayoutParams(new lc9(-1, w34Var.c1));
                                v8bVar = view;
                            } else {
                                Context context = w34Var.getContext();
                                atb atbVar = w34Var.a2;
                                ?? frameLayout = new FrameLayout(context);
                                TextView textView = new TextView(context);
                                frameLayout.a = textView;
                                textView.setTextSize(1, 13.0f);
                                cub.X(textView, etb.d6, atbVar);
                                int M = gl.M(11.0f);
                                int i2 = etb.Lf;
                                ShapeDrawable b0 = etb.b0(M, yn2.o(etb.v0(i2, atbVar), 99));
                                ytb g = cub.g(i2, 99);
                                textView.setBackground(b0);
                                cub.j(textView, b0, g, null, atbVar);
                                textView.setTypeface(gl.o());
                                textView.setPadding(gl.M(6.0f), gl.M(1.66f), gl.M(6.0f), gl.M(2.0f));
                                frameLayout.addView(textView, vxe.e(-2, -2, 17));
                                v8bVar = frameLayout;
                            }
                        } else {
                            v8bVar = new o24(w34Var, w34Var.getContext());
                        }
                    } else {
                        Context context2 = w34Var.getContext();
                        u34 u34Var = new u34(w34Var, true);
                        w34Var.U = u34Var;
                        eu euVar = new eu(w34Var, context2, u34Var);
                        euVar.setPadding(gl.M(8.0f), gl.M(4.0f), gl.M(8.0f), 0);
                        euVar.setClipToPadding(false);
                        euVar.i(new or1((byte) 2));
                        euVar.setOnItemClickListener(new u(this, (byte) 24));
                        v8bVar = euVar;
                    }
                } else {
                    v8bVar = new l24(w34Var, w34Var.getContext());
                }
            } else {
                v8b v8bVar2 = new v8b(w34Var.getContext(), true, false, w34Var.a2, w34Var.j2);
                v8bVar2.setOnIconClickListener(new ri3(this, (byte) 7));
                v8bVar = v8bVar2;
            }
        } else {
            v8bVar = new f34(w34Var.getContext());
        }
        return new zc9(v8bVar);
    }
}
