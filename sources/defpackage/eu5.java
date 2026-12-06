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
public final class eu5 implements cu5 {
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
    public final et4 d;
    public String e;
    public int f;
    public tg3 g;
    public e01 h;

    public eu5(et4 et4Var) {
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new ey((byte) 0), new ey((byte) 1)), hashMap);
        c((ArrayList) et4Var.b, hashMap);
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
        this.d = et4Var;
    }

    public static void b(char c, ug3 ug3Var, HashMap hashMap) {
        if (((ug3) hashMap.put(Character.valueOf(c), ug3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        bya byaVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ug3 ug3Var = (ug3) it.next();
            char e = ug3Var.e();
            char b = ug3Var.b();
            if (e == b) {
                ug3 ug3Var2 = (ug3) hashMap.get(Character.valueOf(e));
                if (ug3Var2 != null && ug3Var2.e() == ug3Var2.b()) {
                    if (ug3Var2 instanceof bya) {
                        byaVar = (bya) ug3Var2;
                    } else {
                        bya byaVar2 = new bya(e);
                        byaVar2.f(ug3Var2);
                        byaVar = byaVar2;
                    }
                    byaVar.f(ug3Var);
                    hashMap.put(Character.valueOf(e), byaVar);
                } else {
                    b(e, ug3Var, hashMap);
                }
            } else {
                b(e, ug3Var, hashMap);
                b(b, ug3Var, hashMap);
            }
        }
    }

    public static void e(isb isbVar, isb isbVar2, int i2) {
        if (isbVar != null && isbVar2 != null && isbVar != isbVar2) {
            StringBuilder sb = new StringBuilder(i2);
            sb.append(isbVar.g);
            pn6 pn6Var = (pn6) isbVar2.f;
            for (pn6 pn6Var2 = (pn6) isbVar.f; pn6Var2 != pn6Var; pn6Var2 = (pn6) pn6Var2.f) {
                sb.append(((isb) pn6Var2).g);
                pn6Var2.g();
            }
            isbVar.g = sb.toString();
        }
    }

    public static void f(pn6 pn6Var, pn6 pn6Var2) {
        isb isbVar = null;
        isb isbVar2 = null;
        int i2 = 0;
        while (pn6Var != null) {
            if (pn6Var instanceof isb) {
                isbVar2 = (isb) pn6Var;
                if (isbVar == null) {
                    isbVar = isbVar2;
                }
                i2 = isbVar2.g.length() + i2;
            } else {
                e(isbVar, isbVar2, i2);
                isbVar = null;
                isbVar2 = null;
                i2 = 0;
            }
            if (pn6Var == pn6Var2) {
                break;
            }
            pn6Var = (pn6) pn6Var.f;
        }
        e(isbVar, isbVar2, i2);
    }

    @Override
    public final void a(java.lang.String r26, defpackage.pn6 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eu5.a(java.lang.String, pn6):void");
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

    public final void h(tg3 tg3Var) {
        boolean z;
        pn6 pn6Var;
        HashMap hashMap = new HashMap();
        tg3 tg3Var2 = this.g;
        while (tg3Var2 != null) {
            tg3 tg3Var3 = tg3Var2.e;
            if (tg3Var3 == tg3Var) {
                break;
            }
            tg3Var2 = tg3Var3;
        }
        while (tg3Var2 != null) {
            isb isbVar = tg3Var2.a;
            char c = tg3Var2.b;
            ug3 ug3Var = (ug3) this.c.get(Character.valueOf(c));
            if (tg3Var2.d && ug3Var != null) {
                char e = ug3Var.e();
                tg3 tg3Var4 = tg3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    tg3Var4 = tg3Var4.e;
                    if (tg3Var4 == null || tg3Var4 == tg3Var || tg3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (tg3Var4.c && tg3Var4.b == e) {
                        i2 = ug3Var.d(tg3Var4, tg3Var2);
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
                        hashMap.put(Character.valueOf(c), tg3Var2.e);
                        if (!tg3Var2.c) {
                            i(tg3Var2);
                        }
                    }
                    tg3Var2 = tg3Var2.f;
                } else {
                    isb isbVar2 = tg3Var4.a;
                    tg3Var4.g -= i2;
                    tg3Var2.g -= i2;
                    isbVar2.g = gu2.m(i2, 0, isbVar2.g);
                    isbVar.g = gu2.m(i2, 0, isbVar.g);
                    tg3 tg3Var5 = tg3Var2.e;
                    while (tg3Var5 != null && tg3Var5 != tg3Var4) {
                        tg3 tg3Var6 = tg3Var5.e;
                        i(tg3Var5);
                        tg3Var5 = tg3Var6;
                    }
                    if (isbVar2 != isbVar && (pn6Var = (pn6) isbVar2.f) != isbVar) {
                        f(pn6Var, (pn6) isbVar.e);
                    }
                    ug3Var.a(isbVar2, isbVar, i2);
                    if (tg3Var4.g == 0) {
                        tg3Var4.a.g();
                        i(tg3Var4);
                    }
                    if (tg3Var2.g == 0) {
                        tg3 tg3Var7 = tg3Var2.f;
                        isbVar.g();
                        i(tg3Var2);
                        tg3Var2 = tg3Var7;
                    }
                }
            } else {
                tg3Var2 = tg3Var2.f;
            }
        }
        while (true) {
            tg3 tg3Var8 = this.g;
            if (tg3Var8 != null && tg3Var8 != tg3Var) {
                i(tg3Var8);
            } else {
                return;
            }
        }
    }

    public final void i(tg3 tg3Var) {
        tg3 tg3Var2 = tg3Var.e;
        if (tg3Var2 != null) {
            tg3Var2.f = tg3Var.f;
        }
        tg3 tg3Var3 = tg3Var.f;
        if (tg3Var3 == null) {
            this.g = tg3Var2;
        } else {
            tg3Var3.e = tg3Var2;
        }
    }
}
