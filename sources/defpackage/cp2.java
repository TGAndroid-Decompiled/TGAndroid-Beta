package defpackage;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public abstract class cp2 {
    public static int c;
    public static final c49 a = new c49(new b02((byte) 18), new b02((byte) 19));
    public static final LinkedHashMap b = new LinkedHashMap(8, 0.75f, true);
    public static final Object d = new Object();
    public static final ArrayList e = new ArrayList();

    public static void a(Spannable spannable, int i, int i2, of6 of6Var) {
        Object[] spans;
        vo2[] vo2VarArr;
        Object[] spans2;
        ap2[] ap2VarArr;
        if (i != i2) {
            boolean z = spannable instanceof wo2;
            if (z) {
                int i3 = wo2.b;
                spans = ((wo2) spannable).c(i, i2, vo2.class);
            } else {
                spans = spannable.getSpans(i, i2, vo2.class);
            }
            for (vo2 vo2Var : (vo2[]) spans) {
                d(spannable, i, i2, vo2Var);
                spannable.removeSpan(vo2Var);
            }
            if (z) {
                int i4 = wo2.b;
                spans2 = ((wo2) spannable).c(i, i2, ap2.class);
            } else {
                spans2 = spannable.getSpans(i, i2, ap2.class);
            }
            for (ap2 ap2Var : (ap2[]) spans2) {
                d(spannable, i, i2, ap2Var);
                spannable.removeSpan(ap2Var);
            }
            if (of6Var != null) {
                int[] b2 = of6Var.b();
                for (int i5 = 0; i5 < b2.length; i5 += 3) {
                    int i6 = b2[i5] + i;
                    int i7 = b2[i5 + 1] + i;
                    int i8 = b2[i5 + 2];
                    if (i6 >= i && i7 <= i2 && i6 < i7) {
                        int i9 = i8 & 255;
                        if (i9 != 0) {
                            spannable.setSpan(new vo2(i9), i6, i7, 33);
                        }
                        if ((i8 & 768) != 0) {
                            spannable.setSpan(new ap2(i8), i6, i7, 33);
                        }
                    }
                }
            }
        }
    }

    public static SpannableString b(CharSequence charSequence, String str) {
        boolean z;
        if (charSequence == null) {
            charSequence = "";
        }
        String b2 = c49.b(str);
        if (!b2.isEmpty() && charSequence.length() != 0) {
            String charSequence2 = charSequence.toString();
            uo2 uo2Var = new uo2(b2, charSequence2);
            if (!(charSequence instanceof Spanned) && charSequence2.length() <= 65536) {
                z = true;
            } else {
                z = false;
            }
            LinkedHashMap linkedHashMap = b;
            synchronized (linkedHashMap) {
                if (z) {
                    SpannableString spannableString = (SpannableString) linkedHashMap.get(uo2Var);
                    if (spannableString != null) {
                        return spannableString;
                    }
                }
                wo2 wo2Var = new wo2(charSequence);
                if (z) {
                    linkedHashMap.put(uo2Var, wo2Var);
                    c += charSequence2.length();
                    while (true) {
                        LinkedHashMap linkedHashMap2 = b;
                        if (linkedHashMap2.size() <= 8 && c <= 65536) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) linkedHashMap2.entrySet().iterator().next();
                        c -= ((uo2) entry.getKey()).b.length();
                        linkedHashMap2.remove(entry.getKey());
                    }
                }
                c(wo2Var, 0, wo2Var.length(), b2);
                return wo2Var;
            }
        }
        return new SpannableString(charSequence);
    }

    public static void c(Spannable spannable, final int i, final int i2, String str) {
        bp2 bp2Var;
        b49 b49Var;
        if (spannable == null) {
            return;
        }
        if (i >= 0 && i2 >= i && i2 <= spannable.length()) {
            final yo2 yo2Var = new yo2(spannable.subSequence(i, i2).toString());
            final long j = (i << 32) | (i2 & 4294967295L);
            synchronized (d) {
                ArrayList arrayList = e;
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        bp2Var = (bp2) it.next();
                        Spannable spannable2 = (Spannable) bp2Var.a.get();
                        if (spannable2 == null) {
                            it.remove();
                        } else if (spannable2 == spannable) {
                            break;
                        }
                    } else {
                        bp2Var = new bp2(spannable);
                        arrayList.add(bp2Var);
                        break;
                    }
                }
                yo2 yo2Var2 = (yo2) bp2Var.b.put(Long.valueOf(j), yo2Var);
                if (yo2Var2 != null && (b49Var = yo2Var2.b) != null) {
                    b49Var.a = null;
                }
            }
            final bp2 bp2Var2 = bp2Var;
            b49 e2 = a.e(yo2Var.a, str, new z39() {
                @Override
                public final void g(ct4 ct4Var) {
                    boolean z;
                    bp2 bp2Var3 = bp2.this;
                    long j2 = j;
                    yo2 yo2Var3 = yo2Var;
                    int i3 = i;
                    int i4 = i2;
                    synchronized (cp2.d) {
                        Spannable spannable3 = (Spannable) bp2Var3.a.get();
                        if (spannable3 != null && bp2Var3.b.get(Long.valueOf(j2)) == yo2Var3) {
                            if ((spannable3 instanceof wo2) && !((wo2) spannable3).a) {
                                cp2.a(spannable3, i3, i4, (of6) ct4Var.b);
                                z = true;
                            } else {
                                z = false;
                            }
                            cn.g3(new e37(bp2Var3, j2, yo2Var3, i3, i4, z, ct4Var));
                        }
                    }
                }
            });
            synchronized (d) {
                if (bp2Var2.b.get(Long.valueOf(j)) == yo2Var) {
                    yo2Var.b = e2;
                } else {
                    e2.a = null;
                }
            }
            return;
        }
        throw new IndexOutOfBoundsException();
    }

    public static void d(Spannable spannable, int i, int i2, CharacterStyle characterStyle) {
        int spanStart;
        int spanEnd;
        Object ap2Var;
        Object ap2Var2;
        if (spannable instanceof wo2) {
            wo2 wo2Var = (wo2) spannable;
            int i3 = wo2.b;
            spanStart = wo2Var.b(characterStyle);
            spanEnd = wo2Var.a(characterStyle);
        } else {
            spanStart = spannable.getSpanStart(characterStyle);
            spanEnd = spannable.getSpanEnd(characterStyle);
        }
        if (spanStart >= 0 && spanStart < i) {
            if (characterStyle instanceof vo2) {
                ap2Var2 = new vo2(((vo2) characterStyle).a);
            } else {
                ap2Var2 = new ap2(((ap2) characterStyle).b);
            }
            spannable.setSpan(ap2Var2, spanStart, Math.min(i, spanEnd), 33);
        }
        if (spanEnd > i2) {
            if (characterStyle instanceof vo2) {
                ap2Var = new vo2(((vo2) characterStyle).a);
            } else {
                ap2Var = new ap2(((ap2) characterStyle).b);
            }
            spannable.setSpan(ap2Var, Math.max(i2, spanStart), spanEnd, 33);
        }
    }
}
