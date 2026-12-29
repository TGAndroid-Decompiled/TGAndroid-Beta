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
public final class nw5 implements lw5 {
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
    public final ey3 d;
    public String e;
    public int f;
    public ai3 g;
    public s01 h;

    public nw5(ey3 ey3Var) {
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new xy((byte) 0), new xy((byte) 1)), hashMap);
        c((ArrayList) ey3Var.b, hashMap);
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
        this.d = ey3Var;
    }

    public static void b(char c, bi3 bi3Var, HashMap hashMap) {
        if (((bi3) hashMap.put(Character.valueOf(c), bi3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        k0b k0bVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            bi3 bi3Var = (bi3) it.next();
            char e = bi3Var.e();
            char b = bi3Var.b();
            if (e == b) {
                bi3 bi3Var2 = (bi3) hashMap.get(Character.valueOf(e));
                if (bi3Var2 != null && bi3Var2.e() == bi3Var2.b()) {
                    if (bi3Var2 instanceof k0b) {
                        k0bVar = (k0b) bi3Var2;
                    } else {
                        k0b k0bVar2 = new k0b(e);
                        k0bVar2.f(bi3Var2);
                        k0bVar = k0bVar2;
                    }
                    k0bVar.f(bi3Var);
                    hashMap.put(Character.valueOf(e), k0bVar);
                } else {
                    b(e, bi3Var, hashMap);
                }
            } else {
                b(e, bi3Var, hashMap);
                b(b, bi3Var, hashMap);
            }
        }
    }

    public static void e(nie nieVar, nie nieVar2, int i2) {
        if (nieVar != null && nieVar2 != null && nieVar != nieVar2) {
            StringBuilder sb = new StringBuilder(i2);
            sb.append(nieVar.g);
            rq6 rq6Var = (rq6) nieVar2.f;
            for (rq6 rq6Var2 = (rq6) nieVar.f; rq6Var2 != rq6Var; rq6Var2 = (rq6) rq6Var2.f) {
                sb.append(((nie) rq6Var2).g);
                rq6Var2.g();
            }
            nieVar.g = sb.toString();
        }
    }

    public static void f(rq6 rq6Var, rq6 rq6Var2) {
        nie nieVar = null;
        nie nieVar2 = null;
        int i2 = 0;
        while (rq6Var != null) {
            if (rq6Var instanceof nie) {
                nieVar2 = (nie) rq6Var;
                if (nieVar == null) {
                    nieVar = nieVar2;
                }
                i2 = nieVar2.g.length() + i2;
            } else {
                e(nieVar, nieVar2, i2);
                nieVar = null;
                nieVar2 = null;
                i2 = 0;
            }
            if (rq6Var == rq6Var2) {
                break;
            }
            rq6Var = (rq6) rq6Var.f;
        }
        e(nieVar, nieVar2, i2);
    }

    @Override
    public final void a(java.lang.String r26, defpackage.rq6 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nw5.a(java.lang.String, rq6):void");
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

    public final void h(ai3 ai3Var) {
        boolean z;
        rq6 rq6Var;
        HashMap hashMap = new HashMap();
        ai3 ai3Var2 = this.g;
        while (ai3Var2 != null) {
            ai3 ai3Var3 = ai3Var2.e;
            if (ai3Var3 == ai3Var) {
                break;
            }
            ai3Var2 = ai3Var3;
        }
        while (ai3Var2 != null) {
            nie nieVar = ai3Var2.a;
            char c = ai3Var2.b;
            bi3 bi3Var = (bi3) this.c.get(Character.valueOf(c));
            if (ai3Var2.d && bi3Var != null) {
                char e = bi3Var.e();
                ai3 ai3Var4 = ai3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    ai3Var4 = ai3Var4.e;
                    if (ai3Var4 == null || ai3Var4 == ai3Var || ai3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (ai3Var4.c && ai3Var4.b == e) {
                        i2 = bi3Var.d(ai3Var4, ai3Var2);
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
                        hashMap.put(Character.valueOf(c), ai3Var2.e);
                        if (!ai3Var2.c) {
                            i(ai3Var2);
                        }
                    }
                    ai3Var2 = ai3Var2.f;
                } else {
                    nie nieVar2 = ai3Var4.a;
                    ai3Var4.g -= i2;
                    ai3Var2.g -= i2;
                    nieVar2.g = eu2.n(i2, 0, nieVar2.g);
                    nieVar.g = eu2.n(i2, 0, nieVar.g);
                    ai3 ai3Var5 = ai3Var2.e;
                    while (ai3Var5 != null && ai3Var5 != ai3Var4) {
                        ai3 ai3Var6 = ai3Var5.e;
                        i(ai3Var5);
                        ai3Var5 = ai3Var6;
                    }
                    if (nieVar2 != nieVar && (rq6Var = (rq6) nieVar2.f) != nieVar) {
                        f(rq6Var, (rq6) nieVar.e);
                    }
                    bi3Var.a(nieVar2, nieVar, i2);
                    if (ai3Var4.g == 0) {
                        ai3Var4.a.g();
                        i(ai3Var4);
                    }
                    if (ai3Var2.g == 0) {
                        ai3 ai3Var7 = ai3Var2.f;
                        nieVar.g();
                        i(ai3Var2);
                        ai3Var2 = ai3Var7;
                    }
                }
            } else {
                ai3Var2 = ai3Var2.f;
            }
        }
        while (true) {
            ai3 ai3Var8 = this.g;
            if (ai3Var8 != null && ai3Var8 != ai3Var) {
                i(ai3Var8);
            } else {
                return;
            }
        }
    }

    public final void i(ai3 ai3Var) {
        ai3 ai3Var2 = ai3Var.e;
        if (ai3Var2 != null) {
            ai3Var2.f = ai3Var.f;
        }
        ai3 ai3Var3 = ai3Var.f;
        if (ai3Var3 == null) {
            this.g = ai3Var2;
        } else {
            ai3Var3.e = ai3Var2;
        }
    }
}
