package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class dt5 implements bt5 {
    public static final Pattern i = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern j = Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>]|<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->|[<][?].*?[?][>]|<![A-Z]+\\s+[^>]*>|<!\\[CDATA\\[[\\s\\S]*?\\]\\]>)", 2);
    public static final Pattern k = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern l = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);
    public static final Pattern m = Pattern.compile("`+");
    public static final Pattern n = Pattern.compile("^`+");
    public static final Pattern o = Pattern.compile("^<([a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?(?:\\.[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?)*)>");
    public static final Pattern p = Pattern.compile("^<[a-zA-Z][a-zA-Z0-9.+-]{1,31}:[^<>\u0000- ]*>");
    public static final Pattern q = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern r = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern s = Pattern.compile("\\s+");
    public static final Pattern t = Pattern.compile(" *$");
    public final BitSet a;
    public final BitSet b;
    public final HashMap c;
    public final oj3 d;
    public String e;
    public int f;
    public ig3 g;
    public h01 h;

    public dt5(oj3 oj3Var) {
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new ty((byte) 0), new ty((byte) 1)), hashMap);
        c((ArrayList) oj3Var.b, hashMap);
        this.c = hashMap;
        Set<Character> keySet = hashMap.keySet();
        BitSet bitSet = new BitSet();
        for (Character ch : keySet) {
            bitSet.set(ch.charValue());
        }
        this.b = bitSet;
        BitSet bitSet2 = new BitSet();
        bitSet2.or(bitSet);
        bitSet2.set(10);
        bitSet2.set(96);
        bitSet2.set(91);
        bitSet2.set(93);
        bitSet2.set(92);
        bitSet2.set(33);
        bitSet2.set(60);
        bitSet2.set(38);
        this.a = bitSet2;
        this.d = oj3Var;
    }

    public static void b(char c, jg3 jg3Var, HashMap hashMap) {
        if (((jg3) hashMap.put(Character.valueOf(c), jg3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        sta staVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jg3 jg3Var = (jg3) it.next();
            char e = jg3Var.e();
            char b = jg3Var.b();
            if (e == b) {
                jg3 jg3Var2 = (jg3) hashMap.get(Character.valueOf(e));
                if (jg3Var2 != null && jg3Var2.e() == jg3Var2.b()) {
                    if (jg3Var2 instanceof sta) {
                        staVar = (sta) jg3Var2;
                    } else {
                        sta staVar2 = new sta(e);
                        staVar2.f(jg3Var2);
                        staVar = staVar2;
                    }
                    staVar.f(jg3Var);
                    hashMap.put(Character.valueOf(e), staVar);
                } else {
                    b(e, jg3Var, hashMap);
                }
            } else {
                b(e, jg3Var, hashMap);
                b(b, jg3Var, hashMap);
            }
        }
    }

    public static void e(pre preVar, pre preVar2, int i2) {
        if (preVar != null && preVar2 != null && preVar != preVar2) {
            StringBuilder sb = new StringBuilder(i2);
            sb.append(preVar.g);
            an6 an6Var = (an6) preVar2.f;
            for (an6 an6Var2 = (an6) preVar.f; an6Var2 != an6Var; an6Var2 = (an6) an6Var2.f) {
                sb.append(((pre) an6Var2).g);
                an6Var2.g();
            }
            preVar.g = sb.toString();
        }
    }

    public static void f(an6 an6Var, an6 an6Var2) {
        pre preVar = null;
        pre preVar2 = null;
        int i2 = 0;
        while (an6Var != null) {
            if (an6Var instanceof pre) {
                preVar2 = (pre) an6Var;
                if (preVar == null) {
                    preVar = preVar2;
                }
                i2 = preVar2.g.length() + i2;
            } else {
                e(preVar, preVar2, i2);
                preVar = null;
                preVar2 = null;
                i2 = 0;
            }
            if (an6Var == an6Var2) {
                break;
            }
            an6Var = (an6) an6Var.f;
        }
        e(preVar, preVar2, i2);
    }

    @Override
    public final void a(java.lang.String r26, defpackage.an6 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dt5.a(java.lang.String, an6):void");
    }

    public final String d(Pattern pattern) {
        if (this.f >= this.e.length()) {
            return null;
        }
        Matcher matcher = pattern.matcher(this.e);
        matcher.region(this.f, this.e.length());
        if (!matcher.find()) {
            return null;
        }
        this.f = matcher.end();
        return matcher.group();
    }

    public final char g() {
        if (this.f < this.e.length()) {
            return this.e.charAt(this.f);
        }
        return (char) 0;
    }

    public final void h(ig3 ig3Var) {
        boolean z;
        an6 an6Var;
        HashMap hashMap = new HashMap();
        ig3 ig3Var2 = this.g;
        while (ig3Var2 != null) {
            ig3 ig3Var3 = ig3Var2.e;
            if (ig3Var3 == ig3Var) {
                break;
            }
            ig3Var2 = ig3Var3;
        }
        while (ig3Var2 != null) {
            pre preVar = ig3Var2.a;
            char c = ig3Var2.b;
            jg3 jg3Var = (jg3) this.c.get(Character.valueOf(c));
            if (ig3Var2.d && jg3Var != null) {
                char e = jg3Var.e();
                ig3 ig3Var4 = ig3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    ig3Var4 = ig3Var4.e;
                    if (ig3Var4 == null || ig3Var4 == ig3Var || ig3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (ig3Var4.c && ig3Var4.b == e) {
                        i2 = jg3Var.d(ig3Var4, ig3Var2);
                        z2 = true;
                        if (i2 > 0) {
                            z = true;
                            break;
                        }
                    }
                }
                z = z2;
                z2 = false;
                if (!z2) {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), ig3Var2.e);
                        if (!ig3Var2.c) {
                            i(ig3Var2);
                        }
                    }
                    ig3Var2 = ig3Var2.f;
                } else {
                    pre preVar2 = ig3Var4.a;
                    ig3Var4.g -= i2;
                    ig3Var2.g -= i2;
                    preVar2.g = os2.n(i2, 0, preVar2.g);
                    preVar.g = os2.n(i2, 0, preVar.g);
                    ig3 ig3Var5 = ig3Var2.e;
                    while (ig3Var5 != null && ig3Var5 != ig3Var4) {
                        ig3 ig3Var6 = ig3Var5.e;
                        i(ig3Var5);
                        ig3Var5 = ig3Var6;
                    }
                    if (preVar2 != preVar && (an6Var = (an6) preVar2.f) != preVar) {
                        f(an6Var, (an6) preVar.e);
                    }
                    jg3Var.a(preVar2, preVar, i2);
                    if (ig3Var4.g == 0) {
                        ig3Var4.a.g();
                        i(ig3Var4);
                    }
                    if (ig3Var2.g == 0) {
                        ig3 ig3Var7 = ig3Var2.f;
                        preVar.g();
                        i(ig3Var2);
                        ig3Var2 = ig3Var7;
                    }
                }
            } else {
                ig3Var2 = ig3Var2.f;
            }
        }
        while (true) {
            ig3 ig3Var8 = this.g;
            if (ig3Var8 != null && ig3Var8 != ig3Var) {
                i(ig3Var8);
            } else {
                return;
            }
        }
    }

    public final void i(ig3 ig3Var) {
        ig3 ig3Var2 = ig3Var.e;
        if (ig3Var2 != null) {
            ig3Var2.f = ig3Var.f;
        }
        ig3 ig3Var3 = ig3Var.f;
        if (ig3Var3 == null) {
            this.g = ig3Var2;
        } else {
            ig3Var3.e = ig3Var2;
        }
    }
}
