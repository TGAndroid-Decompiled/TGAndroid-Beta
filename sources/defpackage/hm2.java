package defpackage;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public abstract class hm2 {
    public static int c;
    public static final tt8 a = new tt8(new p32((byte) 15), new p32((byte) 16));
    public static final LinkedHashMap b = new LinkedHashMap(8, 0.75f, true);
    public static final Object d = new Object();
    public static final ArrayList e = new ArrayList();

    public static void a(Spannable spannable, int i, int i2, v66 v66Var) {
        Object[] spans;
        am2[] am2VarArr;
        Object[] spans2;
        fm2[] fm2VarArr;
        if (i != i2) {
            boolean z = spannable instanceof bm2;
            if (z) {
                int i3 = bm2.b;
                spans = ((bm2) spannable).c(i, i2, am2.class);
            } else {
                spans = spannable.getSpans(i, i2, am2.class);
            }
            for (am2 am2Var : (am2[]) spans) {
                d(spannable, i, i2, am2Var);
                spannable.removeSpan(am2Var);
            }
            if (z) {
                int i4 = bm2.b;
                spans2 = ((bm2) spannable).c(i, i2, fm2.class);
            } else {
                spans2 = spannable.getSpans(i, i2, fm2.class);
            }
            for (fm2 fm2Var : (fm2[]) spans2) {
                d(spannable, i, i2, fm2Var);
                spannable.removeSpan(fm2Var);
            }
            if (v66Var != null) {
                int[] b2 = v66Var.b();
                for (int i5 = 0; i5 < b2.length; i5 += 3) {
                    int i6 = b2[i5] + i;
                    int i7 = b2[i5 + 1] + i;
                    int i8 = b2[i5 + 2];
                    if (i6 >= i && i7 <= i2 && i6 < i7) {
                        int i9 = i8 & 255;
                        if (i9 != 0) {
                            spannable.setSpan(new am2(i9), i6, i7, 33);
                        }
                        if ((i8 & 768) != 0) {
                            spannable.setSpan(new fm2(i8), i6, i7, 33);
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
        String b2 = tt8.b(str);
        if (!b2.isEmpty() && charSequence.length() != 0) {
            String charSequence2 = charSequence.toString();
            zl2 zl2Var = new zl2(b2, charSequence2);
            if (!(charSequence instanceof Spanned) && charSequence2.length() <= 65536) {
                z = true;
            } else {
                z = false;
            }
            LinkedHashMap linkedHashMap = b;
            synchronized (linkedHashMap) {
                if (z) {
                    SpannableString spannableString = (SpannableString) linkedHashMap.get(zl2Var);
                    if (spannableString != null) {
                        return spannableString;
                    }
                }
                bm2 bm2Var = new bm2(charSequence);
                if (z) {
                    linkedHashMap.put(zl2Var, bm2Var);
                    c += charSequence2.length();
                    while (true) {
                        LinkedHashMap linkedHashMap2 = b;
                        if (linkedHashMap2.size() <= 8 && c <= 65536) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) linkedHashMap2.entrySet().iterator().next();
                        c -= ((zl2) entry.getKey()).b.length();
                        linkedHashMap2.remove(entry.getKey());
                    }
                }
                c(bm2Var, 0, bm2Var.length(), b2);
                return bm2Var;
            }
        }
        return new SpannableString(charSequence);
    }

    public static void c(Spannable spannable, final int i, final int i2, String str) {
        gm2 gm2Var;
        st8 st8Var;
        if (spannable == null) {
            return;
        }
        if (i >= 0 && i2 >= i && i2 <= spannable.length()) {
            final dm2 dm2Var = new dm2(spannable.subSequence(i, i2).toString());
            final long j = (i << 32) | (i2 & 4294967295L);
            synchronized (d) {
                ArrayList arrayList = e;
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        gm2Var = (gm2) it.next();
                        Spannable spannable2 = (Spannable) gm2Var.a.get();
                        if (spannable2 == null) {
                            it.remove();
                        } else if (spannable2 == spannable) {
                            break;
                        }
                    } else {
                        gm2Var = new gm2(spannable);
                        arrayList.add(gm2Var);
                        break;
                    }
                }
                dm2 dm2Var2 = (dm2) gm2Var.b.put(Long.valueOf(j), dm2Var);
                if (dm2Var2 != null && (st8Var = dm2Var2.b) != null) {
                    st8Var.a = null;
                }
            }
            final gm2 gm2Var2 = gm2Var;
            st8 d2 = a.d(dm2Var.a, str, new qt8() {
                @Override
                public final void a(et4 et4Var) {
                    boolean z;
                    gm2 gm2Var3 = gm2.this;
                    long j2 = j;
                    dm2 dm2Var3 = dm2Var;
                    int i3 = i;
                    int i4 = i2;
                    synchronized (hm2.d) {
                        Spannable spannable3 = (Spannable) gm2Var3.a.get();
                        if (spannable3 != null && gm2Var3.b.get(Long.valueOf(j2)) == dm2Var3) {
                            if ((spannable3 instanceof bm2) && !((bm2) spannable3).a) {
                                hm2.a(spannable3, i3, i4, (v66) et4Var.b);
                                z = true;
                            } else {
                                z = false;
                            }
                            ul.e3(new xl2(gm2Var3, j2, dm2Var3, i3, i4, z, et4Var));
                        }
                    }
                }
            });
            synchronized (d) {
                if (gm2Var2.b.get(Long.valueOf(j)) == dm2Var) {
                    dm2Var.b = d2;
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
        Object fm2Var;
        Object fm2Var2;
        if (spannable instanceof bm2) {
            bm2 bm2Var = (bm2) spannable;
            int i3 = bm2.b;
            spanStart = bm2Var.b(characterStyle);
            spanEnd = bm2Var.a(characterStyle);
        } else {
            spanStart = spannable.getSpanStart(characterStyle);
            spanEnd = spannable.getSpanEnd(characterStyle);
        }
        if (spanStart >= 0 && spanStart < i) {
            if (characterStyle instanceof am2) {
                fm2Var2 = new am2(((am2) characterStyle).a);
            } else {
                fm2Var2 = new fm2(((fm2) characterStyle).b);
            }
            spannable.setSpan(fm2Var2, spanStart, Math.min(i, spanEnd), 33);
        }
        if (spanEnd > i2) {
            if (characterStyle instanceof am2) {
                fm2Var = new am2(((am2) characterStyle).a);
            } else {
                fm2Var = new fm2(((fm2) characterStyle).b);
            }
            spannable.setSpan(fm2Var, Math.max(i2, spanStart), spanEnd, 33);
        }
    }
}
