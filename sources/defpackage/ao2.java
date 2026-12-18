package defpackage;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public abstract class ao2 {
    public static int c;
    public static final p29 a = new p29(new dz1((byte) 18), new dz1((byte) 19));
    public static final LinkedHashMap b = new LinkedHashMap(8, 0.75f, true);
    public static final Object d = new Object();
    public static final ArrayList e = new ArrayList();

    public static void a(Spannable spannable, int i, int i2, fe6 fe6Var) {
        Object[] spans;
        tn2[] tn2VarArr;
        Object[] spans2;
        yn2[] yn2VarArr;
        if (i != i2) {
            boolean z = spannable instanceof un2;
            if (z) {
                int i3 = un2.b;
                spans = ((un2) spannable).c(i, i2, tn2.class);
            } else {
                spans = spannable.getSpans(i, i2, tn2.class);
            }
            for (tn2 tn2Var : (tn2[]) spans) {
                d(spannable, i, i2, tn2Var);
                spannable.removeSpan(tn2Var);
            }
            if (z) {
                int i4 = un2.b;
                spans2 = ((un2) spannable).c(i, i2, yn2.class);
            } else {
                spans2 = spannable.getSpans(i, i2, yn2.class);
            }
            for (yn2 yn2Var : (yn2[]) spans2) {
                d(spannable, i, i2, yn2Var);
                spannable.removeSpan(yn2Var);
            }
            if (fe6Var != null) {
                int[] b2 = fe6Var.b();
                for (int i5 = 0; i5 < b2.length; i5 += 3) {
                    int i6 = b2[i5] + i;
                    int i7 = b2[i5 + 1] + i;
                    int i8 = b2[i5 + 2];
                    if (i6 >= i && i7 <= i2 && i6 < i7) {
                        int i9 = i8 & 255;
                        if (i9 != 0) {
                            spannable.setSpan(new tn2(i9), i6, i7, 33);
                        }
                        if ((i8 & 768) != 0) {
                            spannable.setSpan(new yn2(i8), i6, i7, 33);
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
        String b2 = p29.b(str);
        if (!b2.isEmpty() && charSequence.length() != 0) {
            String charSequence2 = charSequence.toString();
            sn2 sn2Var = new sn2(b2, charSequence2);
            if (!(charSequence instanceof Spanned) && charSequence2.length() <= 65536) {
                z = true;
            } else {
                z = false;
            }
            LinkedHashMap linkedHashMap = b;
            synchronized (linkedHashMap) {
                if (z) {
                    SpannableString spannableString = (SpannableString) linkedHashMap.get(sn2Var);
                    if (spannableString != null) {
                        return spannableString;
                    }
                }
                un2 un2Var = new un2(charSequence);
                if (z) {
                    linkedHashMap.put(sn2Var, un2Var);
                    c += charSequence2.length();
                    while (true) {
                        LinkedHashMap linkedHashMap2 = b;
                        if (linkedHashMap2.size() <= 8 && c <= 65536) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) linkedHashMap2.entrySet().iterator().next();
                        c -= ((sn2) entry.getKey()).b.length();
                        linkedHashMap2.remove(entry.getKey());
                    }
                }
                c(un2Var, 0, un2Var.length(), b2);
                return un2Var;
            }
        }
        return new SpannableString(charSequence);
    }

    public static void c(Spannable spannable, final int i, final int i2, String str) {
        zn2 zn2Var;
        o29 o29Var;
        if (spannable == null) {
            return;
        }
        if (i >= 0 && i2 >= i && i2 <= spannable.length()) {
            final wn2 wn2Var = new wn2(spannable.subSequence(i, i2).toString());
            final long j = (i << 32) | (i2 & 4294967295L);
            synchronized (d) {
                ArrayList arrayList = e;
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        zn2Var = (zn2) it.next();
                        Spannable spannable2 = (Spannable) zn2Var.a.get();
                        if (spannable2 == null) {
                            it.remove();
                        } else if (spannable2 == spannable) {
                            break;
                        }
                    } else {
                        zn2Var = new zn2(spannable);
                        arrayList.add(zn2Var);
                        break;
                    }
                }
                wn2 wn2Var2 = (wn2) zn2Var.b.put(Long.valueOf(j), wn2Var);
                if (wn2Var2 != null && (o29Var = wn2Var2.b) != null) {
                    o29Var.a = null;
                }
            }
            final zn2 zn2Var2 = zn2Var;
            o29 d2 = a.d(wn2Var.a, str, new m29() {
                @Override
                public final void g(lu4 lu4Var) {
                    boolean z;
                    zn2 zn2Var3 = zn2.this;
                    long j2 = j;
                    wn2 wn2Var3 = wn2Var;
                    int i3 = i;
                    int i4 = i2;
                    synchronized (ao2.d) {
                        Spannable spannable3 = (Spannable) zn2Var3.a.get();
                        if (spannable3 != null && zn2Var3.b.get(Long.valueOf(j2)) == wn2Var3) {
                            if ((spannable3 instanceof un2) && !((un2) spannable3).a) {
                                ao2.a(spannable3, i3, i4, (fe6) lu4Var.b);
                                z = true;
                            } else {
                                z = false;
                            }
                            cm.f3(new qn2(zn2Var3, j2, wn2Var3, i3, i4, z, lu4Var));
                        }
                    }
                }
            });
            synchronized (d) {
                if (zn2Var2.b.get(Long.valueOf(j)) == wn2Var) {
                    wn2Var.b = d2;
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
        Object yn2Var;
        Object yn2Var2;
        if (spannable instanceof un2) {
            un2 un2Var = (un2) spannable;
            int i3 = un2.b;
            spanStart = un2Var.b(characterStyle);
            spanEnd = un2Var.a(characterStyle);
        } else {
            spanStart = spannable.getSpanStart(characterStyle);
            spanEnd = spannable.getSpanEnd(characterStyle);
        }
        if (spanStart >= 0 && spanStart < i) {
            if (characterStyle instanceof tn2) {
                yn2Var2 = new tn2(((tn2) characterStyle).a);
            } else {
                yn2Var2 = new yn2(((yn2) characterStyle).b);
            }
            spannable.setSpan(yn2Var2, spanStart, Math.min(i, spanEnd), 33);
        }
        if (spanEnd > i2) {
            if (characterStyle instanceof tn2) {
                yn2Var = new tn2(((tn2) characterStyle).a);
            } else {
                yn2Var = new yn2(((yn2) characterStyle).b);
            }
            spannable.setSpan(yn2Var, Math.max(i2, spanStart), spanEnd, 33);
        }
    }
}
