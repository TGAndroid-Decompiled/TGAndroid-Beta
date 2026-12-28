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
public final class f44 extends jf9 {
    public int H;
    public int I;
    public final t54 J;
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

    public f44(t54 t54Var) {
        this.J = t54Var;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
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
        t54 t54Var = this.J;
        ArrayList arrayList = t54Var.u1;
        int i2 = this.x.get(i);
        if (i2 >= 0 && i2 < arrayList.size()) {
            i44 i44Var = (i44) arrayList.get(i2);
            if (!i44Var.h) {
                if (i2 + 1 == arrayList.size()) {
                    z = true;
                } else {
                    z = false;
                }
                int intValue = ((Integer) this.y.get(i2)).intValue();
                t54Var.s1.add(Long.valueOf(i44Var.b.id));
                if (!b6f.h(t54Var.g1).p() && !t54Var.Y0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                int i3 = t54Var.U.J * 3;
                if ((i44Var.f && !i44Var.g && (i44Var.e || z2)) || i44Var.h) {
                    min = i44Var.c.size();
                } else {
                    min = Math.min(i3, i44Var.c.size());
                }
                Integer num2 = null;
                if (i44Var.c.size() > i3) {
                    num = Integer.valueOf(intValue + 1 + min);
                } else {
                    num = null;
                }
                i44Var.h = true;
                int size = i44Var.c.size() - min;
                if (size > 0) {
                    num = Integer.valueOf(intValue + 1 + min);
                    num2 = Integer.valueOf(size);
                }
                G(false);
                H();
                if (num != null && num2 != null) {
                    t54Var.u2 = view;
                    t54Var.v2 = num.intValue();
                    t54Var.w2 = num2.intValue() + num.intValue();
                    t54Var.x2 = SystemClock.elapsedRealtime();
                    p(num.intValue(), num2.intValue());
                    g(num.intValue());
                    if (z) {
                        int intValue2 = num.intValue();
                        if (num2.intValue() > i3 / 2) {
                            f = 1.5f;
                        } else {
                            f = 4.0f;
                        }
                        t54Var.post(new e44(this, f, intValue2, (byte) 0));
                    }
                }
            }
        }
    }

    public final void F(boolean z) {
        t54 t54Var = this.J;
        ArrayList arrayList = t54Var.r1;
        if (t54Var.V2) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.n);
        sy6 e0 = sy6.e0(t54Var.g1);
        ArrayList arrayList3 = e0.w0[1];
        arrayList.clear();
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            rrc rrcVar = (rrc) arrayList3.get(i);
            if (!e0.E0(rrcVar.set.id, true) || t54Var.t1.contains(Long.valueOf(rrcVar.set.id))) {
                arrayList.add(rrcVar);
            }
        }
        G(z);
        H();
        r54 r54Var = t54Var.a0;
        if (r54Var != null) {
            r54Var.f();
        }
        s2f.b(new s62(this, arrayList2, (byte) 2), false).c(this);
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet b0;
        t54 t54Var = this.J;
        ArrayList arrayList2 = t54Var.r1;
        ArrayList arrayList3 = t54Var.s1;
        int i = t54Var.g1;
        ArrayList arrayList4 = t54Var.u1;
        arrayList4.clear();
        if (t54Var.g2) {
            sy6 e0 = sy6.e0(i);
            if (z || (arrayList = this.h) == null) {
                arrayList = new ArrayList(e0.u0(5));
                this.h = arrayList;
            }
            if (!b6f.h(i).p() && !t54Var.Y0) {
                z2 = false;
            } else {
                z2 = true;
            }
            vub vubVar = t54Var.N1;
            if (vubVar != null && (stickerSet = vubVar.emojiset) != null && (b0 = e0.b0(stickerSet)) != null) {
                i44 i44Var = new i44();
                i44Var.b = t54Var.N1.emojiset;
                i44Var.c = new ArrayList(b0.documents);
                i44Var.e = true;
                i44Var.f = true;
                i44Var.g = false;
                i44Var.h = true;
                i44Var.i = true;
                arrayList4.add(i44Var);
                TLRPC.StickerSet stickerSet2 = i44Var.b;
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
                    if (tL_messages_stickerSet2 != null && !xa7.h4(tL_messages_stickerSet2)) {
                        i44 i44Var2 = new i44();
                        i44Var2.b = tL_messages_stickerSet2.set;
                        i44Var2.c = new ArrayList(tL_messages_stickerSet2.documents);
                        i44Var2.e = true;
                        i44Var2.f = e0.E0(tL_messages_stickerSet2.set.id, true);
                        i44Var2.g = false;
                        i44Var2.h = true;
                        arrayList4.add(i44Var2);
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayList.get(i4);
                if (z2) {
                    i44 i44Var3 = new i44();
                    TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet3.set;
                    i44Var3.b = stickerSet3;
                    i44Var3.c = tL_messages_stickerSet3.documents;
                    i44Var3.e = false;
                    i44Var3.f = e0.E0(stickerSet3.id, true);
                    i44Var3.g = false;
                    i44Var3.h = true;
                    arrayList4.add(i44Var3);
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    if (tL_messages_stickerSet3 != null && tL_messages_stickerSet3.documents != null) {
                        for (int i5 = 0; i5 < tL_messages_stickerSet3.documents.size(); i5++) {
                            boolean z32 = xa7.z3(tL_messages_stickerSet3.documents.get(i5));
                            ArrayList<TLRPC.Document> arrayList7 = tL_messages_stickerSet3.documents;
                            if (z32) {
                                arrayList5.add(arrayList7.get(i5));
                            } else {
                                arrayList6.add(arrayList7.get(i5));
                            }
                        }
                    }
                    if (arrayList5.size() > 0) {
                        i44 i44Var4 = new i44();
                        i44Var4.b = tL_messages_stickerSet3.set;
                        i44Var4.c = new ArrayList(arrayList5);
                        i44Var4.e = true;
                        i44Var4.f = e0.E0(tL_messages_stickerSet3.set.id, true);
                        i44Var4.g = false;
                        i44Var4.h = true;
                        arrayList4.add(i44Var4);
                    }
                    if (arrayList6.size() > 0) {
                        i44 i44Var5 = new i44();
                        i44Var5.b = tL_messages_stickerSet3.set;
                        i44Var5.c = new ArrayList(arrayList6);
                        i44Var5.e = false;
                        i44Var5.f = e0.E0(tL_messages_stickerSet3.set.id, true);
                        i44Var5.g = false;
                        i44Var5.h = arrayList3.contains(Long.valueOf(i44Var5.b.id));
                        arrayList4.add(i44Var5);
                    }
                }
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                rrc rrcVar = (rrc) arrayList2.get(i6);
                i44 i44Var6 = new i44();
                i44Var6.f = e0.E0(rrcVar.set.id, true);
                TLRPC.StickerSet stickerSet4 = rrcVar.set;
                i44Var6.b = stickerSet4;
                if (rrcVar instanceof trc) {
                    i44Var6.c = ((trc) rrcVar).documents;
                } else if (rrcVar instanceof vrc) {
                    TLRPC.TL_messages_stickerSet n0 = e0.n0(sy6.c0(stickerSet4), Integer.valueOf(rrcVar.set.hash), true, false, null);
                    if (n0 != null) {
                        i44Var6.c = n0.documents;
                    } else {
                        i44Var6.d = sy6.c0(rrcVar.set);
                    }
                } else {
                    i44Var6.c = rrcVar.covers;
                }
                ArrayList arrayList8 = i44Var6.c;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < i44Var6.c.size()) {
                            if (!xa7.z3((TLRPC.Document) i44Var6.c.get(i7))) {
                                z3 = true;
                                break;
                            }
                            i7++;
                        } else {
                            z3 = false;
                            break;
                        }
                    }
                    i44Var6.e = !z3;
                    i44Var6.h = arrayList3.contains(Long.valueOf(i44Var6.b.id));
                    i44Var6.g = true;
                    arrayList4.add(i44Var6);
                }
            }
            a44 a44Var = t54Var.M;
            if (a44Var != null) {
                a44Var.p(t54Var.getEmojipacks());
            }
        }
    }

    public final void H() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f44.H():void");
    }

    @Override
    public final int b() {
        return this.H;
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
                char[] cArr = f14.a;
                if (i2 >= 8) {
                    return 5;
                }
                return 1;
            } else if (this.J.h0 && i == 0) {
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
    public final void t(kg9 kg9Var, int i) {
        String str;
        String str2;
        Long l;
        TLRPC.Document document;
        int min;
        int i2;
        Long valueOf;
        i44 i44Var;
        int i3 = i;
        t54 t54Var = this.J;
        String[] strArr = t54Var.e1;
        m34 m34Var = t54Var.U;
        int i4 = t54Var.g1;
        ArrayList arrayList = t54Var.u1;
        int i5 = kg9Var.f;
        View view = kg9Var.a;
        int i6 = 8;
        boolean z = true;
        i44 i44Var2 = null;
        if (i5 != 0) {
            SparseIntArray sparseIntArray = this.r;
            if (i5 != 1) {
                if (i5 != 5) {
                    if (i5 == 6) {
                        k44 k44Var = (k44) view;
                        int i7 = this.x.get(i3);
                        int i8 = m34Var.J * 3;
                        if (i7 >= 0 && i7 < arrayList.size()) {
                            i44Var2 = (i44) arrayList.get(i7);
                        }
                        if (i44Var2 != null) {
                            k44Var.a.setText("+" + ((i44Var2.c.size() - i8) + 1));
                            return;
                        }
                        return;
                    }
                    return;
                }
                m44 m44Var = (m44) view;
                int length = sparseIntArray.get(i3) - strArr.length;
                i44 i44Var3 = (i44) arrayList.get(length);
                int i9 = length - 1;
                if (i9 >= 0) {
                    i44Var = (i44) arrayList.get(i9);
                } else {
                    i44Var = null;
                }
                if (i44Var3 == null || !i44Var3.g || (i44Var != null && !i44Var.e && i44Var.f && !b6f.h(i4).p())) {
                    z = false;
                }
                if (i44Var3 != null && i44Var3.d != null) {
                    sy6.e0(i4).o0(i44Var3.d, false);
                    i44Var3.d = null;
                }
                ct8 ct8Var = m44Var.r;
                if (i44Var3 != null) {
                    m44Var.x = i44Var3;
                    m44Var.y = z;
                    m44Var.d.l(i44Var3.b.title, false);
                    TextView textView = m44Var.e;
                    if (i44Var3.i) {
                        i6 = 0;
                    }
                    textView.setVisibility(i6);
                    if (i44Var3.f && !i44Var3.b.official) {
                        ct8Var.b(ki6.M0(2131745643, null), new l44(m44Var, (byte) 5), false);
                    } else {
                        ct8Var.b(ki6.M0(2131743325, null), new l44(m44Var, (byte) 6), false);
                    }
                    m44Var.a(false);
                    return;
                }
                return;
            }
            vbb vbbVar = (vbb) view;
            vbbVar.getClass();
            int i10 = sparseIntArray.get(i3);
            if (i3 == this.c) {
                vbbVar.b(ki6.M0(2131750758, null), 2131232111, ki6.M0(2131754895, null), 0, 0);
                return;
            } else if (i3 == this.f) {
                vbbVar.a(0, ki6.M0(2131745925, null));
                return;
            } else if (i10 >= strArr.length) {
                try {
                    vbbVar.a(0, ((i44) arrayList.get(i10 - strArr.length)).b.title);
                    return;
                } catch (Exception unused) {
                    vbbVar.a(0, "");
                    return;
                }
            } else {
                vbbVar.a(0, strArr[i10]);
                return;
            }
        }
        d54 d54Var = (d54) view;
        d54Var.a = i3;
        d54Var.e = null;
        if (t54Var.h0) {
            i3--;
        }
        if (this.f >= 0) {
            i3--;
        }
        if (this.d >= 0) {
            i3 -= 2;
        }
        int size = t54Var.getRecentEmoji().size();
        if (i3 < size) {
            String str3 = t54Var.getRecentEmoji().get(i3);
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
                String[][] strArr2 = f14.e;
                if (i11 < i6) {
                    String[] strArr3 = strArr2[i11];
                    int length2 = strArr3.length + 1;
                    int i12 = (i3 - size) - 1;
                    if (i12 >= 0 && i3 < size + length2) {
                        str = strArr3[i12];
                        String str4 = (String) nz3.j.get(str);
                        if (str4 != null) {
                            String b = t54.b(str, str4);
                            str2 = str;
                            str = b;
                        }
                    } else {
                        size += length2;
                        i11++;
                        i6 = 8;
                    }
                } else {
                    str = null;
                    break;
                }
            }
            str2 = str;
            if (str2 == null) {
                boolean p = b6f.h(i4).p();
                int i13 = m34Var.J * 3;
                int i14 = 0;
                while (true) {
                    ArrayList arrayList2 = this.y;
                    if (i14 >= arrayList2.size()) {
                        break;
                    }
                    i44 i44Var4 = (i44) arrayList.get(i14);
                    int intValue = ((Integer) arrayList2.get(i14)).intValue() + 1;
                    if ((i44Var4.f && !i44Var4.g && (i44Var4.e || p)) || i44Var4.h) {
                        min = i44Var4.c.size();
                    } else {
                        min = Math.min(i13, i44Var4.c.size());
                    }
                    int i15 = d54Var.a;
                    if (i15 >= intValue && (i2 = i15 - intValue) < min) {
                        d54Var.e = i44Var4;
                        TLRPC.Document document2 = (TLRPC.Document) i44Var4.c.get(i2);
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
            d54Var.setPadding(nm.M(3.0f), nm.M(3.0f), nm.M(3.0f), nm.M(3.0f));
            d54Var.a(null, z);
            if (d54Var.getSpan() == null || d54Var.getSpan().getDocumentId() != l.longValue()) {
                if (document != null) {
                    d54Var.b(new nn(document, (Paint.FontMetricsInt) null), t54Var.c);
                } else {
                    d54Var.b(new nn(l.longValue(), (Paint.FontMetricsInt) null), t54Var.c);
                }
            }
        } else {
            d54Var.setPadding(0, 0, 0, 0);
            d54Var.a(nz3.f(str), z);
            d54Var.b(null, t54Var.c);
        }
        d54Var.setTag(str2);
        d54Var.setContentDescription(str);
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        vbb vbbVar;
        t54 t54Var = this.J;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                View view = new View(t54Var.getContext());
                                view.setLayoutParams(new wf9(-1, t54Var.f1));
                                vbbVar = view;
                            } else {
                                Context context = t54Var.getContext();
                                wie wieVar = t54Var.d2;
                                ?? frameLayout = new FrameLayout(context);
                                TextView textView = new TextView(context);
                                frameLayout.a = textView;
                                textView.setTextSize(1, 13.0f);
                                cke.X(textView, aje.X5, wieVar);
                                int M = nm.M(11.0f);
                                int i2 = aje.Ff;
                                ShapeDrawable Z = aje.Z(M, ro2.p(aje.u0(i2, wieVar), 99));
                                yje g = cke.g(i2, 99);
                                textView.setBackground(Z);
                                cke.j(textView, Z, g, null, wieVar);
                                textView.setTypeface(nm.o());
                                textView.setPadding(nm.M(6.0f), nm.M(1.66f), nm.M(6.0f), nm.M(2.0f));
                                frameLayout.addView(textView, nqh.e(-2, -2, 17));
                                vbbVar = frameLayout;
                            }
                        } else {
                            vbbVar = new m44(t54Var, t54Var.getContext());
                        }
                    } else {
                        Context context2 = t54Var.getContext();
                        r54 r54Var = new r54(t54Var, true);
                        t54Var.a0 = r54Var;
                        ov ovVar = new ov(t54Var, context2, r54Var);
                        ovVar.setPadding(nm.M(8.0f), nm.M(4.0f), nm.M(8.0f), 0);
                        ovVar.setClipToPadding(false);
                        ovVar.i(new tj3((byte) 1));
                        ovVar.setOnItemClickListener(new t(this, (byte) 25));
                        vbbVar = ovVar;
                    }
                } else {
                    vbbVar = new j44(t54Var, t54Var.getContext());
                }
            } else {
                vbb vbbVar2 = new vbb(t54Var.getContext(), true, false, t54Var.d2, t54Var.l2);
                vbbVar2.setOnIconClickListener(new th3(this, (byte) 9));
                vbbVar = vbbVar2;
            }
        } else {
            vbbVar = new d54(t54Var.getContext());
        }
        return new kg9(vbbVar);
    }
}
