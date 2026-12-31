package defpackage;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public abstract class tk2 {
    public static int c;
    public static final fs8 a = new fs8(new zw1((byte) 18), new zw1((byte) 19));
    public static final LinkedHashMap b = new LinkedHashMap(8, 0.75f, true);
    public static final Object d = new Object();
    public static final ArrayList e = new ArrayList();

    public static void a(Spannable spannable, int i, int i2, x56 x56Var) {
        Object[] spans;
        mk2[] mk2VarArr;
        Object[] spans2;
        rk2[] rk2VarArr;
        if (i != i2) {
            boolean z = spannable instanceof nk2;
            if (z) {
                int i3 = nk2.b;
                spans = ((nk2) spannable).c(i, i2, mk2.class);
            } else {
                spans = spannable.getSpans(i, i2, mk2.class);
            }
            for (mk2 mk2Var : (mk2[]) spans) {
                d(spannable, i, i2, mk2Var);
                spannable.removeSpan(mk2Var);
            }
            if (z) {
                int i4 = nk2.b;
                spans2 = ((nk2) spannable).c(i, i2, rk2.class);
            } else {
                spans2 = spannable.getSpans(i, i2, rk2.class);
            }
            for (rk2 rk2Var : (rk2[]) spans2) {
                d(spannable, i, i2, rk2Var);
                spannable.removeSpan(rk2Var);
            }
            if (x56Var != null) {
                int[] b2 = x56Var.b();
                for (int i5 = 0; i5 < b2.length; i5 += 3) {
                    int i6 = b2[i5] + i;
                    int i7 = b2[i5 + 1] + i;
                    int i8 = b2[i5 + 2];
                    if (i6 >= i && i7 <= i2 && i6 < i7) {
                        int i9 = i8 & 255;
                        if (i9 != 0) {
                            spannable.setSpan(new mk2(i9), i6, i7, 33);
                        }
                        if ((i8 & 768) != 0) {
                            spannable.setSpan(new rk2(i8), i6, i7, 33);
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
        String b2 = fs8.b(str);
        if (!b2.isEmpty() && charSequence.length() != 0) {
            String charSequence2 = charSequence.toString();
            lk2 lk2Var = new lk2(b2, charSequence2);
            if (!(charSequence instanceof Spanned) && charSequence2.length() <= 65536) {
                z = true;
            } else {
                z = false;
            }
            LinkedHashMap linkedHashMap = b;
            synchronized (linkedHashMap) {
                if (z) {
                    SpannableString spannableString = (SpannableString) linkedHashMap.get(lk2Var);
                    if (spannableString != null) {
                        return spannableString;
                    }
                }
                nk2 nk2Var = new nk2(charSequence);
                if (z) {
                    linkedHashMap.put(lk2Var, nk2Var);
                    c += charSequence2.length();
                    while (true) {
                        LinkedHashMap linkedHashMap2 = b;
                        if (linkedHashMap2.size() <= 8 && c <= 65536) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) linkedHashMap2.entrySet().iterator().next();
                        c -= ((lk2) entry.getKey()).b.length();
                        linkedHashMap2.remove(entry.getKey());
                    }
                }
                c(nk2Var, 0, nk2Var.length(), b2);
                return nk2Var;
            }
        }
        return new SpannableString(charSequence);
    }

    public static void c(Spannable spannable, final int i, final int i2, String str) {
        sk2 sk2Var;
        es8 es8Var;
        if (spannable == null) {
            return;
        }
        if (i >= 0 && i2 >= i && i2 <= spannable.length()) {
            final pk2 pk2Var = new pk2(spannable.subSequence(i, i2).toString());
            final long j = (i << 32) | (i2 & 4294967295L);
            synchronized (d) {
                ArrayList arrayList = e;
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        sk2Var = (sk2) it.next();
                        Spannable spannable2 = (Spannable) sk2Var.a.get();
                        if (spannable2 == null) {
                            it.remove();
                        } else if (spannable2 == spannable) {
                            break;
                        }
                    } else {
                        sk2Var = new sk2(spannable);
                        arrayList.add(sk2Var);
                        break;
                    }
                }
                pk2 pk2Var2 = (pk2) sk2Var.b.put(Long.valueOf(j), pk2Var);
                if (pk2Var2 != null && (es8Var = pk2Var2.b) != null) {
                    es8Var.a = null;
                }
            }
            final sk2 sk2Var2 = sk2Var;
            es8 e2 = a.e(pk2Var.a, str, new cs8() {
                @Override
                public final void b(oj3 oj3Var) {
                    boolean z;
                    sk2 sk2Var3 = sk2.this;
                    long j2 = j;
                    pk2 pk2Var3 = pk2Var;
                    int i3 = i;
                    int i4 = i2;
                    synchronized (tk2.d) {
                        Spannable spannable3 = (Spannable) sk2Var3.a.get();
                        if (spannable3 != null && sk2Var3.b.get(Long.valueOf(j2)) == pk2Var3) {
                            if ((spannable3 instanceof nk2) && !((nk2) spannable3).a) {
                                tk2.a(spannable3, i3, i4, (x56) oj3Var.b);
                                z = true;
                            } else {
                                z = false;
                            }
                            pm.h3(new it6(sk2Var3, j2, pk2Var3, i3, i4, z, oj3Var));
                        }
                    }
                }
            });
            synchronized (d) {
                if (sk2Var2.b.get(Long.valueOf(j)) == pk2Var) {
                    pk2Var.b = e2;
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
        Object rk2Var;
        Object rk2Var2;
        if (spannable instanceof nk2) {
            nk2 nk2Var = (nk2) spannable;
            int i3 = nk2.b;
            spanStart = nk2Var.b(characterStyle);
            spanEnd = nk2Var.a(characterStyle);
        } else {
            spanStart = spannable.getSpanStart(characterStyle);
            spanEnd = spannable.getSpanEnd(characterStyle);
        }
        if (spanStart >= 0 && spanStart < i) {
            if (characterStyle instanceof mk2) {
                rk2Var2 = new mk2(((mk2) characterStyle).a);
            } else {
                rk2Var2 = new rk2(((rk2) characterStyle).b);
            }
            spannable.setSpan(rk2Var2, spanStart, Math.min(i, spanEnd), 33);
        }
        if (spanEnd > i2) {
            if (characterStyle instanceof mk2) {
                rk2Var = new mk2(((mk2) characterStyle).a);
            } else {
                rk2Var = new rk2(((rk2) characterStyle).b);
            }
            spannable.setSpan(rk2Var, Math.max(i2, spanStart), spanEnd, 33);
        }
    }
}
