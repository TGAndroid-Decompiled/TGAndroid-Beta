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
public final class lw5 implements jw5 {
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
    public final dy3 d;
    public String e;
    public int f;
    public zh3 g;
    public r01 h;

    public lw5(dy3 dy3Var) {
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new xy((byte) 0), new xy((byte) 1)), hashMap);
        c((ArrayList) dy3Var.b, hashMap);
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
        this.d = dy3Var;
    }

    public static void b(char c, ai3 ai3Var, HashMap hashMap) {
        if (((ai3) hashMap.put(Character.valueOf(c), ai3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        pya pyaVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ai3 ai3Var = (ai3) it.next();
            char e = ai3Var.e();
            char b = ai3Var.b();
            if (e == b) {
                ai3 ai3Var2 = (ai3) hashMap.get(Character.valueOf(e));
                if (ai3Var2 != null && ai3Var2.e() == ai3Var2.b()) {
                    if (ai3Var2 instanceof pya) {
                        pyaVar = (pya) ai3Var2;
                    } else {
                        pya pyaVar2 = new pya(e);
                        pyaVar2.f(ai3Var2);
                        pyaVar = pyaVar2;
                    }
                    pyaVar.f(ai3Var);
                    hashMap.put(Character.valueOf(e), pyaVar);
                } else {
                    b(e, ai3Var, hashMap);
                }
            } else {
                b(e, ai3Var, hashMap);
                b(b, ai3Var, hashMap);
            }
        }
    }

    public static void e(rfe rfeVar, rfe rfeVar2, int i2) {
        if (rfeVar != null && rfeVar2 != null && rfeVar != rfeVar2) {
            StringBuilder sb = new StringBuilder(i2);
            sb.append(rfeVar.g);
            wp6 wp6Var = (wp6) rfeVar2.f;
            for (wp6 wp6Var2 = (wp6) rfeVar.f; wp6Var2 != wp6Var; wp6Var2 = (wp6) wp6Var2.f) {
                sb.append(((rfe) wp6Var2).g);
                wp6Var2.g();
            }
            rfeVar.g = sb.toString();
        }
    }

    public static void f(wp6 wp6Var, wp6 wp6Var2) {
        rfe rfeVar = null;
        rfe rfeVar2 = null;
        int i2 = 0;
        while (wp6Var != null) {
            if (wp6Var instanceof rfe) {
                rfeVar2 = (rfe) wp6Var;
                if (rfeVar == null) {
                    rfeVar = rfeVar2;
                }
                i2 = rfeVar2.g.length() + i2;
            } else {
                e(rfeVar, rfeVar2, i2);
                rfeVar = null;
                rfeVar2 = null;
                i2 = 0;
            }
            if (wp6Var == wp6Var2) {
                break;
            }
            wp6Var = (wp6) wp6Var.f;
        }
        e(rfeVar, rfeVar2, i2);
    }

    @Override
    public final void a(java.lang.String r26, defpackage.wp6 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lw5.a(java.lang.String, wp6):void");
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

    public final void h(zh3 zh3Var) {
        boolean z;
        wp6 wp6Var;
        HashMap hashMap = new HashMap();
        zh3 zh3Var2 = this.g;
        while (zh3Var2 != null) {
            zh3 zh3Var3 = zh3Var2.e;
            if (zh3Var3 == zh3Var) {
                break;
            }
            zh3Var2 = zh3Var3;
        }
        while (zh3Var2 != null) {
            rfe rfeVar = zh3Var2.a;
            char c = zh3Var2.b;
            ai3 ai3Var = (ai3) this.c.get(Character.valueOf(c));
            if (zh3Var2.d && ai3Var != null) {
                char e = ai3Var.e();
                zh3 zh3Var4 = zh3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    zh3Var4 = zh3Var4.e;
                    if (zh3Var4 == null || zh3Var4 == zh3Var || zh3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (zh3Var4.c && zh3Var4.b == e) {
                        i2 = ai3Var.d(zh3Var4, zh3Var2);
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
                        hashMap.put(Character.valueOf(c), zh3Var2.e);
                        if (!zh3Var2.c) {
                            i(zh3Var2);
                        }
                    }
                    zh3Var2 = zh3Var2.f;
                } else {
                    rfe rfeVar2 = zh3Var4.a;
                    zh3Var4.g -= i2;
                    zh3Var2.g -= i2;
                    rfeVar2.g = du2.n(i2, 0, rfeVar2.g);
                    rfeVar.g = du2.n(i2, 0, rfeVar.g);
                    zh3 zh3Var5 = zh3Var2.e;
                    while (zh3Var5 != null && zh3Var5 != zh3Var4) {
                        zh3 zh3Var6 = zh3Var5.e;
                        i(zh3Var5);
                        zh3Var5 = zh3Var6;
                    }
                    if (rfeVar2 != rfeVar && (wp6Var = (wp6) rfeVar2.f) != rfeVar) {
                        f(wp6Var, (wp6) rfeVar.e);
                    }
                    ai3Var.a(rfeVar2, rfeVar, i2);
                    if (zh3Var4.g == 0) {
                        zh3Var4.a.g();
                        i(zh3Var4);
                    }
                    if (zh3Var2.g == 0) {
                        zh3 zh3Var7 = zh3Var2.f;
                        rfeVar.g();
                        i(zh3Var2);
                        zh3Var2 = zh3Var7;
                    }
                }
            } else {
                zh3Var2 = zh3Var2.f;
            }
        }
        while (true) {
            zh3 zh3Var8 = this.g;
            if (zh3Var8 != null && zh3Var8 != zh3Var) {
                i(zh3Var8);
            } else {
                return;
            }
        }
    }

    public final void i(zh3 zh3Var) {
        zh3 zh3Var2 = zh3Var.e;
        if (zh3Var2 != null) {
            zh3Var2.f = zh3Var.f;
        }
        zh3 zh3Var3 = zh3Var.f;
        if (zh3Var3 == null) {
            this.g = zh3Var2;
        } else {
            zh3Var3.e = zh3Var2;
        }
    }
}
