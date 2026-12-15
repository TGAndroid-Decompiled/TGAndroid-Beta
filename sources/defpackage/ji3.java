package defpackage;

import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import j$.util.Comparator$CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class ji3 {
    public final ki3 a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public HashMap f;
    public CharSequence g;

    public ji3(ki3 ki3Var) {
        this.a = ki3Var;
    }

    public final void a(int i, bb7 bb7Var, TLRPC.Chat chat) {
        int i2;
        int i3;
        int i4;
        ArrayList arrayList;
        long j;
        boolean z;
        int i5;
        boolean z2;
        if (bb7Var != null && chat != null) {
            i2 = bb7Var.f1();
        } else {
            i2 = 0;
        }
        if (this.b != i2 || this.e) {
            this.f = null;
            this.c = 0;
            this.d = false;
            this.e = false;
            this.b = i2;
            TextPaint textPaint = eyb.C0[0];
            if (chat != null) {
                ArrayList l = mj7.s1(i).j4.l(chat.id);
                if (l != null && !l.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList(l);
                    Collections.sort(arrayList2, Comparator$CC.comparingInt(new hn((byte) 4)));
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (bb7Var != null && !bf2.p0(chat)) {
                        j = bb7.c2(i, bb7Var.k, true, false);
                        i4 = 1;
                        arrayList = arrayList2;
                        TLRPC.TL_forumTopic f = mj7.s1(i).j4.f(chat.id, j);
                        if (f != null) {
                            CharSequence j2 = ps4.j(f, textPaint, null);
                            spannableStringBuilder.append(j2);
                            if (f.unread_count > 0) {
                                i5 = j2.length();
                            } else {
                                i5 = 0;
                            }
                            this.c = j2.length();
                            if (bb7Var.Q3()) {
                                this.d = false;
                                z2 = false;
                            } else {
                                if (f.unread_count > 0) {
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
                            spannableStringBuilder.setSpan(new ii3(bm.M(3.0f)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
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
                    if (bf2.p0(chat)) {
                        this.f = new HashMap();
                        int i6 = 0;
                        while (i6 < Math.min(4, arrayList.size())) {
                            if (spannableStringBuilder.length() != 0) {
                                spannableStringBuilder.append((CharSequence) "  ");
                            }
                            ArrayList arrayList3 = arrayList;
                            long n = si3.n(((TLRPC.TL_forumTopic) arrayList3.get(i6)).from_id);
                            pd0 pd0Var = new pd0(i, this.a);
                            pd0Var.h = false;
                            pd0Var.c(n);
                            this.f.put(Long.valueOf(n), pd0Var);
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(si3.k(glc.t0, n));
                            valueOf.insert(0, (CharSequence) "  ");
                            valueOf.setSpan(pd0Var, 0, i4, 33);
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
                            if (((TLRPC.TL_forumTopic) arrayList4.get(i7)).id == j) {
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
                                spannableStringBuilder.append(ps4.j((TLRPC.ForumTopic) arrayList4.get(i7), textPaint, null));
                                z3 = false;
                            }
                        }
                    }
                    if (i5 > 0) {
                        Typeface o = bm.o();
                        int i8 = eyb.R8;
                        ?? metricAffectingSpan = new MetricAffectingSpan();
                        metricAffectingSpan.a = o;
                        metricAffectingSpan.c = i8;
                        metricAffectingSpan.b = eyb.v0(null, i8, false);
                        spannableStringBuilder.setSpan(metricAffectingSpan, 0, Math.min(spannableStringBuilder.length(), i5 + 2), 0);
                    }
                    this.g = spannableStringBuilder;
                } else if (!mj7.s1(i).j4.e(chat.id)) {
                    mj7.s1(i).j4.n(0, chat.id, true);
                    this.g = ii6.M0(2131748497, null);
                    this.e = true;
                } else {
                    if (bf2.p0(chat)) {
                        i3 = 2131747836;
                    } else {
                        i3 = 2131747783;
                    }
                    this.g = ii6.M0(i3, null);
                }
            }
        }
    }
}
