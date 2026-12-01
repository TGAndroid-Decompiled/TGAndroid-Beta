package defpackage;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public abstract class pl2 {
    public static int c;
    public static final nr8 a = new nr8(new x22((byte) 15), new x22((byte) 16));
    public static final LinkedHashMap b = new LinkedHashMap(8, 0.75f, true);
    public static final Object d = new Object();
    public static final ArrayList e = new ArrayList();

    public static void a(Spannable spannable, int i, int i2, m56 m56Var) {
        Object[] spans;
        il2[] il2VarArr;
        Object[] spans2;
        nl2[] nl2VarArr;
        if (i != i2) {
            boolean z = spannable instanceof jl2;
            if (z) {
                int i3 = jl2.b;
                spans = ((jl2) spannable).c(i, i2, il2.class);
            } else {
                spans = spannable.getSpans(i, i2, il2.class);
            }
            for (il2 il2Var : (il2[]) spans) {
                d(spannable, i, i2, il2Var);
                spannable.removeSpan(il2Var);
            }
            if (z) {
                int i4 = jl2.b;
                spans2 = ((jl2) spannable).c(i, i2, nl2.class);
            } else {
                spans2 = spannable.getSpans(i, i2, nl2.class);
            }
            for (nl2 nl2Var : (nl2[]) spans2) {
                d(spannable, i, i2, nl2Var);
                spannable.removeSpan(nl2Var);
            }
            if (m56Var != null) {
                int[] b2 = m56Var.b();
                for (int i5 = 0; i5 < b2.length; i5 += 3) {
                    int i6 = b2[i5] + i;
                    int i7 = b2[i5 + 1] + i;
                    int i8 = b2[i5 + 2];
                    if (i6 >= i && i7 <= i2 && i6 < i7) {
                        int i9 = i8 & 255;
                        if (i9 != 0) {
                            spannable.setSpan(new il2(i9), i6, i7, 33);
                        }
                        if ((i8 & 768) != 0) {
                            spannable.setSpan(new nl2(i8), i6, i7, 33);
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
        String b2 = nr8.b(str);
        if (!b2.isEmpty() && charSequence.length() != 0) {
            String charSequence2 = charSequence.toString();
            hl2 hl2Var = new hl2(b2, charSequence2);
            if (!(charSequence instanceof Spanned) && charSequence2.length() <= 65536) {
                z = true;
            } else {
                z = false;
            }
            LinkedHashMap linkedHashMap = b;
            synchronized (linkedHashMap) {
                if (z) {
                    SpannableString spannableString = (SpannableString) linkedHashMap.get(hl2Var);
                    if (spannableString != null) {
                        return spannableString;
                    }
                }
                jl2 jl2Var = new jl2(charSequence);
                if (z) {
                    linkedHashMap.put(hl2Var, jl2Var);
                    c += charSequence2.length();
                    while (true) {
                        LinkedHashMap linkedHashMap2 = b;
                        if (linkedHashMap2.size() <= 8 && c <= 65536) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) linkedHashMap2.entrySet().iterator().next();
                        c -= ((hl2) entry.getKey()).b.length();
                        linkedHashMap2.remove(entry.getKey());
                    }
                }
                c(jl2Var, 0, jl2Var.length(), b2);
                return jl2Var;
            }
        }
        return new SpannableString(charSequence);
    }

    public static void c(Spannable spannable, final int i, final int i2, String str) {
        ol2 ol2Var;
        mr8 mr8Var;
        if (spannable == null) {
            return;
        }
        if (i >= 0 && i2 >= i && i2 <= spannable.length()) {
            final ll2 ll2Var = new ll2(spannable.subSequence(i, i2).toString());
            final long j = (i << 32) | (i2 & 4294967295L);
            synchronized (d) {
                ArrayList arrayList = e;
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        ol2Var = (ol2) it.next();
                        Spannable spannable2 = (Spannable) ol2Var.a.get();
                        if (spannable2 == null) {
                            it.remove();
                        } else if (spannable2 == spannable) {
                            break;
                        }
                    } else {
                        ol2Var = new ol2(spannable);
                        arrayList.add(ol2Var);
                        break;
                    }
                }
                ll2 ll2Var2 = (ll2) ol2Var.b.put(Long.valueOf(j), ll2Var);
                if (ll2Var2 != null && (mr8Var = ll2Var2.b) != null) {
                    mr8Var.a = null;
                }
            }
            final ol2 ol2Var2 = ol2Var;
            mr8 d2 = a.d(ll2Var.a, str, new kr8() {
                @Override
                public final void a(ap4 ap4Var) {
                    boolean z;
                    ol2 ol2Var3 = ol2.this;
                    long j2 = j;
                    ll2 ll2Var3 = ll2Var;
                    int i3 = i;
                    int i4 = i2;
                    synchronized (pl2.d) {
                        Spannable spannable3 = (Spannable) ol2Var3.a.get();
                        if (spannable3 != null && ol2Var3.b.get(Long.valueOf(j2)) == ll2Var3) {
                            if ((spannable3 instanceof jl2) && !((jl2) spannable3).a) {
                                pl2.a(spannable3, i3, i4, (m56) ap4Var.b);
                                z = true;
                            } else {
                                z = false;
                            }
                            gl.d3(new fl2(ol2Var3, j2, ll2Var3, i3, i4, z, ap4Var));
                        }
                    }
                }
            });
            synchronized (d) {
                if (ol2Var2.b.get(Long.valueOf(j)) == ll2Var) {
                    ll2Var.b = d2;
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
        Object nl2Var;
        Object nl2Var2;
        if (spannable instanceof jl2) {
            jl2 jl2Var = (jl2) spannable;
            int i3 = jl2.b;
            spanStart = jl2Var.b(characterStyle);
            spanEnd = jl2Var.a(characterStyle);
        } else {
            spanStart = spannable.getSpanStart(characterStyle);
            spanEnd = spannable.getSpanEnd(characterStyle);
        }
        if (spanStart >= 0 && spanStart < i) {
            if (characterStyle instanceof il2) {
                nl2Var2 = new il2(((il2) characterStyle).a);
            } else {
                nl2Var2 = new nl2(((nl2) characterStyle).b);
            }
            spannable.setSpan(nl2Var2, spanStart, Math.min(i, spanEnd), 33);
        }
        if (spanEnd > i2) {
            if (characterStyle instanceof il2) {
                nl2Var = new il2(((il2) characterStyle).a);
            } else {
                nl2Var = new nl2(((nl2) characterStyle).b);
            }
            spannable.setSpan(nl2Var, Math.max(i2, spanStart), spanEnd, 33);
        }
    }
}
