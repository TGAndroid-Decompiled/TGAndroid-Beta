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
public final class qt5 implements ot5 {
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
    public final up4 d;
    public String e;
    public int f;
    public og3 g;
    public zz0 h;

    public qt5(up4 up4Var) {
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new yx((byte) 0), new yx((byte) 1)), hashMap);
        c((ArrayList) up4Var.b, hashMap);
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
        this.d = up4Var;
    }

    public static void b(char c, pg3 pg3Var, HashMap hashMap) {
        if (((pg3) hashMap.put(Character.valueOf(c), pg3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        fwa fwaVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            pg3 pg3Var = (pg3) it.next();
            char e = pg3Var.e();
            char b = pg3Var.b();
            if (e == b) {
                pg3 pg3Var2 = (pg3) hashMap.get(Character.valueOf(e));
                if (pg3Var2 != null && pg3Var2.e() == pg3Var2.b()) {
                    if (pg3Var2 instanceof fwa) {
                        fwaVar = (fwa) pg3Var2;
                    } else {
                        fwa fwaVar2 = new fwa(e);
                        fwaVar2.f(pg3Var2);
                        fwaVar = fwaVar2;
                    }
                    fwaVar.f(pg3Var);
                    hashMap.put(Character.valueOf(e), fwaVar);
                } else {
                    b(e, pg3Var, hashMap);
                }
            } else {
                b(e, pg3Var, hashMap);
                b(b, pg3Var, hashMap);
            }
        }
    }

    public static void e(oqb oqbVar, oqb oqbVar2, int i2) {
        if (oqbVar != null && oqbVar2 != null && oqbVar != oqbVar2) {
            StringBuilder sb = new StringBuilder(i2);
            sb.append(oqbVar.g);
            zm6 zm6Var = (zm6) oqbVar2.f;
            for (zm6 zm6Var2 = (zm6) oqbVar.f; zm6Var2 != zm6Var; zm6Var2 = (zm6) zm6Var2.f) {
                sb.append(((oqb) zm6Var2).g);
                zm6Var2.g();
            }
            oqbVar.g = sb.toString();
        }
    }

    public static void f(zm6 zm6Var, zm6 zm6Var2) {
        oqb oqbVar = null;
        oqb oqbVar2 = null;
        int i2 = 0;
        while (zm6Var != null) {
            if (zm6Var instanceof oqb) {
                oqbVar2 = (oqb) zm6Var;
                if (oqbVar == null) {
                    oqbVar = oqbVar2;
                }
                i2 = oqbVar2.g.length() + i2;
            } else {
                e(oqbVar, oqbVar2, i2);
                oqbVar = null;
                oqbVar2 = null;
                i2 = 0;
            }
            if (zm6Var == zm6Var2) {
                break;
            }
            zm6Var = (zm6) zm6Var.f;
        }
        e(oqbVar, oqbVar2, i2);
    }

    @Override
    public final void a(java.lang.String r26, defpackage.zm6 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qt5.a(java.lang.String, zm6):void");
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

    public final void h(og3 og3Var) {
        boolean z;
        zm6 zm6Var;
        HashMap hashMap = new HashMap();
        og3 og3Var2 = this.g;
        while (og3Var2 != null) {
            og3 og3Var3 = og3Var2.e;
            if (og3Var3 == og3Var) {
                break;
            }
            og3Var2 = og3Var3;
        }
        while (og3Var2 != null) {
            oqb oqbVar = og3Var2.a;
            char c = og3Var2.b;
            pg3 pg3Var = (pg3) this.c.get(Character.valueOf(c));
            if (og3Var2.d && pg3Var != null) {
                char e = pg3Var.e();
                og3 og3Var4 = og3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    og3Var4 = og3Var4.e;
                    if (og3Var4 == null || og3Var4 == og3Var || og3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (og3Var4.c && og3Var4.b == e) {
                        i2 = pg3Var.d(og3Var4, og3Var2);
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
                        hashMap.put(Character.valueOf(c), og3Var2.e);
                        if (!og3Var2.c) {
                            i(og3Var2);
                        }
                    }
                    og3Var2 = og3Var2.f;
                } else {
                    oqb oqbVar2 = og3Var4.a;
                    og3Var4.g -= i2;
                    og3Var2.g -= i2;
                    oqbVar2.g = zt2.m(i2, 0, oqbVar2.g);
                    oqbVar.g = zt2.m(i2, 0, oqbVar.g);
                    og3 og3Var5 = og3Var2.e;
                    while (og3Var5 != null && og3Var5 != og3Var4) {
                        og3 og3Var6 = og3Var5.e;
                        i(og3Var5);
                        og3Var5 = og3Var6;
                    }
                    if (oqbVar2 != oqbVar && (zm6Var = (zm6) oqbVar2.f) != oqbVar) {
                        f(zm6Var, (zm6) oqbVar.e);
                    }
                    pg3Var.a(oqbVar2, oqbVar, i2);
                    if (og3Var4.g == 0) {
                        og3Var4.a.g();
                        i(og3Var4);
                    }
                    if (og3Var2.g == 0) {
                        og3 og3Var7 = og3Var2.f;
                        oqbVar.g();
                        i(og3Var2);
                        og3Var2 = og3Var7;
                    }
                }
            } else {
                og3Var2 = og3Var2.f;
            }
        }
        while (true) {
            og3 og3Var8 = this.g;
            if (og3Var8 != null && og3Var8 != og3Var) {
                i(og3Var8);
            } else {
                return;
            }
        }
    }

    public final void i(og3 og3Var) {
        og3 og3Var2 = og3Var.e;
        if (og3Var2 != null) {
            og3Var2.f = og3Var.f;
        }
        og3 og3Var3 = og3Var.f;
        if (og3Var3 == null) {
            this.g = og3Var2;
        } else {
            og3Var3.e = og3Var2;
        }
    }
}
