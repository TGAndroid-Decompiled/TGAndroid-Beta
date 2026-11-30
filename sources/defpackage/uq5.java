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
public final class uq5 implements sq5 {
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
    public final rn4 d;
    public String e;
    public int f;
    public xe3 g;
    public bz0 h;

    public uq5(rn4 rn4Var) {
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new lx((byte) 0), new lx((byte) 1)), hashMap);
        c((ArrayList) rn4Var.b, hashMap);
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
        this.d = rn4Var;
    }

    public static void b(char c, ye3 ye3Var, HashMap hashMap) {
        if (((ye3) hashMap.put(Character.valueOf(c), ye3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        zsa zsaVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ye3 ye3Var = (ye3) it.next();
            char e = ye3Var.e();
            char b = ye3Var.b();
            if (e == b) {
                ye3 ye3Var2 = (ye3) hashMap.get(Character.valueOf(e));
                if (ye3Var2 != null && ye3Var2.e() == ye3Var2.b()) {
                    if (ye3Var2 instanceof zsa) {
                        zsaVar = (zsa) ye3Var2;
                    } else {
                        zsa zsaVar2 = new zsa(e);
                        zsaVar2.f(ye3Var2);
                        zsaVar = zsaVar2;
                    }
                    zsaVar.f(ye3Var);
                    hashMap.put(Character.valueOf(e), zsaVar);
                } else {
                    b(e, ye3Var, hashMap);
                }
            } else {
                b(e, ye3Var, hashMap);
                b(b, ye3Var, hashMap);
            }
        }
    }

    public static void e(fnb fnbVar, fnb fnbVar2, int i2) {
        if (fnbVar != null && fnbVar2 != null && fnbVar != fnbVar2) {
            StringBuilder sb = new StringBuilder(i2);
            sb.append(fnbVar.g);
            dk6 dk6Var = (dk6) fnbVar2.f;
            for (dk6 dk6Var2 = (dk6) fnbVar.f; dk6Var2 != dk6Var; dk6Var2 = (dk6) dk6Var2.f) {
                sb.append(((fnb) dk6Var2).g);
                dk6Var2.g();
            }
            fnbVar.g = sb.toString();
        }
    }

    public static void f(dk6 dk6Var, dk6 dk6Var2) {
        fnb fnbVar = null;
        fnb fnbVar2 = null;
        int i2 = 0;
        while (dk6Var != null) {
            if (dk6Var instanceof fnb) {
                fnbVar2 = (fnb) dk6Var;
                if (fnbVar == null) {
                    fnbVar = fnbVar2;
                }
                i2 = fnbVar2.g.length() + i2;
            } else {
                e(fnbVar, fnbVar2, i2);
                fnbVar = null;
                fnbVar2 = null;
                i2 = 0;
            }
            if (dk6Var == dk6Var2) {
                break;
            }
            dk6Var = (dk6) dk6Var.f;
        }
        e(fnbVar, fnbVar2, i2);
    }

    @Override
    public final void a(java.lang.String r26, defpackage.dk6 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uq5.a(java.lang.String, dk6):void");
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

    public final void h(xe3 xe3Var) {
        boolean z;
        dk6 dk6Var;
        HashMap hashMap = new HashMap();
        xe3 xe3Var2 = this.g;
        while (xe3Var2 != null) {
            xe3 xe3Var3 = xe3Var2.e;
            if (xe3Var3 == xe3Var) {
                break;
            }
            xe3Var2 = xe3Var3;
        }
        while (xe3Var2 != null) {
            fnb fnbVar = xe3Var2.a;
            char c = xe3Var2.b;
            ye3 ye3Var = (ye3) this.c.get(Character.valueOf(c));
            if (xe3Var2.d && ye3Var != null) {
                char e = ye3Var.e();
                xe3 xe3Var4 = xe3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    xe3Var4 = xe3Var4.e;
                    if (xe3Var4 == null || xe3Var4 == xe3Var || xe3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (xe3Var4.c && xe3Var4.b == e) {
                        i2 = ye3Var.d(xe3Var4, xe3Var2);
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
                        hashMap.put(Character.valueOf(c), xe3Var2.e);
                        if (!xe3Var2.c) {
                            i(xe3Var2);
                        }
                    }
                    xe3Var2 = xe3Var2.f;
                } else {
                    fnb fnbVar2 = xe3Var4.a;
                    xe3Var4.g -= i2;
                    xe3Var2.g -= i2;
                    fnbVar2.g = ks2.n(i2, 0, fnbVar2.g);
                    fnbVar.g = ks2.n(i2, 0, fnbVar.g);
                    xe3 xe3Var5 = xe3Var2.e;
                    while (xe3Var5 != null && xe3Var5 != xe3Var4) {
                        xe3 xe3Var6 = xe3Var5.e;
                        i(xe3Var5);
                        xe3Var5 = xe3Var6;
                    }
                    if (fnbVar2 != fnbVar && (dk6Var = (dk6) fnbVar2.f) != fnbVar) {
                        f(dk6Var, (dk6) fnbVar.e);
                    }
                    ye3Var.a(fnbVar2, fnbVar, i2);
                    if (xe3Var4.g == 0) {
                        xe3Var4.a.g();
                        i(xe3Var4);
                    }
                    if (xe3Var2.g == 0) {
                        xe3 xe3Var7 = xe3Var2.f;
                        fnbVar.g();
                        i(xe3Var2);
                        xe3Var2 = xe3Var7;
                    }
                }
            } else {
                xe3Var2 = xe3Var2.f;
            }
        }
        while (true) {
            xe3 xe3Var8 = this.g;
            if (xe3Var8 != null && xe3Var8 != xe3Var) {
                i(xe3Var8);
            } else {
                return;
            }
        }
    }

    public final void i(xe3 xe3Var) {
        xe3 xe3Var2 = xe3Var.e;
        if (xe3Var2 != null) {
            xe3Var2.f = xe3Var.f;
        }
        xe3 xe3Var3 = xe3Var.f;
        if (xe3Var3 == null) {
            this.g = xe3Var2;
        } else {
            xe3Var3.e = xe3Var2;
        }
    }
}
