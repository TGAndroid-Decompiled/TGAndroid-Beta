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
public final class g44 extends bh9 {
    public int H;
    public int I;
    public final u54 J;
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

    public g44(u54 u54Var) {
        this.J = u54Var;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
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
        u54 u54Var = this.J;
        ArrayList arrayList = u54Var.u1;
        int i2 = this.x.get(i);
        if (i2 >= 0 && i2 < arrayList.size()) {
            j44 j44Var = (j44) arrayList.get(i2);
            if (!j44Var.h) {
                if (i2 + 1 == arrayList.size()) {
                    z = true;
                } else {
                    z = false;
                }
                int intValue = ((Integer) this.y.get(i2)).intValue();
                u54Var.s1.add(Long.valueOf(j44Var.b.id));
                if (!t9f.h(u54Var.g1).p() && !u54Var.Y0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                int i3 = u54Var.U.J * 3;
                if ((j44Var.f && !j44Var.g && (j44Var.e || z2)) || j44Var.h) {
                    min = j44Var.c.size();
                } else {
                    min = Math.min(i3, j44Var.c.size());
                }
                Integer num2 = null;
                if (j44Var.c.size() > i3) {
                    num = Integer.valueOf(intValue + 1 + min);
                } else {
                    num = null;
                }
                j44Var.h = true;
                int size = j44Var.c.size() - min;
                if (size > 0) {
                    num = Integer.valueOf(intValue + 1 + min);
                    num2 = Integer.valueOf(size);
                }
                G(false);
                H();
                if (num != null && num2 != null) {
                    u54Var.u2 = view;
                    u54Var.v2 = num.intValue();
                    u54Var.w2 = num2.intValue() + num.intValue();
                    u54Var.x2 = SystemClock.elapsedRealtime();
                    p(num.intValue(), num2.intValue());
                    g(num.intValue());
                    if (z) {
                        int intValue2 = num.intValue();
                        if (num2.intValue() > i3 / 2) {
                            f = 1.5f;
                        } else {
                            f = 4.0f;
                        }
                        u54Var.post(new f44(this, f, intValue2, (byte) 0));
                    }
                }
            }
        }
    }

    public final void F(boolean z) {
        u54 u54Var = this.J;
        ArrayList arrayList = u54Var.r1;
        if (u54Var.V2) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.n);
        zz6 e0 = zz6.e0(u54Var.g1);
        ArrayList arrayList3 = e0.w0[1];
        arrayList.clear();
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            juc jucVar = (juc) arrayList3.get(i);
            if (!e0.E0(jucVar.set.id, true) || u54Var.t1.contains(Long.valueOf(jucVar.set.id))) {
                arrayList.add(jucVar);
            }
        }
        G(z);
        H();
        s54 s54Var = u54Var.a0;
        if (s54Var != null) {
            s54Var.f();
        }
        p88.a(new t62(this, arrayList2, (byte) 2), false).c(this);
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet b0;
        u54 u54Var = this.J;
        ArrayList arrayList2 = u54Var.r1;
        ArrayList arrayList3 = u54Var.s1;
        int i = u54Var.g1;
        ArrayList arrayList4 = u54Var.u1;
        arrayList4.clear();
        if (u54Var.g2) {
            zz6 e0 = zz6.e0(i);
            if (z || (arrayList = this.h) == null) {
                arrayList = new ArrayList(e0.u0(5));
                this.h = arrayList;
            }
            if (!t9f.h(i).p() && !u54Var.Y0) {
                z2 = false;
            } else {
                z2 = true;
            }
            dxb dxbVar = u54Var.N1;
            if (dxbVar != null && (stickerSet = dxbVar.emojiset) != null && (b0 = e0.b0(stickerSet)) != null) {
                j44 j44Var = new j44();
                j44Var.b = u54Var.N1.emojiset;
                j44Var.c = new ArrayList(b0.documents);
                j44Var.e = true;
                j44Var.f = true;
                j44Var.g = false;
                j44Var.h = true;
                j44Var.i = true;
                arrayList4.add(j44Var);
                TLRPC.StickerSet stickerSet2 = j44Var.b;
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
                    if (tL_messages_stickerSet2 != null && !dc7.i4(tL_messages_stickerSet2)) {
                        j44 j44Var2 = new j44();
                        j44Var2.b = tL_messages_stickerSet2.set;
                        j44Var2.c = new ArrayList(tL_messages_stickerSet2.documents);
                        j44Var2.e = true;
                        j44Var2.f = e0.E0(tL_messages_stickerSet2.set.id, true);
                        j44Var2.g = false;
                        j44Var2.h = true;
                        arrayList4.add(j44Var2);
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayList.get(i4);
                if (z2) {
                    j44 j44Var3 = new j44();
                    TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet3.set;
                    j44Var3.b = stickerSet3;
                    j44Var3.c = tL_messages_stickerSet3.documents;
                    j44Var3.e = false;
                    j44Var3.f = e0.E0(stickerSet3.id, true);
                    j44Var3.g = false;
                    j44Var3.h = true;
                    arrayList4.add(j44Var3);
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    if (tL_messages_stickerSet3 != null && tL_messages_stickerSet3.documents != null) {
                        for (int i5 = 0; i5 < tL_messages_stickerSet3.documents.size(); i5++) {
                            boolean A3 = dc7.A3(tL_messages_stickerSet3.documents.get(i5));
                            ArrayList<TLRPC.Document> arrayList7 = tL_messages_stickerSet3.documents;
                            if (A3) {
                                arrayList5.add(arrayList7.get(i5));
                            } else {
                                arrayList6.add(arrayList7.get(i5));
                            }
                        }
                    }
                    if (arrayList5.size() > 0) {
                        j44 j44Var4 = new j44();
                        j44Var4.b = tL_messages_stickerSet3.set;
                        j44Var4.c = new ArrayList(arrayList5);
                        j44Var4.e = true;
                        j44Var4.f = e0.E0(tL_messages_stickerSet3.set.id, true);
                        j44Var4.g = false;
                        j44Var4.h = true;
                        arrayList4.add(j44Var4);
                    }
                    if (arrayList6.size() > 0) {
                        j44 j44Var5 = new j44();
                        j44Var5.b = tL_messages_stickerSet3.set;
                        j44Var5.c = new ArrayList(arrayList6);
                        j44Var5.e = false;
                        j44Var5.f = e0.E0(tL_messages_stickerSet3.set.id, true);
                        j44Var5.g = false;
                        j44Var5.h = arrayList3.contains(Long.valueOf(j44Var5.b.id));
                        arrayList4.add(j44Var5);
                    }
                }
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                juc jucVar = (juc) arrayList2.get(i6);
                j44 j44Var6 = new j44();
                j44Var6.f = e0.E0(jucVar.set.id, true);
                TLRPC.StickerSet stickerSet4 = jucVar.set;
                j44Var6.b = stickerSet4;
                if (jucVar instanceof luc) {
                    j44Var6.c = ((luc) jucVar).documents;
                } else if (jucVar instanceof nuc) {
                    TLRPC.TL_messages_stickerSet n0 = e0.n0(zz6.c0(stickerSet4), Integer.valueOf(jucVar.set.hash), true, false, null);
                    if (n0 != null) {
                        j44Var6.c = n0.documents;
                    } else {
                        j44Var6.d = zz6.c0(jucVar.set);
                    }
                } else {
                    j44Var6.c = jucVar.covers;
                }
                ArrayList arrayList8 = j44Var6.c;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < j44Var6.c.size()) {
                            if (!dc7.A3((TLRPC.Document) j44Var6.c.get(i7))) {
                                z3 = true;
                                break;
                            }
                            i7++;
                        } else {
                            z3 = false;
                            break;
                        }
                    }
                    j44Var6.e = !z3;
                    j44Var6.h = arrayList3.contains(Long.valueOf(j44Var6.b.id));
                    j44Var6.g = true;
                    arrayList4.add(j44Var6);
                }
            }
            b44 b44Var = u54Var.M;
            if (b44Var != null) {
                b44Var.p(u54Var.getEmojipacks());
            }
        }
    }

    public final void H() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g44.H():void");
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
                char[] cArr = g14.a;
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
    public final void t(ci9 ci9Var, int i) {
        String str;
        String str2;
        Long l;
        TLRPC.Document document;
        int min;
        int i2;
        Long valueOf;
        j44 j44Var;
        int i3 = i;
        u54 u54Var = this.J;
        String[] strArr = u54Var.e1;
        n34 n34Var = u54Var.U;
        int i4 = u54Var.g1;
        ArrayList arrayList = u54Var.u1;
        int i5 = ci9Var.f;
        View view = ci9Var.a;
        int i6 = 8;
        boolean z = true;
        j44 j44Var2 = null;
        if (i5 != 0) {
            SparseIntArray sparseIntArray = this.r;
            if (i5 != 1) {
                if (i5 != 5) {
                    if (i5 == 6) {
                        l44 l44Var = (l44) view;
                        int i7 = this.x.get(i3);
                        int i8 = n34Var.J * 3;
                        if (i7 >= 0 && i7 < arrayList.size()) {
                            j44Var2 = (j44) arrayList.get(i7);
                        }
                        if (j44Var2 != null) {
                            l44Var.a.setText("+" + ((j44Var2.c.size() - i8) + 1));
                            return;
                        }
                        return;
                    }
                    return;
                }
                n44 n44Var = (n44) view;
                int length = sparseIntArray.get(i3) - strArr.length;
                j44 j44Var3 = (j44) arrayList.get(length);
                int i9 = length - 1;
                if (i9 >= 0) {
                    j44Var = (j44) arrayList.get(i9);
                } else {
                    j44Var = null;
                }
                if (j44Var3 == null || !j44Var3.g || (j44Var != null && !j44Var.e && j44Var.f && !t9f.h(i4).p())) {
                    z = false;
                }
                if (j44Var3 != null && j44Var3.d != null) {
                    zz6.e0(i4).o0(j44Var3.d, false);
                    j44Var3.d = null;
                }
                uu8 uu8Var = n44Var.r;
                if (j44Var3 != null) {
                    n44Var.x = j44Var3;
                    n44Var.y = z;
                    n44Var.d.l(j44Var3.b.title, false);
                    TextView textView = n44Var.e;
                    if (j44Var3.i) {
                        i6 = 0;
                    }
                    textView.setVisibility(i6);
                    if (j44Var3.f && !j44Var3.b.official) {
                        uu8Var.b(fj6.M0(2131745610, null), new m44(n44Var, (byte) 5), false);
                    } else {
                        uu8Var.b(fj6.M0(2131743291, null), new m44(n44Var, (byte) 6), false);
                    }
                    n44Var.a(false);
                    return;
                }
                return;
            }
            odb odbVar = (odb) view;
            odbVar.getClass();
            int i10 = sparseIntArray.get(i3);
            if (i3 == this.c) {
                odbVar.b(fj6.M0(2131750758, null), 2131232111, fj6.M0(2131754895, null), 0, 0);
                return;
            } else if (i3 == this.f) {
                odbVar.a(0, fj6.M0(2131745892, null));
                return;
            } else if (i10 >= strArr.length) {
                try {
                    odbVar.a(0, ((j44) arrayList.get(i10 - strArr.length)).b.title);
                    return;
                } catch (Exception unused) {
                    odbVar.a(0, "");
                    return;
                }
            } else {
                odbVar.a(0, strArr[i10]);
                return;
            }
        }
        e54 e54Var = (e54) view;
        e54Var.a = i3;
        e54Var.e = null;
        if (u54Var.h0) {
            i3--;
        }
        if (this.f >= 0) {
            i3--;
        }
        if (this.d >= 0) {
            i3 -= 2;
        }
        int size = u54Var.getRecentEmoji().size();
        if (i3 < size) {
            String str3 = u54Var.getRecentEmoji().get(i3);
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
                String[][] strArr2 = g14.e;
                if (i11 < i6) {
                    String[] strArr3 = strArr2[i11];
                    int length2 = strArr3.length + 1;
                    int i12 = (i3 - size) - 1;
                    if (i12 >= 0 && i3 < size + length2) {
                        str = strArr3[i12];
                        String str4 = (String) oz3.j.get(str);
                        if (str4 != null) {
                            String b = u54.b(str, str4);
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
                boolean p = t9f.h(i4).p();
                int i13 = n34Var.J * 3;
                int i14 = 0;
                while (true) {
                    ArrayList arrayList2 = this.y;
                    if (i14 >= arrayList2.size()) {
                        break;
                    }
                    j44 j44Var4 = (j44) arrayList.get(i14);
                    int intValue = ((Integer) arrayList2.get(i14)).intValue() + 1;
                    if ((j44Var4.f && !j44Var4.g && (j44Var4.e || p)) || j44Var4.h) {
                        min = j44Var4.c.size();
                    } else {
                        min = Math.min(i13, j44Var4.c.size());
                    }
                    int i15 = e54Var.a;
                    if (i15 >= intValue && (i2 = i15 - intValue) < min) {
                        e54Var.e = j44Var4;
                        TLRPC.Document document2 = (TLRPC.Document) j44Var4.c.get(i2);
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
            e54Var.setPadding(nm.M(3.0f), nm.M(3.0f), nm.M(3.0f), nm.M(3.0f));
            e54Var.a(null, z);
            if (e54Var.getSpan() == null || e54Var.getSpan().getDocumentId() != l.longValue()) {
                if (document != null) {
                    e54Var.b(new nn(document, (Paint.FontMetricsInt) null), u54Var.c);
                } else {
                    e54Var.b(new nn(l.longValue(), (Paint.FontMetricsInt) null), u54Var.c);
                }
            }
        } else {
            e54Var.setPadding(0, 0, 0, 0);
            e54Var.a(oz3.f(str), z);
            e54Var.b(null, u54Var.c);
        }
        e54Var.setTag(str2);
        e54Var.setContentDescription(str);
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        odb odbVar;
        u54 u54Var = this.J;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                View view = new View(u54Var.getContext());
                                view.setLayoutParams(new oh9(-1, u54Var.f1));
                                odbVar = view;
                            } else {
                                Context context = u54Var.getContext();
                                ule uleVar = u54Var.d2;
                                ?? frameLayout = new FrameLayout(context);
                                TextView textView = new TextView(context);
                                frameLayout.a = textView;
                                textView.setTextSize(1, 13.0f);
                                ane.X(textView, yle.X5, uleVar);
                                int M = nm.M(11.0f);
                                int i2 = yle.Ff;
                                ShapeDrawable Z = yle.Z(M, so2.p(yle.u0(i2, uleVar), 99));
                                wme g = ane.g(i2, 99);
                                textView.setBackground(Z);
                                ane.j(textView, Z, g, null, uleVar);
                                textView.setTypeface(nm.o());
                                textView.setPadding(nm.M(6.0f), nm.M(1.66f), nm.M(6.0f), nm.M(2.0f));
                                frameLayout.addView(textView, euh.e(-2, -2, 17));
                                odbVar = frameLayout;
                            }
                        } else {
                            odbVar = new n44(u54Var, u54Var.getContext());
                        }
                    } else {
                        Context context2 = u54Var.getContext();
                        s54 s54Var = new s54(u54Var, true);
                        u54Var.a0 = s54Var;
                        ov ovVar = new ov(u54Var, context2, s54Var);
                        ovVar.setPadding(nm.M(8.0f), nm.M(4.0f), nm.M(8.0f), 0);
                        ovVar.setClipToPadding(false);
                        ovVar.i(new uj3((byte) 1));
                        ovVar.setOnItemClickListener(new t(this, (byte) 25));
                        odbVar = ovVar;
                    }
                } else {
                    odbVar = new k44(u54Var, u54Var.getContext());
                }
            } else {
                odb odbVar2 = new odb(u54Var.getContext(), true, false, u54Var.d2, u54Var.l2);
                odbVar2.setOnIconClickListener(new uh3(this, (byte) 9));
                odbVar = odbVar2;
            }
        } else {
            odbVar = new e54(u54Var.getContext());
        }
        return new ci9(odbVar);
    }
}
