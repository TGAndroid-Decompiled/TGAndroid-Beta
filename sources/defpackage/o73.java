package defpackage;

import android.text.Spanned;
import android.text.TextUtils;
public abstract class o73 {
    public static void a(fvb fvbVar, StringBuilder sb) {
        if (fvbVar != null) {
            if ((fvbVar.a & 768) > 0) {
                sb.append("<spoiler>");
            }
            if ((fvbVar.a & 1) > 0) {
                sb.append("<b>");
            }
            if ((fvbVar.a & 2) > 0) {
                sb.append("<i>");
            }
            if ((fvbVar.a & 16) > 0) {
                sb.append("<u>");
            }
            if ((fvbVar.a & 8) > 0) {
                sb.append("<s>");
            }
            if ((fvbVar.a & 4) > 0) {
                sb.append("<code>");
            }
            if ((fvbVar.a & 128) > 0 && fvbVar.d != null) {
                sb.append("<a href=\"");
                sb.append(fvbVar.d.url);
                sb.append("\">");
            }
        }
    }

    public static void b(fvb fvbVar, StringBuilder sb) {
        if (fvbVar != null) {
            if ((fvbVar.a & 128) > 0 && fvbVar.d != null) {
                sb.append("</a>");
            }
            if ((fvbVar.a & 4) > 0) {
                sb.append("</code>");
            }
            if ((fvbVar.a & 8) > 0) {
                sb.append("</s>");
            }
            if ((fvbVar.a & 16) > 0) {
                sb.append("</u>");
            }
            if ((fvbVar.a & 2) > 0) {
                sb.append("</i>");
            }
            if ((fvbVar.a & 1) > 0) {
                sb.append("</b>");
            }
            if ((fvbVar.a & 768) > 0) {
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
            int nextSpanTransition = spanned.nextSpanTransition(i7, length, y99.class);
            if (nextSpanTransition < 0) {
                nextSpanTransition = length;
            }
            y99[] y99VarArr = (y99[]) spanned.getSpans(i7, nextSpanTransition, y99.class);
            if (y99VarArr != null) {
                for (y99 y99Var : y99VarArr) {
                    if (y99Var.e) {
                        str3 = "<blockquote collapsed>";
                    } else {
                        str3 = "<blockquote>";
                    }
                    sb.append(str3);
                }
            }
            while (i7 < nextSpanTransition) {
                int nextSpanTransition2 = spanned.nextSpanTransition(i7, nextSpanTransition, gvb.class);
                if (nextSpanTransition2 < 0) {
                    nextSpanTransition2 = nextSpanTransition;
                }
                gvb[] gvbVarArr = (gvb[]) spanned.getSpans(i7, nextSpanTransition2, gvb.class);
                String str4 = "<pre>";
                if (gvbVarArr != null) {
                    for (gvb gvbVar : gvbVarArr) {
                        if (gvbVar != null) {
                            a(gvbVar.b, sb);
                        }
                    }
                }
                while (i7 < nextSpanTransition2) {
                    int nextSpanTransition3 = spanned.nextSpanTransition(i7, nextSpanTransition2, ygc.class);
                    if (nextSpanTransition3 < 0) {
                        nextSpanTransition3 = nextSpanTransition2;
                    }
                    ygc[] ygcVarArr = (ygc[]) spanned.getSpans(i7, nextSpanTransition3, ygc.class);
                    String str5 = "\">";
                    if (ygcVarArr != null) {
                        for (ygc ygcVar : ygcVarArr) {
                            a(ygcVar.a, sb);
                            sb.append("<a href=\"");
                            sb.append(ygcVar.getURL());
                            sb.append("\">");
                        }
                    }
                    while (i7 < nextSpanTransition3) {
                        int nextSpanTransition4 = spanned.nextSpanTransition(i7, nextSpanTransition3, vgc.class);
                        if (nextSpanTransition4 < 0) {
                            nextSpanTransition4 = nextSpanTransition3;
                        }
                        vgc[] vgcVarArr = (vgc[]) spanned.getSpans(i7, nextSpanTransition4, vgc.class);
                        if (vgcVarArr != null) {
                            for (vgc vgcVar : vgcVarArr) {
                                if (vgcVar != null) {
                                    sb.append(str4);
                                }
                            }
                        }
                        while (i7 < nextSpanTransition4) {
                            int nextSpanTransition5 = spanned.nextSpanTransition(i7, nextSpanTransition4, im2.class);
                            int i8 = length;
                            if (nextSpanTransition5 < 0) {
                                i = nextSpanTransition4;
                            } else {
                                i = nextSpanTransition5;
                            }
                            im2[] im2VarArr = (im2[]) spanned.getSpans(i7, i, im2.class);
                            int i9 = i7;
                            int i10 = nextSpanTransition;
                            if (im2VarArr != null) {
                                int i11 = 0;
                                while (i11 < im2VarArr.length) {
                                    im2 im2Var = im2VarArr[i11];
                                    if (im2Var != null) {
                                        String str6 = im2Var.a;
                                        if (TextUtils.isEmpty(str6)) {
                                            sb.append(str4);
                                        } else {
                                            i6 = i11;
                                            js8.z("<pre lang=\"", str6, str5, sb);
                                            i11 = i6 + 1;
                                        }
                                    }
                                    i6 = i11;
                                    i11 = i6 + 1;
                                }
                            }
                            int i12 = i9;
                            while (i12 < i) {
                                int nextSpanTransition6 = spanned.nextSpanTransition(i12, i, bn.class);
                                int i13 = i;
                                if (nextSpanTransition6 >= 0) {
                                    i = nextSpanTransition6;
                                }
                                bn[] bnVarArr = (bn[]) spanned.getSpans(i12, i, bn.class);
                                int i14 = i12;
                                int i15 = nextSpanTransition2;
                                if (bnVarArr != null) {
                                    int i16 = 0;
                                    while (i16 < bnVarArr.length) {
                                        bn bnVar = bnVarArr[i16];
                                        int i17 = i16;
                                        if (bnVar != null && !bnVar.standard) {
                                            str2 = str4;
                                            sb.append("<animated-emoji data-document-id=\"" + bnVar.documentId + str5);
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
                                if (bnVarArr != null) {
                                    for (bn bnVar2 : bnVarArr) {
                                        if (bnVar2 != null && !bnVar2.standard) {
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
                            if (im2VarArr != null) {
                                for (im2 im2Var2 : im2VarArr) {
                                    if (im2Var2 != null) {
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
                        if (vgcVarArr != null) {
                            for (vgc vgcVar2 : vgcVarArr) {
                                if (vgcVar2 != null) {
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
                    if (ygcVarArr != null) {
                        for (ygc ygcVar2 : ygcVarArr) {
                            sb.append("</a>");
                            b(ygcVar2.a, sb);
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
                if (gvbVarArr != null) {
                    for (gvb gvbVar2 : gvbVarArr) {
                        if (gvbVar2 != null) {
                            b(gvbVar2.b, sb);
                        }
                    }
                }
                length = i32;
                nextSpanTransition = i33;
                i7 = i34;
            }
            int i35 = length;
            int i36 = nextSpanTransition;
            if (y99VarArr != null) {
                for (int length2 = y99VarArr.length - 1; length2 >= 0; length2--) {
                    sb.append("</blockquote>");
                }
            }
            length = i35;
            i7 = i36;
        }
        return sb.toString();
    }
}
