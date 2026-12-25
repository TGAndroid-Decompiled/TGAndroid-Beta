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
public final class f26 implements d26 {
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
    public final yi4 d;
    public String e;
    public int f;
    public bl3 g;
    public x11 h;

    public f26(yi4 yi4Var) {
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new oz((byte) 0), new oz((byte) 1)), hashMap);
        c((ArrayList) yi4Var.b, hashMap);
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
        this.d = yi4Var;
    }

    public static void b(char c, cl3 cl3Var, HashMap hashMap) {
        if (((cl3) hashMap.put(Character.valueOf(c), cl3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        z8b z8bVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cl3 cl3Var = (cl3) it.next();
            char e = cl3Var.e();
            char b = cl3Var.b();
            if (e == b) {
                cl3 cl3Var2 = (cl3) hashMap.get(Character.valueOf(e));
                if (cl3Var2 != null && cl3Var2.e() == cl3Var2.b()) {
                    if (cl3Var2 instanceof z8b) {
                        z8bVar = (z8b) cl3Var2;
                    } else {
                        z8b z8bVar2 = new z8b(e);
                        z8bVar2.f(cl3Var2);
                        z8bVar = z8bVar2;
                    }
                    z8bVar.f(cl3Var);
                    hashMap.put(Character.valueOf(e), z8bVar);
                } else {
                    b(e, cl3Var, hashMap);
                }
            } else {
                b(e, cl3Var, hashMap);
                b(b, cl3Var, hashMap);
            }
        }
    }

    public static void e(u3c u3cVar, u3c u3cVar2, int i2) {
        if (u3cVar != null && u3cVar2 != null && u3cVar != u3cVar2) {
            StringBuilder sb = new StringBuilder(i2);
            sb.append(u3cVar.g);
            iw6 iw6Var = (iw6) u3cVar2.f;
            for (iw6 iw6Var2 = (iw6) u3cVar.f; iw6Var2 != iw6Var; iw6Var2 = (iw6) iw6Var2.f) {
                sb.append(((u3c) iw6Var2).g);
                iw6Var2.g();
            }
            u3cVar.g = sb.toString();
        }
    }

    public static void f(iw6 iw6Var, iw6 iw6Var2) {
        u3c u3cVar = null;
        u3c u3cVar2 = null;
        int i2 = 0;
        while (iw6Var != null) {
            if (iw6Var instanceof u3c) {
                u3cVar2 = (u3c) iw6Var;
                if (u3cVar == null) {
                    u3cVar = u3cVar2;
                }
                i2 = u3cVar2.g.length() + i2;
            } else {
                e(u3cVar, u3cVar2, i2);
                u3cVar = null;
                u3cVar2 = null;
                i2 = 0;
            }
            if (iw6Var == iw6Var2) {
                break;
            }
            iw6Var = (iw6) iw6Var.f;
        }
        e(u3cVar, u3cVar2, i2);
    }

    @Override
    public final void a(java.lang.String r26, defpackage.iw6 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f26.a(java.lang.String, iw6):void");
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

    public final void h(bl3 bl3Var) {
        boolean z;
        iw6 iw6Var;
        HashMap hashMap = new HashMap();
        bl3 bl3Var2 = this.g;
        while (bl3Var2 != null) {
            bl3 bl3Var3 = bl3Var2.e;
            if (bl3Var3 == bl3Var) {
                break;
            }
            bl3Var2 = bl3Var3;
        }
        while (bl3Var2 != null) {
            u3c u3cVar = bl3Var2.a;
            char c = bl3Var2.b;
            cl3 cl3Var = (cl3) this.c.get(Character.valueOf(c));
            if (bl3Var2.d && cl3Var != null) {
                char e = cl3Var.e();
                bl3 bl3Var4 = bl3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    bl3Var4 = bl3Var4.e;
                    if (bl3Var4 == null || bl3Var4 == bl3Var || bl3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (bl3Var4.c && bl3Var4.b == e) {
                        i2 = cl3Var.d(bl3Var4, bl3Var2);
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
                        hashMap.put(Character.valueOf(c), bl3Var2.e);
                        if (!bl3Var2.c) {
                            i(bl3Var2);
                        }
                    }
                    bl3Var2 = bl3Var2.f;
                } else {
                    u3c u3cVar2 = bl3Var4.a;
                    bl3Var4.g -= i2;
                    bl3Var2.g -= i2;
                    u3cVar2.g = yw2.n(i2, 0, u3cVar2.g);
                    u3cVar.g = yw2.n(i2, 0, u3cVar.g);
                    bl3 bl3Var5 = bl3Var2.e;
                    while (bl3Var5 != null && bl3Var5 != bl3Var4) {
                        bl3 bl3Var6 = bl3Var5.e;
                        i(bl3Var5);
                        bl3Var5 = bl3Var6;
                    }
                    if (u3cVar2 != u3cVar && (iw6Var = (iw6) u3cVar2.f) != u3cVar) {
                        f(iw6Var, (iw6) u3cVar.e);
                    }
                    cl3Var.a(u3cVar2, u3cVar, i2);
                    if (bl3Var4.g == 0) {
                        bl3Var4.a.g();
                        i(bl3Var4);
                    }
                    if (bl3Var2.g == 0) {
                        bl3 bl3Var7 = bl3Var2.f;
                        u3cVar.g();
                        i(bl3Var2);
                        bl3Var2 = bl3Var7;
                    }
                }
            } else {
                bl3Var2 = bl3Var2.f;
            }
        }
        while (true) {
            bl3 bl3Var8 = this.g;
            if (bl3Var8 != null && bl3Var8 != bl3Var) {
                i(bl3Var8);
            } else {
                return;
            }
        }
    }

    public final void i(bl3 bl3Var) {
        bl3 bl3Var2 = bl3Var.e;
        if (bl3Var2 != null) {
            bl3Var2.f = bl3Var.f;
        }
        bl3 bl3Var3 = bl3Var.f;
        if (bl3Var3 == null) {
            this.g = bl3Var2;
        } else {
            bl3Var3.e = bl3Var2;
        }
    }
}
