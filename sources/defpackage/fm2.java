package defpackage;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public abstract class fm2 {
    public static int c;
    public static final kv8 a = new kv8(new zx1((byte) 18), new zx1((byte) 19));
    public static final LinkedHashMap b = new LinkedHashMap(8, 0.75f, true);
    public static final Object d = new Object();
    public static final ArrayList e = new ArrayList();

    public static void a(Spannable spannable, int i, int i2, e96 e96Var) {
        Object[] spans;
        yl2[] yl2VarArr;
        Object[] spans2;
        dm2[] dm2VarArr;
        if (i != i2) {
            boolean z = spannable instanceof zl2;
            if (z) {
                int i3 = zl2.b;
                spans = ((zl2) spannable).c(i, i2, yl2.class);
            } else {
                spans = spannable.getSpans(i, i2, yl2.class);
            }
            for (yl2 yl2Var : (yl2[]) spans) {
                d(spannable, i, i2, yl2Var);
                spannable.removeSpan(yl2Var);
            }
            if (z) {
                int i4 = zl2.b;
                spans2 = ((zl2) spannable).c(i, i2, dm2.class);
            } else {
                spans2 = spannable.getSpans(i, i2, dm2.class);
            }
            for (dm2 dm2Var : (dm2[]) spans2) {
                d(spannable, i, i2, dm2Var);
                spannable.removeSpan(dm2Var);
            }
            if (e96Var != null) {
                int[] b2 = e96Var.b();
                for (int i5 = 0; i5 < b2.length; i5 += 3) {
                    int i6 = b2[i5] + i;
                    int i7 = b2[i5 + 1] + i;
                    int i8 = b2[i5 + 2];
                    if (i6 >= i && i7 <= i2 && i6 < i7) {
                        int i9 = i8 & 255;
                        if (i9 != 0) {
                            spannable.setSpan(new yl2(i9), i6, i7, 33);
                        }
                        if ((i8 & 768) != 0) {
                            spannable.setSpan(new dm2(i8), i6, i7, 33);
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
        String b2 = kv8.b(str);
        if (!b2.isEmpty() && charSequence.length() != 0) {
            String charSequence2 = charSequence.toString();
            xl2 xl2Var = new xl2(b2, charSequence2);
            if (!(charSequence instanceof Spanned) && charSequence2.length() <= 65536) {
                z = true;
            } else {
                z = false;
            }
            LinkedHashMap linkedHashMap = b;
            synchronized (linkedHashMap) {
                if (z) {
                    SpannableString spannableString = (SpannableString) linkedHashMap.get(xl2Var);
                    if (spannableString != null) {
                        return spannableString;
                    }
                }
                zl2 zl2Var = new zl2(charSequence);
                if (z) {
                    linkedHashMap.put(xl2Var, zl2Var);
                    c += charSequence2.length();
                    while (true) {
                        LinkedHashMap linkedHashMap2 = b;
                        if (linkedHashMap2.size() <= 8 && c <= 65536) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) linkedHashMap2.entrySet().iterator().next();
                        c -= ((xl2) entry.getKey()).b.length();
                        linkedHashMap2.remove(entry.getKey());
                    }
                }
                c(zl2Var, 0, zl2Var.length(), b2);
                return zl2Var;
            }
        }
        return new SpannableString(charSequence);
    }

    public static void c(Spannable spannable, final int i, final int i2, String str) {
        em2 em2Var;
        jv8 jv8Var;
        if (spannable == null) {
            return;
        }
        if (i >= 0 && i2 >= i && i2 <= spannable.length()) {
            final bm2 bm2Var = new bm2(spannable.subSequence(i, i2).toString());
            final long j = (i << 32) | (i2 & 4294967295L);
            synchronized (d) {
                ArrayList arrayList = e;
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        em2Var = (em2) it.next();
                        Spannable spannable2 = (Spannable) em2Var.a.get();
                        if (spannable2 == null) {
                            it.remove();
                        } else if (spannable2 == spannable) {
                            break;
                        }
                    } else {
                        em2Var = new em2(spannable);
                        arrayList.add(em2Var);
                        break;
                    }
                }
                bm2 bm2Var2 = (bm2) em2Var.b.put(Long.valueOf(j), bm2Var);
                if (bm2Var2 != null && (jv8Var = bm2Var2.b) != null) {
                    jv8Var.a = null;
                }
            }
            final em2 em2Var2 = em2Var;
            jv8 e2 = a.e(bm2Var.a, str, new hv8() {
                @Override
                public final void c(dy3 dy3Var) {
                    boolean z;
                    em2 em2Var3 = em2.this;
                    long j2 = j;
                    bm2 bm2Var3 = bm2Var;
                    int i3 = i;
                    int i4 = i2;
                    synchronized (fm2.d) {
                        Spannable spannable3 = (Spannable) em2Var3.a.get();
                        if (spannable3 != null && em2Var3.b.get(Long.valueOf(j2)) == bm2Var3) {
                            if ((spannable3 instanceof zl2) && !((zl2) spannable3).a) {
                                fm2.a(spannable3, i3, i4, (e96) dy3Var.b);
                                z = true;
                            } else {
                                z = false;
                            }
                            nm.h3(new bw6(em2Var3, j2, bm2Var3, i3, i4, z, dy3Var));
                        }
                    }
                }
            });
            synchronized (d) {
                if (em2Var2.b.get(Long.valueOf(j)) == bm2Var) {
                    bm2Var.b = e2;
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
        Object dm2Var;
        Object dm2Var2;
        if (spannable instanceof zl2) {
            zl2 zl2Var = (zl2) spannable;
            int i3 = zl2.b;
            spanStart = zl2Var.b(characterStyle);
            spanEnd = zl2Var.a(characterStyle);
        } else {
            spanStart = spannable.getSpanStart(characterStyle);
            spanEnd = spannable.getSpanEnd(characterStyle);
        }
        if (spanStart >= 0 && spanStart < i) {
            if (characterStyle instanceof yl2) {
                dm2Var2 = new yl2(((yl2) characterStyle).a);
            } else {
                dm2Var2 = new dm2(((dm2) characterStyle).b);
            }
            spannable.setSpan(dm2Var2, spanStart, Math.min(i, spanEnd), 33);
        }
        if (spanEnd > i2) {
            if (characterStyle instanceof yl2) {
                dm2Var = new yl2(((yl2) characterStyle).a);
            } else {
                dm2Var = new dm2(((dm2) characterStyle).b);
            }
            spannable.setSpan(dm2Var, Math.max(i2, spanStart), spanEnd, 33);
        }
    }
}
