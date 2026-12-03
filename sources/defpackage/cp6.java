package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public abstract class cp6 {
    public static final Pattern a = Pattern.compile("^\\[\\^([^\\]]+)\\]:[ \\t]*(.*)$");
    public static final Pattern b = Pattern.compile("\\[\\^([^\\]]+)\\]");
    public static final Pattern c = Pattern.compile("^(\\d+)[.)]\\s");

    public static java.lang.String a(java.lang.String r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cp6.a(java.lang.String):java.lang.String");
    }

    public static TL_iv.RichText b(TL_iv.RichText richText) {
        if (richText == null) {
            return null;
        }
        if (m(richText) <= 8192) {
            return richText;
        }
        String o = o(richText);
        return l(o.substring(0, Math.min(o.length(), 8192)));
    }

    public static void c(ArrayList arrayList, List list) {
        List unmodifiableList;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            dm5 dm5Var = (dm5) it.next();
            arrayList.add(dm5Var);
            ArrayList arrayList2 = dm5Var.f;
            if (arrayList2 == null) {
                unmodifiableList = Collections.EMPTY_LIST;
            } else {
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            c(arrayList, unmodifiableList);
        }
    }

    public static TLRPC.TL_webPage d(u87 u87Var) {
        TLRPC.Document F0;
        File f;
        String str;
        String str2;
        TLRPC.Document F02;
        File f2;
        String str3;
        String str4;
        String str5;
        boolean z;
        boolean g = g(u87Var);
        TLRPC.Message message = u87Var.k;
        String str6 = "";
        if (g) {
            if (message != null && (F02 = u87Var.F0()) != null && (f2 = f(u87Var)) != null && f2.length() <= 2097152) {
                TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = (TLRPC.TL_documentAttributeFilename) pl.W(TLRPC.TL_documentAttributeFilename.class, F02.attributes);
                if (tL_documentAttributeFilename != null) {
                    str3 = tL_documentAttributeFilename.file_name;
                } else {
                    str3 = null;
                }
                TLRPC.TL_webPage tL_webPage = new TLRPC.TL_webPage();
                if (str3 == null) {
                    str4 = "";
                } else {
                    str4 = str3;
                }
                tL_webPage.url = str4;
                if (str3 == null) {
                    str5 = "";
                } else {
                    str5 = str3;
                }
                tL_webPage.display_url = str5;
                if (!TextUtils.isEmpty(str3)) {
                    tL_webPage.flags |= 4;
                    tL_webPage.title = str3;
                }
                TL_iv.TL_page tL_page = new TL_iv.TL_page();
                tL_page.local = f2;
                tL_page.url = tL_webPage.url;
                try {
                    StringBuilder sb = new StringBuilder();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(f2), StandardCharsets.UTF_8));
                    int i = 0;
                    int i2 = 0;
                    TL_iv.pageBlockPreformatted pageblockpreformatted = null;
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        if (readLine.length() > 400) {
                            readLine = readLine.substring(0, 400) + "…";
                        }
                        if (!readLine.startsWith("diff ") && !readLine.startsWith("Index: ")) {
                            z = false;
                        } else {
                            z = true;
                        }
                        boolean startsWith = readLine.startsWith("@@");
                        if (i > 0 && (z || i >= 160 || (i >= 80 && startsWith))) {
                            ArrayList<TL_iv.PageBlock> arrayList = tL_page.blocks;
                            TL_iv.pageBlockPreformatted pageblockpreformatted2 = new TL_iv.pageBlockPreformatted();
                            pageblockpreformatted2.text = l(sb.toString());
                            pageblockpreformatted2.language = str6;
                            pageblockpreformatted2.diff = true;
                            if (pageblockpreformatted != null) {
                                pageblockpreformatted.continuesNext = true;
                                pageblockpreformatted2.continuesPrev = true;
                            }
                            arrayList.add(pageblockpreformatted2);
                            sb.setLength(0);
                            i = 0;
                            pageblockpreformatted = pageblockpreformatted2;
                        }
                        if (z) {
                            str6 = a(readLine);
                        } else if (readLine.startsWith("+++ ") && !readLine.startsWith("+++ /dev/null")) {
                            str6 = a(readLine);
                        }
                        if (i > 0) {
                            sb.append('\n');
                        }
                        sb.append(readLine);
                        i++;
                        int length = readLine.length();
                        for (int i3 = 0; i3 < readLine.length(); i3++) {
                            if (readLine.charAt(i3) == '\t') {
                                length += 3;
                            }
                        }
                        i2 = Math.max(i2, length);
                    }
                    bufferedReader.close();
                    if (i > 0) {
                        ArrayList<TL_iv.PageBlock> arrayList2 = tL_page.blocks;
                        TL_iv.pageBlockPreformatted pageblockpreformatted3 = new TL_iv.pageBlockPreformatted();
                        pageblockpreformatted3.text = l(sb.toString());
                        pageblockpreformatted3.language = str6;
                        pageblockpreformatted3.diff = true;
                        if (pageblockpreformatted != null) {
                            pageblockpreformatted.continuesNext = true;
                            pageblockpreformatted3.continuesPrev = true;
                        }
                        arrayList2.add(pageblockpreformatted3);
                    }
                    if (!tL_page.blocks.isEmpty()) {
                        int i4 = 0;
                        for (int i5 = 0; i5 < tL_page.blocks.size(); i5++) {
                            i4 += o(tL_page.blocks.get(i5).text).length();
                        }
                        for (int i6 = 0; i6 < tL_page.blocks.size(); i6++) {
                            ((TL_iv.pageBlockPreformatted) tL_page.blocks.get(i6)).codeLength = i4;
                            ((TL_iv.pageBlockPreformatted) tL_page.blocks.get(i6)).diffColumns = i2;
                        }
                        tL_webPage.flags |= 1024;
                        tL_webPage.cached_page = tL_page;
                        return tL_webPage;
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                    return null;
                }
            }
        } else if (message != null && (F0 = u87Var.F0()) != null && (f = f(u87Var)) != null && f.length() <= 65536) {
            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename2 = (TLRPC.TL_documentAttributeFilename) pl.W(TLRPC.TL_documentAttributeFilename.class, F0.attributes);
            if (tL_documentAttributeFilename2 != null) {
                str = tL_documentAttributeFilename2.file_name;
            } else {
                str = null;
            }
            TLRPC.TL_webPage tL_webPage2 = new TLRPC.TL_webPage();
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            tL_webPage2.url = str2;
            if (str != null) {
                str6 = str;
            }
            tL_webPage2.display_url = str6;
            if (!TextUtils.isEmpty(str)) {
                tL_webPage2.flags |= 4;
                tL_webPage2.title = str;
            }
            TL_iv.TL_page tL_page2 = new TL_iv.TL_page();
            tL_page2.local = f;
            tL_page2.url = tL_webPage2.url;
            try {
                FileInputStream fileInputStream = new FileInputStream(f);
                byte[] bArr = new byte[(int) f.length()];
                fileInputStream.read(bArr);
                String str7 = new String(bArr, StandardCharsets.UTF_8);
                fileInputStream.close();
                if (str7.length() <= 65536) {
                    String k = k(str7, tL_page2.blocks);
                    if (!TextUtils.isEmpty(k)) {
                        tL_webPage2.flags |= 4;
                        tL_webPage2.title = k;
                    }
                    tL_webPage2.flags |= 1024;
                    tL_webPage2.cached_page = tL_page2;
                    return tL_webPage2;
                }
            } catch (Exception e2) {
                ve4.g(e2, true);
            }
        }
        return null;
    }

    public static int e(int i, CharSequence charSequence) {
        char charAt;
        if (i >= charSequence.length() || (charAt = charSequence.charAt(i)) == '\n' || charAt == ' ') {
            return 0;
        }
        if (charAt != '+' && charAt != '-') {
            return 3;
        }
        int i2 = i + 3;
        if (i2 < charSequence.length() && charSequence.charAt(i + 1) == charAt && charSequence.charAt(i + 2) == charAt && charSequence.charAt(i2) == ' ') {
            return 3;
        }
        if (charAt != '+') {
            return 2;
        }
        return 1;
    }

    public static File f(u87 u87Var) {
        File file;
        TLRPC.Message message = u87Var.k;
        int i = u87Var.K1;
        if (!TextUtils.isEmpty(message.attachPath)) {
            file = new File(u87Var.k.attachPath);
        } else {
            file = null;
        }
        if (file == null || !file.exists()) {
            qe4.H(i);
            file = qe4.O(u87Var.k, false, true);
        }
        if (file == null || !file.exists()) {
            qe4.H(i);
            file = qe4.O(u87Var.k, true, true);
        }
        if (file == null || !file.exists()) {
            return null;
        }
        return file;
    }

    public static boolean g(u87 u87Var) {
        String R0 = u87Var.R0();
        if (!"diff".equalsIgnoreCase(R0) && !"patch".equalsIgnoreCase(R0)) {
            String u1 = u87Var.u1();
            if (u1 != null) {
                String lowerCase = u1.toLowerCase();
                if (!lowerCase.startsWith("text/x-diff") && !lowerCase.startsWith("text/x-patch")) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public static TL_iv.textMath h(String str) {
        String trim;
        TL_iv.textMath textmath = new TL_iv.textMath();
        if (str == null) {
            trim = "";
        } else {
            trim = str.trim();
        }
        textmath.source = trim;
        textmath.tried = true;
        o36 a2 = o36.a(trim, pl.M(20.0f), true);
        if (a2 != null) {
            textmath.w = a2.b;
            textmath.h = a2.c;
            textmath.depth = a2.d;
            textmath.bitmap = a2.a;
        }
        return textmath;
    }

    public static TL_iv.RichText i(TL_iv.RichText richText) {
        if (richText == null) {
            return null;
        }
        if (richText instanceof TL_iv.textConcat) {
            TL_iv.textConcat textconcat = (TL_iv.textConcat) richText;
            for (int i = 0; i < textconcat.texts.size(); i++) {
                ArrayList<TL_iv.RichText> arrayList = textconcat.texts;
                arrayList.set(i, i(arrayList.get(i)));
            }
            return textconcat;
        } else if (richText instanceof bp6) {
            bp6 bp6Var = (bp6) richText;
            TL_iv.textStrike i2 = i(bp6Var.text);
            int i3 = bp6Var.a;
            if ((i3 & 4) != 0) {
                TL_iv.textFixed textfixed = new TL_iv.textFixed();
                textfixed.text = i2;
                i2 = textfixed;
            }
            if ((i3 & 32) != 0) {
                TL_iv.textStrike textstrike = new TL_iv.textStrike();
                textstrike.text = i2;
                i2 = textstrike;
            }
            if ((i3 & 16) != 0) {
                TL_iv.textUnderline textunderline = new TL_iv.textUnderline();
                textunderline.text = i2;
                i2 = textunderline;
            }
            if ((i3 & 64) != 0) {
                TL_iv.textMarked textmarked = new TL_iv.textMarked();
                textmarked.text = i2;
                i2 = textmarked;
            }
            if ((i3 & 128) != 0) {
                TL_iv.textSubscript textsubscript = new TL_iv.textSubscript();
                textsubscript.text = i2;
                i2 = textsubscript;
            }
            if ((i3 & 256) != 0) {
                TL_iv.textSuperscript textsuperscript = new TL_iv.textSuperscript();
                textsuperscript.text = i2;
                i2 = textsuperscript;
            }
            if ((i3 & 2) != 0) {
                TL_iv.textItalic textitalic = new TL_iv.textItalic();
                textitalic.text = i2;
                i2 = textitalic;
            }
            if ((i3 & 1) != 0) {
                TL_iv.textBold textbold = new TL_iv.textBold();
                textbold.text = i2;
                return textbold;
            }
            return i2;
        } else {
            TL_iv.RichText richText2 = richText.text;
            if (richText2 != null) {
                richText.text = i(richText2);
            }
            return richText;
        }
    }

    public static org.telegram.tgnet.tl.TL_iv.RichText j(org.telegram.tgnet.tl.TL_iv.RichText r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cp6.j(org.telegram.tgnet.tl.TL_iv$RichText):org.telegram.tgnet.tl.TL_iv$RichText");
    }

    public static String k(String str, ArrayList arrayList) {
        String[] split;
        TL_iv.RichText richText;
        String substring;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String[] split2 = str.split("\n", -1);
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < split2.length) {
            Matcher matcher = a.matcher(split2[i]);
            if (matcher.matches()) {
                String group = matcher.group(1);
                StringBuilder sb2 = new StringBuilder(matcher.group(2));
                while (true) {
                    i++;
                    while (i < split2.length) {
                        String str2 = split2[i];
                        if (!str2.startsWith("    ") && !str2.startsWith("\t")) {
                            if (!str2.trim().isEmpty()) {
                                break;
                            }
                            int i2 = i + 1;
                            int i3 = i2;
                            while (i3 < split2.length && split2[i3].trim().isEmpty()) {
                                i3++;
                            }
                            if (i3 >= split2.length || (!split2[i3].startsWith("    ") && !split2[i3].startsWith("\t"))) {
                                break;
                            }
                            sb2.append('\n');
                            i = i2;
                        } else {
                            sb2.append('\n');
                            if (str2.startsWith("\t")) {
                                substring = str2.substring(1);
                            } else {
                                substring = str2.substring(4);
                            }
                            sb2.append(substring);
                        }
                    }
                    break;
                }
                linkedHashMap.put(group, sb2.toString().trim());
            } else {
                sb.append(split2[i]);
                if (i < split2.length - 1) {
                    sb.append('\n');
                }
                i++;
            }
        }
        Matcher matcher2 = b.matcher(sb.toString());
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher2.find()) {
            String group2 = matcher2.group(1);
            matcher2.appendReplacement(stringBuffer, Matcher.quoteReplacement("<sup>[\\[" + group2 + "\\]](#fn-" + group2 + ")</sup>"));
        }
        matcher2.appendTail(stringBuffer);
        String stringBuffer2 = stringBuffer.toString();
        List<t94> asList = Arrays.asList(new uib((byte) 0), new uib((byte) 1));
        Pattern pattern = gp6.j;
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        arrayList2.addAll(Arrays.asList(new Object(), new Object(), new Object(), new if0((byte) 0), new Object(), new Object(), new Object(), new Object(), new if0((byte) 1)));
        arrayList3.addAll(Arrays.asList(new yx((byte) 0), new yx((byte) 1)));
        pl.M(18.0f);
        Executors.newCachedThreadPool();
        new Handler(Looper.getMainLooper());
        new HashMap(3);
        arrayList2.add(new Object());
        arrayList2.add(new Object());
        sn2 sn2Var = new sn2((byte) 7);
        if (asList != null) {
            for (t94 t94Var : asList) {
                if (t94Var instanceof uib) {
                    switch (((uib) t94Var).a) {
                        case 0:
                            ((ArrayList) sn2Var.b).add(new Object());
                            continue;
                        default:
                            ((ArrayList) sn2Var.d).add(new il0((byte) 7));
                            continue;
                    }
                }
            }
            sn2Var.f = new em4(arrayList2, arrayList3, (byte) 8);
            ((ArrayList) sn2Var.d).add(new il0((byte) 5));
            ?? obj = new Object();
            LinkedHashSet linkedHashSet = or3.p;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.addAll((ArrayList) sn2Var.d);
            for (Class cls : (LinkedHashSet) sn2Var.e) {
                arrayList4.add(or3.q.get(cls));
            }
            obj.a = arrayList4;
            pt5 pt5Var = (em4) sn2Var.f;
            if (pt5Var == null) {
                pt5Var = new hl2((byte) 23);
            }
            obj.c = pt5Var;
            obj.d = (ArrayList) sn2Var.c;
            ArrayList arrayList5 = (ArrayList) sn2Var.b;
            obj.b = arrayList5;
            pt5Var.g1(new up4(arrayList5, Collections.EMPTY_MAP, (byte) 5));
            ArrayDeque arrayDeque = new ArrayDeque();
            String str3 = null;
            boolean z = false;
            for (String str4 : stringBuffer2.split("\n", -1)) {
                int i4 = 0;
                while (i4 < str4.length() && i4 < 3 && str4.charAt(i4) == ' ') {
                    i4++;
                }
                String substring2 = str4.substring(i4);
                if (z) {
                    if (substring2.startsWith(str3)) {
                        str3 = null;
                        z = false;
                    }
                } else {
                    String str5 = "```";
                    if (!substring2.startsWith("```")) {
                        str5 = "~~~";
                        if (!substring2.startsWith("~~~")) {
                            Matcher matcher3 = c.matcher(str4);
                            if (matcher3.find()) {
                                arrayDeque.add(matcher3.group(1));
                            }
                        }
                    }
                    z = true;
                    str3 = str5;
                }
            }
            yo6 yo6Var = new yo6(arrayList, arrayDeque);
            yo6Var.v(obj.B(stringBuffer2));
            yo6Var.y();
            if (!linkedHashMap.isEmpty()) {
                TL_iv.pageBlockDetails pageblockdetails = new TL_iv.pageBlockDetails();
                String M0 = qf6.M0(2131748937, null);
                TL_iv.textBold textbold = new TL_iv.textBold();
                textbold.text = l(M0);
                pageblockdetails.title = textbold;
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    String str6 = (String) entry.getKey();
                    ArrayList arrayList6 = new ArrayList();
                    yo6 yo6Var2 = new yo6(arrayList6, new ArrayDeque());
                    yo6Var2.v(obj.B((String) entry.getValue()));
                    yo6Var2.y();
                    TL_iv.RichText textconcat = new TL_iv.textConcat();
                    int size = arrayList6.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj2 = arrayList6.get(i5);
                        i5++;
                        TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj2;
                        if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                            richText = ((TL_iv.pageBlockParagraph) pageBlock).text;
                        } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
                            richText = ((TL_iv.pageBlockHeader) pageBlock).text;
                        } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                            richText = ((TL_iv.pageBlockSubheader) pageBlock).text;
                        } else if (pageBlock instanceof TL_iv.pageBlockTitle) {
                            richText = ((TL_iv.pageBlockTitle) pageBlock).text;
                        } else {
                            richText = null;
                        }
                        if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                            if (!textconcat.texts.isEmpty()) {
                                textconcat.texts.add(l("\n\n"));
                            }
                            textconcat.texts.add(richText);
                        }
                    }
                    if (textconcat.texts.isEmpty()) {
                        textconcat = new TL_iv.textEmpty();
                    } else if (textconcat.texts.size() == 1) {
                        textconcat = textconcat.texts.get(0);
                    }
                    TL_iv.RichText b2 = b(textconcat);
                    TL_iv.textAnchor textanchor = new TL_iv.textAnchor();
                    textanchor.name = a10.i("fn-", str6);
                    textanchor.text = b2;
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    String o = en4.o(str6, ". ");
                    TL_iv.textBold textbold2 = new TL_iv.textBold();
                    textbold2.text = l(o);
                    TL_iv.RichText[] richTextArr = {textbold2, textanchor};
                    TL_iv.textConcat textconcat2 = new TL_iv.textConcat();
                    for (int i6 = 0; i6 < 2; i6++) {
                        textconcat2.texts.add(richTextArr[i6]);
                    }
                    pageblockparagraph.text = textconcat2;
                    pageblockdetails.blocks.add(pageblockparagraph);
                }
                arrayList.add(pageblockdetails);
            }
            TL_iv.RichText richText2 = yo6Var.b;
            if (richText2 == null) {
                return null;
            }
            return o(richText2);
        }
        h7d.j("extensions must not be null");
        return null;
    }

    public static TL_iv.textPlain l(String str) {
        TL_iv.textPlain textplain = new TL_iv.textPlain();
        if (str == null) {
            str = "";
        }
        textplain.text = str;
        return textplain;
    }

    public static int m(TL_iv.RichText richText) {
        int i = 0;
        if (richText == null || (richText instanceof TL_iv.textEmpty)) {
            return 0;
        }
        if (richText instanceof TL_iv.textPlain) {
            String str = ((TL_iv.textPlain) richText).text;
            if (str == null) {
                return 0;
            }
            return str.length();
        } else if (richText instanceof TL_iv.textConcat) {
            ArrayList<TL_iv.RichText> arrayList = richText.texts;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                TL_iv.RichText richText2 = arrayList.get(i2);
                i2++;
                i += m(richText2);
            }
            return i;
        } else {
            return m(richText.text);
        }
    }

    public static TL_iv.RichText n(zm6 zm6Var, TL_iv.PageBlock pageBlock) {
        zo6 zo6Var = new zo6(pageBlock);
        zm6Var.a(zo6Var);
        return i(j(zo6.x(zo6Var.c)));
    }

    public static String o(TL_iv.RichText richText) {
        if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
            if (richText instanceof TL_iv.textPlain) {
                return ((TL_iv.textPlain) richText).text;
            }
            if (richText instanceof TL_iv.textConcat) {
                StringBuilder sb = new StringBuilder();
                ArrayList<TL_iv.RichText> arrayList = richText.texts;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    TL_iv.RichText richText2 = arrayList.get(i);
                    i++;
                    sb.append(o(richText2));
                }
                return sb.toString();
            }
            return o(richText.text);
        }
        return "";
    }

    public static List p(TL_iv.RichText richText) {
        int i;
        if (richText == null) {
            return Collections.singletonList(l(""));
        }
        if (m(richText) <= 8192) {
            return Collections.singletonList(richText);
        }
        String o = o(richText);
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < o.length()) {
            if (o.length() - i2 <= 8192) {
                arrayList.add(l(o.substring(i2)));
                return arrayList;
            }
            int i3 = i2 + 8192;
            int i4 = i2 + 8191;
            int lastIndexOf = o.lastIndexOf(10, i4);
            if (lastIndexOf <= i2) {
                lastIndexOf = o.lastIndexOf(32, i4);
            }
            if (lastIndexOf <= i2) {
                i = 0;
            } else {
                i = 1;
                i3 = lastIndexOf;
            }
            arrayList.add(l(o.substring(i2, i3)));
            i2 = i3 + i;
        }
        return arrayList;
    }
}
