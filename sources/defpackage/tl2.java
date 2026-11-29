package defpackage;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public abstract class tl2 {
    public static int c;
    public static final kp8 a = new kp8(new d32((byte) 15), new d32((byte) 16));
    public static final LinkedHashMap b = new LinkedHashMap(8, 0.75f, true);
    public static final Object d = new Object();
    public static final ArrayList e = new ArrayList();

    public static void a(Spannable spannable, int i, g46 g46Var) {
        Object[] spans;
        ml2[] ml2VarArr;
        Object[] spans2;
        rl2[] rl2VarArr;
        if (i != 0) {
            boolean z = spannable instanceof nl2;
            if (z) {
                int i2 = nl2.b;
                spans = ((nl2) spannable).c(ml2.class, i);
            } else {
                spans = spannable.getSpans(0, i, ml2.class);
            }
            for (ml2 ml2Var : (ml2[]) spans) {
                d(spannable, i, ml2Var);
                spannable.removeSpan(ml2Var);
            }
            if (z) {
                int i3 = nl2.b;
                spans2 = ((nl2) spannable).c(rl2.class, i);
            } else {
                spans2 = spannable.getSpans(0, i, rl2.class);
            }
            for (rl2 rl2Var : (rl2[]) spans2) {
                d(spannable, i, rl2Var);
                spannable.removeSpan(rl2Var);
            }
            if (g46Var != null) {
                int[] b2 = g46Var.b();
                for (int i4 = 0; i4 < b2.length; i4 += 3) {
                    int i5 = b2[i4];
                    int i6 = b2[i4 + 1];
                    int i7 = b2[i4 + 2];
                    if (i5 >= 0 && i6 <= i && i5 < i6) {
                        int i8 = i7 & 255;
                        if (i8 != 0) {
                            spannable.setSpan(new ml2(i8), i5, i6, 33);
                        }
                        if ((i7 & 768) != 0) {
                            spannable.setSpan(new rl2(i7), i5, i6, 33);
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
        String b2 = kp8.b(str);
        if (!b2.isEmpty() && charSequence.length() != 0) {
            String charSequence2 = charSequence.toString();
            ll2 ll2Var = new ll2(b2, charSequence2);
            if (!(charSequence instanceof Spanned) && charSequence2.length() <= 65536) {
                z = true;
            } else {
                z = false;
            }
            LinkedHashMap linkedHashMap = b;
            synchronized (linkedHashMap) {
                if (z) {
                    SpannableString spannableString = (SpannableString) linkedHashMap.get(ll2Var);
                    if (spannableString != null) {
                        return spannableString;
                    }
                }
                nl2 nl2Var = new nl2(charSequence);
                if (z) {
                    linkedHashMap.put(ll2Var, nl2Var);
                    c += charSequence2.length();
                    while (true) {
                        LinkedHashMap linkedHashMap2 = b;
                        if (linkedHashMap2.size() <= 8 && c <= 65536) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) linkedHashMap2.entrySet().iterator().next();
                        c -= ((ll2) entry.getKey()).b.length();
                        linkedHashMap2.remove(entry.getKey());
                    }
                }
                c(nl2Var, nl2Var.length(), b2);
                return nl2Var;
            }
        }
        return new SpannableString(charSequence);
    }

    public static void c(Spannable spannable, int i, String str) {
        sl2 sl2Var;
        jp8 jp8Var;
        if (spannable == null) {
            return;
        }
        if (i >= 0 && i <= spannable.length()) {
            pl2 pl2Var = new pl2(spannable.subSequence(0, i).toString());
            long j = i & 4294967295L;
            synchronized (d) {
                ArrayList arrayList = e;
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        sl2Var = (sl2) it.next();
                        Spannable spannable2 = (Spannable) sl2Var.a.get();
                        if (spannable2 == null) {
                            it.remove();
                        } else if (spannable2 == spannable) {
                            break;
                        }
                    } else {
                        sl2Var = new sl2(spannable);
                        arrayList.add(sl2Var);
                        break;
                    }
                }
                pl2 pl2Var2 = (pl2) sl2Var.b.put(Long.valueOf(j), pl2Var);
                if (pl2Var2 != null && (jp8Var = pl2Var2.b) != null) {
                    jp8Var.a = null;
                }
            }
            sl2 sl2Var2 = sl2Var;
            jp8 d2 = a.d(pl2Var.a, str, new gg(sl2Var2, j, pl2Var, i, (byte) 3));
            synchronized (d) {
                if (sl2Var2.b.get(Long.valueOf(j)) == pl2Var) {
                    pl2Var.b = d2;
                } else {
                    d2.a = null;
                }
            }
            return;
        }
        throw new IndexOutOfBoundsException();
    }

    public static void d(Spannable spannable, int i, CharacterStyle characterStyle) {
        int spanStart;
        int spanEnd;
        Object rl2Var;
        Object rl2Var2;
        if (spannable instanceof nl2) {
            nl2 nl2Var = (nl2) spannable;
            int i2 = nl2.b;
            spanStart = nl2Var.b(characterStyle);
            spanEnd = nl2Var.a(characterStyle);
        } else {
            spanStart = spannable.getSpanStart(characterStyle);
            spanEnd = spannable.getSpanEnd(characterStyle);
        }
        if (spanStart >= 0 && spanStart < 0) {
            if (characterStyle instanceof ml2) {
                rl2Var2 = new ml2(((ml2) characterStyle).a);
            } else {
                rl2Var2 = new rl2(((rl2) characterStyle).b);
            }
            spannable.setSpan(rl2Var2, spanStart, Math.min(0, spanEnd), 33);
        }
        if (spanEnd > i) {
            if (characterStyle instanceof ml2) {
                rl2Var = new ml2(((ml2) characterStyle).a);
            } else {
                rl2Var = new rl2(((rl2) characterStyle).b);
            }
            spannable.setSpan(rl2Var, Math.max(i, spanStart), spanEnd, 33);
        }
    }
}
