package defpackage;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public abstract class lm2 {
    public static int c;
    public static final qu8 a = new qu8(new p32((byte) 15), new p32((byte) 16));
    public static final LinkedHashMap b = new LinkedHashMap(8, 0.75f, true);
    public static final Object d = new Object();
    public static final ArrayList e = new ArrayList();

    public static void a(Spannable spannable, int i, int i2, a86 a86Var) {
        Object[] spans;
        em2[] em2VarArr;
        Object[] spans2;
        jm2[] jm2VarArr;
        if (i != i2) {
            boolean z = spannable instanceof fm2;
            if (z) {
                int i3 = fm2.b;
                spans = ((fm2) spannable).c(i, i2, em2.class);
            } else {
                spans = spannable.getSpans(i, i2, em2.class);
            }
            for (em2 em2Var : (em2[]) spans) {
                d(spannable, i, i2, em2Var);
                spannable.removeSpan(em2Var);
            }
            if (z) {
                int i4 = fm2.b;
                spans2 = ((fm2) spannable).c(i, i2, jm2.class);
            } else {
                spans2 = spannable.getSpans(i, i2, jm2.class);
            }
            for (jm2 jm2Var : (jm2[]) spans2) {
                d(spannable, i, i2, jm2Var);
                spannable.removeSpan(jm2Var);
            }
            if (a86Var != null) {
                int[] b2 = a86Var.b();
                for (int i5 = 0; i5 < b2.length; i5 += 3) {
                    int i6 = b2[i5] + i;
                    int i7 = b2[i5 + 1] + i;
                    int i8 = b2[i5 + 2];
                    if (i6 >= i && i7 <= i2 && i6 < i7) {
                        int i9 = i8 & 255;
                        if (i9 != 0) {
                            spannable.setSpan(new em2(i9), i6, i7, 33);
                        }
                        if ((i8 & 768) != 0) {
                            spannable.setSpan(new jm2(i8), i6, i7, 33);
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
        String b2 = qu8.b(str);
        if (!b2.isEmpty() && charSequence.length() != 0) {
            String charSequence2 = charSequence.toString();
            dm2 dm2Var = new dm2(b2, charSequence2);
            if (!(charSequence instanceof Spanned) && charSequence2.length() <= 65536) {
                z = true;
            } else {
                z = false;
            }
            LinkedHashMap linkedHashMap = b;
            synchronized (linkedHashMap) {
                if (z) {
                    SpannableString spannableString = (SpannableString) linkedHashMap.get(dm2Var);
                    if (spannableString != null) {
                        return spannableString;
                    }
                }
                fm2 fm2Var = new fm2(charSequence);
                if (z) {
                    linkedHashMap.put(dm2Var, fm2Var);
                    c += charSequence2.length();
                    while (true) {
                        LinkedHashMap linkedHashMap2 = b;
                        if (linkedHashMap2.size() <= 8 && c <= 65536) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) linkedHashMap2.entrySet().iterator().next();
                        c -= ((dm2) entry.getKey()).b.length();
                        linkedHashMap2.remove(entry.getKey());
                    }
                }
                c(fm2Var, 0, fm2Var.length(), b2);
                return fm2Var;
            }
        }
        return new SpannableString(charSequence);
    }

    public static void c(Spannable spannable, final int i, final int i2, String str) {
        km2 km2Var;
        pu8 pu8Var;
        if (spannable == null) {
            return;
        }
        if (i >= 0 && i2 >= i && i2 <= spannable.length()) {
            final hm2 hm2Var = new hm2(spannable.subSequence(i, i2).toString());
            final long j = (i << 32) | (i2 & 4294967295L);
            synchronized (d) {
                ArrayList arrayList = e;
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        km2Var = (km2) it.next();
                        Spannable spannable2 = (Spannable) km2Var.a.get();
                        if (spannable2 == null) {
                            it.remove();
                        } else if (spannable2 == spannable) {
                            break;
                        }
                    } else {
                        km2Var = new km2(spannable);
                        arrayList.add(km2Var);
                        break;
                    }
                }
                hm2 hm2Var2 = (hm2) km2Var.b.put(Long.valueOf(j), hm2Var);
                if (hm2Var2 != null && (pu8Var = hm2Var2.b) != null) {
                    pu8Var.a = null;
                }
            }
            final km2 km2Var2 = km2Var;
            pu8 d2 = a.d(hm2Var.a, str, new nu8() {
                @Override
                public final void a(it4 it4Var) {
                    boolean z;
                    km2 km2Var3 = km2.this;
                    long j2 = j;
                    hm2 hm2Var3 = hm2Var;
                    int i3 = i;
                    int i4 = i2;
                    synchronized (lm2.d) {
                        Spannable spannable3 = (Spannable) km2Var3.a.get();
                        if (spannable3 != null && km2Var3.b.get(Long.valueOf(j2)) == hm2Var3) {
                            if ((spannable3 instanceof fm2) && !((fm2) spannable3).a) {
                                lm2.a(spannable3, i3, i4, (a86) it4Var.b);
                                z = true;
                            } else {
                                z = false;
                            }
                            am.f3(new bm2(km2Var3, j2, hm2Var3, i3, i4, z, it4Var));
                        }
                    }
                }
            });
            synchronized (d) {
                if (km2Var2.b.get(Long.valueOf(j)) == hm2Var) {
                    hm2Var.b = d2;
                } else {
                    d2.a = null;
                }
            }
            return;
        }
        throw new IndexOutOfBoundsException();
    }

    public static void d(Spannable spannable, int i, int i2, CharacterStyle characterStyle) {
        int spanStart;
        int spanEnd;
        Object jm2Var;
        Object jm2Var2;
        if (spannable instanceof fm2) {
            fm2 fm2Var = (fm2) spannable;
            int i3 = fm2.b;
            spanStart = fm2Var.b(characterStyle);
            spanEnd = fm2Var.a(characterStyle);
        } else {
            spanStart = spannable.getSpanStart(characterStyle);
            spanEnd = spannable.getSpanEnd(characterStyle);
        }
        if (spanStart >= 0 && spanStart < i) {
            if (characterStyle instanceof em2) {
                jm2Var2 = new em2(((em2) characterStyle).a);
            } else {
                jm2Var2 = new jm2(((jm2) characterStyle).b);
            }
            spannable.setSpan(jm2Var2, spanStart, Math.min(i, spanEnd), 33);
        }
        if (spanEnd > i2) {
            if (characterStyle instanceof em2) {
                jm2Var = new em2(((em2) characterStyle).a);
            } else {
                jm2Var = new jm2(((jm2) characterStyle).b);
            }
            spannable.setSpan(jm2Var, Math.max(i2, spanStart), spanEnd, 33);
        }
    }
}
