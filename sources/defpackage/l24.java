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
public final class l24 extends qb9 {
    public int H;
    public int I;
    public final w34 J;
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

    public l24(w34 w34Var) {
        this.J = w34Var;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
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
        w34 w34Var = this.J;
        ArrayList arrayList = w34Var.u1;
        int i2 = this.x.get(i);
        if (i2 >= 0 && i2 < arrayList.size()) {
            o24 o24Var = (o24) arrayList.get(i2);
            if (!o24Var.h) {
                if (i2 + 1 == arrayList.size()) {
                    z = true;
                } else {
                    z = false;
                }
                int intValue = ((Integer) this.y.get(i2)).intValue();
                w34Var.s1.add(Long.valueOf(o24Var.b.id));
                if (!zhf.h(w34Var.g1).p() && !w34Var.Y0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                int i3 = w34Var.U.J * 3;
                if ((o24Var.f && !o24Var.g && (o24Var.e || z2)) || o24Var.h) {
                    min = o24Var.c.size();
                } else {
                    min = Math.min(i3, o24Var.c.size());
                }
                Integer num2 = null;
                if (o24Var.c.size() > i3) {
                    num = Integer.valueOf(intValue + 1 + min);
                } else {
                    num = null;
                }
                o24Var.h = true;
                int size = o24Var.c.size() - min;
                if (size > 0) {
                    num = Integer.valueOf(intValue + 1 + min);
                    num2 = Integer.valueOf(size);
                }
                G(false);
                H();
                if (num != null && num2 != null) {
                    w34Var.u2 = view;
                    w34Var.v2 = num.intValue();
                    w34Var.w2 = num2.intValue() + num.intValue();
                    w34Var.x2 = SystemClock.elapsedRealtime();
                    p(num.intValue(), num2.intValue());
                    g(num.intValue());
                    if (z) {
                        int intValue2 = num.intValue();
                        if (num2.intValue() > i3 / 2) {
                            f = 1.5f;
                        } else {
                            f = 4.0f;
                        }
                        w34Var.post(new k24(this, f, intValue2, (byte) 0));
                    }
                }
            }
        }
    }

    public final void F(boolean z) {
        w34 w34Var = this.J;
        ArrayList arrayList = w34Var.r1;
        if (w34Var.V2) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.n);
        cw6 e0 = cw6.e0(w34Var.g1);
        ArrayList arrayList3 = e0.w0[1];
        arrayList.clear();
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            szc szcVar = (szc) arrayList3.get(i);
            if (!e0.E0(szcVar.set.id, true) || w34Var.t1.contains(Long.valueOf(szcVar.set.id))) {
                arrayList.add(szcVar);
            }
        }
        G(z);
        H();
        u34 u34Var = w34Var.a0;
        if (u34Var != null) {
            u34Var.f();
        }
        f48.a(new p52(this, arrayList2, (byte) 2), false).c(this);
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        rzc rzcVar;
        dpd b0;
        w34 w34Var = this.J;
        ArrayList arrayList2 = w34Var.r1;
        ArrayList arrayList3 = w34Var.s1;
        int i = w34Var.g1;
        ArrayList arrayList4 = w34Var.u1;
        arrayList4.clear();
        if (w34Var.g2) {
            cw6 e0 = cw6.e0(i);
            if (z || (arrayList = this.h) == null) {
                arrayList = new ArrayList(e0.u0(5));
                this.h = arrayList;
            }
            if (!zhf.h(i).p() && !w34Var.Y0) {
                z2 = false;
            } else {
                z2 = true;
            }
            lqb lqbVar = w34Var.N1;
            if (lqbVar != null && (rzcVar = lqbVar.emojiset) != null && (b0 = e0.b0(rzcVar)) != null) {
                o24 o24Var = new o24();
                o24Var.b = w34Var.N1.emojiset;
                o24Var.c = new ArrayList(b0.documents);
                o24Var.e = true;
                o24Var.f = true;
                o24Var.g = false;
                o24Var.h = true;
                o24Var.i = true;
                arrayList4.add(o24Var);
                rzc rzcVar2 = o24Var.b;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    dpd dpdVar = (dpd) arrayList.get(i2);
                    if (dpdVar != null && dpdVar.set.id == rzcVar2.id) {
                        arrayList.remove(i2);
                        break;
                    }
                    i2++;
                }
            }
            if (!z2) {
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    dpd dpdVar2 = (dpd) arrayList.get(i3);
                    if (dpdVar2 != null && !z77.i4(dpdVar2)) {
                        o24 o24Var2 = new o24();
                        o24Var2.b = dpdVar2.set;
                        o24Var2.c = new ArrayList(dpdVar2.documents);
                        o24Var2.e = true;
                        o24Var2.f = e0.E0(dpdVar2.set.id, true);
                        o24Var2.g = false;
                        o24Var2.h = true;
                        arrayList4.add(o24Var2);
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                dpd dpdVar3 = (dpd) arrayList.get(i4);
                if (z2) {
                    o24 o24Var3 = new o24();
                    rzc rzcVar3 = dpdVar3.set;
                    o24Var3.b = rzcVar3;
                    o24Var3.c = dpdVar3.documents;
                    o24Var3.e = false;
                    o24Var3.f = e0.E0(rzcVar3.id, true);
                    o24Var3.g = false;
                    o24Var3.h = true;
                    arrayList4.add(o24Var3);
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    if (dpdVar3 != null && dpdVar3.documents != null) {
                        for (int i5 = 0; i5 < dpdVar3.documents.size(); i5++) {
                            boolean A3 = z77.A3(dpdVar3.documents.get(i5));
                            ArrayList<TLRPC.Document> arrayList7 = dpdVar3.documents;
                            if (A3) {
                                arrayList5.add(arrayList7.get(i5));
                            } else {
                                arrayList6.add(arrayList7.get(i5));
                            }
                        }
                    }
                    if (arrayList5.size() > 0) {
                        o24 o24Var4 = new o24();
                        o24Var4.b = dpdVar3.set;
                        o24Var4.c = new ArrayList(arrayList5);
                        o24Var4.e = true;
                        o24Var4.f = e0.E0(dpdVar3.set.id, true);
                        o24Var4.g = false;
                        o24Var4.h = true;
                        arrayList4.add(o24Var4);
                    }
                    if (arrayList6.size() > 0) {
                        o24 o24Var5 = new o24();
                        o24Var5.b = dpdVar3.set;
                        o24Var5.c = new ArrayList(arrayList6);
                        o24Var5.e = false;
                        o24Var5.f = e0.E0(dpdVar3.set.id, true);
                        o24Var5.g = false;
                        o24Var5.h = arrayList3.contains(Long.valueOf(o24Var5.b.id));
                        arrayList4.add(o24Var5);
                    }
                }
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                szc szcVar = (szc) arrayList2.get(i6);
                o24 o24Var6 = new o24();
                o24Var6.f = e0.E0(szcVar.set.id, true);
                rzc rzcVar4 = szcVar.set;
                o24Var6.b = rzcVar4;
                if (szcVar instanceof uzc) {
                    o24Var6.c = ((uzc) szcVar).documents;
                } else if (szcVar instanceof xzc) {
                    dpd n0 = e0.n0(cw6.c0(rzcVar4), Integer.valueOf(szcVar.set.hash), true, false, null);
                    if (n0 != null) {
                        o24Var6.c = n0.documents;
                    } else {
                        o24Var6.d = cw6.c0(szcVar.set);
                    }
                } else {
                    o24Var6.c = szcVar.covers;
                }
                ArrayList arrayList8 = o24Var6.c;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < o24Var6.c.size()) {
                            if (!z77.A3((TLRPC.Document) o24Var6.c.get(i7))) {
                                z3 = true;
                                break;
                            }
                            i7++;
                        } else {
                            z3 = false;
                            break;
                        }
                    }
                    o24Var6.e = !z3;
                    o24Var6.h = arrayList3.contains(Long.valueOf(o24Var6.b.id));
                    o24Var6.g = true;
                    arrayList4.add(o24Var6);
                }
            }
            ry3 ry3Var = w34Var.M;
            if (ry3Var != null) {
                ry3Var.p(w34Var.getEmojipacks());
            }
        }
    }

    public final void H() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l24.H():void");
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
                char[] cArr = pz3.a;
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
    public final void t(rc9 rc9Var, int i) {
        String str;
        String str2;
        Long l;
        TLRPC.Document document;
        int min;
        int i2;
        Long valueOf;
        o24 o24Var;
        int i3 = i;
        w34 w34Var = this.J;
        String[] strArr = w34Var.e1;
        t14 t14Var = w34Var.U;
        int i4 = w34Var.g1;
        ArrayList arrayList = w34Var.u1;
        int i5 = rc9Var.f;
        View view = rc9Var.a;
        int i6 = 8;
        boolean z = true;
        o24 o24Var2 = null;
        if (i5 != 0) {
            SparseIntArray sparseIntArray = this.r;
            if (i5 != 1) {
                if (i5 != 5) {
                    if (i5 == 6) {
                        q24 q24Var = (q24) view;
                        int i7 = this.x.get(i3);
                        int i8 = t14Var.J * 3;
                        if (i7 >= 0 && i7 < arrayList.size()) {
                            o24Var2 = (o24) arrayList.get(i7);
                        }
                        if (o24Var2 != null) {
                            q24Var.a.setText("+" + ((o24Var2.c.size() - i8) + 1));
                            return;
                        }
                        return;
                    }
                    return;
                }
                s24 s24Var = (s24) view;
                int length = sparseIntArray.get(i3) - strArr.length;
                o24 o24Var3 = (o24) arrayList.get(length);
                int i9 = length - 1;
                if (i9 >= 0) {
                    o24Var = (o24) arrayList.get(i9);
                } else {
                    o24Var = null;
                }
                if (o24Var3 == null || !o24Var3.g || (o24Var != null && !o24Var.e && o24Var.f && !zhf.h(i4).p())) {
                    z = false;
                }
                if (o24Var3 != null && o24Var3.d != null) {
                    cw6.e0(i4).o0(o24Var3.d, false);
                    o24Var3.d = null;
                }
                xp8 xp8Var = s24Var.r;
                if (o24Var3 != null) {
                    s24Var.x = o24Var3;
                    s24Var.y = z;
                    s24Var.d.l(o24Var3.b.title, false);
                    TextView textView = s24Var.e;
                    if (o24Var3.i) {
                        i6 = 0;
                    }
                    textView.setVisibility(i6);
                    if (o24Var3.f && !o24Var3.b.official) {
                        xp8Var.b(rf6.M0(2131745610, null), new r24(s24Var, (byte) 5), false);
                    } else {
                        xp8Var.b(rf6.M0(2131743289, null), new r24(s24Var, (byte) 6), false);
                    }
                    s24Var.a(false);
                    return;
                }
                return;
            }
            n6b n6bVar = (n6b) view;
            n6bVar.getClass();
            int i10 = sparseIntArray.get(i3);
            if (i3 == this.c) {
                n6bVar.b(rf6.M0(2131750758, null), 2131232111, rf6.M0(2131754895, null), 0, 0);
                return;
            } else if (i3 == this.f) {
                n6bVar.a(0, rf6.M0(2131745892, null));
                return;
            } else if (i10 >= strArr.length) {
                try {
                    n6bVar.a(0, ((o24) arrayList.get(i10 - strArr.length)).b.title);
                    return;
                } catch (Exception unused) {
                    n6bVar.a(0, "");
                    return;
                }
            } else {
                n6bVar.a(0, strArr[i10]);
                return;
            }
        }
        h34 h34Var = (h34) view;
        h34Var.a = i3;
        h34Var.e = null;
        if (w34Var.h0) {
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
                String[][] strArr2 = pz3.e;
                if (i11 < i6) {
                    String[] strArr3 = strArr2[i11];
                    int length2 = strArr3.length + 1;
                    int i12 = (i3 - size) - 1;
                    if (i12 >= 0 && i3 < size + length2) {
                        str = strArr3[i12];
                        String str4 = (String) wx3.j.get(str);
                        if (str4 != null) {
                            String a = w34.a(str, str4);
                            str2 = str;
                            str = a;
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
                boolean p = zhf.h(i4).p();
                int i13 = t14Var.J * 3;
                int i14 = 0;
                while (true) {
                    ArrayList arrayList2 = this.y;
                    if (i14 >= arrayList2.size()) {
                        break;
                    }
                    o24 o24Var4 = (o24) arrayList.get(i14);
                    int intValue = ((Integer) arrayList2.get(i14)).intValue() + 1;
                    if ((o24Var4.f && !o24Var4.g && (o24Var4.e || p)) || o24Var4.h) {
                        min = o24Var4.c.size();
                    } else {
                        min = Math.min(i13, o24Var4.c.size());
                    }
                    int i15 = h34Var.a;
                    if (i15 >= intValue && (i2 = i15 - intValue) < min) {
                        h34Var.e = o24Var4;
                        TLRPC.Document document2 = (TLRPC.Document) o24Var4.c.get(i2);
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
            h34Var.setPadding(pm.M(3.0f), pm.M(3.0f), pm.M(3.0f), pm.M(3.0f));
            h34Var.a(null, z);
            if (h34Var.getSpan() == null || h34Var.getSpan().getDocumentId() != l.longValue()) {
                if (document != null) {
                    h34Var.b(new pn(document, (Paint.FontMetricsInt) null), w34Var.c);
                } else {
                    h34Var.b(new pn(l.longValue(), (Paint.FontMetricsInt) null), w34Var.c);
                }
            }
        } else {
            h34Var.setPadding(0, 0, 0, 0);
            h34Var.a(wx3.f(str), z);
            h34Var.b(null, w34Var.c);
        }
        h34Var.setTag(str2);
        h34Var.setContentDescription(str);
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        n6b n6bVar;
        w34 w34Var = this.J;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                View view = new View(w34Var.getContext());
                                view.setLayoutParams(new dc9(-1, w34Var.f1));
                                n6bVar = view;
                            } else {
                                Context context = w34Var.getContext();
                                wue wueVar = w34Var.d2;
                                ?? frameLayout = new FrameLayout(context);
                                TextView textView = new TextView(context);
                                frameLayout.a = textView;
                                textView.setTextSize(1, 13.0f);
                                bwe.X(textView, ave.X5, wueVar);
                                int M = pm.M(11.0f);
                                int i2 = ave.Ff;
                                ShapeDrawable Z = ave.Z(M, en2.p(ave.u0(i2, wueVar), 99));
                                xve g = bwe.g(i2, 99);
                                textView.setBackground(Z);
                                bwe.j(textView, Z, g, null, wueVar);
                                textView.setTypeface(pm.o());
                                textView.setPadding(pm.M(6.0f), pm.M(1.66f), pm.M(6.0f), pm.M(2.0f));
                                frameLayout.addView(textView, g2i.e(-2, -2, 17));
                                n6bVar = frameLayout;
                            }
                        } else {
                            n6bVar = new s24(w34Var, w34Var.getContext());
                        }
                    } else {
                        Context context2 = w34Var.getContext();
                        u34 u34Var = new u34(w34Var, true);
                        w34Var.a0 = u34Var;
                        pv pvVar = new pv(w34Var, context2, u34Var);
                        pvVar.setPadding(pm.M(8.0f), pm.M(4.0f), pm.M(8.0f), 0);
                        pvVar.setClipToPadding(false);
                        pvVar.i(new di3((byte) 1));
                        pvVar.setOnItemClickListener(new t(this, (byte) 25));
                        n6bVar = pvVar;
                    }
                } else {
                    n6bVar = new p24(w34Var, w34Var.getContext());
                }
            } else {
                n6b n6bVar2 = new n6b(w34Var.getContext(), true, false, w34Var.d2, w34Var.l2);
                n6bVar2.setOnIconClickListener(new dg3(this, (byte) 9));
                n6bVar = n6bVar2;
            }
        } else {
            n6bVar = new h34(w34Var.getContext());
        }
        return new rc9(n6bVar);
    }
}
