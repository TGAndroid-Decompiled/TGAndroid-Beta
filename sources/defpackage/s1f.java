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
public final class s1f implements xmb {
    public static final Pattern b = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    public static final Pattern c = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    public static final Pattern d = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    public static final Pattern e = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern f = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern h = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");
    public static final Pattern n = Pattern.compile("^(\\d+) (\\d+)$");
    public static final r1f r = new r1f(30.0f, 1, 1);
    public final XmlPullParserFactory a;

    public s1f() {
        try {
            XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
            this.a = newInstance;
            newInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e2) {
            wte.i("Couldn't create XmlPullParserFactory instance", e2);
            throw null;
        }
    }

    public static u1f a(u1f u1fVar) {
        if (u1fVar == null) {
            return new u1f();
        }
        return u1fVar;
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
            cdg.g("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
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
            evh.b(parseInt, parseInt2, "Invalid cell resolution %s %s", (parseInt == 0 || parseInt2 == 0) ? false : false);
            return parseInt2;
        } catch (NumberFormatException unused) {
            cdg.g("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
    }

    public static void d(String str, u1f u1fVar) {
        Matcher matcher;
        String str2 = t7f.a;
        char c2 = 65535;
        String[] split = str.split("\\s+", -1);
        int length = split.length;
        Pattern pattern = d;
        if (length == 1) {
            matcher = pattern.matcher(str);
        } else if (split.length == 2) {
            matcher = pattern.matcher(split[1]);
            cdg.g("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        } else {
            throw new Exception(emb.k(new StringBuilder("Invalid number of entries for fontSize: "), split.length, "."));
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
                    u1fVar.j = 3;
                    break;
                case 1:
                    u1fVar.j = 2;
                    break;
                case 2:
                    u1fVar.j = 1;
                    break;
                default:
                    throw new Exception(ss6.o("Invalid unit for fontSize: '", group, "'."));
            }
            String group2 = matcher.group(1);
            group2.getClass();
            u1fVar.k = Float.parseFloat(group2);
            return;
        }
        throw new Exception(ss6.o("Invalid expression for fontSize: '", str, "'."));
    }

    public static r1f e(XmlPullParser xmlPullParser) {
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
            String str = t7f.a;
            if (attributeValue2.split(" ", -1).length == 2) {
                z = true;
            } else {
                z = false;
            }
            evh.e("frameRateMultiplier doesn't have 2 parts", z);
            f2 = Integer.parseInt(split[0]) / Integer.parseInt(split[1]);
        } else {
            f2 = 1.0f;
        }
        r1f r1fVar = r;
        int i2 = r1fVar.b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i2 = Integer.parseInt(attributeValue3);
        }
        int i3 = r1fVar.c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i3 = Integer.parseInt(attributeValue4);
        }
        return new r1f(i * f2, i2, i3);
    }

    public static void f(org.xmlpull.v1.XmlPullParser r21, java.util.HashMap r22, int r23, defpackage.b99 r24, java.util.HashMap r25, java.util.HashMap r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s1f.f(org.xmlpull.v1.XmlPullParser, java.util.HashMap, int, b99, java.util.HashMap, java.util.HashMap):void");
    }

    public static q1f g(XmlPullParser xmlPullParser, q1f q1fVar, HashMap hashMap, r1f r1fVar) {
        long j;
        char c2;
        String[] split;
        int attributeCount = xmlPullParser.getAttributeCount();
        String[] strArr = null;
        u1f h2 = h(xmlPullParser, null);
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
                    j4 = i(attributeValue, r1fVar);
                    break;
                case 2:
                    j3 = i(attributeValue, r1fVar);
                    break;
                case 3:
                    j2 = i(attributeValue, r1fVar);
                    break;
                case 4:
                    String trim = attributeValue.trim();
                    if (trim.isEmpty()) {
                        split = new String[0];
                    } else {
                        String str3 = t7f.a;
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
        if (q1fVar != null) {
            long j5 = q1fVar.d;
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
            } else if (q1fVar != null) {
                long j6 = q1fVar.e;
                if (j6 != -9223372036854775807L) {
                    j = j6;
                    return new q1f(xmlPullParser.getName(), null, j2, j, h2, strArr, str2, str, q1fVar);
                }
            }
        }
        j = j3;
        return new q1f(xmlPullParser.getName(), null, j2, j, h2, strArr, str2, str, q1fVar);
    }

    public static defpackage.u1f h(org.xmlpull.v1.XmlPullParser r18, defpackage.u1f r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s1f.h(org.xmlpull.v1.XmlPullParser, u1f):u1f");
    }

    public static long i(java.lang.String r13, defpackage.r1f r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s1f.i(java.lang.String, r1f):long");
    }

    public static b99 j(XmlPullParser xmlPullParser) {
        String a = w2i.a(xmlPullParser, "extent");
        if (a == null) {
            return null;
        }
        Matcher matcher = h.matcher(a);
        if (!matcher.matches()) {
            cdg.g("TtmlParser", "Ignoring non-pixel tts extent: ".concat(a));
            return null;
        }
        try {
            String group = matcher.group(1);
            group.getClass();
            int parseInt = Integer.parseInt(group);
            String group2 = matcher.group(2);
            group2.getClass();
            return new b99(parseInt, Integer.parseInt(group2), (byte) 7);
        } catch (NumberFormatException unused) {
            cdg.g("TtmlParser", "Ignoring malformed tts extent: ".concat(a));
            return null;
        }
    }

    @Override
    public final void l0(byte[] bArr, int i, int i2, wmb wmbVar, nv2 nv2Var) {
        sqh.b(q(i, i2, bArr), wmbVar, nv2Var);
    }

    @Override
    public final nmb q(int i, int i2, byte[] bArr) {
        nmb nmbVar;
        nmb nmbVar2 = null;
        try {
            XmlPullParser newPullParser = this.a.newPullParser();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            hashMap2.put("", new t1f("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            newPullParser.setInput(new ByteArrayInputStream(bArr, i, i2), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            int eventType = newPullParser.getEventType();
            r1f r1fVar = r;
            int i3 = 15;
            int i4 = 0;
            un2 un2Var = null;
            b99 b99Var = null;
            while (eventType != 1) {
                q1f q1fVar = (q1f) arrayDeque.peek();
                if (i4 == 0) {
                    String name = newPullParser.getName();
                    nmbVar = nmbVar2;
                    if (eventType == 2) {
                        try {
                            if ("tt".equals(name)) {
                                r1fVar = e(newPullParser);
                                i3 = c(newPullParser);
                                b99Var = j(newPullParser);
                            }
                            r1f r1fVar2 = r1fVar;
                            int i5 = i3;
                            b99 b99Var2 = b99Var;
                            if (!b(name)) {
                                cdg.f("TtmlParser", "Ignoring unsupported tag: " + newPullParser.getName());
                            } else {
                                if ("head".equals(name)) {
                                    f(newPullParser, hashMap, i5, b99Var2, hashMap2, hashMap3);
                                } else {
                                    try {
                                        q1f g = g(newPullParser, q1fVar, hashMap2, r1fVar2);
                                        arrayDeque.push(g);
                                        if (q1fVar != null) {
                                            ArrayList arrayList = q1fVar.m;
                                            if (arrayList == null) {
                                                arrayList = new ArrayList();
                                                q1fVar.m = arrayList;
                                            }
                                            arrayList.add(g);
                                        }
                                    } catch (pmb e2) {
                                        cdg.h("TtmlParser", "Suppressing parser error", e2);
                                    }
                                }
                                b99Var = b99Var2;
                                i3 = i5;
                                r1fVar = r1fVar2;
                            }
                            i4++;
                            b99Var = b99Var2;
                            i3 = i5;
                            r1fVar = r1fVar2;
                        } catch (IOException e3) {
                            e = e3;
                            as3.e("Unexpected error when reading input.", e);
                            return nmbVar;
                        } catch (XmlPullParserException e4) {
                            e = e4;
                            as3.e("Unable to decode source", e);
                            return nmbVar;
                        }
                    } else if (eventType == 4) {
                        q1fVar.getClass();
                        q1f a = q1f.a(newPullParser.getText());
                        ArrayList arrayList2 = q1fVar.m;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            q1fVar.m = arrayList2;
                        }
                        arrayList2.add(a);
                    } else if (eventType == 3) {
                        if (newPullParser.getName().equals("tt")) {
                            q1f q1fVar2 = (q1f) arrayDeque.peek();
                            q1fVar2.getClass();
                            un2Var = new un2(q1fVar2, hashMap, hashMap2, hashMap3);
                        }
                        arrayDeque.pop();
                    }
                } else {
                    nmbVar = nmbVar2;
                    if (eventType == 2) {
                        i4++;
                    } else if (eventType == 3) {
                        i4--;
                    }
                }
                newPullParser.next();
                eventType = newPullParser.getEventType();
                nmbVar2 = nmbVar;
            }
            nmbVar = nmbVar2;
            un2Var.getClass();
            return un2Var;
        } catch (IOException e5) {
            e = e5;
            nmbVar = nmbVar2;
        } catch (XmlPullParserException e6) {
            e = e6;
            nmbVar = nmbVar2;
        }
    }

    @Override
    public final int r0() {
        return 1;
    }

    @Override
    public final void reset() {
    }
}
