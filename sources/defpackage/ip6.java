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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class ip6 {
    public static final Pattern a = Pattern.compile("^\\[\\^([^\\]]+)\\]:[ \\t]*(.*)$");
    public static final Pattern b = Pattern.compile("\\[\\^([^\\]]+)\\]");
    public static final Pattern c = Pattern.compile("^(\\d+)[.)]\\s");

    public static java.lang.String a(java.lang.String r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ip6.a(java.lang.String):java.lang.String");
    }

    public static urc b(urc urcVar) {
        if (urcVar == null) {
            return null;
        }
        if (m(urcVar) <= 8192) {
            return urcVar;
        }
        String o = o(urcVar);
        return l(o.substring(0, Math.min(o.length(), 8192)));
    }

    public static void c(ArrayList arrayList, List list) {
        List unmodifiableList;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sl5 sl5Var = (sl5) it.next();
            arrayList.add(sl5Var);
            ArrayList arrayList2 = sl5Var.f;
            if (arrayList2 == null) {
                unmodifiableList = Collections.EMPTY_LIST;
            } else {
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            c(arrayList, unmodifiableList);
        }
    }

    public static edd d(z77 z77Var) {
        TLRPC.Document I0;
        File f;
        String str;
        String str2;
        TLRPC.Document I02;
        File f2;
        String str3;
        String str4;
        String str5;
        boolean z;
        boolean g = g(z77Var);
        fac facVar = z77Var.k;
        String str6 = "";
        if (g) {
            if (facVar != null && (I02 = z77Var.I0()) != null && (f2 = f(z77Var)) != null && f2.length() <= 2097152) {
                mvb mvbVar = (mvb) pm.W(mvb.class, I02.attributes);
                if (mvbVar != null) {
                    str3 = mvbVar.file_name;
                } else {
                    str3 = null;
                }
                ?? tcdVar = new tcd();
                if (str3 == null) {
                    str4 = "";
                } else {
                    str4 = str3;
                }
                tcdVar.url = str4;
                if (str3 == null) {
                    str5 = "";
                } else {
                    str5 = str3;
                }
                tcdVar.display_url = str5;
                if (!TextUtils.isEmpty(str3)) {
                    tcdVar.flags |= 4;
                    tcdVar.title = str3;
                }
                vjc vjcVar = new vjc();
                vjcVar.local = f2;
                vjcVar.url = tcdVar.url;
                try {
                    StringBuilder sb = new StringBuilder();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(f2), StandardCharsets.UTF_8));
                    int i = 0;
                    int i2 = 0;
                    llc llcVar = null;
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
                            ArrayList<wjc> arrayList = vjcVar.blocks;
                            llc llcVar2 = new llc();
                            llcVar2.text = l(sb.toString());
                            llcVar2.language = str6;
                            llcVar2.diff = true;
                            if (llcVar != null) {
                                llcVar.continuesNext = true;
                                llcVar2.continuesPrev = true;
                            }
                            arrayList.add(llcVar2);
                            sb.setLength(0);
                            i = 0;
                            llcVar = llcVar2;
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
                        ArrayList<wjc> arrayList2 = vjcVar.blocks;
                        llc llcVar3 = new llc();
                        llcVar3.text = l(sb.toString());
                        llcVar3.language = str6;
                        llcVar3.diff = true;
                        if (llcVar != null) {
                            llcVar.continuesNext = true;
                            llcVar3.continuesPrev = true;
                        }
                        arrayList2.add(llcVar3);
                    }
                    if (!vjcVar.blocks.isEmpty()) {
                        int i4 = 0;
                        for (int i5 = 0; i5 < vjcVar.blocks.size(); i5++) {
                            i4 += o(vjcVar.blocks.get(i5).text).length();
                        }
                        for (int i6 = 0; i6 < vjcVar.blocks.size(); i6++) {
                            ((llc) vjcVar.blocks.get(i6)).codeLength = i4;
                            ((llc) vjcVar.blocks.get(i6)).diffColumns = i2;
                        }
                        tcdVar.flags |= 1024;
                        tcdVar.cached_page = vjcVar;
                        return tcdVar;
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                    return null;
                }
            }
        } else if (facVar != null && (I0 = z77Var.I0()) != null && (f = f(z77Var)) != null && f.length() <= 65536) {
            mvb mvbVar2 = (mvb) pm.W(mvb.class, I0.attributes);
            if (mvbVar2 != null) {
                str = mvbVar2.file_name;
            } else {
                str = null;
            }
            ?? tcdVar2 = new tcd();
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            tcdVar2.url = str2;
            if (str != null) {
                str6 = str;
            }
            tcdVar2.display_url = str6;
            if (!TextUtils.isEmpty(str)) {
                tcdVar2.flags |= 4;
                tcdVar2.title = str;
            }
            vjc vjcVar2 = new vjc();
            vjcVar2.local = f;
            vjcVar2.url = tcdVar2.url;
            try {
                FileInputStream fileInputStream = new FileInputStream(f);
                byte[] bArr = new byte[(int) f.length()];
                fileInputStream.read(bArr);
                String str7 = new String(bArr, StandardCharsets.UTF_8);
                fileInputStream.close();
                if (str7.length() <= 65536) {
                    String k = k(str7, vjcVar2.blocks);
                    if (!TextUtils.isEmpty(k)) {
                        tcdVar2.flags |= 4;
                        tcdVar2.title = k;
                    }
                    tcdVar2.flags |= 1024;
                    tcdVar2.cached_page = vjcVar2;
                    return tcdVar2;
                }
            } catch (Exception e2) {
                qe4.g(e2, true);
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

    public static File f(z77 z77Var) {
        File file;
        fac facVar = z77Var.k;
        int i = z77Var.K1;
        if (!TextUtils.isEmpty(facVar.attachPath)) {
            file = new File(z77Var.k.attachPath);
        } else {
            file = null;
        }
        if (file == null || !file.exists()) {
            le4.I(i);
            file = le4.P(z77Var.k, false, true);
        }
        if (file == null || !file.exists()) {
            le4.I(i);
            file = le4.P(z77Var.k, true, true);
        }
        if (file == null || !file.exists()) {
            return null;
        }
        return file;
    }

    public static boolean g(z77 z77Var) {
        String U0 = z77Var.U0();
        if (!"diff".equalsIgnoreCase(U0) && !"patch".equalsIgnoreCase(U0)) {
            String y1 = z77Var.y1();
            if (y1 != null) {
                String lowerCase = y1.toLowerCase();
                if (!lowerCase.startsWith("text/x-diff") && !lowerCase.startsWith("text/x-patch")) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public static osc h(String str) {
        String trim;
        ?? urcVar = new urc();
        if (str == null) {
            trim = "";
        } else {
            trim = str.trim();
        }
        urcVar.source = trim;
        urcVar.tried = true;
        g36 a2 = g36.a(trim, pm.M(20.0f), true);
        if (a2 != null) {
            urcVar.w = a2.b;
            urcVar.h = a2.c;
            urcVar.depth = a2.d;
            urcVar.bitmap = a2.a;
        }
        return urcVar;
    }

    public static urc i(urc urcVar) {
        if (urcVar == null) {
            return null;
        }
        if (urcVar instanceof dsc) {
            dsc dscVar = (dsc) urcVar;
            for (int i = 0; i < dscVar.texts.size(); i++) {
                ArrayList<urc> arrayList = dscVar.texts;
                arrayList.set(i, i(arrayList.get(i)));
            }
            return dscVar;
        } else if (urcVar instanceof hp6) {
            hp6 hp6Var = (hp6) urcVar;
            urc i2 = i(hp6Var.text);
            int i3 = hp6Var.a;
            if ((i3 & 4) != 0) {
                urc urcVar2 = new urc();
                urcVar2.text = i2;
                i2 = urcVar2;
            }
            if ((i3 & 32) != 0) {
                urc urcVar3 = new urc();
                urcVar3.text = i2;
                i2 = urcVar3;
            }
            if ((i3 & 16) != 0) {
                urc urcVar4 = new urc();
                urcVar4.text = i2;
                i2 = urcVar4;
            }
            if ((i3 & 64) != 0) {
                urc urcVar5 = new urc();
                urcVar5.text = i2;
                i2 = urcVar5;
            }
            if ((i3 & 128) != 0) {
                urc urcVar6 = new urc();
                urcVar6.text = i2;
                i2 = urcVar6;
            }
            if ((i3 & 256) != 0) {
                urc urcVar7 = new urc();
                urcVar7.text = i2;
                i2 = urcVar7;
            }
            if ((i3 & 2) != 0) {
                urc urcVar8 = new urc();
                urcVar8.text = i2;
                i2 = urcVar8;
            }
            if ((i3 & 1) != 0) {
                urc urcVar9 = new urc();
                urcVar9.text = i2;
                return urcVar9;
            }
            return i2;
        } else {
            urc urcVar10 = urcVar.text;
            if (urcVar10 != null) {
                urcVar.text = i(urcVar10);
            }
            return urcVar;
        }
    }

    public static defpackage.urc j(defpackage.urc r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ip6.j(urc):urc");
    }

    public static String k(String str, ArrayList arrayList) {
        String[] split;
        urc urcVar;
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
        List<i94> asList = Arrays.asList(new tfb((byte) 0), new tfb((byte) 1));
        Pattern pattern = mp6.j;
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        arrayList2.addAll(Arrays.asList(new Object(), new Object(), new Object(), new dg0((byte) 0), new Object(), new Object(), new Object(), new Object(), new dg0((byte) 1)));
        arrayList3.addAll(Arrays.asList(new ty((byte) 0), new ty((byte) 1)));
        pm.M(18.0f);
        Executors.newCachedThreadPool();
        new Handler(Looper.getMainLooper());
        new HashMap(3);
        arrayList2.add(new Object());
        arrayList2.add(new Object());
        hm2 hm2Var = new hm2((byte) 11);
        if (asList != null) {
            for (i94 i94Var : asList) {
                if (i94Var instanceof tfb) {
                    switch (((tfb) i94Var).a) {
                        case 0:
                            ((ArrayList) hm2Var.b).add(new Object());
                            continue;
                        default:
                            ((ArrayList) hm2Var.d).add(new fm0((byte) 7));
                            continue;
                    }
                }
            }
            hm2Var.f = new oj3(arrayList2, arrayList3, false, (byte) 17);
            ((ArrayList) hm2Var.d).add(new fm0((byte) 5));
            ?? obj = new Object();
            LinkedHashSet linkedHashSet = mr3.p;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.addAll((ArrayList) hm2Var.d);
            for (Class cls : (LinkedHashSet) hm2Var.e) {
                arrayList4.add(mr3.q.get(cls));
            }
            obj.a = arrayList4;
            ct5 ct5Var = (oj3) hm2Var.f;
            if (ct5Var == null) {
                ct5Var = new ojh((byte) 24);
            }
            obj.c = ct5Var;
            obj.d = (ArrayList) hm2Var.c;
            ArrayList arrayList5 = (ArrayList) hm2Var.b;
            obj.b = arrayList5;
            ct5Var.d(new oj3(arrayList5, Collections.EMPTY_MAP, false, (byte) 14));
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
            ep6 ep6Var = new ep6(arrayList, arrayDeque);
            ep6Var.v(obj.O(stringBuffer2));
            ep6Var.y();
            if (!linkedHashMap.isEmpty()) {
                mkc mkcVar = new mkc();
                String M0 = rf6.M0(2131748833, null);
                urc urcVar2 = new urc();
                urcVar2.text = l(M0);
                mkcVar.title = urcVar2;
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    String str6 = (String) entry.getKey();
                    ArrayList arrayList6 = new ArrayList();
                    ep6 ep6Var2 = new ep6(arrayList6, new ArrayDeque());
                    ep6Var2.v(obj.O((String) entry.getValue()));
                    ep6Var2.y();
                    urc urcVar3 = new urc();
                    int size = arrayList6.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj2 = arrayList6.get(i5);
                        i5++;
                        wjc wjcVar = (wjc) obj2;
                        if (wjcVar instanceof ilc) {
                            urcVar = ((ilc) wjcVar).text;
                        } else if (wjcVar instanceof vkc) {
                            urcVar = ((vkc) wjcVar).text;
                        } else if (wjcVar instanceof qlc) {
                            urcVar = ((qlc) wjcVar).text;
                        } else if (wjcVar instanceof ulc) {
                            urcVar = ((ulc) wjcVar).text;
                        } else {
                            urcVar = null;
                        }
                        if (urcVar != null && !(urcVar instanceof isc)) {
                            if (!urcVar3.texts.isEmpty()) {
                                urcVar3.texts.add(l("\n\n"));
                            }
                            urcVar3.texts.add(urcVar);
                        }
                    }
                    if (urcVar3.texts.isEmpty()) {
                        urcVar3 = new urc();
                    } else if (urcVar3.texts.size() == 1) {
                        urcVar3 = urcVar3.texts.get(0);
                    }
                    urc b2 = b(urcVar3);
                    ?? urcVar4 = new urc();
                    urcVar4.name = c50.i("fn-", str6);
                    urcVar4.text = b2;
                    ?? tLObject = new TLObject();
                    String r = of4.r(str6, ". ");
                    urc urcVar5 = new urc();
                    urcVar5.text = l(r);
                    urc[] urcVarArr = {urcVar5, urcVar4};
                    urc urcVar6 = new urc();
                    for (int i6 = 0; i6 < 2; i6++) {
                        urcVar6.texts.add(urcVarArr[i6]);
                    }
                    tLObject.text = urcVar6;
                    mkcVar.blocks.add(tLObject);
                }
                arrayList.add(mkcVar);
            }
            urc urcVar7 = ep6Var.b;
            if (urcVar7 == null) {
                return null;
            }
            return o(urcVar7);
        }
        scg.i("extensions must not be null");
        return null;
    }

    public static ssc l(String str) {
        ?? urcVar = new urc();
        if (str == null) {
            str = "";
        }
        urcVar.text_plain = str;
        return urcVar;
    }

    public static int m(urc urcVar) {
        int i = 0;
        if (urcVar == null || (urcVar instanceof isc)) {
            return 0;
        }
        if (urcVar instanceof ssc) {
            String str = ((ssc) urcVar).text_plain;
            if (str == null) {
                return 0;
            }
            return str.length();
        } else if (urcVar instanceof dsc) {
            ArrayList<urc> arrayList = urcVar.texts;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                urc urcVar2 = arrayList.get(i2);
                i2++;
                i += m(urcVar2);
            }
            return i;
        } else {
            return m(urcVar.text);
        }
    }

    public static urc n(an6 an6Var, wjc wjcVar) {
        fp6 fp6Var = new fp6(wjcVar);
        an6Var.a(fp6Var);
        return i(j(fp6.x(fp6Var.c)));
    }

    public static String o(urc urcVar) {
        if (urcVar != null && !(urcVar instanceof isc)) {
            if (urcVar instanceof ssc) {
                return ((ssc) urcVar).text_plain;
            }
            if (urcVar instanceof dsc) {
                StringBuilder sb = new StringBuilder();
                ArrayList<urc> arrayList = urcVar.texts;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    urc urcVar2 = arrayList.get(i);
                    i++;
                    sb.append(o(urcVar2));
                }
                return sb.toString();
            }
            return o(urcVar.text);
        }
        return "";
    }

    public static List p(urc urcVar) {
        int i;
        if (urcVar == null) {
            return Collections.singletonList(l(""));
        }
        if (m(urcVar) <= 8192) {
            return Collections.singletonList(urcVar);
        }
        String o = o(urcVar);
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
