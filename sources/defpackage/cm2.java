package defpackage;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public abstract class cm2 {
    public static int c;
    public static final ds8 a = new ds8(new k32((byte) 15), new k32((byte) 16));
    public static final LinkedHashMap b = new LinkedHashMap(8, 0.75f, true);
    public static final Object d = new Object();
    public static final ArrayList e = new ArrayList();

    public static void a(Spannable spannable, int i, int i2, g66 g66Var) {
        Object[] spans;
        vl2[] vl2VarArr;
        Object[] spans2;
        am2[] am2VarArr;
        if (i != i2) {
            boolean z = spannable instanceof wl2;
            if (z) {
                int i3 = wl2.b;
                spans = ((wl2) spannable).c(i, i2, vl2.class);
            } else {
                spans = spannable.getSpans(i, i2, vl2.class);
            }
            for (vl2 vl2Var : (vl2[]) spans) {
                d(spannable, i, i2, vl2Var);
                spannable.removeSpan(vl2Var);
            }
            if (z) {
                int i4 = wl2.b;
                spans2 = ((wl2) spannable).c(i, i2, am2.class);
            } else {
                spans2 = spannable.getSpans(i, i2, am2.class);
            }
            for (am2 am2Var : (am2[]) spans2) {
                d(spannable, i, i2, am2Var);
                spannable.removeSpan(am2Var);
            }
            if (g66Var != null) {
                int[] b2 = g66Var.b();
                for (int i5 = 0; i5 < b2.length; i5 += 3) {
                    int i6 = b2[i5] + i;
                    int i7 = b2[i5 + 1] + i;
                    int i8 = b2[i5 + 2];
                    if (i6 >= i && i7 <= i2 && i6 < i7) {
                        int i9 = i8 & 255;
                        if (i9 != 0) {
                            spannable.setSpan(new vl2(i9), i6, i7, 33);
                        }
                        if ((i8 & 768) != 0) {
                            spannable.setSpan(new am2(i8), i6, i7, 33);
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
        String b2 = ds8.b(str);
        if (!b2.isEmpty() && charSequence.length() != 0) {
            String charSequence2 = charSequence.toString();
            ul2 ul2Var = new ul2(b2, charSequence2);
            if (!(charSequence instanceof Spanned) && charSequence2.length() <= 65536) {
                z = true;
            } else {
                z = false;
            }
            LinkedHashMap linkedHashMap = b;
            synchronized (linkedHashMap) {
                if (z) {
                    SpannableString spannableString = (SpannableString) linkedHashMap.get(ul2Var);
                    if (spannableString != null) {
                        return spannableString;
                    }
                }
                wl2 wl2Var = new wl2(charSequence);
                if (z) {
                    linkedHashMap.put(ul2Var, wl2Var);
                    c += charSequence2.length();
                    while (true) {
                        LinkedHashMap linkedHashMap2 = b;
                        if (linkedHashMap2.size() <= 8 && c <= 65536) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) linkedHashMap2.entrySet().iterator().next();
                        c -= ((ul2) entry.getKey()).b.length();
                        linkedHashMap2.remove(entry.getKey());
                    }
                }
                c(wl2Var, 0, wl2Var.length(), b2);
                return wl2Var;
            }
        }
        return new SpannableString(charSequence);
    }

    public static void c(Spannable spannable, final int i, final int i2, String str) {
        bm2 bm2Var;
        cs8 cs8Var;
        if (spannable == null) {
            return;
        }
        if (i >= 0 && i2 >= i && i2 <= spannable.length()) {
            final yl2 yl2Var = new yl2(spannable.subSequence(i, i2).toString());
            final long j = (i << 32) | (i2 & 4294967295L);
            synchronized (d) {
                ArrayList arrayList = e;
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        bm2Var = (bm2) it.next();
                        Spannable spannable2 = (Spannable) bm2Var.a.get();
                        if (spannable2 == null) {
                            it.remove();
                        } else if (spannable2 == spannable) {
                            break;
                        }
                    } else {
                        bm2Var = new bm2(spannable);
                        arrayList.add(bm2Var);
                        break;
                    }
                }
                yl2 yl2Var2 = (yl2) bm2Var.b.put(Long.valueOf(j), yl2Var);
                if (yl2Var2 != null && (cs8Var = yl2Var2.b) != null) {
                    cs8Var.a = null;
                }
            }
            final bm2 bm2Var2 = bm2Var;
            cs8 d2 = a.d(yl2Var.a, str, new as8() {
                @Override
                public final void a(tp4 tp4Var) {
                    boolean z;
                    bm2 bm2Var3 = bm2.this;
                    long j2 = j;
                    yl2 yl2Var3 = yl2Var;
                    int i3 = i;
                    int i4 = i2;
                    synchronized (cm2.d) {
                        Spannable spannable3 = (Spannable) bm2Var3.a.get();
                        if (spannable3 != null && bm2Var3.b.get(Long.valueOf(j2)) == yl2Var3) {
                            if ((spannable3 instanceof wl2) && !((wl2) spannable3).a) {
                                cm2.a(spannable3, i3, i4, (g66) tp4Var.b);
                                z = true;
                            } else {
                                z = false;
                            }
                            ol.d3(new sl2(bm2Var3, j2, yl2Var3, i3, i4, z, tp4Var));
                        }
                    }
                }
            });
            synchronized (d) {
                if (bm2Var2.b.get(Long.valueOf(j)) == yl2Var) {
                    yl2Var.b = d2;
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
        Object am2Var;
        Object am2Var2;
        if (spannable instanceof wl2) {
            wl2 wl2Var = (wl2) spannable;
            int i3 = wl2.b;
            spanStart = wl2Var.b(characterStyle);
            spanEnd = wl2Var.a(characterStyle);
        } else {
            spanStart = spannable.getSpanStart(characterStyle);
            spanEnd = spannable.getSpanEnd(characterStyle);
        }
        if (spanStart >= 0 && spanStart < i) {
            if (characterStyle instanceof vl2) {
                am2Var2 = new vl2(((vl2) characterStyle).a);
            } else {
                am2Var2 = new am2(((am2) characterStyle).b);
            }
            spannable.setSpan(am2Var2, spanStart, Math.min(i, spanEnd), 33);
        }
        if (spanEnd > i2) {
            if (characterStyle instanceof vl2) {
                am2Var = new vl2(((vl2) characterStyle).a);
            } else {
                am2Var = new am2(((am2) characterStyle).b);
            }
            spannable.setSpan(am2Var, Math.max(i2, spanStart), spanEnd, 33);
        }
    }
}
