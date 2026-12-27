package defpackage;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public abstract class uo2 {
    public static int c;
    public static final x39 a = new x39(new uz1((byte) 18), new uz1((byte) 19));
    public static final LinkedHashMap b = new LinkedHashMap(8, 0.75f, true);
    public static final Object d = new Object();
    public static final ArrayList e = new ArrayList();

    public static void a(Spannable spannable, int i, int i2, gf6 gf6Var) {
        Object[] spans;
        no2[] no2VarArr;
        Object[] spans2;
        so2[] so2VarArr;
        if (i != i2) {
            boolean z = spannable instanceof oo2;
            if (z) {
                int i3 = oo2.b;
                spans = ((oo2) spannable).c(i, i2, no2.class);
            } else {
                spans = spannable.getSpans(i, i2, no2.class);
            }
            for (no2 no2Var : (no2[]) spans) {
                d(spannable, i, i2, no2Var);
                spannable.removeSpan(no2Var);
            }
            if (z) {
                int i4 = oo2.b;
                spans2 = ((oo2) spannable).c(i, i2, so2.class);
            } else {
                spans2 = spannable.getSpans(i, i2, so2.class);
            }
            for (so2 so2Var : (so2[]) spans2) {
                d(spannable, i, i2, so2Var);
                spannable.removeSpan(so2Var);
            }
            if (gf6Var != null) {
                int[] b2 = gf6Var.b();
                for (int i5 = 0; i5 < b2.length; i5 += 3) {
                    int i6 = b2[i5] + i;
                    int i7 = b2[i5 + 1] + i;
                    int i8 = b2[i5 + 2];
                    if (i6 >= i && i7 <= i2 && i6 < i7) {
                        int i9 = i8 & 255;
                        if (i9 != 0) {
                            spannable.setSpan(new no2(i9), i6, i7, 33);
                        }
                        if ((i8 & 768) != 0) {
                            spannable.setSpan(new so2(i8), i6, i7, 33);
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
        String b2 = x39.b(str);
        if (!b2.isEmpty() && charSequence.length() != 0) {
            String charSequence2 = charSequence.toString();
            mo2 mo2Var = new mo2(b2, charSequence2);
            if (!(charSequence instanceof Spanned) && charSequence2.length() <= 65536) {
                z = true;
            } else {
                z = false;
            }
            LinkedHashMap linkedHashMap = b;
            synchronized (linkedHashMap) {
                if (z) {
                    SpannableString spannableString = (SpannableString) linkedHashMap.get(mo2Var);
                    if (spannableString != null) {
                        return spannableString;
                    }
                }
                oo2 oo2Var = new oo2(charSequence);
                if (z) {
                    linkedHashMap.put(mo2Var, oo2Var);
                    c += charSequence2.length();
                    while (true) {
                        LinkedHashMap linkedHashMap2 = b;
                        if (linkedHashMap2.size() <= 8 && c <= 65536) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) linkedHashMap2.entrySet().iterator().next();
                        c -= ((mo2) entry.getKey()).b.length();
                        linkedHashMap2.remove(entry.getKey());
                    }
                }
                c(oo2Var, 0, oo2Var.length(), b2);
                return oo2Var;
            }
        }
        return new SpannableString(charSequence);
    }

    public static void c(Spannable spannable, final int i, final int i2, String str) {
        to2 to2Var;
        w39 w39Var;
        if (spannable == null) {
            return;
        }
        if (i >= 0 && i2 >= i && i2 <= spannable.length()) {
            final qo2 qo2Var = new qo2(spannable.subSequence(i, i2).toString());
            final long j = (i << 32) | (i2 & 4294967295L);
            synchronized (d) {
                ArrayList arrayList = e;
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        to2Var = (to2) it.next();
                        Spannable spannable2 = (Spannable) to2Var.a.get();
                        if (spannable2 == null) {
                            it.remove();
                        } else if (spannable2 == spannable) {
                            break;
                        }
                    } else {
                        to2Var = new to2(spannable);
                        arrayList.add(to2Var);
                        break;
                    }
                }
                qo2 qo2Var2 = (qo2) to2Var.b.put(Long.valueOf(j), qo2Var);
                if (qo2Var2 != null && (w39Var = qo2Var2.b) != null) {
                    w39Var.a = null;
                }
            }
            final to2 to2Var2 = to2Var;
            w39 e2 = a.e(qo2Var.a, str, new u39() {
                @Override
                public final void i(us4 us4Var) {
                    boolean z;
                    to2 to2Var3 = to2.this;
                    long j2 = j;
                    qo2 qo2Var3 = qo2Var;
                    int i3 = i;
                    int i4 = i2;
                    synchronized (uo2.d) {
                        Spannable spannable3 = (Spannable) to2Var3.a.get();
                        if (spannable3 != null && to2Var3.b.get(Long.valueOf(j2)) == qo2Var3) {
                            if ((spannable3 instanceof oo2) && !((oo2) spannable3).a) {
                                uo2.a(spannable3, i3, i4, (gf6) us4Var.b);
                                z = true;
                            } else {
                                z = false;
                            }
                            an.h3(new x27(to2Var3, j2, qo2Var3, i3, i4, z, us4Var));
                        }
                    }
                }
            });
            synchronized (d) {
                if (to2Var2.b.get(Long.valueOf(j)) == qo2Var) {
                    qo2Var.b = e2;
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
        Object so2Var;
        Object so2Var2;
        if (spannable instanceof oo2) {
            oo2 oo2Var = (oo2) spannable;
            int i3 = oo2.b;
            spanStart = oo2Var.b(characterStyle);
            spanEnd = oo2Var.a(characterStyle);
        } else {
            spanStart = spannable.getSpanStart(characterStyle);
            spanEnd = spannable.getSpanEnd(characterStyle);
        }
        if (spanStart >= 0 && spanStart < i) {
            if (characterStyle instanceof no2) {
                so2Var2 = new no2(((no2) characterStyle).a);
            } else {
                so2Var2 = new so2(((so2) characterStyle).b);
            }
            spannable.setSpan(so2Var2, spanStart, Math.min(i, spanEnd), 33);
        }
        if (spanEnd > i2) {
            if (characterStyle instanceof no2) {
                so2Var = new no2(((no2) characterStyle).a);
            } else {
                so2Var = new so2(((so2) characterStyle).b);
            }
            spannable.setSpan(so2Var, Math.max(i2, spanStart), spanEnd, 33);
        }
    }
}
