package defpackage;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
public abstract class tn9 {
    public static Object a(Spanned spanned, int i, int i2, Class cls) {
        Object[] spans;
        for (Object obj : spanned.getSpans(i, Math.max(i, i2), cls)) {
            int spanStart = spanned.getSpanStart(obj);
            int spanEnd = spanned.getSpanEnd(obj);
            if (spanStart <= i && spanEnd >= i2) {
                return obj;
            }
        }
        return null;
    }

    public static ArrayList b(CharSequence charSequence) {
        Spanned spanned;
        int i;
        qk2 qk2Var;
        q69 q69Var;
        q69 q69Var2;
        int i2;
        boolean z;
        boolean z2;
        Object a;
        ArrayList arrayList = new ArrayList();
        if (charSequence == null) {
            ?? tLObject = new TLObject();
            tLObject.text = new urc();
            arrayList.add(tLObject);
            return arrayList;
        }
        if (charSequence instanceof Spanned) {
            spanned = (Spanned) charSequence;
        } else {
            spanned = null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        for (int i3 = 0; i3 < charSequence.length(); i3++) {
            if (charSequence.charAt(i3) == '\n') {
                arrayList2.add(Integer.valueOf(i3 + 1));
            }
        }
        int size = arrayList2.size();
        int[] iArr = new int[size];
        for (int i4 = 0; i4 < size; i4++) {
            iArr[i4] = ((Integer) arrayList2.get(i4)).intValue();
        }
        int length = charSequence.length();
        int i5 = 0;
        while (i5 < size) {
            int i6 = iArr[i5];
            i5++;
            boolean z3 = true;
            if (i5 < size) {
                i = iArr[i5] - 1;
            } else {
                i = length;
            }
            if (spanned == null) {
                qk2Var = null;
            } else {
                qk2Var = (qk2) a(spanned, i6, i, qk2.class);
            }
            if (spanned != null && qk2Var == null) {
                q69Var = (q69) a(spanned, i6, i, q69.class);
            } else {
                q69Var = null;
            }
            if (qk2Var == null) {
                if (q69Var == null) {
                    CharSequence subSequence = charSequence.subSequence(i6, i);
                    ?? tLObject2 = new TLObject();
                    tLObject2.text = eq9.f(subSequence);
                    arrayList.add(tLObject2);
                } else {
                    q69Var2 = q69Var;
                }
            } else {
                q69Var2 = qk2Var;
            }
            while (true) {
                if (i5 < size) {
                    int i7 = iArr[i5];
                    z = z3;
                    int i8 = i5 + 1;
                    if (i8 < size) {
                        i2 = length;
                        length = iArr[i8] - 1;
                    } else {
                        i2 = length;
                    }
                    if (qk2Var != null) {
                        a = a(spanned, i7, length, qk2.class);
                    } else {
                        a = a(spanned, i7, length, q69.class);
                    }
                    if (a != q69Var2) {
                        break;
                    }
                    i = length;
                    i5 = i8;
                    z3 = z;
                    length = i2;
                } else {
                    i2 = length;
                    z = z3;
                    break;
                }
            }
            CharSequence subSequence2 = charSequence.subSequence(i6, i);
            if (qk2Var != null) {
                llc llcVar = new llc();
                llcVar.text = eq9.f(subSequence2);
                String str = qk2Var.a;
                if (str == null) {
                    str = "";
                }
                llcVar.language = str;
                arrayList.add(llcVar);
            } else {
                ?? tLObject3 = new TLObject();
                tLObject3.text = eq9.f(subSequence2);
                tLObject3.caption_text = new urc();
                if (q69Var != null && q69Var.e) {
                    z2 = z;
                } else {
                    z2 = false;
                }
                tLObject3.collapsed = z2;
                arrayList.add(tLObject3);
            }
            length = i2;
        }
        if (arrayList.isEmpty()) {
            ?? tLObject4 = new TLObject();
            tLObject4.text = new urc();
            arrayList.add(tLObject4);
        }
        return arrayList;
    }

    public static boolean c(urc urcVar) {
        if (urcVar == null || (urcVar instanceof isc) || (urcVar instanceof ssc) || (urcVar instanceof esc)) {
            return false;
        }
        if (urcVar instanceof dsc) {
            ArrayList<urc> arrayList = ((dsc) urcVar).texts;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                urc urcVar2 = arrayList.get(i);
                i++;
                if (c(urcVar2)) {
                    return true;
                }
            }
            return false;
        } else if ((urcVar instanceof nsc) || (urcVar instanceof vsc) || (urcVar instanceof wsc) || (urcVar instanceof osc) || (urcVar instanceof TL_iv.textButton)) {
            return true;
        } else {
            return c(urcVar.text);
        }
    }

    public static boolean d(ArrayList arrayList, HashMap hashMap) {
        boolean z;
        urc urcVar;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                hm0 hm0Var = (hm0) obj;
                if (hm0Var == null) {
                    z = false;
                    continue;
                } else {
                    ArrayList arrayList2 = hm0Var.k;
                    if (!hm0Var.i && hm0Var.c <= 0) {
                        wjc wjcVar = hm0Var.b;
                        if (!(wjcVar instanceof mlc)) {
                            boolean z2 = wjcVar instanceof dkc;
                            if (arrayList2.size() + (z2 ? 1 : 0) <= 1 && (!z2 || (urcVar = ((dkc) wjcVar).caption_text) == null || (urcVar instanceof isc) || eq9.l(urcVar).isEmpty())) {
                                if (hashMap != null && !arrayList2.isEmpty()) {
                                    int size2 = arrayList2.size();
                                    int i2 = 0;
                                    while (i2 < size2) {
                                        Object obj2 = arrayList2.get(i2);
                                        i2++;
                                        urc urcVar2 = (urc) hashMap.get((Long) obj2);
                                        if (urcVar2 != null && !(urcVar2 instanceof isc) && !eq9.l(urcVar2).isEmpty()) {
                                            break;
                                        }
                                    }
                                }
                                if ((wjcVar instanceof ilc) || (wjcVar instanceof llc) || z2) {
                                    z = c(wjcVar.text);
                                    continue;
                                }
                            }
                        }
                    }
                    z = true;
                    continue;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    public static SpannableStringBuilder e(hm0 hm0Var, boolean z) {
        SpannableStringBuilder r;
        urc urcVar = null;
        if (z) {
            wjc wjcVar = hm0Var.b;
            if (wjcVar != null) {
                urcVar = wjcVar.text;
            }
            r = eq9.r(urcVar, wjcVar, false);
        } else {
            wjc wjcVar2 = hm0Var.b;
            if (wjcVar2 != null) {
                urcVar = wjcVar2.text;
            }
            r = eq9.r(urcVar, wjcVar2, true);
        }
        if (hm0Var.b instanceof llc) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(r);
            spannableStringBuilder.setSpan(new qk2(((llc) hm0Var.b).language, spannableStringBuilder.toString(), true), 0, spannableStringBuilder.length(), 33);
            return spannableStringBuilder;
        }
        return r;
    }

    public static SpannableStringBuilder f(ArrayList arrayList, boolean z) {
        SpannableStringBuilder r;
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (arrayList != null && i < arrayList.size()) {
            hm0 hm0Var = (hm0) arrayList.get(i);
            if (!hm0Var.k.isEmpty()) {
                long longValue = ((Long) hm0Var.k.get(0)).longValue();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i2 = i;
                while (i2 < arrayList.size() && !((hm0) arrayList.get(i2)).k.isEmpty() && ((Long) ((hm0) arrayList.get(i2)).k.get(0)).longValue() == longValue) {
                    if (i2 > i) {
                        spannableStringBuilder.append('\n');
                    }
                    spannableStringBuilder.append((CharSequence) e((hm0) arrayList.get(i2), z));
                    i2++;
                }
                if (spannableStringBuilder.length() > 0) {
                    q69.d(spannableStringBuilder, 0, spannableStringBuilder.length(), false);
                }
                arrayList2.add(spannableStringBuilder);
                i = i2;
            } else {
                wjc wjcVar = hm0Var.b;
                if (!(wjcVar instanceof dkc) && !(wjcVar instanceof mlc)) {
                    arrayList2.add(e(hm0Var, z));
                } else {
                    boolean z2 = true;
                    if (z) {
                        r = eq9.r(wjcVar.text, wjcVar, false);
                    } else {
                        r = eq9.r(wjcVar.text, wjcVar, true);
                    }
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(r);
                    wjc wjcVar2 = hm0Var.b;
                    z2 = ((wjcVar2 instanceof dkc) && ((dkc) wjcVar2).collapsed) ? false : false;
                    if (spannableStringBuilder2.length() > 0) {
                        q69.d(spannableStringBuilder2, 0, spannableStringBuilder2.length(), z2);
                    }
                    arrayList2.add(spannableStringBuilder2);
                }
                i++;
            }
        }
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            if (i3 > 0) {
                spannableStringBuilder3.append('\n');
            }
            spannableStringBuilder3.append((CharSequence) arrayList2.get(i3));
        }
        return spannableStringBuilder3;
    }

    public static SpannableStringBuilder g(ArrayList arrayList) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(f(arrayList, true));
        int length = spannableStringBuilder.length();
        eq9.o(spannableStringBuilder, 0, length, 65536, false, null);
        eq9.o(spannableStringBuilder, 0, length, 16384, false, null);
        eq9.o(spannableStringBuilder, 0, length, 32768, false, null);
        for (tp6 tp6Var : (tp6[]) spannableStringBuilder.getSpans(0, length, tp6.class)) {
            spannableStringBuilder.removeSpan(tp6Var);
        }
        return spannableStringBuilder;
    }
}
