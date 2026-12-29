package defpackage;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public abstract class gm2 {
    public static int c;
    public static final ex8 a = new ex8(new ay1((byte) 18), new ay1((byte) 19));
    public static final LinkedHashMap b = new LinkedHashMap(8, 0.75f, true);
    public static final Object d = new Object();
    public static final ArrayList e = new ArrayList();

    public static void a(Spannable spannable, int i, int i2, i96 i96Var) {
        Object[] spans;
        zl2[] zl2VarArr;
        Object[] spans2;
        em2[] em2VarArr;
        if (i != i2) {
            boolean z = spannable instanceof am2;
            if (z) {
                int i3 = am2.b;
                spans = ((am2) spannable).c(i, i2, zl2.class);
            } else {
                spans = spannable.getSpans(i, i2, zl2.class);
            }
            for (zl2 zl2Var : (zl2[]) spans) {
                d(spannable, i, i2, zl2Var);
                spannable.removeSpan(zl2Var);
            }
            if (z) {
                int i4 = am2.b;
                spans2 = ((am2) spannable).c(i, i2, em2.class);
            } else {
                spans2 = spannable.getSpans(i, i2, em2.class);
            }
            for (em2 em2Var : (em2[]) spans2) {
                d(spannable, i, i2, em2Var);
                spannable.removeSpan(em2Var);
            }
            if (i96Var != null) {
                int[] b2 = i96Var.b();
                for (int i5 = 0; i5 < b2.length; i5 += 3) {
                    int i6 = b2[i5] + i;
                    int i7 = b2[i5 + 1] + i;
                    int i8 = b2[i5 + 2];
                    if (i6 >= i && i7 <= i2 && i6 < i7) {
                        int i9 = i8 & 255;
                        if (i9 != 0) {
                            spannable.setSpan(new zl2(i9), i6, i7, 33);
                        }
                        if ((i8 & 768) != 0) {
                            spannable.setSpan(new em2(i8), i6, i7, 33);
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
        String b2 = ex8.b(str);
        if (!b2.isEmpty() && charSequence.length() != 0) {
            String charSequence2 = charSequence.toString();
            yl2 yl2Var = new yl2(b2, charSequence2);
            if (!(charSequence instanceof Spanned) && charSequence2.length() <= 65536) {
                z = true;
            } else {
                z = false;
            }
            LinkedHashMap linkedHashMap = b;
            synchronized (linkedHashMap) {
                if (z) {
                    SpannableString spannableString = (SpannableString) linkedHashMap.get(yl2Var);
                    if (spannableString != null) {
                        return spannableString;
                    }
                }
                am2 am2Var = new am2(charSequence);
                if (z) {
                    linkedHashMap.put(yl2Var, am2Var);
                    c += charSequence2.length();
                    while (true) {
                        LinkedHashMap linkedHashMap2 = b;
                        if (linkedHashMap2.size() <= 8 && c <= 65536) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) linkedHashMap2.entrySet().iterator().next();
                        c -= ((yl2) entry.getKey()).b.length();
                        linkedHashMap2.remove(entry.getKey());
                    }
                }
                c(am2Var, 0, am2Var.length(), b2);
                return am2Var;
            }
        }
        return new SpannableString(charSequence);
    }

    public static void c(Spannable spannable, final int i, final int i2, String str) {
        fm2 fm2Var;
        dx8 dx8Var;
        if (spannable == null) {
            return;
        }
        if (i >= 0 && i2 >= i && i2 <= spannable.length()) {
            final cm2 cm2Var = new cm2(spannable.subSequence(i, i2).toString());
            final long j = (i << 32) | (i2 & 4294967295L);
            synchronized (d) {
                ArrayList arrayList = e;
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        fm2Var = (fm2) it.next();
                        Spannable spannable2 = (Spannable) fm2Var.a.get();
                        if (spannable2 == null) {
                            it.remove();
                        } else if (spannable2 == spannable) {
                            break;
                        }
                    } else {
                        fm2Var = new fm2(spannable);
                        arrayList.add(fm2Var);
                        break;
                    }
                }
                cm2 cm2Var2 = (cm2) fm2Var.b.put(Long.valueOf(j), cm2Var);
                if (cm2Var2 != null && (dx8Var = cm2Var2.b) != null) {
                    dx8Var.a = null;
                }
            }
            final fm2 fm2Var2 = fm2Var;
            dx8 e2 = a.e(cm2Var.a, str, new bx8() {
                @Override
                public final void c(ey3 ey3Var) {
                    boolean z;
                    fm2 fm2Var3 = fm2.this;
                    long j2 = j;
                    cm2 cm2Var3 = cm2Var;
                    int i3 = i;
                    int i4 = i2;
                    synchronized (gm2.d) {
                        Spannable spannable3 = (Spannable) fm2Var3.a.get();
                        if (spannable3 != null && fm2Var3.b.get(Long.valueOf(j2)) == cm2Var3) {
                            if ((spannable3 instanceof am2) && !((am2) spannable3).a) {
                                gm2.a(spannable3, i3, i4, (i96) ey3Var.b);
                                z = true;
                            } else {
                                z = false;
                            }
                            nm.h3(new hx6(fm2Var3, j2, cm2Var3, i3, i4, z, ey3Var));
                        }
                    }
                }
            });
            synchronized (d) {
                if (fm2Var2.b.get(Long.valueOf(j)) == cm2Var) {
                    cm2Var.b = e2;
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
        Object em2Var;
        Object em2Var2;
        if (spannable instanceof am2) {
            am2 am2Var = (am2) spannable;
            int i3 = am2.b;
            spanStart = am2Var.b(characterStyle);
            spanEnd = am2Var.a(characterStyle);
        } else {
            spanStart = spannable.getSpanStart(characterStyle);
            spanEnd = spannable.getSpanEnd(characterStyle);
        }
        if (spanStart >= 0 && spanStart < i) {
            if (characterStyle instanceof zl2) {
                em2Var2 = new zl2(((zl2) characterStyle).a);
            } else {
                em2Var2 = new em2(((em2) characterStyle).b);
            }
            spannable.setSpan(em2Var2, spanStart, Math.min(i, spanEnd), 33);
        }
        if (spanEnd > i2) {
            if (characterStyle instanceof zl2) {
                em2Var = new zl2(((zl2) characterStyle).a);
            } else {
                em2Var = new em2(((em2) characterStyle).b);
            }
            spannable.setSpan(em2Var, Math.max(i2, spanStart), spanEnd, 33);
        }
    }
}
