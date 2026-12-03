package defpackage;

import android.text.Spanned;
import android.text.TextUtils;
public abstract class e73 {
    public static void a(osb osbVar, StringBuilder sb) {
        if (osbVar != null) {
            if ((osbVar.a & 768) > 0) {
                sb.append("<spoiler>");
            }
            if ((osbVar.a & 1) > 0) {
                sb.append("<b>");
            }
            if ((osbVar.a & 2) > 0) {
                sb.append("<i>");
            }
            if ((osbVar.a & 16) > 0) {
                sb.append("<u>");
            }
            if ((osbVar.a & 8) > 0) {
                sb.append("<s>");
            }
            if ((osbVar.a & 4) > 0) {
                sb.append("<code>");
            }
            if ((osbVar.a & 128) > 0 && osbVar.d != null) {
                sb.append("<a href=\"");
                sb.append(osbVar.d.url);
                sb.append("\">");
            }
        }
    }

    public static void b(osb osbVar, StringBuilder sb) {
        if (osbVar != null) {
            if ((osbVar.a & 128) > 0 && osbVar.d != null) {
                sb.append("</a>");
            }
            if ((osbVar.a & 4) > 0) {
                sb.append("</code>");
            }
            if ((osbVar.a & 8) > 0) {
                sb.append("</s>");
            }
            if ((osbVar.a & 16) > 0) {
                sb.append("</u>");
            }
            if ((osbVar.a & 2) > 0) {
                sb.append("</i>");
            }
            if ((osbVar.a & 1) > 0) {
                sb.append("</b>");
            }
            if ((osbVar.a & 768) > 0) {
                sb.append("</spoiler>");
            }
        }
    }

    public static String c(Spanned spanned) {
        int i;
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        String str2;
        int i6;
        String str3;
        StringBuilder sb = new StringBuilder();
        int length = spanned.length();
        int i7 = 0;
        while (i7 < length) {
            int nextSpanTransition = spanned.nextSpanTransition(i7, length, a79.class);
            if (nextSpanTransition < 0) {
                nextSpanTransition = length;
            }
            a79[] a79VarArr = (a79[]) spanned.getSpans(i7, nextSpanTransition, a79.class);
            if (a79VarArr != null) {
                for (a79 a79Var : a79VarArr) {
                    if (a79Var.e) {
                        str3 = "<blockquote collapsed>";
                    } else {
                        str3 = "<blockquote>";
                    }
                    sb.append(str3);
                }
            }
            while (i7 < nextSpanTransition) {
                int nextSpanTransition2 = spanned.nextSpanTransition(i7, nextSpanTransition, psb.class);
                if (nextSpanTransition2 < 0) {
                    nextSpanTransition2 = nextSpanTransition;
                }
                psb[] psbVarArr = (psb[]) spanned.getSpans(i7, nextSpanTransition2, psb.class);
                String str4 = "<pre>";
                if (psbVarArr != null) {
                    for (psb psbVar : psbVarArr) {
                        if (psbVar != null) {
                            a(psbVar.b, sb);
                        }
                    }
                }
                while (i7 < nextSpanTransition2) {
                    int nextSpanTransition3 = spanned.nextSpanTransition(i7, nextSpanTransition2, hec.class);
                    if (nextSpanTransition3 < 0) {
                        nextSpanTransition3 = nextSpanTransition2;
                    }
                    hec[] hecVarArr = (hec[]) spanned.getSpans(i7, nextSpanTransition3, hec.class);
                    String str5 = "\">";
                    if (hecVarArr != null) {
                        for (hec hecVar : hecVarArr) {
                            a(hecVar.a, sb);
                            sb.append("<a href=\"");
                            sb.append(hecVar.getURL());
                            sb.append("\">");
                        }
                    }
                    while (i7 < nextSpanTransition3) {
                        int nextSpanTransition4 = spanned.nextSpanTransition(i7, nextSpanTransition3, eec.class);
                        if (nextSpanTransition4 < 0) {
                            nextSpanTransition4 = nextSpanTransition3;
                        }
                        eec[] eecVarArr = (eec[]) spanned.getSpans(i7, nextSpanTransition4, eec.class);
                        if (eecVarArr != null) {
                            for (eec eecVar : eecVarArr) {
                                if (eecVar != null) {
                                    sb.append(str4);
                                }
                            }
                        }
                        while (i7 < nextSpanTransition4) {
                            int nextSpanTransition5 = spanned.nextSpanTransition(i7, nextSpanTransition4, zl2.class);
                            int i8 = length;
                            if (nextSpanTransition5 < 0) {
                                i = nextSpanTransition4;
                            } else {
                                i = nextSpanTransition5;
                            }
                            zl2[] zl2VarArr = (zl2[]) spanned.getSpans(i7, i, zl2.class);
                            int i9 = i7;
                            int i10 = nextSpanTransition;
                            if (zl2VarArr != null) {
                                int i11 = 0;
                                while (i11 < zl2VarArr.length) {
                                    zl2 zl2Var = zl2VarArr[i11];
                                    if (zl2Var != null) {
                                        String str6 = zl2Var.a;
                                        if (TextUtils.isEmpty(str6)) {
                                            sb.append(str4);
                                        } else {
                                            i6 = i11;
                                            np8.z("<pre lang=\"", str6, str5, sb);
                                            i11 = i6 + 1;
                                        }
                                    }
                                    i6 = i11;
                                    i11 = i6 + 1;
                                }
                            }
                            int i12 = i9;
                            while (i12 < i) {
                                int nextSpanTransition6 = spanned.nextSpanTransition(i12, i, om.class);
                                int i13 = i;
                                if (nextSpanTransition6 >= 0) {
                                    i = nextSpanTransition6;
                                }
                                om[] omVarArr = (om[]) spanned.getSpans(i12, i, om.class);
                                int i14 = i12;
                                int i15 = nextSpanTransition2;
                                if (omVarArr != null) {
                                    int i16 = 0;
                                    while (i16 < omVarArr.length) {
                                        om omVar = omVarArr[i16];
                                        int i17 = i16;
                                        if (omVar != null && !omVar.standard) {
                                            str2 = str4;
                                            sb.append("<animated-emoji data-document-id=\"" + omVar.documentId + str5);
                                        } else {
                                            str2 = str4;
                                        }
                                        i16 = i17 + 1;
                                        str4 = str2;
                                    }
                                }
                                String str7 = str4;
                                int i18 = i14;
                                while (i18 < i) {
                                    char charAt = spanned.charAt(i18);
                                    if (charAt == '\n') {
                                        sb.append("<br>");
                                    } else if (charAt == '<') {
                                        sb.append("&lt;");
                                    } else if (charAt == '>') {
                                        sb.append("&gt;");
                                    } else if (charAt == '&') {
                                        sb.append("&amp;");
                                    } else {
                                        i2 = i18;
                                        i3 = nextSpanTransition3;
                                        if (charAt >= 55296 && charAt <= 57343) {
                                            if (charAt < 56320 && (i5 = i2 + 1) < i) {
                                                str = str5;
                                                char charAt2 = spanned.charAt(i5);
                                                if (charAt2 >= 56320 && charAt2 <= 57343) {
                                                    sb.append("&#");
                                                    sb.append(((charAt - 55296) << 10) | 65536 | (charAt2 - 56320));
                                                    sb.append(";");
                                                    i4 = i5;
                                                    i18 = i4 + 1;
                                                    nextSpanTransition3 = i3;
                                                    str5 = str;
                                                }
                                                i4 = i2;
                                                i18 = i4 + 1;
                                                nextSpanTransition3 = i3;
                                                str5 = str;
                                            }
                                            str = str5;
                                            i4 = i2;
                                            i18 = i4 + 1;
                                            nextSpanTransition3 = i3;
                                            str5 = str;
                                        } else {
                                            str = str5;
                                            if (charAt <= '~' && charAt >= ' ') {
                                                if (charAt == ' ') {
                                                    i4 = i2;
                                                    while (true) {
                                                        int i19 = i4 + 1;
                                                        if (i19 >= i || spanned.charAt(i19) != ' ') {
                                                            break;
                                                        }
                                                        sb.append("&nbsp;");
                                                        i4 = i19;
                                                    }
                                                    sb.append(' ');
                                                    i18 = i4 + 1;
                                                    nextSpanTransition3 = i3;
                                                    str5 = str;
                                                } else {
                                                    sb.append(charAt);
                                                }
                                            } else {
                                                sb.append("&#");
                                                sb.append((int) charAt);
                                                sb.append(";");
                                            }
                                            i4 = i2;
                                            i18 = i4 + 1;
                                            nextSpanTransition3 = i3;
                                            str5 = str;
                                        }
                                    }
                                    i2 = i18;
                                    i3 = nextSpanTransition3;
                                    str = str5;
                                    i4 = i2;
                                    i18 = i4 + 1;
                                    nextSpanTransition3 = i3;
                                    str5 = str;
                                }
                                int i20 = nextSpanTransition3;
                                String str8 = str5;
                                if (omVarArr != null) {
                                    for (om omVar2 : omVarArr) {
                                        if (omVar2 != null && !omVar2.standard) {
                                            sb.append("</animated-emoji>");
                                        }
                                    }
                                }
                                i12 = i;
                                i = i13;
                                nextSpanTransition2 = i15;
                                str4 = str7;
                                nextSpanTransition3 = i20;
                                str5 = str8;
                            }
                            int i21 = i;
                            int i22 = nextSpanTransition2;
                            String str9 = str4;
                            int i23 = nextSpanTransition3;
                            String str10 = str5;
                            if (zl2VarArr != null) {
                                for (zl2 zl2Var2 : zl2VarArr) {
                                    if (zl2Var2 != null) {
                                        sb.append("</pre>");
                                    }
                                }
                            }
                            length = i8;
                            nextSpanTransition = i10;
                            i7 = i21;
                            nextSpanTransition2 = i22;
                            str4 = str9;
                            nextSpanTransition3 = i23;
                            str5 = str10;
                        }
                        int i24 = length;
                        int i25 = nextSpanTransition;
                        int i26 = nextSpanTransition2;
                        String str11 = str4;
                        int i27 = nextSpanTransition3;
                        String str12 = str5;
                        if (eecVarArr != null) {
                            for (eec eecVar2 : eecVarArr) {
                                if (eecVar2 != null) {
                                    sb.append("</pre>");
                                }
                            }
                        }
                        i7 = nextSpanTransition4;
                        length = i24;
                        nextSpanTransition = i25;
                        nextSpanTransition2 = i26;
                        str4 = str11;
                        nextSpanTransition3 = i27;
                        str5 = str12;
                    }
                    int i28 = length;
                    int i29 = nextSpanTransition;
                    int i30 = nextSpanTransition2;
                    String str13 = str4;
                    int i31 = nextSpanTransition3;
                    if (hecVarArr != null) {
                        for (hec hecVar2 : hecVarArr) {
                            sb.append("</a>");
                            b(hecVar2.a, sb);
                        }
                    }
                    length = i28;
                    nextSpanTransition = i29;
                    nextSpanTransition2 = i30;
                    str4 = str13;
                    i7 = i31;
                }
                int i32 = length;
                int i33 = nextSpanTransition;
                int i34 = nextSpanTransition2;
                if (psbVarArr != null) {
                    for (psb psbVar2 : psbVarArr) {
                        if (psbVar2 != null) {
                            b(psbVar2.b, sb);
                        }
                    }
                }
                length = i32;
                nextSpanTransition = i33;
                i7 = i34;
            }
            int i35 = length;
            int i36 = nextSpanTransition;
            if (a79VarArr != null) {
                for (int length2 = a79VarArr.length - 1; length2 >= 0; length2--) {
                    sb.append("</blockquote>");
                }
            }
            length = i35;
            i7 = i36;
        }
        return sb.toString();
    }
}
