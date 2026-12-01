package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
public final class rbc implements ujb {
    public static final Pattern b = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    public static final Pattern c = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    public static final Pattern d = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    public static final Pattern e = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern f = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern h = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");
    public static final Pattern n = Pattern.compile("^(\\d+) (\\d+)$");
    public static final qbc r = new qbc(30.0f, 1, 1);
    public final XmlPullParserFactory a;

    public rbc() {
        try {
            XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
            this.a = newInstance;
            newInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e2) {
            kic.g("Couldn't create XmlPullParserFactory instance", e2);
            throw null;
        }
    }

    public static tbc a(tbc tbcVar) {
        if (tbcVar == null) {
            return new tbc();
        }
        return tbcVar;
    }

    public static boolean b(String str) {
        if (!str.equals("tt") && !str.equals("head") && !str.equals("body") && !str.equals("div") && !str.equals("p") && !str.equals("span") && !str.equals("br") && !str.equals("style") && !str.equals("styling") && !str.equals("layout") && !str.equals("region") && !str.equals("metadata") && !str.equals("image") && !str.equals("data") && !str.equals("information")) {
            return false;
        }
        return true;
    }

    public static int c(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return 15;
        }
        Matcher matcher = n.matcher(attributeValue);
        if (!matcher.matches()) {
            ald.f("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
        boolean z = true;
        try {
            String group = matcher.group(1);
            group.getClass();
            int parseInt = Integer.parseInt(group);
            String group2 = matcher.group(2);
            group2.getClass();
            int parseInt2 = Integer.parseInt(group2);
            x1f.b(parseInt, parseInt2, "Invalid cell resolution %s %s", (parseInt == 0 || parseInt2 == 0) ? false : false);
            return parseInt2;
        } catch (NumberFormatException unused) {
            ald.f("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
    }

    public static void d(String str, tbc tbcVar) {
        Matcher matcher;
        String str2 = jhc.a;
        char c2 = 65535;
        String[] split = str.split("\\s+", -1);
        int length = split.length;
        Pattern pattern = d;
        if (length == 1) {
            matcher = pattern.matcher(str);
        } else if (split.length == 2) {
            matcher = pattern.matcher(split[1]);
            ald.f("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        } else {
            throw new Exception(mm9.k(new StringBuilder("Invalid number of entries for fontSize: "), split.length, "."));
        }
        if (matcher.matches()) {
            String group = matcher.group(3);
            group.getClass();
            switch (group.hashCode()) {
                case 37:
                    if (group.equals("%")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case 3240:
                    if (group.equals("em")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case 3592:
                    if (group.equals("px")) {
                        c2 = 2;
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    tbcVar.j = 3;
                    break;
                case 1:
                    tbcVar.j = 2;
                    break;
                case 2:
                    tbcVar.j = 1;
                    break;
                default:
                    throw new Exception(sw6.o("Invalid unit for fontSize: '", group, "'."));
            }
            String group2 = matcher.group(1);
            group2.getClass();
            tbcVar.k = Float.parseFloat(group2);
            return;
        }
        throw new Exception(sw6.o("Invalid expression for fontSize: '", str, "'."));
    }

    public static qbc e(XmlPullParser xmlPullParser) {
        int i;
        float f2;
        String[] split;
        boolean z;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        if (attributeValue != null) {
            i = Integer.parseInt(attributeValue);
        } else {
            i = 30;
        }
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String str = jhc.a;
            if (attributeValue2.split(" ", -1).length == 2) {
                z = true;
            } else {
                z = false;
            }
            x1f.e("frameRateMultiplier doesn't have 2 parts", z);
            f2 = Integer.parseInt(split[0]) / Integer.parseInt(split[1]);
        } else {
            f2 = 1.0f;
        }
        qbc qbcVar = r;
        int i2 = qbcVar.b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i2 = Integer.parseInt(attributeValue3);
        }
        int i3 = qbcVar.c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i3 = Integer.parseInt(attributeValue4);
        }
        return new qbc(i * f2, i2, i3);
    }

    public static void f(org.xmlpull.v1.XmlPullParser r21, java.util.HashMap r22, int r23, defpackage.c59 r24, java.util.HashMap r25, java.util.HashMap r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rbc.f(org.xmlpull.v1.XmlPullParser, java.util.HashMap, int, c59, java.util.HashMap, java.util.HashMap):void");
    }

    public static pbc g(XmlPullParser xmlPullParser, pbc pbcVar, HashMap hashMap, qbc qbcVar) {
        long j;
        char c2;
        String[] split;
        int attributeCount = xmlPullParser.getAttributeCount();
        String[] strArr = null;
        tbc h2 = h(xmlPullParser, null);
        String str = null;
        String str2 = "";
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        long j4 = -9223372036854775807L;
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            String attributeValue = xmlPullParser.getAttributeValue(i);
            attributeName.getClass();
            switch (attributeName.hashCode()) {
                case -934795532:
                    if (attributeName.equals("region")) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 99841:
                    if (attributeName.equals("dur")) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 100571:
                    if (attributeName.equals("end")) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 93616297:
                    if (attributeName.equals("begin")) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 109780401:
                    if (attributeName.equals("style")) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1292595405:
                    if (attributeName.equals("backgroundImage")) {
                        c2 = 5;
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            switch (c2) {
                case 0:
                    if (hashMap.containsKey(attributeValue)) {
                        str2 = attributeValue;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    j4 = i(attributeValue, qbcVar);
                    break;
                case 2:
                    j3 = i(attributeValue, qbcVar);
                    break;
                case 3:
                    j2 = i(attributeValue, qbcVar);
                    break;
                case 4:
                    String trim = attributeValue.trim();
                    if (trim.isEmpty()) {
                        split = new String[0];
                    } else {
                        String str3 = jhc.a;
                        split = trim.split("\\s+", -1);
                    }
                    if (split.length > 0) {
                        strArr = split;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (attributeValue.startsWith("#")) {
                        str = attributeValue.substring(1);
                        break;
                    } else {
                        break;
                    }
            }
        }
        if (pbcVar != null) {
            long j5 = pbcVar.d;
            if (j5 != -9223372036854775807L) {
                if (j2 != -9223372036854775807L) {
                    j2 += j5;
                } else {
                    j2 = j5;
                }
                if (j3 != -9223372036854775807L) {
                    j3 += j5;
                }
            }
        }
        if (j3 == -9223372036854775807L) {
            if (j4 != -9223372036854775807L) {
                j3 = j2 + j4;
            } else if (pbcVar != null) {
                long j6 = pbcVar.e;
                if (j6 != -9223372036854775807L) {
                    j = j6;
                    return new pbc(xmlPullParser.getName(), null, j2, j, h2, strArr, str2, str, pbcVar);
                }
            }
        }
        j = j3;
        return new pbc(xmlPullParser.getName(), null, j2, j, h2, strArr, str2, str, pbcVar);
    }

    public static defpackage.tbc h(org.xmlpull.v1.XmlPullParser r18, defpackage.tbc r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rbc.h(org.xmlpull.v1.XmlPullParser, tbc):tbc");
    }

    public static long i(java.lang.String r13, defpackage.qbc r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rbc.i(java.lang.String, qbc):long");
    }

    public static c59 j(XmlPullParser xmlPullParser) {
        String a = e9f.a(xmlPullParser, "extent");
        if (a == null) {
            return null;
        }
        Matcher matcher = h.matcher(a);
        if (!matcher.matches()) {
            ald.f("TtmlParser", "Ignoring non-pixel tts extent: ".concat(a));
            return null;
        }
        try {
            String group = matcher.group(1);
            group.getClass();
            int parseInt = Integer.parseInt(group);
            String group2 = matcher.group(2);
            group2.getClass();
            return new c59(parseInt, Integer.parseInt(group2), (byte) 7);
        } catch (NumberFormatException unused) {
            ald.f("TtmlParser", "Ignoring malformed tts extent: ".concat(a));
            return null;
        }
    }

    @Override
    public final void B(byte[] bArr, int i, int i2, tjb tjbVar, ru2 ru2Var) {
        cye.b(s(i, i2, bArr), tjbVar, ru2Var);
    }

    @Override
    public final int L() {
        return 1;
    }

    @Override
    public final kjb s(int i, int i2, byte[] bArr) {
        kjb kjbVar;
        kjb kjbVar2 = null;
        try {
            XmlPullParser newPullParser = this.a.newPullParser();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            hashMap2.put("", new sbc("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            newPullParser.setInput(new ByteArrayInputStream(bArr, i, i2), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            int eventType = newPullParser.getEventType();
            qbc qbcVar = r;
            int i3 = 15;
            int i4 = 0;
            dn2 dn2Var = null;
            c59 c59Var = null;
            while (eventType != 1) {
                pbc pbcVar = (pbc) arrayDeque.peek();
                if (i4 == 0) {
                    String name = newPullParser.getName();
                    kjbVar = kjbVar2;
                    if (eventType == 2) {
                        try {
                            if ("tt".equals(name)) {
                                qbcVar = e(newPullParser);
                                i3 = c(newPullParser);
                                c59Var = j(newPullParser);
                            }
                            qbc qbcVar2 = qbcVar;
                            int i5 = i3;
                            c59 c59Var2 = c59Var;
                            if (!b(name)) {
                                ald.e("TtmlParser", "Ignoring unsupported tag: " + newPullParser.getName());
                            } else {
                                if ("head".equals(name)) {
                                    f(newPullParser, hashMap, i5, c59Var2, hashMap2, hashMap3);
                                } else {
                                    try {
                                        pbc g = g(newPullParser, pbcVar, hashMap2, qbcVar2);
                                        arrayDeque.push(g);
                                        if (pbcVar != null) {
                                            ArrayList arrayList = pbcVar.m;
                                            if (arrayList == null) {
                                                arrayList = new ArrayList();
                                                pbcVar.m = arrayList;
                                            }
                                            arrayList.add(g);
                                        }
                                    } catch (mjb e2) {
                                        ald.g("TtmlParser", "Suppressing parser error", e2);
                                    }
                                }
                                c59Var = c59Var2;
                                i3 = i5;
                                qbcVar = qbcVar2;
                            }
                            i4++;
                            c59Var = c59Var2;
                            i3 = i5;
                            qbcVar = qbcVar2;
                        } catch (IOException e3) {
                            e = e3;
                            et3.f("Unexpected error when reading input.", e);
                            return kjbVar;
                        } catch (XmlPullParserException e4) {
                            e = e4;
                            et3.f("Unable to decode source", e);
                            return kjbVar;
                        }
                    } else if (eventType == 4) {
                        pbcVar.getClass();
                        pbc a = pbc.a(newPullParser.getText());
                        ArrayList arrayList2 = pbcVar.m;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            pbcVar.m = arrayList2;
                        }
                        arrayList2.add(a);
                    } else if (eventType == 3) {
                        if (newPullParser.getName().equals("tt")) {
                            pbc pbcVar2 = (pbc) arrayDeque.peek();
                            pbcVar2.getClass();
                            dn2Var = new dn2(pbcVar2, hashMap, hashMap2, hashMap3);
                        }
                        arrayDeque.pop();
                    }
                } else {
                    kjbVar = kjbVar2;
                    if (eventType == 2) {
                        i4++;
                    } else if (eventType == 3) {
                        i4--;
                    }
                }
                newPullParser.next();
                eventType = newPullParser.getEventType();
                kjbVar2 = kjbVar;
            }
            kjbVar = kjbVar2;
            dn2Var.getClass();
            return dn2Var;
        } catch (IOException e5) {
            e = e5;
            kjbVar = kjbVar2;
        } catch (XmlPullParserException e6) {
            e = e6;
            kjbVar = kjbVar2;
        }
    }

    @Override
    public final void reset() {
    }
}
