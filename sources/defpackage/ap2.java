package defpackage;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public abstract class ap2 {
    public static int c;
    public static final c39 a = new c39(new zz1((byte) 18), new zz1((byte) 19));
    public static final LinkedHashMap b = new LinkedHashMap(8, 0.75f, true);
    public static final Object d = new Object();
    public static final ArrayList e = new ArrayList();

    public static void a(Spannable spannable, int i, int i2, lf6 lf6Var) {
        Object[] spans;
        to2[] to2VarArr;
        Object[] spans2;
        yo2[] yo2VarArr;
        if (i != i2) {
            boolean z = spannable instanceof uo2;
            if (z) {
                int i3 = uo2.b;
                spans = ((uo2) spannable).c(i, i2, to2.class);
            } else {
                spans = spannable.getSpans(i, i2, to2.class);
            }
            for (to2 to2Var : (to2[]) spans) {
                d(spannable, i, i2, to2Var);
                spannable.removeSpan(to2Var);
            }
            if (z) {
                int i4 = uo2.b;
                spans2 = ((uo2) spannable).c(i, i2, yo2.class);
            } else {
                spans2 = spannable.getSpans(i, i2, yo2.class);
            }
            for (yo2 yo2Var : (yo2[]) spans2) {
                d(spannable, i, i2, yo2Var);
                spannable.removeSpan(yo2Var);
            }
            if (lf6Var != null) {
                int[] b2 = lf6Var.b();
                for (int i5 = 0; i5 < b2.length; i5 += 3) {
                    int i6 = b2[i5] + i;
                    int i7 = b2[i5 + 1] + i;
                    int i8 = b2[i5 + 2];
                    if (i6 >= i && i7 <= i2 && i6 < i7) {
                        int i9 = i8 & 255;
                        if (i9 != 0) {
                            spannable.setSpan(new to2(i9), i6, i7, 33);
                        }
                        if ((i8 & 768) != 0) {
                            spannable.setSpan(new yo2(i8), i6, i7, 33);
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
        String b2 = c39.b(str);
        if (!b2.isEmpty() && charSequence.length() != 0) {
            String charSequence2 = charSequence.toString();
            so2 so2Var = new so2(b2, charSequence2);
            if (!(charSequence instanceof Spanned) && charSequence2.length() <= 65536) {
                z = true;
            } else {
                z = false;
            }
            LinkedHashMap linkedHashMap = b;
            synchronized (linkedHashMap) {
                if (z) {
                    SpannableString spannableString = (SpannableString) linkedHashMap.get(so2Var);
                    if (spannableString != null) {
                        return spannableString;
                    }
                }
                uo2 uo2Var = new uo2(charSequence);
                if (z) {
                    linkedHashMap.put(so2Var, uo2Var);
                    c += charSequence2.length();
                    while (true) {
                        LinkedHashMap linkedHashMap2 = b;
                        if (linkedHashMap2.size() <= 8 && c <= 65536) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) linkedHashMap2.entrySet().iterator().next();
                        c -= ((so2) entry.getKey()).b.length();
                        linkedHashMap2.remove(entry.getKey());
                    }
                }
                c(uo2Var, 0, uo2Var.length(), b2);
                return uo2Var;
            }
        }
        return new SpannableString(charSequence);
    }

    public static void c(Spannable spannable, final int i, final int i2, String str) {
        zo2 zo2Var;
        b39 b39Var;
        if (spannable == null) {
            return;
        }
        if (i >= 0 && i2 >= i && i2 <= spannable.length()) {
            final wo2 wo2Var = new wo2(spannable.subSequence(i, i2).toString());
            final long j = (i << 32) | (i2 & 4294967295L);
            synchronized (d) {
                ArrayList arrayList = e;
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        zo2Var = (zo2) it.next();
                        Spannable spannable2 = (Spannable) zo2Var.a.get();
                        if (spannable2 == null) {
                            it.remove();
                        } else if (spannable2 == spannable) {
                            break;
                        }
                    } else {
                        zo2Var = new zo2(spannable);
                        arrayList.add(zo2Var);
                        break;
                    }
                }
                wo2 wo2Var2 = (wo2) zo2Var.b.put(Long.valueOf(j), wo2Var);
                if (wo2Var2 != null && (b39Var = wo2Var2.b) != null) {
                    b39Var.a = null;
                }
            }
            final zo2 zo2Var2 = zo2Var;
            b39 e2 = a.e(wo2Var.a, str, new z29() {
                @Override
                public final void g(at4 at4Var) {
                    boolean z;
                    zo2 zo2Var3 = zo2.this;
                    long j2 = j;
                    wo2 wo2Var3 = wo2Var;
                    int i3 = i;
                    int i4 = i2;
                    synchronized (ap2.d) {
                        Spannable spannable3 = (Spannable) zo2Var3.a.get();
                        if (spannable3 != null && zo2Var3.b.get(Long.valueOf(j2)) == wo2Var3) {
                            if ((spannable3 instanceof uo2) && !((uo2) spannable3).a) {
                                ap2.a(spannable3, i3, i4, (lf6) at4Var.b);
                                z = true;
                            } else {
                                z = false;
                            }
                            cn.g3(new q27(zo2Var3, j2, wo2Var3, i3, i4, z, at4Var));
                        }
                    }
                }
            });
            synchronized (d) {
                if (zo2Var2.b.get(Long.valueOf(j)) == wo2Var) {
                    wo2Var.b = e2;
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
        Object yo2Var;
        Object yo2Var2;
        if (spannable instanceof uo2) {
            uo2 uo2Var = (uo2) spannable;
            int i3 = uo2.b;
            spanStart = uo2Var.b(characterStyle);
            spanEnd = uo2Var.a(characterStyle);
        } else {
            spanStart = spannable.getSpanStart(characterStyle);
            spanEnd = spannable.getSpanEnd(characterStyle);
        }
        if (spanStart >= 0 && spanStart < i) {
            if (characterStyle instanceof to2) {
                yo2Var2 = new to2(((to2) characterStyle).a);
            } else {
                yo2Var2 = new yo2(((yo2) characterStyle).b);
            }
            spannable.setSpan(yo2Var2, spanStart, Math.min(i, spanEnd), 33);
        }
        if (spanEnd > i2) {
            if (characterStyle instanceof to2) {
                yo2Var = new to2(((to2) characterStyle).a);
            } else {
                yo2Var = new yo2(((yo2) characterStyle).b);
            }
            spannable.setSpan(yo2Var, Math.max(i2, spanStart), spanEnd, 33);
        }
    }
}
