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
public final class rw5 implements pw5 {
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
    public final xq4 d;
    public String e;
    public int f;
    public gh3 g;
    public g01 h;

    public rw5(xq4 xq4Var) {
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new jy((byte) 0), new jy((byte) 1)), hashMap);
        c((ArrayList) xq4Var.b, hashMap);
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
        this.d = xq4Var;
    }

    public static void b(char c, hh3 hh3Var, HashMap hashMap) {
        if (((hh3) hashMap.put(Character.valueOf(c), hh3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        d2b d2bVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hh3 hh3Var = (hh3) it.next();
            char e = hh3Var.e();
            char b = hh3Var.b();
            if (e == b) {
                hh3 hh3Var2 = (hh3) hashMap.get(Character.valueOf(e));
                if (hh3Var2 != null && hh3Var2.e() == hh3Var2.b()) {
                    if (hh3Var2 instanceof d2b) {
                        d2bVar = (d2b) hh3Var2;
                    } else {
                        d2b d2bVar2 = new d2b(e);
                        d2bVar2.f(hh3Var2);
                        d2bVar = d2bVar2;
                    }
                    d2bVar.f(hh3Var);
                    hashMap.put(Character.valueOf(e), d2bVar);
                } else {
                    b(e, hh3Var, hashMap);
                }
            } else {
                b(e, hh3Var, hashMap);
                b(b, hh3Var, hashMap);
            }
        }
    }

    public static void e(exb exbVar, exb exbVar2, int i2) {
        if (exbVar != null && exbVar2 != null && exbVar != exbVar2) {
            StringBuilder sb = new StringBuilder(i2);
            sb.append(exbVar.g);
            jq6 jq6Var = (jq6) exbVar2.f;
            for (jq6 jq6Var2 = (jq6) exbVar.f; jq6Var2 != jq6Var; jq6Var2 = (jq6) jq6Var2.f) {
                sb.append(((exb) jq6Var2).g);
                jq6Var2.g();
            }
            exbVar.g = sb.toString();
        }
    }

    public static void f(jq6 jq6Var, jq6 jq6Var2) {
        exb exbVar = null;
        exb exbVar2 = null;
        int i2 = 0;
        while (jq6Var != null) {
            if (jq6Var instanceof exb) {
                exbVar2 = (exb) jq6Var;
                if (exbVar == null) {
                    exbVar = exbVar2;
                }
                i2 = exbVar2.g.length() + i2;
            } else {
                e(exbVar, exbVar2, i2);
                exbVar = null;
                exbVar2 = null;
                i2 = 0;
            }
            if (jq6Var == jq6Var2) {
                break;
            }
            jq6Var = (jq6) jq6Var.f;
        }
        e(exbVar, exbVar2, i2);
    }

    @Override
    public final void a(java.lang.String r26, defpackage.jq6 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rw5.a(java.lang.String, jq6):void");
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

    public final void h(gh3 gh3Var) {
        boolean z;
        jq6 jq6Var;
        HashMap hashMap = new HashMap();
        gh3 gh3Var2 = this.g;
        while (gh3Var2 != null) {
            gh3 gh3Var3 = gh3Var2.e;
            if (gh3Var3 == gh3Var) {
                break;
            }
            gh3Var2 = gh3Var3;
        }
        while (gh3Var2 != null) {
            exb exbVar = gh3Var2.a;
            char c = gh3Var2.b;
            hh3 hh3Var = (hh3) this.c.get(Character.valueOf(c));
            if (gh3Var2.d && hh3Var != null) {
                char e = hh3Var.e();
                gh3 gh3Var4 = gh3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    gh3Var4 = gh3Var4.e;
                    if (gh3Var4 == null || gh3Var4 == gh3Var || gh3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (gh3Var4.c && gh3Var4.b == e) {
                        i2 = hh3Var.d(gh3Var4, gh3Var2);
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
                        hashMap.put(Character.valueOf(c), gh3Var2.e);
                        if (!gh3Var2.c) {
                            i(gh3Var2);
                        }
                    }
                    gh3Var2 = gh3Var2.f;
                } else {
                    exb exbVar2 = gh3Var4.a;
                    gh3Var4.g -= i2;
                    gh3Var2.g -= i2;
                    exbVar2.g = xu2.l(i2, 0, exbVar2.g);
                    exbVar.g = xu2.l(i2, 0, exbVar.g);
                    gh3 gh3Var5 = gh3Var2.e;
                    while (gh3Var5 != null && gh3Var5 != gh3Var4) {
                        gh3 gh3Var6 = gh3Var5.e;
                        i(gh3Var5);
                        gh3Var5 = gh3Var6;
                    }
                    if (exbVar2 != exbVar && (jq6Var = (jq6) exbVar2.f) != exbVar) {
                        f(jq6Var, (jq6) exbVar.e);
                    }
                    hh3Var.a(exbVar2, exbVar, i2);
                    if (gh3Var4.g == 0) {
                        gh3Var4.a.g();
                        i(gh3Var4);
                    }
                    if (gh3Var2.g == 0) {
                        gh3 gh3Var7 = gh3Var2.f;
                        exbVar.g();
                        i(gh3Var2);
                        gh3Var2 = gh3Var7;
                    }
                }
            } else {
                gh3Var2 = gh3Var2.f;
            }
        }
        while (true) {
            gh3 gh3Var8 = this.g;
            if (gh3Var8 != null && gh3Var8 != gh3Var) {
                i(gh3Var8);
            } else {
                return;
            }
        }
    }

    public final void i(gh3 gh3Var) {
        gh3 gh3Var2 = gh3Var.e;
        if (gh3Var2 != null) {
            gh3Var2.f = gh3Var.f;
        }
        gh3 gh3Var3 = gh3Var.f;
        if (gh3Var3 == null) {
            this.g = gh3Var2;
        } else {
            gh3Var3.e = gh3Var2;
        }
    }
}
