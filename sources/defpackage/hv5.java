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
public final class hv5 implements fv5 {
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
    public final it4 d;
    public String e;
    public int f;
    public xg3 g;
    public j01 h;

    public hv5(it4 it4Var) {
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new iy((byte) 0), new iy((byte) 1)), hashMap);
        c((ArrayList) it4Var.b, hashMap);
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
        this.d = it4Var;
    }

    public static void b(char c, yg3 yg3Var, HashMap hashMap) {
        if (((yg3) hashMap.put(Character.valueOf(c), yg3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        rya ryaVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            yg3 yg3Var = (yg3) it.next();
            char e = yg3Var.e();
            char b = yg3Var.b();
            if (e == b) {
                yg3 yg3Var2 = (yg3) hashMap.get(Character.valueOf(e));
                if (yg3Var2 != null && yg3Var2.e() == yg3Var2.b()) {
                    if (yg3Var2 instanceof rya) {
                        ryaVar = (rya) yg3Var2;
                    } else {
                        rya ryaVar2 = new rya(e);
                        ryaVar2.f(yg3Var2);
                        ryaVar = ryaVar2;
                    }
                    ryaVar.f(yg3Var);
                    hashMap.put(Character.valueOf(e), ryaVar);
                } else {
                    b(e, yg3Var, hashMap);
                }
            } else {
                b(e, yg3Var, hashMap);
                b(b, yg3Var, hashMap);
            }
        }
    }

    public static void e(zsb zsbVar, zsb zsbVar2, int i2) {
        if (zsbVar != null && zsbVar2 != null && zsbVar != zsbVar2) {
            StringBuilder sb = new StringBuilder(i2);
            sb.append(zsbVar.g);
            uo6 uo6Var = (uo6) zsbVar2.f;
            for (uo6 uo6Var2 = (uo6) zsbVar.f; uo6Var2 != uo6Var; uo6Var2 = (uo6) uo6Var2.f) {
                sb.append(((zsb) uo6Var2).g);
                uo6Var2.g();
            }
            zsbVar.g = sb.toString();
        }
    }

    public static void f(uo6 uo6Var, uo6 uo6Var2) {
        zsb zsbVar = null;
        zsb zsbVar2 = null;
        int i2 = 0;
        while (uo6Var != null) {
            if (uo6Var instanceof zsb) {
                zsbVar2 = (zsb) uo6Var;
                if (zsbVar == null) {
                    zsbVar = zsbVar2;
                }
                i2 = zsbVar2.g.length() + i2;
            } else {
                e(zsbVar, zsbVar2, i2);
                zsbVar = null;
                zsbVar2 = null;
                i2 = 0;
            }
            if (uo6Var == uo6Var2) {
                break;
            }
            uo6Var = (uo6) uo6Var.f;
        }
        e(zsbVar, zsbVar2, i2);
    }

    @Override
    public final void a(java.lang.String r26, defpackage.uo6 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hv5.a(java.lang.String, uo6):void");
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

    public final void h(xg3 xg3Var) {
        boolean z;
        uo6 uo6Var;
        HashMap hashMap = new HashMap();
        xg3 xg3Var2 = this.g;
        while (xg3Var2 != null) {
            xg3 xg3Var3 = xg3Var2.e;
            if (xg3Var3 == xg3Var) {
                break;
            }
            xg3Var2 = xg3Var3;
        }
        while (xg3Var2 != null) {
            zsb zsbVar = xg3Var2.a;
            char c = xg3Var2.b;
            yg3 yg3Var = (yg3) this.c.get(Character.valueOf(c));
            if (xg3Var2.d && yg3Var != null) {
                char e = yg3Var.e();
                xg3 xg3Var4 = xg3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    xg3Var4 = xg3Var4.e;
                    if (xg3Var4 == null || xg3Var4 == xg3Var || xg3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (xg3Var4.c && xg3Var4.b == e) {
                        i2 = yg3Var.d(xg3Var4, xg3Var2);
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
                        hashMap.put(Character.valueOf(c), xg3Var2.e);
                        if (!xg3Var2.c) {
                            i(xg3Var2);
                        }
                    }
                    xg3Var2 = xg3Var2.f;
                } else {
                    zsb zsbVar2 = xg3Var4.a;
                    xg3Var4.g -= i2;
                    xg3Var2.g -= i2;
                    zsbVar2.g = ku2.m(i2, 0, zsbVar2.g);
                    zsbVar.g = ku2.m(i2, 0, zsbVar.g);
                    xg3 xg3Var5 = xg3Var2.e;
                    while (xg3Var5 != null && xg3Var5 != xg3Var4) {
                        xg3 xg3Var6 = xg3Var5.e;
                        i(xg3Var5);
                        xg3Var5 = xg3Var6;
                    }
                    if (zsbVar2 != zsbVar && (uo6Var = (uo6) zsbVar2.f) != zsbVar) {
                        f(uo6Var, (uo6) zsbVar.e);
                    }
                    yg3Var.a(zsbVar2, zsbVar, i2);
                    if (xg3Var4.g == 0) {
                        xg3Var4.a.g();
                        i(xg3Var4);
                    }
                    if (xg3Var2.g == 0) {
                        xg3 xg3Var7 = xg3Var2.f;
                        zsbVar.g();
                        i(xg3Var2);
                        xg3Var2 = xg3Var7;
                    }
                }
            } else {
                xg3Var2 = xg3Var2.f;
            }
        }
        while (true) {
            xg3 xg3Var8 = this.g;
            if (xg3Var8 != null && xg3Var8 != xg3Var) {
                i(xg3Var8);
            } else {
                return;
            }
        }
    }

    public final void i(xg3 xg3Var) {
        xg3 xg3Var2 = xg3Var.e;
        if (xg3Var2 != null) {
            xg3Var2.f = xg3Var.f;
        }
        xg3 xg3Var3 = xg3Var.f;
        if (xg3Var3 == null) {
            this.g = xg3Var2;
        } else {
            xg3Var3.e = xg3Var2;
        }
    }
}
