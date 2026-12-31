package defpackage;

import android.graphics.Paint;
import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
public abstract class eq9 {
    public static final int[] a = {1, 2, 16, 8, 4, 256, 16384, 32768, 65536};

    public static void a(SpannableStringBuilder spannableStringBuilder, urc urcVar, int i, wjc wjcVar, boolean z) {
        String str;
        CharSequence charSequence;
        if (urcVar != null && !(urcVar instanceof isc)) {
            int i2 = 0;
            if (urcVar instanceof dsc) {
                ArrayList<urc> arrayList = ((dsc) urcVar).texts;
                int size = arrayList.size();
                while (i2 < size) {
                    urc urcVar2 = arrayList.get(i2);
                    i2++;
                    a(spannableStringBuilder, urcVar2, i, wjcVar, z);
                }
            } else if (urcVar instanceof gsc) {
                gsc gscVar = (gsc) urcVar;
                boolean j = j(gscVar.new_text);
                boolean j2 = j(gscVar.old_text);
                int length = spannableStringBuilder.length();
                if (j) {
                    a(spannableStringBuilder, gscVar.old_text, i, wjcVar, z);
                    if (spannableStringBuilder.length() > length) {
                        ?? obj = new Object();
                        obj.a = 8192;
                        spannableStringBuilder.setSpan(new rte(obj, 0), length, spannableStringBuilder.length(), 33);
                        return;
                    }
                    return;
                }
                a(spannableStringBuilder, gscVar.new_text, i, wjcVar, z);
                if (j2) {
                    if (spannableStringBuilder.length() > length) {
                        ?? obj2 = new Object();
                        obj2.a = 4096;
                        spannableStringBuilder.setSpan(new rte(obj2, 0), length, spannableStringBuilder.length(), 33);
                    }
                } else if (spannableStringBuilder.length() > length) {
                    spannableStringBuilder.setSpan(new cta(), length, spannableStringBuilder.length(), 33);
                }
            } else if (urcVar instanceof ssc) {
                b(spannableStringBuilder, ((ssc) urcVar).text_plain, i, wjcVar);
            } else if (urcVar instanceof esc) {
                esc escVar = (esc) urcVar;
                String str2 = escVar.alt;
                if (str2 != null && !str2.isEmpty()) {
                    charSequence = escVar.alt;
                } else {
                    charSequence = "😀";
                }
                int length2 = spannableStringBuilder.length();
                spannableStringBuilder.append(charSequence);
                pn pnVar = new pn(escVar.document_id, (Paint.FontMetricsInt) null);
                pnVar.cacheType = en.f();
                spannableStringBuilder.setSpan(pnVar, length2, spannableStringBuilder.length(), 33);
                if (i != 0) {
                    spannableStringBuilder.setSpan(p(i, wjcVar), length2, spannableStringBuilder.length(), 33);
                }
            } else if (urcVar instanceof zsc) {
                zsc zscVar = (zsc) urcVar;
                int length3 = spannableStringBuilder.length();
                a(spannableStringBuilder, zscVar.text, i, wjcVar, z);
                if (spannableStringBuilder.length() > length3 && (str = zscVar.url) != null) {
                    spannableStringBuilder.setSpan(k(str), length3, spannableStringBuilder.length(), 33);
                }
            } else if (urcVar instanceof fsc) {
                fsc fscVar = (fsc) urcVar;
                int length4 = spannableStringBuilder.length();
                a(spannableStringBuilder, fscVar.text, i, wjcVar, z);
                if (spannableStringBuilder.length() > length4) {
                    String charSequence2 = spannableStringBuilder.subSequence(length4, spannableStringBuilder.length()).toString();
                    ?? tLObject = new TLObject();
                    tLObject.date = fscVar.date;
                    mbi.a(tLObject, fscVar.flags);
                    ?? obj3 = new Object();
                    obj3.a |= 128;
                    spannableStringBuilder.setSpan(new tq4(charSequence2, obj3, tLObject), length4, spannableStringBuilder.length(), 33);
                }
            } else if (urcVar instanceof osc) {
                osc oscVar = (osc) urcVar;
                int length5 = spannableStringBuilder.length();
                spannableStringBuilder.append(" ");
                Object a2 = tp6.a(oscVar.source, ave.v0(null, ave.A6, false), pm.M(oia.S0 + 4));
                if (a2 != null) {
                    spannableStringBuilder.setSpan(a2, length5, spannableStringBuilder.length(), 33);
                } else {
                    int length6 = spannableStringBuilder.length();
                    CharSequence charSequence3 = oscVar.source;
                    if (charSequence3 == null) {
                        charSequence3 = "";
                    }
                    spannableStringBuilder.replace(length5, length6, charSequence3);
                }
                if (spannableStringBuilder.length() > length5 && i != 0) {
                    spannableStringBuilder.setSpan(p(i, wjcVar), length5, spannableStringBuilder.length(), 33);
                }
            } else if (urcVar instanceof TL_iv.textButton) {
                TL_iv.textButton textbutton = (TL_iv.textButton) urcVar;
                int length7 = spannableStringBuilder.length();
                a(spannableStringBuilder, textbutton.text, i, wjcVar, z);
                if (z && spannableStringBuilder.length() > length7 && cn9.c(textbutton.type)) {
                    spannableStringBuilder.setSpan(new cn9(textbutton), length7, spannableStringBuilder.length(), 33);
                }
            } else {
                if (urcVar instanceof asc) {
                    i2 = 1;
                } else if (urcVar instanceof msc) {
                    i2 = 2;
                } else if (urcVar instanceof ysc) {
                    i2 = 16;
                } else if (urcVar instanceof usc) {
                    i2 = 8;
                } else if (urcVar instanceof jsc) {
                    i2 = 4;
                } else if (urcVar instanceof tsc) {
                    i2 = 256;
                } else if (urcVar instanceof vsc) {
                    i2 = 16384;
                } else if (urcVar instanceof wsc) {
                    i2 = 32768;
                } else if (urcVar instanceof nsc) {
                    i2 = 65536;
                }
                if (i2 != 0) {
                    a(spannableStringBuilder, urcVar.text, i | i2, wjcVar, z);
                } else {
                    b(spannableStringBuilder, l(urcVar), i, wjcVar);
                }
            }
        }
    }

    public static void b(SpannableStringBuilder spannableStringBuilder, String str, int i, wjc wjcVar) {
        if (str != null && !str.isEmpty()) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) str);
            if (i != 0) {
                spannableStringBuilder.setSpan(p(i, wjcVar), length, spannableStringBuilder.length(), 33);
            }
        }
    }

    public static void c(Spannable spannable, int i, int i2, int i3, wjc wjcVar) {
        if (i < i2 && i3 != 0) {
            spannable.setSpan(p(i3, wjcVar), i, i2, 33);
        }
    }

    public static int d(java.lang.CharSequence r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eq9.d(java.lang.CharSequence):int");
    }

    public static int e(Spanned spanned, int i, int i2) {
        rte[] rteVarArr = (rte[]) spanned.getSpans(i, i2, rte.class);
        int i3 = 0;
        for (rte rteVar : rteVarArr) {
            int i4 = rteVar.b.a;
            if ((i4 & 512) != 0) {
                i4 |= 256;
            }
            i3 |= i4;
        }
        return i3 & 114975;
    }

    public static urc f(CharSequence charSequence) {
        int length;
        if (charSequence == null) {
            length = 0;
        } else {
            length = charSequence.length();
        }
        if (length == 0) {
            return new urc();
        }
        if (!(charSequence instanceof Spanned)) {
            String charSequence2 = charSequence.toString();
            ?? urcVar = new urc();
            urcVar.text_plain = charSequence2;
            return urcVar;
        }
        Spanned spanned = (Spanned) charSequence;
        ArrayList<urc> arrayList = new ArrayList<>();
        dq9 dq9Var = null;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int nextSpanTransition = spanned.nextSpanTransition(i, length, CharacterStyle.class);
            ?? obj = new Object();
            obj.a = e(spanned, i, nextSpanTransition);
            if (((dff[]) spanned.getSpans(i, nextSpanTransition, dff.class)).length > 0) {
                obj.a |= 4;
            }
            gff[] gffVarArr = (gff[]) spanned.getSpans(i, nextSpanTransition, gff.class);
            if (gffVarArr.length > 0) {
                obj.c = gffVarArr[0].getURL();
            }
            tq4[] tq4VarArr = (tq4[]) spanned.getSpans(i, nextSpanTransition, tq4.class);
            if (tq4VarArr.length > 0) {
                obj.e = tq4VarArr[0];
            }
            pn[] pnVarArr = (pn[]) spanned.getSpans(i, nextSpanTransition, pn.class);
            if (pnVarArr.length > 0) {
                obj.b = pnVarArr[0].getDocumentId();
            }
            tp6[] tp6VarArr = (tp6[]) spanned.getSpans(i, nextSpanTransition, tp6.class);
            if (tp6VarArr.length > 0) {
                obj.d = tp6VarArr[0].a;
            }
            cn9[] cn9VarArr = (cn9[]) spanned.getSpans(i, nextSpanTransition, cn9.class);
            if (cn9VarArr.length > 0) {
                obj.f = cn9VarArr[0];
            }
            if (dq9Var != null) {
                cn9 cn9Var = (cn9) dq9Var.f;
                cn9 cn9Var2 = (cn9) obj.f;
                if (cn9Var == null) {
                    if (cn9Var2 == null && dq9Var.b == 0 && obj.b == 0 && ((String) dq9Var.d) == null && ((String) obj.d) == null && dq9Var.a == obj.a) {
                        String str = (String) dq9Var.c;
                        String str2 = (String) obj.c;
                        if (str != null ? str.equals(str2) : str2 == null) {
                            if (((tq4) dq9Var.e) == ((tq4) obj.e)) {
                                i = nextSpanTransition;
                                dq9Var = dq9Var;
                            }
                        }
                    }
                    arrayList.add(s(charSequence.subSequence(i2, i).toString(), dq9Var));
                    i2 = i;
                } else {
                    if (cn9Var == cn9Var2) {
                        i = nextSpanTransition;
                        dq9Var = dq9Var;
                    }
                    arrayList.add(s(charSequence.subSequence(i2, i).toString(), dq9Var));
                    i2 = i;
                }
            }
            dq9Var = obj;
            i = nextSpanTransition;
            dq9Var = dq9Var;
        }
        String charSequence3 = charSequence.subSequence(i2, length).toString();
        dq9 dq9Var2 = dq9Var;
        if (dq9Var == null) {
            dq9Var2 = new Object();
        }
        arrayList.add(s(charSequence3, dq9Var2));
        if (arrayList.size() == 1) {
            return arrayList.get(0);
        }
        urc urcVar2 = new urc();
        urcVar2.texts = arrayList;
        return urcVar2;
    }

    public static boolean g(Editable editable, int i, int i2) {
        int length;
        if (editable == null) {
            length = 0;
        } else {
            length = editable.length();
        }
        int max = Math.max(0, Math.min(i, length));
        int max2 = Math.max(0, Math.min(i2, length));
        if (max < max2 && qp8.B(editable)) {
            while (max < max2) {
                int nextSpanTransition = editable.nextSpanTransition(max, max2, tq4.class);
                if (((tq4[]) editable.getSpans(max, nextSpanTransition, tq4.class)).length != 0) {
                    max = nextSpanTransition;
                }
            }
            return true;
        }
        return false;
    }

    public static boolean h(Editable editable, int i, int i2) {
        int length;
        if (editable == null) {
            length = 0;
        } else {
            length = editable.length();
        }
        int max = Math.max(0, Math.min(i, length));
        int max2 = Math.max(0, Math.min(i2, length));
        if (max < max2 && qp8.B(editable)) {
            while (max < max2) {
                int nextSpanTransition = editable.nextSpanTransition(max, max2, gff.class);
                if (((gff[]) editable.getSpans(max, nextSpanTransition, gff.class)).length != 0) {
                    max = nextSpanTransition;
                }
            }
            return true;
        }
        return false;
    }

    public static boolean i(int i, int i2, int i3, CharSequence charSequence) {
        int length;
        if (charSequence == null) {
            length = 0;
        } else {
            length = charSequence.length();
        }
        int max = Math.max(0, Math.min(i, length));
        int max2 = Math.max(0, Math.min(i2, length));
        if (max >= max2 || !(charSequence instanceof Spanned)) {
            return false;
        }
        Spanned spanned = (Spanned) charSequence;
        while (max < max2) {
            int nextSpanTransition = spanned.nextSpanTransition(max, max2, rte.class);
            if ((e(spanned, max, nextSpanTransition) & i3) == 0) {
                return false;
            }
            max = nextSpanTransition;
        }
        return true;
    }

    public static boolean j(urc urcVar) {
        if (urcVar == null || (urcVar instanceof isc)) {
            return true;
        }
        if (urcVar instanceof ssc) {
            String str = ((ssc) urcVar).text_plain;
            if (str == null || str.isEmpty()) {
                return true;
            }
            return false;
        } else if (urcVar instanceof esc) {
            return false;
        } else {
            if (urcVar instanceof osc) {
                String str2 = ((osc) urcVar).source;
                if (str2 == null || str2.isEmpty()) {
                    return true;
                }
                return false;
            } else if (urcVar instanceof dsc) {
                ArrayList<urc> arrayList = ((dsc) urcVar).texts;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    urc urcVar2 = arrayList.get(i);
                    i++;
                    if (!j(urcVar2)) {
                        return false;
                    }
                }
                return true;
            } else if (urcVar instanceof gsc) {
                gsc gscVar = (gsc) urcVar;
                if (j(gscVar.new_text) && j(gscVar.old_text)) {
                    return true;
                }
                return false;
            } else {
                return j(urcVar.text);
            }
        }
    }

    public static gff k(String str) {
        ?? obj = new Object();
        obj.a = 1024;
        return new gff(str, obj);
    }

    public static String l(urc urcVar) {
        if (urcVar == null || (urcVar instanceof isc)) {
            return "";
        }
        if (urcVar instanceof ssc) {
            String str = ((ssc) urcVar).text_plain;
            if (str == null) {
                return "";
            }
            return str;
        } else if (urcVar instanceof esc) {
            String str2 = ((esc) urcVar).alt;
            if (str2 == null) {
                return "";
            }
            return str2;
        } else if (urcVar instanceof osc) {
            return " ";
        } else {
            if (urcVar instanceof dsc) {
                StringBuilder sb = new StringBuilder();
                ArrayList<urc> arrayList = ((dsc) urcVar).texts;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    urc urcVar2 = arrayList.get(i);
                    i++;
                    sb.append(l(urcVar2));
                }
                return sb.toString();
            } else if (urcVar instanceof gsc) {
                gsc gscVar = (gsc) urcVar;
                String l = l(gscVar.new_text);
                if (j(gscVar.new_text)) {
                    return l(gscVar.old_text);
                }
                return l;
            } else {
                return l(urcVar.text);
            }
        }
    }

    public static void m(Editable editable, int i, int i2) {
        int length = editable.length();
        int max = Math.max(0, Math.min(i, length));
        int max2 = Math.max(0, Math.min(i2, length));
        if (max < max2) {
            for (tq4 tq4Var : (tq4[]) editable.getSpans(max, max2, tq4.class)) {
                editable.removeSpan(tq4Var);
            }
        }
    }

    public static void n(Editable editable, int i, int i2) {
        gff[] gffVarArr;
        int length = editable.length();
        int max = Math.max(0, Math.min(i, length));
        int max2 = Math.max(0, Math.min(i2, length));
        if (max < max2) {
            for (gff gffVar : (gff[]) editable.getSpans(max, max2, gff.class)) {
                int spanStart = editable.getSpanStart(gffVar);
                int spanEnd = editable.getSpanEnd(gffVar);
                editable.removeSpan(gffVar);
                if (spanStart < max) {
                    editable.setSpan(k(gffVar.getURL()), spanStart, max, 33);
                }
                if (spanEnd > max2) {
                    editable.setSpan(k(gffVar.getURL()), max2, spanEnd, 33);
                }
            }
        }
    }

    public static void o(Spannable spannable, int i, int i2, int i3, boolean z, wjc wjcVar) {
        rte[] rteVarArr;
        int i4;
        int length = spannable.length();
        int max = Math.max(0, Math.min(i, length));
        int max2 = Math.max(0, Math.min(i2, length));
        if (max < max2) {
            for (rte rteVar : (rte[]) spannable.getSpans(max, max2, rte.class)) {
                int spanStart = spannable.getSpanStart(rteVar);
                int spanEnd = spannable.getSpanEnd(rteVar);
                int i5 = rteVar.b.a;
                spannable.removeSpan(rteVar);
                c(spannable, spanStart, max, i5, wjcVar);
                c(spannable, max2, spanEnd, i5, wjcVar);
                int max3 = Math.max(spanStart, max);
                int min = Math.min(spanEnd, max2);
                if (z) {
                    i4 = i5 | i3;
                } else {
                    i4 = i5 & (~i3);
                }
                c(spannable, max3, min, i4, wjcVar);
            }
            if (z) {
                while (max < max2) {
                    int nextSpanTransition = spannable.nextSpanTransition(max, max2, rte.class);
                    if (e(spannable, max, nextSpanTransition) == 0) {
                        c(spannable, max, nextSpanTransition, i3, wjcVar);
                    }
                    max = nextSpanTransition;
                }
            }
        }
    }

    public static rte p(int i, wjc wjcVar) {
        boolean z;
        ?? obj = new Object();
        obj.a = i;
        if (!(wjcVar instanceof ulc) && !(wjcVar instanceof qlc) && !(wjcVar instanceof vkc) && !(wjcVar instanceof wkc) && !(wjcVar instanceof xkc) && !(wjcVar instanceof ykc) && !(wjcVar instanceof zkc) && !(wjcVar instanceof alc) && !(wjcVar instanceof blc)) {
            z = false;
        } else {
            z = true;
        }
        obj.e = z;
        return new rte(obj, 0);
    }

    public static int q(int i, int i2, CharSequence charSequence) {
        int i3 = 0;
        for (int i4 = 0; i4 < 9; i4++) {
            int i5 = a[i4];
            if (i(i, i2, i5, charSequence)) {
                i3 |= i5;
            }
        }
        return i3;
    }

    public static SpannableStringBuilder r(urc urcVar, wjc wjcVar, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        a(spannableStringBuilder, urcVar, 0, wjcVar, z);
        return spannableStringBuilder;
    }

    public static urc s(String str, dq9 dq9Var) {
        urc urcVar;
        cn9 cn9Var = (cn9) dq9Var.f;
        if (cn9Var != null) {
            return cn9Var.a;
        }
        if (((String) dq9Var.d) != null) {
            ?? urcVar2 = new urc();
            urcVar2.source = (String) dq9Var.d;
            return urcVar2;
        }
        long j = dq9Var.b;
        if (j != 0) {
            ?? urcVar3 = new urc();
            urcVar3.document_id = j;
            if (str == null) {
                str = "";
            }
            urcVar3.alt = str;
            urcVar = urcVar3;
        } else {
            ?? urcVar4 = new urc();
            urcVar4.text_plain = str;
            urcVar = urcVar4;
        }
        int i = dq9Var.a;
        urc urcVar5 = urcVar;
        if ((i & 1) != 0) {
            urc urcVar6 = new urc();
            urcVar6.text = urcVar;
            urcVar5 = urcVar6;
        }
        urc urcVar7 = urcVar5;
        if ((i & 2) != 0) {
            urc urcVar8 = new urc();
            urcVar8.text = urcVar5;
            urcVar7 = urcVar8;
        }
        urc urcVar9 = urcVar7;
        if ((i & 16) != 0) {
            urc urcVar10 = new urc();
            urcVar10.text = urcVar7;
            urcVar9 = urcVar10;
        }
        urc urcVar11 = urcVar9;
        if ((i & 8) != 0) {
            urc urcVar12 = new urc();
            urcVar12.text = urcVar9;
            urcVar11 = urcVar12;
        }
        urc urcVar13 = urcVar11;
        if ((i & 4) != 0) {
            urc urcVar14 = new urc();
            urcVar14.text = urcVar11;
            urcVar13 = urcVar14;
        }
        urc urcVar15 = urcVar13;
        if ((i & 256) != 0) {
            urc urcVar16 = new urc();
            urcVar16.text = urcVar13;
            urcVar15 = urcVar16;
        }
        urc urcVar17 = urcVar15;
        if ((i & 16384) != 0) {
            urc urcVar18 = new urc();
            urcVar18.text = urcVar15;
            urcVar17 = urcVar18;
        }
        urc urcVar19 = urcVar17;
        if ((32768 & i) != 0) {
            urc urcVar20 = new urc();
            urcVar20.text = urcVar17;
            urcVar19 = urcVar20;
        }
        urc urcVar21 = urcVar19;
        if ((i & 65536) != 0) {
            urc urcVar22 = new urc();
            urcVar22.text = urcVar19;
            urcVar21 = urcVar22;
        }
        urc urcVar23 = urcVar21;
        if (((String) dq9Var.c) != null) {
            urc urcVar24 = new urc();
            urcVar24.text = urcVar21;
            urcVar24.url = (String) dq9Var.c;
            urcVar23 = urcVar24;
        }
        tq4 tq4Var = (tq4) dq9Var.e;
        if (tq4Var != null) {
            sec secVar = tq4Var.b;
            ?? urcVar25 = new urc();
            urcVar25.text = urcVar23;
            urcVar25.flags = secVar.flags;
            urcVar25.relative = secVar.relative;
            urcVar25.short_time = secVar.short_time;
            urcVar25.long_time = secVar.long_time;
            urcVar25.short_date = secVar.short_date;
            urcVar25.long_date = secVar.long_date;
            urcVar25.day_of_week = secVar.day_of_week;
            urcVar25.date = secVar.date;
            return urcVar25;
        }
        return urcVar23;
    }
}
