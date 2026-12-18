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
public final class c16 implements a16 {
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
    public final bb4 d;
    public String e;
    public int f;
    public yj3 g;
    public z01 h;

    public c16(bb4 bb4Var) {
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new oy((byte) 0), new oy((byte) 1)), hashMap);
        c((ArrayList) bb4Var.b, hashMap);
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
        this.d = bb4Var;
    }

    public static void b(char c, zj3 zj3Var, HashMap hashMap) {
        if (((zj3) hashMap.put(Character.valueOf(c), zj3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        b8b b8bVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zj3 zj3Var = (zj3) it.next();
            char e = zj3Var.e();
            char b = zj3Var.b();
            if (e == b) {
                zj3 zj3Var2 = (zj3) hashMap.get(Character.valueOf(e));
                if (zj3Var2 != null && zj3Var2.e() == zj3Var2.b()) {
                    if (zj3Var2 instanceof b8b) {
                        b8bVar = (b8b) zj3Var2;
                    } else {
                        b8b b8bVar2 = new b8b(e);
                        b8bVar2.f(zj3Var2);
                        b8bVar = b8bVar2;
                    }
                    b8bVar.f(zj3Var);
                    hashMap.put(Character.valueOf(e), b8bVar);
                } else {
                    b(e, zj3Var, hashMap);
                }
            } else {
                b(e, zj3Var, hashMap);
                b(b, zj3Var, hashMap);
            }
        }
    }

    public static void e(z2c z2cVar, z2c z2cVar2, int i2) {
        if (z2cVar != null && z2cVar2 != null && z2cVar != z2cVar2) {
            StringBuilder sb = new StringBuilder(i2);
            sb.append(z2cVar.g);
            bv6 bv6Var = (bv6) z2cVar2.f;
            for (bv6 bv6Var2 = (bv6) z2cVar.f; bv6Var2 != bv6Var; bv6Var2 = (bv6) bv6Var2.f) {
                sb.append(((z2c) bv6Var2).g);
                bv6Var2.g();
            }
            z2cVar.g = sb.toString();
        }
    }

    public static void f(bv6 bv6Var, bv6 bv6Var2) {
        z2c z2cVar = null;
        z2c z2cVar2 = null;
        int i2 = 0;
        while (bv6Var != null) {
            if (bv6Var instanceof z2c) {
                z2cVar2 = (z2c) bv6Var;
                if (z2cVar == null) {
                    z2cVar = z2cVar2;
                }
                i2 = z2cVar2.g.length() + i2;
            } else {
                e(z2cVar, z2cVar2, i2);
                z2cVar = null;
                z2cVar2 = null;
                i2 = 0;
            }
            if (bv6Var == bv6Var2) {
                break;
            }
            bv6Var = (bv6) bv6Var.f;
        }
        e(z2cVar, z2cVar2, i2);
    }

    @Override
    public final void a(java.lang.String r26, defpackage.bv6 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c16.a(java.lang.String, bv6):void");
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

    public final void h(yj3 yj3Var) {
        boolean z;
        bv6 bv6Var;
        HashMap hashMap = new HashMap();
        yj3 yj3Var2 = this.g;
        while (yj3Var2 != null) {
            yj3 yj3Var3 = yj3Var2.e;
            if (yj3Var3 == yj3Var) {
                break;
            }
            yj3Var2 = yj3Var3;
        }
        while (yj3Var2 != null) {
            z2c z2cVar = yj3Var2.a;
            char c = yj3Var2.b;
            zj3 zj3Var = (zj3) this.c.get(Character.valueOf(c));
            if (yj3Var2.d && zj3Var != null) {
                char e = zj3Var.e();
                yj3 yj3Var4 = yj3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    yj3Var4 = yj3Var4.e;
                    if (yj3Var4 == null || yj3Var4 == yj3Var || yj3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (yj3Var4.c && yj3Var4.b == e) {
                        i2 = zj3Var.d(yj3Var4, yj3Var2);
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
                        hashMap.put(Character.valueOf(c), yj3Var2.e);
                        if (!yj3Var2.c) {
                            i(yj3Var2);
                        }
                    }
                    yj3Var2 = yj3Var2.f;
                } else {
                    z2c z2cVar2 = yj3Var4.a;
                    yj3Var4.g -= i2;
                    yj3Var2.g -= i2;
                    z2cVar2.g = xv2.n(i2, 0, z2cVar2.g);
                    z2cVar.g = xv2.n(i2, 0, z2cVar.g);
                    yj3 yj3Var5 = yj3Var2.e;
                    while (yj3Var5 != null && yj3Var5 != yj3Var4) {
                        yj3 yj3Var6 = yj3Var5.e;
                        i(yj3Var5);
                        yj3Var5 = yj3Var6;
                    }
                    if (z2cVar2 != z2cVar && (bv6Var = (bv6) z2cVar2.f) != z2cVar) {
                        f(bv6Var, (bv6) z2cVar.e);
                    }
                    zj3Var.a(z2cVar2, z2cVar, i2);
                    if (yj3Var4.g == 0) {
                        yj3Var4.a.g();
                        i(yj3Var4);
                    }
                    if (yj3Var2.g == 0) {
                        yj3 yj3Var7 = yj3Var2.f;
                        z2cVar.g();
                        i(yj3Var2);
                        yj3Var2 = yj3Var7;
                    }
                }
            } else {
                yj3Var2 = yj3Var2.f;
            }
        }
        while (true) {
            yj3 yj3Var8 = this.g;
            if (yj3Var8 != null && yj3Var8 != yj3Var) {
                i(yj3Var8);
            } else {
                return;
            }
        }
    }

    public final void i(yj3 yj3Var) {
        yj3 yj3Var2 = yj3Var.e;
        if (yj3Var2 != null) {
            yj3Var2.f = yj3Var.f;
        }
        yj3 yj3Var3 = yj3Var.f;
        if (yj3Var3 == null) {
            this.g = yj3Var2;
        } else {
            yj3Var3.e = yj3Var2;
        }
    }
}
