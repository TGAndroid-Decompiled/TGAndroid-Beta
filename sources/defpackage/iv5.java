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
public final class iv5 implements gv5 {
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
    public final kt4 d;
    public String e;
    public int f;
    public yg3 g;
    public j01 h;

    public iv5(kt4 kt4Var) {
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new jy((byte) 0), new jy((byte) 1)), hashMap);
        c((ArrayList) kt4Var.b, hashMap);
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
        this.d = kt4Var;
    }

    public static void b(char c, zg3 zg3Var, HashMap hashMap) {
        if (((zg3) hashMap.put(Character.valueOf(c), zg3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        xya xyaVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zg3 zg3Var = (zg3) it.next();
            char e = zg3Var.e();
            char b = zg3Var.b();
            if (e == b) {
                zg3 zg3Var2 = (zg3) hashMap.get(Character.valueOf(e));
                if (zg3Var2 != null && zg3Var2.e() == zg3Var2.b()) {
                    if (zg3Var2 instanceof xya) {
                        xyaVar = (xya) zg3Var2;
                    } else {
                        xya xyaVar2 = new xya(e);
                        xyaVar2.f(zg3Var2);
                        xyaVar = xyaVar2;
                    }
                    xyaVar.f(zg3Var);
                    hashMap.put(Character.valueOf(e), xyaVar);
                } else {
                    b(e, zg3Var, hashMap);
                }
            } else {
                b(e, zg3Var, hashMap);
                b(b, zg3Var, hashMap);
            }
        }
    }

    public static void e(etb etbVar, etb etbVar2, int i2) {
        if (etbVar != null && etbVar2 != null && etbVar != etbVar2) {
            StringBuilder sb = new StringBuilder(i2);
            sb.append(etbVar.g);
            vo6 vo6Var = (vo6) etbVar2.f;
            for (vo6 vo6Var2 = (vo6) etbVar.f; vo6Var2 != vo6Var; vo6Var2 = (vo6) vo6Var2.f) {
                sb.append(((etb) vo6Var2).g);
                vo6Var2.g();
            }
            etbVar.g = sb.toString();
        }
    }

    public static void f(vo6 vo6Var, vo6 vo6Var2) {
        etb etbVar = null;
        etb etbVar2 = null;
        int i2 = 0;
        while (vo6Var != null) {
            if (vo6Var instanceof etb) {
                etbVar2 = (etb) vo6Var;
                if (etbVar == null) {
                    etbVar = etbVar2;
                }
                i2 = etbVar2.g.length() + i2;
            } else {
                e(etbVar, etbVar2, i2);
                etbVar = null;
                etbVar2 = null;
                i2 = 0;
            }
            if (vo6Var == vo6Var2) {
                break;
            }
            vo6Var = (vo6) vo6Var.f;
        }
        e(etbVar, etbVar2, i2);
    }

    @Override
    public final void a(java.lang.String r26, defpackage.vo6 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iv5.a(java.lang.String, vo6):void");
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

    public final void h(yg3 yg3Var) {
        boolean z;
        vo6 vo6Var;
        HashMap hashMap = new HashMap();
        yg3 yg3Var2 = this.g;
        while (yg3Var2 != null) {
            yg3 yg3Var3 = yg3Var2.e;
            if (yg3Var3 == yg3Var) {
                break;
            }
            yg3Var2 = yg3Var3;
        }
        while (yg3Var2 != null) {
            etb etbVar = yg3Var2.a;
            char c = yg3Var2.b;
            zg3 zg3Var = (zg3) this.c.get(Character.valueOf(c));
            if (yg3Var2.d && zg3Var != null) {
                char e = zg3Var.e();
                yg3 yg3Var4 = yg3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    yg3Var4 = yg3Var4.e;
                    if (yg3Var4 == null || yg3Var4 == yg3Var || yg3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (yg3Var4.c && yg3Var4.b == e) {
                        i2 = zg3Var.d(yg3Var4, yg3Var2);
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
                        hashMap.put(Character.valueOf(c), yg3Var2.e);
                        if (!yg3Var2.c) {
                            i(yg3Var2);
                        }
                    }
                    yg3Var2 = yg3Var2.f;
                } else {
                    etb etbVar2 = yg3Var4.a;
                    yg3Var4.g -= i2;
                    yg3Var2.g -= i2;
                    etbVar2.g = lu2.m(i2, 0, etbVar2.g);
                    etbVar.g = lu2.m(i2, 0, etbVar.g);
                    yg3 yg3Var5 = yg3Var2.e;
                    while (yg3Var5 != null && yg3Var5 != yg3Var4) {
                        yg3 yg3Var6 = yg3Var5.e;
                        i(yg3Var5);
                        yg3Var5 = yg3Var6;
                    }
                    if (etbVar2 != etbVar && (vo6Var = (vo6) etbVar2.f) != etbVar) {
                        f(vo6Var, (vo6) etbVar.e);
                    }
                    zg3Var.a(etbVar2, etbVar, i2);
                    if (yg3Var4.g == 0) {
                        yg3Var4.a.g();
                        i(yg3Var4);
                    }
                    if (yg3Var2.g == 0) {
                        yg3 yg3Var7 = yg3Var2.f;
                        etbVar.g();
                        i(yg3Var2);
                        yg3Var2 = yg3Var7;
                    }
                }
            } else {
                yg3Var2 = yg3Var2.f;
            }
        }
        while (true) {
            yg3 yg3Var8 = this.g;
            if (yg3Var8 != null && yg3Var8 != yg3Var) {
                i(yg3Var8);
            } else {
                return;
            }
        }
    }

    public final void i(yg3 yg3Var) {
        yg3 yg3Var2 = yg3Var.e;
        if (yg3Var2 != null) {
            yg3Var2.f = yg3Var.f;
        }
        yg3 yg3Var3 = yg3Var.f;
        if (yg3Var3 == null) {
            this.g = yg3Var2;
        } else {
            yg3Var3.e = yg3Var2;
        }
    }
}
