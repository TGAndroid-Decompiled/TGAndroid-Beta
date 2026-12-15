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
public final class fw5 implements dw5 {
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
    public final yt4 d;
    public String e;
    public int f;
    public jh3 g;
    public j01 h;

    public fw5(yt4 yt4Var) {
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new jy((byte) 0), new jy((byte) 1)), hashMap);
        c((ArrayList) yt4Var.b, hashMap);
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
        this.d = yt4Var;
    }

    public static void b(char c, kh3 kh3Var, HashMap hashMap) {
        if (((kh3) hashMap.put(Character.valueOf(c), kh3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        f0b f0bVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            kh3 kh3Var = (kh3) it.next();
            char e = kh3Var.e();
            char b = kh3Var.b();
            if (e == b) {
                kh3 kh3Var2 = (kh3) hashMap.get(Character.valueOf(e));
                if (kh3Var2 != null && kh3Var2.e() == kh3Var2.b()) {
                    if (kh3Var2 instanceof f0b) {
                        f0bVar = (f0b) kh3Var2;
                    } else {
                        f0b f0bVar2 = new f0b(e);
                        f0bVar2.f(kh3Var2);
                        f0bVar = f0bVar2;
                    }
                    f0bVar.f(kh3Var);
                    hashMap.put(Character.valueOf(e), f0bVar);
                } else {
                    b(e, kh3Var, hashMap);
                }
            } else {
                b(e, kh3Var, hashMap);
                b(b, kh3Var, hashMap);
            }
        }
    }

    public static void e(wub wubVar, wub wubVar2, int i2) {
        if (wubVar != null && wubVar2 != null && wubVar != wubVar2) {
            StringBuilder sb = new StringBuilder(i2);
            sb.append(wubVar.g);
            sp6 sp6Var = (sp6) wubVar2.f;
            for (sp6 sp6Var2 = (sp6) wubVar.f; sp6Var2 != sp6Var; sp6Var2 = (sp6) sp6Var2.f) {
                sb.append(((wub) sp6Var2).g);
                sp6Var2.g();
            }
            wubVar.g = sb.toString();
        }
    }

    public static void f(sp6 sp6Var, sp6 sp6Var2) {
        wub wubVar = null;
        wub wubVar2 = null;
        int i2 = 0;
        while (sp6Var != null) {
            if (sp6Var instanceof wub) {
                wubVar2 = (wub) sp6Var;
                if (wubVar == null) {
                    wubVar = wubVar2;
                }
                i2 = wubVar2.g.length() + i2;
            } else {
                e(wubVar, wubVar2, i2);
                wubVar = null;
                wubVar2 = null;
                i2 = 0;
            }
            if (sp6Var == sp6Var2) {
                break;
            }
            sp6Var = (sp6) sp6Var.f;
        }
        e(wubVar, wubVar2, i2);
    }

    @Override
    public final void a(java.lang.String r26, defpackage.sp6 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw5.a(java.lang.String, sp6):void");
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

    public final void h(jh3 jh3Var) {
        boolean z;
        sp6 sp6Var;
        HashMap hashMap = new HashMap();
        jh3 jh3Var2 = this.g;
        while (jh3Var2 != null) {
            jh3 jh3Var3 = jh3Var2.e;
            if (jh3Var3 == jh3Var) {
                break;
            }
            jh3Var2 = jh3Var3;
        }
        while (jh3Var2 != null) {
            wub wubVar = jh3Var2.a;
            char c = jh3Var2.b;
            kh3 kh3Var = (kh3) this.c.get(Character.valueOf(c));
            if (jh3Var2.d && kh3Var != null) {
                char e = kh3Var.e();
                jh3 jh3Var4 = jh3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    jh3Var4 = jh3Var4.e;
                    if (jh3Var4 == null || jh3Var4 == jh3Var || jh3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (jh3Var4.c && jh3Var4.b == e) {
                        i2 = kh3Var.d(jh3Var4, jh3Var2);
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
                        hashMap.put(Character.valueOf(c), jh3Var2.e);
                        if (!jh3Var2.c) {
                            i(jh3Var2);
                        }
                    }
                    jh3Var2 = jh3Var2.f;
                } else {
                    wub wubVar2 = jh3Var4.a;
                    jh3Var4.g -= i2;
                    jh3Var2.g -= i2;
                    wubVar2.g = zu2.l(i2, 0, wubVar2.g);
                    wubVar.g = zu2.l(i2, 0, wubVar.g);
                    jh3 jh3Var5 = jh3Var2.e;
                    while (jh3Var5 != null && jh3Var5 != jh3Var4) {
                        jh3 jh3Var6 = jh3Var5.e;
                        i(jh3Var5);
                        jh3Var5 = jh3Var6;
                    }
                    if (wubVar2 != wubVar && (sp6Var = (sp6) wubVar2.f) != wubVar) {
                        f(sp6Var, (sp6) wubVar.e);
                    }
                    kh3Var.a(wubVar2, wubVar, i2);
                    if (jh3Var4.g == 0) {
                        jh3Var4.a.g();
                        i(jh3Var4);
                    }
                    if (jh3Var2.g == 0) {
                        jh3 jh3Var7 = jh3Var2.f;
                        wubVar.g();
                        i(jh3Var2);
                        jh3Var2 = jh3Var7;
                    }
                }
            } else {
                jh3Var2 = jh3Var2.f;
            }
        }
        while (true) {
            jh3 jh3Var8 = this.g;
            if (jh3Var8 != null && jh3Var8 != jh3Var) {
                i(jh3Var8);
            } else {
                return;
            }
        }
    }

    public final void i(jh3 jh3Var) {
        jh3 jh3Var2 = jh3Var.e;
        if (jh3Var2 != null) {
            jh3Var2.f = jh3Var.f;
        }
        jh3 jh3Var3 = jh3Var.f;
        if (jh3Var3 == null) {
            this.g = jh3Var2;
        } else {
            jh3Var3.e = jh3Var2;
        }
    }
}
