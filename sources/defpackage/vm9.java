package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public abstract class vm9 {
    public static void A(java.util.ArrayList r31, java.util.ArrayList r32, java.util.HashMap r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vm9.A(java.util.ArrayList, java.util.ArrayList, java.util.HashMap):void");
    }

    public static hm0 B(um9 um9Var, boolean z) {
        wjc jkcVar;
        if (z) {
            jkcVar = new olc();
        } else {
            jkcVar = new jkc();
        }
        ArrayList l3 = om9.l3(jkcVar);
        ArrayList arrayList = um9Var.e;
        int size = arrayList.size();
        CharSequence charSequence = null;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            um9 um9Var2 = (um9) obj;
            if (!um9Var2.b) {
                if ("figcaption".equals(um9Var2.a)) {
                    charSequence = w(um9Var2);
                } else {
                    boolean equals = "video".equals(um9Var2.a);
                    if (equals || "img".equals(um9Var2.a)) {
                        long E = E(um9Var2.a("src"));
                        if (E > 0) {
                            wjc y = y(E, equals, um9Var2.b("data-spoiler"));
                            J(y);
                            l3.add(y);
                        }
                    }
                }
            }
        }
        if (l3.isEmpty()) {
            return null;
        }
        if (l3.size() == 1) {
            wjc wjcVar = (wjc) l3.get(0);
            if (charSequence != null && charSequence.length() > 0) {
                I(wjcVar, charSequence);
            }
            return new hm0(wjcVar, 0, 0);
        }
        J(jkcVar);
        if (charSequence != null && charSequence.length() > 0) {
            I(jkcVar, charSequence);
        }
        return new hm0(jkcVar, 0, 0);
    }

    public static int C(int i, String str) {
        if (str != null) {
            try {
                return Integer.parseInt(str.trim());
            } catch (Exception unused) {
                return i;
            }
        }
        return i;
    }

    public static void D(um9 um9Var, ArrayList arrayList, int i, boolean z) {
        int i2;
        boolean z2;
        String a;
        ArrayList arrayList2;
        int i3;
        int i4 = i + 1;
        ArrayList arrayList3 = um9Var.e;
        int size = arrayList3.size();
        int i5 = 1;
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList3.get(i6);
            i6++;
            um9 um9Var2 = (um9) obj;
            if (!um9Var2.b && "li".equals(um9Var2.a)) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = um9Var2.e;
                int size2 = arrayList5.size();
                int i7 = 0;
                while (i7 < size2) {
                    int i8 = i7 + 1;
                    um9 um9Var3 = (um9) arrayList5.get(i7);
                    if (!um9Var3.b && ("ul".equals(um9Var3.a) || "ol".equals(um9Var3.a))) {
                        arrayList4.add(um9Var3);
                    } else if (um9Var3.b) {
                        spannableStringBuilder.append((CharSequence) q(um9Var3.c));
                    } else {
                        arrayList2 = arrayList5;
                        i3 = size2;
                        h(spannableStringBuilder, um9Var3, 0, null, 0L);
                        arrayList5 = arrayList2;
                        i7 = i8;
                        size2 = i3;
                    }
                    arrayList2 = arrayList5;
                    i3 = size2;
                    arrayList5 = arrayList2;
                    i7 = i8;
                    size2 = i3;
                }
                ?? tLObject = new TLObject();
                tLObject.text = eq9.f(L(spannableStringBuilder));
                if (z) {
                    i2 = i5;
                } else {
                    i2 = 0;
                }
                hm0 hm0Var = new hm0(tLObject, i4, i2);
                if (!um9Var2.b("data-checkbox") && ((a = um9Var2.a("class")) == null || !a.toLowerCase().contains("checkbox"))) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                hm0Var.e = z2;
                hm0Var.f = um9Var2.b("data-checked");
                arrayList.add(hm0Var);
                int size3 = arrayList4.size();
                int i9 = 0;
                while (i9 < size3) {
                    Object obj2 = arrayList4.get(i9);
                    i9++;
                    um9 um9Var4 = (um9) obj2;
                    D(um9Var4, arrayList, i4, "ol".equals(um9Var4.a));
                }
                i5++;
            }
        }
    }

    public static long E(String str) {
        if (str != null) {
            try {
                return Long.parseLong(str.trim());
            } catch (Exception unused) {
                return 0L;
            }
        }
        return 0L;
    }

    public static void F(StringBuilder sb, ArrayList arrayList, int[] iArr, int i, int i2, int i3, int i4, int i5, wc4 wc4Var, boolean z, int i6, HashMap hashMap) {
        int i7;
        ArrayList arrayList2;
        boolean z2;
        String str;
        f47 f47Var;
        boolean z3;
        String str2;
        boolean z4;
        String str3;
        String str4;
        StringBuilder sb2 = sb;
        ArrayList arrayList3 = arrayList;
        int i8 = i;
        wc4 wc4Var2 = wc4Var;
        int i9 = i6;
        ArrayList arrayList4 = wc4Var2.a;
        while (true) {
            int i10 = iArr[0];
            if (i10 <= i8) {
                hm0 hm0Var = (hm0) arrayList3.get(i10);
                if (hm0Var.i) {
                    if (!z) {
                        iArr[0] = iArr[0] + 1;
                    } else {
                        return;
                    }
                } else {
                    SpannableStringBuilder spannableStringBuilder = null;
                    if (hm0Var.k.size() > i9) {
                        wc4Var2.d(sb2);
                        Long l = (Long) ((hm0) arrayList3.get(iArr[0])).k.get(i9);
                        long longValue = l.longValue();
                        int i11 = iArr[0];
                        while (true) {
                            int i12 = i11 + 1;
                            if (i12 > i8) {
                                break;
                            }
                            hm0 hm0Var2 = (hm0) arrayList3.get(i12);
                            if (hm0Var2.k.size() <= i9 || ((Long) hm0Var2.k.get(i9)).longValue() != longValue) {
                                break;
                            }
                            i11 = i12;
                        }
                        sb2.append("<blockquote>");
                        int i13 = i11;
                        wc4 wc4Var3 = new wc4((byte) 2);
                        F(sb2, arrayList3, iArr, i13, i2, i3, i4, i5, wc4Var3, z, i9 + 1, hashMap);
                        wc4Var3.d(sb2);
                        if (hashMap != null) {
                            spannableStringBuilder = k((urc) hashMap.get(l));
                        }
                        c(sb2, spannableStringBuilder);
                        sb2.append("</blockquote>");
                        i8 = i;
                        i9 = i6;
                    } else {
                        if (om9.C3(hm0Var)) {
                            wc4Var2.d(sb2);
                            hm0 hm0Var3 = (hm0) arrayList3.get(iArr[0]);
                            if (((mkc) hm0Var3.b).open) {
                                str4 = "<details open>";
                            } else {
                                str4 = "<details>";
                            }
                            sb2.append(str4);
                            sb2.append("<summary>");
                            g(sb2, K(hm0Var3, iArr[0], i2, i3, i4, i5));
                            sb2.append("</summary>");
                            iArr[0] = iArr[0] + 1;
                            wc4 wc4Var4 = new wc4((byte) 2);
                            F(sb2, arrayList3, iArr, i, i2, i3, i4, i5, wc4Var4, true, i6, hashMap);
                            arrayList2 = arrayList3;
                            i7 = i;
                            wc4Var4.d(sb2);
                            int i14 = iArr[0];
                            if (i14 <= i7 && i14 < arrayList2.size() && ((hm0) arrayList2.get(iArr[0])).i) {
                                iArr[0] = iArr[0] + 1;
                            }
                            sb2.append("</details>");
                        } else {
                            i7 = i;
                            arrayList2 = arrayList3;
                            boolean z5 = true;
                            if (hm0Var.c > 0 && l(hm0Var.b) != null) {
                                int i15 = hm0Var.c;
                                if (hm0Var.d > 0) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                while (arrayList4.size() > i15) {
                                    wc4Var2.c(sb2);
                                }
                                while (true) {
                                    str3 = "<ul>";
                                    if (arrayList4.size() >= i15) {
                                        break;
                                    }
                                    if (z4) {
                                        str3 = "<ol>";
                                    }
                                    sb2.append(str3);
                                    arrayList4.add(Boolean.valueOf(z4));
                                }
                                if (!arrayList4.isEmpty() && ((Boolean) c50.g(1, arrayList4)).booleanValue() != z4) {
                                    wc4Var2.c(sb2);
                                    if (z4) {
                                        str3 = "<ol>";
                                    }
                                    sb2.append(str3);
                                    arrayList4.add(Boolean.valueOf(z4));
                                }
                                sb2.append("<li>");
                                g(sb2, K(hm0Var, iArr[0], i2, i3, i4, i5));
                                sb2.append("</li>");
                                iArr[0] = iArr[0] + 1;
                            } else {
                                wc4Var2.d(sb2);
                                int i16 = iArr[0];
                                wjc wjcVar = hm0Var.b;
                                if (wjcVar instanceof nkc) {
                                    sb2.append("<hr>");
                                } else if (wjcVar instanceof hkc) {
                                    hkc hkcVar = (hkc) wjcVar;
                                    sb2.append("<div class=\"button-row\"");
                                    if (hkcVar.align_left) {
                                        sb2.append(" data-align=\"left\"");
                                    } else if (hkcVar.align_center) {
                                        sb2.append(" data-align=\"center\"");
                                    } else if (hkcVar.align_right) {
                                        sb2.append(" data-align=\"right\"");
                                    } else {
                                        sb2.append(" data-align=\"fill\"");
                                    }
                                    sb2.append(">");
                                    ArrayList<TL_keyboard.PageButton> arrayList5 = hkcVar.buttons;
                                    if (arrayList5 != null) {
                                        int size = arrayList5.size();
                                        int i17 = 0;
                                        while (i17 < size) {
                                            TL_keyboard.PageButton pageButton = arrayList5.get(i17);
                                            i17++;
                                            TL_keyboard.PageButton pageButton2 = pageButton;
                                            if (pageButton2 != null) {
                                                d(sb2, pageButton2.text, pageButton2.type, pageButton2.style);
                                            }
                                        }
                                    }
                                    sb2.append("</div>");
                                } else if (wjcVar instanceof slc) {
                                    H(sb2, (slc) wjcVar);
                                } else if (wjcVar instanceof jlc) {
                                    G(sb2, "img", ((jlc) wjcVar).photo_id, hm0Var.g, wjcVar);
                                    sb2 = sb;
                                } else if (wjcVar instanceof wlc) {
                                    sb2 = sb;
                                    G(sb2, "video", ((wlc) wjcVar).video_id, hm0Var.g, wjcVar);
                                } else if (wjcVar instanceof zjc) {
                                    sb2 = sb;
                                    G(sb2, "audio", ((zjc) wjcVar).audio_id, hm0Var.g, wjcVar);
                                } else if (wjcVar instanceof okc) {
                                    sb2 = sb;
                                    G(sb2, "document", ((okc) wjcVar).document_id, hm0Var.g, wjcVar);
                                } else {
                                    sb2 = sb;
                                    String str5 = "<figcaption>";
                                    if (om9.G3(wjcVar)) {
                                        if (wjcVar instanceof olc) {
                                            str = "slideshow";
                                        } else {
                                            str = "collage";
                                        }
                                        sb2.append("<div class=\"");
                                        sb2.append(str);
                                        sb2.append("\">");
                                        ArrayList l3 = om9.l3(wjcVar);
                                        if (l3 != null) {
                                            int i18 = 0;
                                            while (i18 < l3.size()) {
                                                wjc wjcVar2 = (wjc) l3.get(i18);
                                                ArrayList arrayList6 = hm0Var.h;
                                                if (arrayList6 != null && i18 < arrayList6.size()) {
                                                    f47Var = (f47) hm0Var.h.get(i18);
                                                } else {
                                                    f47Var = null;
                                                }
                                                if (wjcVar2 instanceof wlc) {
                                                    z3 = z5;
                                                    long j = ((wlc) wjcVar2).video_id;
                                                    if (j != 0) {
                                                        str2 = str5;
                                                        i(sb2, "video", j, f47Var, wjcVar2);
                                                    } else {
                                                        str2 = str5;
                                                    }
                                                } else {
                                                    z3 = z5;
                                                    str2 = str5;
                                                    if (wjcVar2 instanceof jlc) {
                                                        long j2 = ((jlc) wjcVar2).photo_id;
                                                        if (j2 != 0) {
                                                            sb2 = sb;
                                                            i(sb2, "img", j2, f47Var, wjcVar2);
                                                            i18++;
                                                            str5 = str2;
                                                            z5 = z3;
                                                        }
                                                    }
                                                }
                                                sb2 = sb;
                                                i18++;
                                                str5 = str2;
                                                z5 = z3;
                                            }
                                        }
                                        String str6 = str5;
                                        SpannableStringBuilder o = o(wjcVar);
                                        if (o != null && o.length() > 0) {
                                            sb2.append(str6);
                                            g(sb2, o);
                                            sb2.append("</figcaption>");
                                        }
                                        sb2.append("</div>");
                                    } else if (wjcVar instanceof elc) {
                                        elc elcVar = (elc) wjcVar;
                                        SpannableStringBuilder o2 = o(elcVar);
                                        if (o2 != null && o2.length() > 0) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        if (z2) {
                                            sb2.append("<figure>");
                                        }
                                        sb2.append("<location");
                                        if (elcVar.geo != null) {
                                            sb2.append(" lat=\"");
                                            sb2.append(elcVar.geo.lat);
                                            sb2.append('\"');
                                            sb2.append(" long=\"");
                                            sb2.append(elcVar.geo._long);
                                            sb2.append('\"');
                                            if (elcVar.geo.access_hash != 0) {
                                                sb2.append(" access=\"");
                                                sb2.append(elcVar.geo.access_hash);
                                                sb2.append('\"');
                                            }
                                        }
                                        if (elcVar.zoom != 0) {
                                            sb2.append(" zoom=\"");
                                            sb2.append(elcVar.zoom);
                                            sb2.append('\"');
                                        }
                                        if (elcVar.w != 0) {
                                            sb2.append(" w=\"");
                                            sb2.append(elcVar.w);
                                            sb2.append('\"');
                                        }
                                        if (elcVar.h != 0) {
                                            sb2.append(" h=\"");
                                            sb2.append(elcVar.h);
                                            sb2.append('\"');
                                        }
                                        sb2.append(" />");
                                        if (z2) {
                                            sb2.append("<figcaption>");
                                            g(sb2, o2);
                                            sb2.append("</figcaption></figure>");
                                        }
                                    } else {
                                        String l2 = l(wjcVar);
                                        if (l2 == null) {
                                            SpannableStringBuilder o3 = o(wjcVar);
                                            if (o3 != null && o3.length() > 0) {
                                                sb2.append("<p>");
                                                g(sb2, o3);
                                                sb2.append("</p>");
                                            }
                                        } else if (wjcVar instanceof llc) {
                                            String str7 = ((llc) wjcVar).language;
                                            if (!TextUtils.isEmpty(str7)) {
                                                sb2.append("<pre language=\"");
                                                sb2.append(s(str7));
                                                sb2.append("\">");
                                            } else {
                                                sb2.append("<pre>");
                                            }
                                            g(sb2, K(hm0Var, i16, i2, i3, i4, i5));
                                            sb2.append("</pre>");
                                        } else if (wjcVar instanceof mlc) {
                                            sb2.append("<blockquote class=\"pull\">");
                                            g(sb2, K(hm0Var, i16, i2, i3, i4, i5));
                                            c(sb2, k(((mlc) wjcVar).caption_text));
                                            sb2.append("</blockquote>");
                                        } else if (wjcVar instanceof dkc) {
                                            dkc dkcVar = (dkc) wjcVar;
                                            if (dkcVar.collapsed) {
                                                sb2.append("<blockquote collapsed>");
                                            } else {
                                                sb2.append("<blockquote>");
                                            }
                                            g(sb2, K(hm0Var, i16, i2, i3, i4, i5));
                                            c(sb2, k(dkcVar.caption_text));
                                            sb2.append("</blockquote>");
                                        } else {
                                            sb2.append('<');
                                            sb2.append(l2);
                                            sb2.append('>');
                                            g(sb2, K(hm0Var, i16, i2, i3, i4, i5));
                                            sb2.append("</");
                                            sb2.append(l2);
                                            sb2.append('>');
                                        }
                                    }
                                    iArr[0] = iArr[0] + 1;
                                    wc4Var2 = wc4Var;
                                }
                                iArr[0] = iArr[0] + 1;
                                wc4Var2 = wc4Var;
                            }
                        }
                        i9 = i6;
                        arrayList3 = arrayList2;
                        i8 = i7;
                    }
                }
            } else {
                return;
            }
        }
    }

    public static void G(StringBuilder sb, String str, long j, f47 f47Var, wjc wjcVar) {
        boolean z;
        if (j != 0) {
            SpannableStringBuilder o = o(wjcVar);
            if (o != null && o.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                sb.append("<figure>");
            }
            i(sb, str, j, f47Var, wjcVar);
            if (z) {
                sb.append("<figcaption>");
                g(sb, o);
                sb.append("</figcaption></figure>");
            }
        }
    }

    public static void H(StringBuilder sb, slc slcVar) {
        SpannableStringBuilder spannableStringBuilder;
        ArrayList<kmc> arrayList;
        String str;
        String str2;
        String str3;
        sb.append("<table");
        if (slcVar.bordered) {
            sb.append(" border=\"1\"");
        }
        if (slcVar.striped || slcVar.compact) {
            sb.append(" class=\"");
            if (slcVar.striped) {
                sb.append("striped");
            }
            if (slcVar.striped && slcVar.compact) {
                sb.append(' ');
            }
            if (slcVar.compact) {
                sb.append("compact");
            }
            sb.append('\"');
        }
        sb.append('>');
        urc urcVar = slcVar.title;
        if (urcVar != null) {
            spannableStringBuilder = eq9.r(urcVar, null, true);
        } else {
            spannableStringBuilder = null;
        }
        if (spannableStringBuilder != null && spannableStringBuilder.length() > 0) {
            sb.append("<caption>");
            g(sb, spannableStringBuilder);
            sb.append("</caption>");
        }
        ArrayList<lmc> arrayList2 = slcVar.rows;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                lmc lmcVar = arrayList2.get(i);
                i++;
                lmc lmcVar2 = lmcVar;
                sb.append("<tr>");
                if (lmcVar2 != null && (arrayList = lmcVar2.cells) != null) {
                    int size2 = arrayList.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        kmc kmcVar = arrayList.get(i2);
                        i2++;
                        kmc kmcVar2 = kmcVar;
                        if (kmcVar2 != null) {
                            if (kmcVar2.header) {
                                str = "th";
                            } else {
                                str = "td";
                            }
                            sb.append('<');
                            sb.append(str);
                            int i3 = kmcVar2.colspan;
                            if (i3 <= 1) {
                                i3 = 0;
                            }
                            if (i3 > 0) {
                                sb.append(" colspan=\"");
                                sb.append(i3);
                                sb.append('\"');
                            }
                            int i4 = kmcVar2.rowspan;
                            if (i4 <= 1) {
                                i4 = 0;
                            }
                            if (i4 > 0) {
                                sb.append(" rowspan=\"");
                                sb.append(i4);
                                sb.append('\"');
                            }
                            if (kmcVar2.align_right) {
                                str2 = "right";
                            } else if (kmcVar2.align_center) {
                                str2 = "center";
                            } else {
                                str2 = null;
                            }
                            if (str2 != null) {
                                sb.append(" align=\"");
                                sb.append(str2);
                                sb.append('\"');
                            }
                            if (kmcVar2.valign_bottom) {
                                str3 = "bottom";
                            } else if (kmcVar2.valign_middle) {
                                str3 = "middle";
                            } else {
                                str3 = null;
                            }
                            if (str3 != null) {
                                sb.append(" valign=\"");
                                sb.append(str3);
                                sb.append('\"');
                            }
                            sb.append('>');
                            g(sb, gqe.h(kmcVar2));
                            sb.append("</");
                            sb.append(str);
                            sb.append('>');
                        }
                    }
                }
                sb.append("</tr>");
            }
        }
        sb.append("</table>");
    }

    public static void I(wjc wjcVar, CharSequence charSequence) {
        ?? tLObject = new TLObject();
        tLObject.text = eq9.f(charSequence);
        tLObject.credit = new urc();
        wjcVar.caption = tLObject;
    }

    public static void J(wjc wjcVar) {
        ?? tLObject = new TLObject();
        tLObject.text = new urc();
        tLObject.credit = new urc();
        wjcVar.caption = tLObject;
    }

    public static CharSequence K(hm0 hm0Var, int i, int i2, int i3, int i4, int i5) {
        CharSequence z;
        int i6;
        int i7;
        boolean C3 = om9.C3(hm0Var);
        wjc wjcVar = hm0Var.b;
        if (C3) {
            z = eq9.r(((mkc) wjcVar).title, null, true);
        } else {
            z = cq9.z(wjcVar);
        }
        if (z == null) {
            z = "";
        }
        int length = z.length();
        if (i == i2) {
            i6 = Math.max(0, Math.min(i4, length));
        } else {
            i6 = 0;
        }
        if (i == i3) {
            i7 = Math.max(0, Math.min(i5, length));
        } else {
            i7 = length;
        }
        if (i6 > i7) {
            int i8 = i6;
            i6 = i7;
            i7 = i8;
        }
        if (i6 == 0 && i7 == length) {
            return z;
        }
        return z.subSequence(i6, i7);
    }

    public static CharSequence L(SpannableStringBuilder spannableStringBuilder) {
        char charAt;
        int length = spannableStringBuilder.length();
        int i = 0;
        while (i < length && ((charAt = spannableStringBuilder.charAt(i)) == ' ' || charAt == '\n' || charAt == '\t' || charAt == '\r')) {
            i++;
        }
        while (length > i) {
            char charAt2 = spannableStringBuilder.charAt(length - 1);
            if (charAt2 != ' ' && charAt2 != '\n' && charAt2 != '\t' && charAt2 != '\r') {
                break;
            }
            length--;
        }
        if (i == 0 && length == spannableStringBuilder.length()) {
            return spannableStringBuilder;
        }
        return spannableStringBuilder.subSequence(i, length);
    }

    public static void a(hm0 hm0Var, ArrayList arrayList) {
        if (hm0Var != null) {
            arrayList.add(hm0Var);
        }
    }

    public static void b(ArrayList arrayList, wjc wjcVar, um9 um9Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        e(spannableStringBuilder, um9Var, 0, null, 0L);
        cq9.b(wjcVar, L(spannableStringBuilder));
        arrayList.add(new hm0(wjcVar, 0, 0));
    }

    public static void c(StringBuilder sb, SpannableStringBuilder spannableStringBuilder) {
        if (spannableStringBuilder != null && spannableStringBuilder.length() != 0) {
            sb.append("<cite>");
            g(sb, spannableStringBuilder);
            sb.append("</cite>");
        }
    }

    public static void d(StringBuilder sb, urc urcVar, TL_keyboard.InlineButtonType inlineButtonType, src srcVar) {
        String str;
        if (!cn9.c(inlineButtonType)) {
            return;
        }
        sb.append("<button");
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            sb.append(" data-type=\"url\" data-url=\"");
            sb.append(s(((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url));
            sb.append("\"");
        } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            sb.append(" data-type=\"copy\" data-copy-text=\"");
            sb.append(s(((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text));
            sb.append("\"");
        } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            sb.append(" data-type=\"user-profile\" data-user-id=\"");
            sb.append(((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType).user_id);
            sb.append("\"");
        }
        if (srcVar != null) {
            if (srcVar.bg_primary) {
                str = "primary";
            } else if (srcVar.bg_danger) {
                str = "danger";
            } else if (srcVar.bg_success) {
                str = "success";
            } else {
                str = "default";
            }
            qp8.A(" data-style=\"", str, "\"", sb);
        }
        sb.append(">");
        g(sb, eq9.r(urcVar, null, true));
        sb.append("</button>");
    }

    public static void e(SpannableStringBuilder spannableStringBuilder, um9 um9Var, int i, String str, long j) {
        SpannableStringBuilder spannableStringBuilder2;
        int i2;
        String str2;
        long j2;
        ArrayList arrayList = um9Var.e;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            um9 um9Var2 = (um9) obj;
            if (um9Var2.b) {
                spannableStringBuilder2 = spannableStringBuilder;
                i2 = i;
                str2 = str;
                j2 = j;
                j(spannableStringBuilder2, q(um9Var2.c), i2, str2, j2);
            } else {
                spannableStringBuilder2 = spannableStringBuilder;
                i2 = i;
                str2 = str;
                j2 = j;
                h(spannableStringBuilder2, um9Var2, i2, str2, j2);
            }
            spannableStringBuilder = spannableStringBuilder2;
            i = i2;
            str = str2;
            j = j2;
        }
    }

    public static void f(SpannableStringBuilder spannableStringBuilder, um9 um9Var) {
        SpannableStringBuilder spannableStringBuilder2;
        ArrayList arrayList = um9Var.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            um9 um9Var2 = (um9) obj;
            if (um9Var2.b) {
                spannableStringBuilder2 = spannableStringBuilder;
                j(spannableStringBuilder2, q(um9Var2.c), 0, null, 0L);
            } else {
                spannableStringBuilder2 = spannableStringBuilder;
                if (!"cite".equals(um9Var2.a)) {
                    h(spannableStringBuilder2, um9Var2, 0, null, 0L);
                }
            }
            spannableStringBuilder = spannableStringBuilder2;
        }
    }

    public static void g(java.lang.StringBuilder r22, java.lang.CharSequence r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vm9.g(java.lang.StringBuilder, java.lang.CharSequence):void");
    }

    public static void h(SpannableStringBuilder spannableStringBuilder, um9 um9Var, int i, String str, long j) {
        int i2;
        String str2;
        int i3;
        long j2;
        TL_keyboard.InlineButtonType v;
        if ("button".equals(um9Var.a) && (v = v(um9Var)) != null) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            e(spannableStringBuilder2, um9Var, i, str, j);
            if (spannableStringBuilder2.length() > 0) {
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                TL_iv.textButton textbutton = new TL_iv.textButton();
                textbutton.text = eq9.f(spannableStringBuilder2);
                textbutton.type = v;
                textbutton.style = u(um9Var);
                spannableStringBuilder.setSpan(new cn9(textbutton), length, spannableStringBuilder.length(), 33);
                return;
            }
            return;
        }
        String str3 = um9Var.a;
        str3.getClass();
        char c = 65535;
        switch (str3.hashCode()) {
            case -1999048254:
                if (str3.equals("spoiler")) {
                    c = 0;
                    break;
                }
                break;
            case -891985998:
                if (str3.equals("strike")) {
                    c = 1;
                    break;
                }
                break;
            case -891980137:
                if (str3.equals("strong")) {
                    c = 2;
                    break;
                }
                break;
            case 97:
                if (str3.equals("a")) {
                    c = 3;
                    break;
                }
                break;
            case 98:
                if (str3.equals("b")) {
                    c = 4;
                    break;
                }
                break;
            case 105:
                if (str3.equals("i")) {
                    c = 5;
                    break;
                }
                break;
            case 115:
                if (str3.equals("s")) {
                    c = 6;
                    break;
                }
                break;
            case 117:
                if (str3.equals("u")) {
                    c = 7;
                    break;
                }
                break;
            case 3152:
                if (str3.equals("br")) {
                    c = '\b';
                    break;
                }
                break;
            case 3240:
                if (str3.equals("em")) {
                    c = '\t';
                    break;
                }
                break;
            case 3712:
                if (str3.equals("tt")) {
                    c = '\n';
                    break;
                }
                break;
            case 99339:
                if (str3.equals("del")) {
                    c = 11;
                    break;
                }
                break;
            case 114240:
                if (str3.equals("sub")) {
                    c = '\f';
                    break;
                }
                break;
            case 114254:
                if (str3.equals("sup")) {
                    c = '\r';
                    break;
                }
                break;
            case 3059181:
                if (str3.equals("code")) {
                    c = 14;
                    break;
                }
                break;
            case 3344077:
                if (str3.equals("mark")) {
                    c = 15;
                    break;
                }
                break;
            case 1438365596:
                if (str3.equals("animated-emoji")) {
                    c = 16;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                i2 = i | 256;
                str2 = str;
                j2 = j;
                break;
            case 1:
            case 6:
            case 11:
                i2 = i | 8;
                str2 = str;
                j2 = j;
                break;
            case 2:
            case 4:
                i2 = i | 1;
                str2 = str;
                j2 = j;
                break;
            case 3:
                String a = um9Var.a("href");
                if (a != null) {
                    str2 = a;
                    i2 = i;
                    j2 = j;
                    break;
                }
                i2 = i;
                str2 = str;
                j2 = j;
            case 5:
            case '\t':
                i2 = i | 2;
                str2 = str;
                j2 = j;
                break;
            case 7:
                i2 = i | 16;
                str2 = str;
                j2 = j;
                break;
            case '\b':
                j(spannableStringBuilder, "\n", i, str, j);
                return;
            case '\n':
            case 14:
                i2 = i | 4;
                str2 = str;
                j2 = j;
                break;
            case '\f':
                i2 = i | 16384;
                str2 = str;
                j2 = j;
                break;
            case '\r':
                i3 = 32768;
                i2 = i3 | i;
                str2 = str;
                j2 = j;
                break;
            case 15:
                i3 = 65536;
                i2 = i3 | i;
                str2 = str;
                j2 = j;
                break;
            case 16:
                String a2 = um9Var.a("data-document-id");
                if (a2 != null) {
                    try {
                        j2 = Long.parseLong(a2.trim());
                        i2 = i;
                        str2 = str;
                        break;
                    } catch (Exception unused) {
                    }
                }
                i2 = i;
                str2 = str;
                j2 = j;
                break;
            default:
                i2 = i;
                str2 = str;
                j2 = j;
                break;
        }
        if (um9Var.e.isEmpty() && !um9Var.b) {
            return;
        }
        e(spannableStringBuilder, um9Var, i2, str2, j2);
    }

    public static void i(StringBuilder sb, String str, long j, f47 f47Var, wjc wjcVar) {
        sb.append('<');
        sb.append(str);
        sb.append(" src=\"");
        sb.append(j);
        sb.append('\"');
        if (f47Var != null) {
            if (f47Var.j > 0) {
                sb.append(" width=\"");
                sb.append(f47Var.j);
                sb.append('\"');
            }
            if (f47Var.k > 0) {
                sb.append(" height=\"");
                sb.append(f47Var.k);
                sb.append('\"');
            }
        }
        if ((wjcVar instanceof jlc) && ((jlc) wjcVar).spoiler) {
            sb.append(" data-spoiler=\"1\"");
        }
        if ((wjcVar instanceof wlc) && ((wlc) wjcVar).spoiler) {
            sb.append(" data-spoiler=\"1\"");
        }
        sb.append(" />");
    }

    public static void j(SpannableStringBuilder spannableStringBuilder, String str, int i, String str2, long j) {
        if (str.length() != 0) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) str);
            int length2 = spannableStringBuilder.length();
            if (j != 0) {
                spannableStringBuilder.setSpan(new pn(j, (Paint.FontMetricsInt) null), length, length2, 33);
            }
            if (i != 0) {
                ?? obj = new Object();
                obj.a = i & 114975;
                spannableStringBuilder.setSpan(new rte(obj, pm.M(oia.S0)), length, length2, 33);
            }
            if (str2 != null) {
                spannableStringBuilder.setSpan(eq9.k(str2), length, length2, 33);
            }
        }
    }

    public static SpannableStringBuilder k(urc urcVar) {
        if (urcVar != null && !(urcVar instanceof isc)) {
            SpannableStringBuilder r = eq9.r(urcVar, null, true);
            if (r.length() > 0) {
                return r;
            }
        }
        return null;
    }

    public static String l(wjc wjcVar) {
        if (wjcVar instanceof wkc) {
            return "h1";
        }
        if (wjcVar instanceof xkc) {
            return "h2";
        }
        if (wjcVar instanceof ykc) {
            return "h3";
        }
        if (wjcVar instanceof zkc) {
            return "h4";
        }
        if (wjcVar instanceof alc) {
            return "h5";
        }
        if (wjcVar instanceof blc) {
            return "h6";
        }
        if ((wjcVar instanceof dkc) || (wjcVar instanceof mlc)) {
            return "blockquote";
        }
        if (wjcVar instanceof llc) {
            return "pre";
        }
        if (wjcVar instanceof tkc) {
            return "footer";
        }
        if (wjcVar instanceof ilc) {
            return "p";
        }
        return null;
    }

    public static defpackage.hm0 m(defpackage.um9 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vm9.m(um9):hm0");
    }

    public static hm0 n(um9 um9Var, boolean z) {
        long E = E(um9Var.a("src"));
        if (E <= 0) {
            return null;
        }
        wjc y = y(E, z, um9Var.b("data-spoiler"));
        J(y);
        return new hm0(y, 0, 0);
    }

    public static SpannableStringBuilder o(wjc wjcVar) {
        ylc ylcVar;
        urc urcVar;
        if (wjcVar != null && (ylcVar = wjcVar.caption) != null && (urcVar = ylcVar.text) != null) {
            SpannableStringBuilder r = eq9.r(urcVar, null, true);
            if (r.length() > 0) {
                return r;
            }
        }
        return null;
    }

    public static void p(um9 um9Var, slc slcVar) {
        boolean z;
        String lowerCase;
        int indexOf;
        ArrayList arrayList = um9Var.e;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            um9 um9Var2 = (um9) obj;
            if (!um9Var2.b) {
                String str = um9Var2.a;
                str.getClass();
                int i3 = -1;
                switch (str.hashCode()) {
                    case 3710:
                        if (str.equals("tr")) {
                            i3 = i;
                            break;
                        }
                        break;
                    case 110157846:
                        if (str.equals("tbody")) {
                            i3 = 1;
                            break;
                        }
                        break;
                    case 110277346:
                        if (str.equals("tfoot")) {
                            i3 = 2;
                            break;
                        }
                        break;
                    case 110326868:
                        if (str.equals("thead")) {
                            i3 = 3;
                            break;
                        }
                        break;
                    case 552573414:
                        if (str.equals("caption")) {
                            i3 = 4;
                            break;
                        }
                        break;
                }
                switch (i3) {
                    case 0:
                        ArrayList<lmc> arrayList2 = slcVar.rows;
                        lmc lmcVar = new lmc();
                        lmcVar.cells = new ArrayList<>();
                        ArrayList arrayList3 = um9Var2.e;
                        int size2 = arrayList3.size();
                        int i4 = i;
                        while (i4 < size2) {
                            Object obj2 = arrayList3.get(i4);
                            i4++;
                            um9 um9Var3 = (um9) obj2;
                            if (!um9Var3.b) {
                                if ("td".equals(um9Var3.a) || "th".equals(um9Var3.a)) {
                                    ?? tLObject = new TLObject();
                                    tLObject.colspan = C(i, um9Var3.a("colspan"));
                                    tLObject.rowspan = C(i, um9Var3.a("rowspan"));
                                    gqe.d(tLObject, w(um9Var3));
                                    if (!"th".equals(um9Var3.a) && !um9Var3.b("header")) {
                                        z = i;
                                    } else {
                                        z = 1;
                                    }
                                    gqe.l(tLObject, z);
                                    String a = um9Var3.a("align");
                                    if (a == null) {
                                        String a2 = um9Var3.a("style");
                                        if (a2 != null && (indexOf = (lowerCase = a2.toLowerCase()).indexOf("text-align")) >= 0) {
                                            if (lowerCase.indexOf("center", indexOf) >= 0) {
                                                a = "center";
                                            } else if (lowerCase.indexOf("right", indexOf) >= 0) {
                                                a = "right";
                                            }
                                        }
                                        a = null;
                                    }
                                    if ("center".equalsIgnoreCase(a)) {
                                        gqe.k(tLObject, 1);
                                    } else if ("right".equalsIgnoreCase(a)) {
                                        gqe.k(tLObject, 2);
                                    }
                                    String a3 = um9Var3.a("valign");
                                    if ("middle".equalsIgnoreCase(a3)) {
                                        gqe.m(tLObject, 1);
                                    } else if ("bottom".equalsIgnoreCase(a3)) {
                                        gqe.m(tLObject, 2);
                                    }
                                    lmcVar.cells.add(tLObject);
                                }
                            }
                            i = 0;
                        }
                        if (lmcVar.cells.isEmpty()) {
                            lmcVar.cells.add(gqe.f());
                        }
                        arrayList2.add(lmcVar);
                        break;
                    case 1:
                    case 2:
                    case 3:
                        p(um9Var2, slcVar);
                        break;
                    case 4:
                        slcVar.title = eq9.f(w(um9Var2));
                        break;
                }
                i = 0;
            }
        }
    }

    public static String q(String str) {
        String str2;
        int parseInt;
        if (str == null) {
            return "";
        }
        if (str.indexOf(38) < 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        int i = 0;
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if (charAt != '&') {
                sb.append(charAt);
            } else {
                int i2 = i + 1;
                int indexOf = str.indexOf(59, i2);
                if (indexOf >= 0 && indexOf - i <= 12) {
                    String substring = str.substring(i2, indexOf);
                    char c = 65535;
                    switch (substring.hashCode()) {
                        case 3309:
                            if (substring.equals("gt")) {
                                c = 0;
                                break;
                            }
                            break;
                        case 3464:
                            if (substring.equals("lt")) {
                                c = 1;
                                break;
                            }
                            break;
                        case 96708:
                            if (substring.equals("amp")) {
                                c = 2;
                                break;
                            }
                            break;
                        case 3000915:
                            if (substring.equals("apos")) {
                                c = 3;
                                break;
                            }
                            break;
                        case 3374865:
                            if (substring.equals("nbsp")) {
                                c = 4;
                                break;
                            }
                            break;
                        case 3482377:
                            if (substring.equals("quot")) {
                                c = 5;
                                break;
                            }
                            break;
                    }
                    switch (c) {
                        case 0:
                            str2 = ">";
                            break;
                        case 1:
                            str2 = "<";
                            break;
                        case 2:
                            str2 = "&";
                            break;
                        case 3:
                            str2 = "'";
                            break;
                        case 4:
                            str2 = " ";
                            break;
                        case 5:
                            str2 = "\"";
                            break;
                        default:
                            str2 = null;
                            if (substring.length() > 1 && substring.charAt(0) == '#') {
                                try {
                                    if (substring.charAt(1) != 'x' && substring.charAt(1) != 'X') {
                                        parseInt = Integer.parseInt(substring.substring(1));
                                    } else {
                                        parseInt = Integer.parseInt(substring.substring(2), 16);
                                    }
                                    str2 = new String(Character.toChars(parseInt));
                                    break;
                                } catch (Exception unused) {
                                    break;
                                }
                            }
                            break;
                    }
                    if (str2 != null) {
                        sb.append(str2);
                        i = indexOf;
                    } else {
                        sb.append(charAt);
                    }
                } else {
                    sb.append(charAt);
                }
            }
            i++;
        }
        return sb.toString();
    }

    public static void r(StringBuilder sb, CharSequence charSequence, int i, int i2) {
        while (i < i2) {
            char charAt = charSequence.charAt(i);
            if (charAt == '\n') {
                sb.append("<br>");
            } else if (charAt == '<') {
                sb.append("&lt;");
            } else if (charAt == '>') {
                sb.append("&gt;");
            } else if (charAt == '&') {
                sb.append("&amp;");
            } else {
                sb.append(charAt);
            }
            i++;
        }
    }

    public static String s(String str) {
        if (str == null) {
            return "";
        }
        return str.replace("&", "&amp;").replace("\"", "&quot;").replace("<", "&lt;").replace(">", "&gt;");
    }

    public static void t(ArrayList arrayList, SpannableStringBuilder spannableStringBuilder) {
        if (spannableStringBuilder != null && !x(spannableStringBuilder.toString())) {
            ?? tLObject = new TLObject();
            tLObject.text = eq9.f(L(spannableStringBuilder));
            arrayList.add(new hm0(tLObject, 0, 0));
        }
    }

    public static src u(um9 um9Var) {
        ?? tLObject = new TLObject();
        String a = um9Var.a("data-style");
        tLObject.bg_primary = "primary".equals(a);
        tLObject.bg_danger = "danger".equals(a);
        tLObject.bg_success = "success".equals(a);
        return tLObject;
    }

    public static TL_keyboard.InlineButtonType v(um9 um9Var) {
        String a = um9Var.a("data-type");
        if ("url".equals(a)) {
            String a2 = um9Var.a("data-url");
            if (!TextUtils.isEmpty(a2)) {
                TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                tL_inlineButtonTypeUrl.url = a2;
                return tL_inlineButtonTypeUrl;
            }
            return null;
        } else if ("copy".equals(a)) {
            String a3 = um9Var.a("data-copy-text");
            if (!TextUtils.isEmpty(a3)) {
                TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                tL_inlineButtonTypeCopy.copy_text = a3;
                return tL_inlineButtonTypeCopy;
            }
            return null;
        } else if ("user-profile".equals(a)) {
            long E = E(um9Var.a("data-user-id"));
            if (E > 0) {
                TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
                tL_inlineButtonTypeUserProfile.user_id = E;
                return tL_inlineButtonTypeUserProfile;
            }
            return null;
        } else {
            return null;
        }
    }

    public static CharSequence w(um9 um9Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        e(spannableStringBuilder, um9Var, 0, null, 0L);
        return L(spannableStringBuilder);
    }

    public static boolean x(String str) {
        if (str == null) {
            return true;
        }
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\t' && charAt != '\r' && charAt != 160) {
                return false;
            }
        }
        return true;
    }

    public static wjc y(long j, boolean z, boolean z2) {
        if (z) {
            ?? tLObject = new TLObject();
            if (j <= 0) {
                j = 0;
            }
            tLObject.video_id = j;
            tLObject.spoiler = z2;
            return tLObject;
        }
        ?? tLObject2 = new TLObject();
        if (j <= 0) {
            j = 0;
        }
        tLObject2.photo_id = j;
        tLObject2.spoiler = z2;
        return tLObject2;
    }

    public static java.util.ArrayList z(java.lang.String r16, java.util.HashMap r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vm9.z(java.lang.String, java.util.HashMap):java.util.ArrayList");
    }
}
