package defpackage;

import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import j$.util.Comparator$CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
public final class gh3 {
    public final hh3 a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public HashMap f;
    public CharSequence g;

    public gh3(hh3 hh3Var) {
        this.a = hh3Var;
    }

    public final void a(int i, z77 z77Var, iqb iqbVar) {
        int i2;
        int i3;
        int i4;
        ArrayList arrayList;
        long j;
        boolean z;
        int i5;
        boolean z2;
        if (z77Var != null && iqbVar != null) {
            i2 = z77Var.j1();
        } else {
            i2 = 0;
        }
        if (this.b != i2 || this.e) {
            this.f = null;
            this.c = 0;
            this.d = false;
            this.e = false;
            this.b = i2;
            TextPaint textPaint = ave.C0[0];
            if (iqbVar != null) {
                ArrayList m = gg7.w1(i).m4.m(iqbVar.id);
                if (m != null && !m.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList(m);
                    Collections.sort(arrayList2, Comparator$CC.comparingInt(new vn((byte) 4)));
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (z77Var != null && !gd2.p0(iqbVar)) {
                        j = z77.j2(i, z77Var.k, true, false);
                        i4 = 1;
                        arrayList = arrayList2;
                        fyb g = gg7.w1(i).m4.g(iqbVar.id, j);
                        if (g != null) {
                            CharSequence j2 = xq4.j(g, textPaint, null);
                            spannableStringBuilder.append(j2);
                            if (g.unread_count > 0) {
                                i5 = j2.length();
                            } else {
                                i5 = 0;
                            }
                            this.c = j2.length();
                            if (z77Var.c4()) {
                                this.d = false;
                                z2 = false;
                            } else {
                                if (g.unread_count > 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                this.d = z2;
                            }
                        } else {
                            this.d = false;
                            z2 = false;
                            i5 = 0;
                        }
                        if (z2) {
                            spannableStringBuilder.append((CharSequence) " ");
                            spannableStringBuilder.setSpan(new fh3(pm.M(3.0f)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        i4 = 1;
                        arrayList = arrayList2;
                        j = 0;
                        z = false;
                        i5 = 0;
                    }
                    if (gd2.p0(iqbVar)) {
                        this.f = new HashMap();
                        int i6 = 0;
                        while (i6 < Math.min(4, arrayList.size())) {
                            if (spannableStringBuilder.length() != 0) {
                                spannableStringBuilder.append((CharSequence) "  ");
                            }
                            ArrayList arrayList3 = arrayList;
                            long n = nth.n(((fyb) arrayList3.get(i6)).from_id);
                            ae0 ae0Var = new ae0(i, this.a);
                            ae0Var.h = false;
                            ae0Var.c(n);
                            this.f.put(Long.valueOf(n), ae0Var);
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(nth.k(zhf.w0, n));
                            valueOf.insert(0, (CharSequence) "  ");
                            valueOf.setSpan(ae0Var, 0, i4, 33);
                            spannableStringBuilder.append((CharSequence) valueOf);
                            i6++;
                            arrayList = arrayList3;
                            i4 = 1;
                        }
                    } else {
                        ArrayList arrayList4 = arrayList;
                        boolean z3 = true;
                        for (int i7 = 0; i7 < Math.min(4, arrayList4.size()); i7++) {
                            TextPaint textPaint2 = textPaint;
                            if (((fyb) arrayList4.get(i7)).id == j) {
                                textPaint = textPaint2;
                            } else {
                                if (spannableStringBuilder.length() != 0) {
                                    if (z3 && z) {
                                        spannableStringBuilder.append((CharSequence) " ");
                                    } else {
                                        spannableStringBuilder.append((CharSequence) ", ");
                                    }
                                }
                                textPaint = textPaint2;
                                spannableStringBuilder.append(xq4.j((fyb) arrayList4.get(i7), textPaint, null));
                                z3 = false;
                            }
                        }
                    }
                    if (i5 > 0) {
                        Typeface o = pm.o();
                        int i8 = ave.R8;
                        ?? metricAffectingSpan = new MetricAffectingSpan();
                        metricAffectingSpan.a = o;
                        metricAffectingSpan.c = i8;
                        metricAffectingSpan.b = ave.v0(null, i8, false);
                        spannableStringBuilder.setSpan(metricAffectingSpan, 0, Math.min(spannableStringBuilder.length(), i5 + 2), 0);
                    }
                    this.g = spannableStringBuilder;
                } else if (!gg7.w1(i).m4.f(iqbVar.id)) {
                    gg7.w1(i).m4.o(0, iqbVar.id, true);
                    this.g = rf6.M0(2131748415, null);
                    this.e = true;
                } else {
                    if (gd2.p0(iqbVar)) {
                        i3 = 2131747726;
                    } else {
                        i3 = 2131747673;
                    }
                    this.g = rf6.M0(i3, null);
                }
            }
        }
    }
}
