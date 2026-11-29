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
public final class qr5 implements or5 {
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
    public final do4 d;
    public String e;
    public int f;
    public xf3 g;
    public a01 h;

    public qr5(do4 do4Var) {
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new my((byte) 0), new my((byte) 1)), hashMap);
        c((ArrayList) do4Var.b, hashMap);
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
        this.d = do4Var;
    }

    public static void b(char c, yf3 yf3Var, HashMap hashMap) {
        if (((yf3) hashMap.put(Character.valueOf(c), yf3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        ita itaVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            yf3 yf3Var = (yf3) it.next();
            char e = yf3Var.e();
            char b = yf3Var.b();
            if (e == b) {
                yf3 yf3Var2 = (yf3) hashMap.get(Character.valueOf(e));
                if (yf3Var2 != null && yf3Var2.e() == yf3Var2.b()) {
                    if (yf3Var2 instanceof ita) {
                        itaVar = (ita) yf3Var2;
                    } else {
                        ita itaVar2 = new ita(e);
                        itaVar2.f(yf3Var2);
                        itaVar = itaVar2;
                    }
                    itaVar.f(yf3Var);
                    hashMap.put(Character.valueOf(e), itaVar);
                } else {
                    b(e, yf3Var, hashMap);
                }
            } else {
                b(e, yf3Var, hashMap);
                b(b, yf3Var, hashMap);
            }
        }
    }

    public static void e(rnb rnbVar, rnb rnbVar2, int i2) {
        if (rnbVar != null && rnbVar2 != null && rnbVar != rnbVar2) {
            StringBuilder sb = new StringBuilder(i2);
            sb.append(rnbVar.g);
            yk6 yk6Var = (yk6) rnbVar2.f;
            for (yk6 yk6Var2 = (yk6) rnbVar.f; yk6Var2 != yk6Var; yk6Var2 = (yk6) yk6Var2.f) {
                sb.append(((rnb) yk6Var2).g);
                yk6Var2.g();
            }
            rnbVar.g = sb.toString();
        }
    }

    public static void f(yk6 yk6Var, yk6 yk6Var2) {
        rnb rnbVar = null;
        rnb rnbVar2 = null;
        int i2 = 0;
        while (yk6Var != null) {
            if (yk6Var instanceof rnb) {
                rnbVar2 = (rnb) yk6Var;
                if (rnbVar == null) {
                    rnbVar = rnbVar2;
                }
                i2 = rnbVar2.g.length() + i2;
            } else {
                e(rnbVar, rnbVar2, i2);
                rnbVar = null;
                rnbVar2 = null;
                i2 = 0;
            }
            if (yk6Var == yk6Var2) {
                break;
            }
            yk6Var = (yk6) yk6Var.f;
        }
        e(rnbVar, rnbVar2, i2);
    }

    @Override
    public final void a(java.lang.String r26, defpackage.yk6 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qr5.a(java.lang.String, yk6):void");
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

    public final void h(xf3 xf3Var) {
        boolean z;
        yk6 yk6Var;
        HashMap hashMap = new HashMap();
        xf3 xf3Var2 = this.g;
        while (xf3Var2 != null) {
            xf3 xf3Var3 = xf3Var2.e;
            if (xf3Var3 == xf3Var) {
                break;
            }
            xf3Var2 = xf3Var3;
        }
        while (xf3Var2 != null) {
            rnb rnbVar = xf3Var2.a;
            char c = xf3Var2.b;
            yf3 yf3Var = (yf3) this.c.get(Character.valueOf(c));
            if (xf3Var2.d && yf3Var != null) {
                char e = yf3Var.e();
                xf3 xf3Var4 = xf3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    xf3Var4 = xf3Var4.e;
                    if (xf3Var4 == null || xf3Var4 == xf3Var || xf3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (xf3Var4.c && xf3Var4.b == e) {
                        i2 = yf3Var.d(xf3Var4, xf3Var2);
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
                        hashMap.put(Character.valueOf(c), xf3Var2.e);
                        if (!xf3Var2.c) {
                            i(xf3Var2);
                        }
                    }
                    xf3Var2 = xf3Var2.f;
                } else {
                    rnb rnbVar2 = xf3Var4.a;
                    xf3Var4.g -= i2;
                    xf3Var2.g -= i2;
                    rnbVar2.g = ht2.n(i2, 0, rnbVar2.g);
                    rnbVar.g = ht2.n(i2, 0, rnbVar.g);
                    xf3 xf3Var5 = xf3Var2.e;
                    while (xf3Var5 != null && xf3Var5 != xf3Var4) {
                        xf3 xf3Var6 = xf3Var5.e;
                        i(xf3Var5);
                        xf3Var5 = xf3Var6;
                    }
                    if (rnbVar2 != rnbVar && (yk6Var = (yk6) rnbVar2.f) != rnbVar) {
                        f(yk6Var, (yk6) rnbVar.e);
                    }
                    yf3Var.a(rnbVar2, rnbVar, i2);
                    if (xf3Var4.g == 0) {
                        xf3Var4.a.g();
                        i(xf3Var4);
                    }
                    if (xf3Var2.g == 0) {
                        xf3 xf3Var7 = xf3Var2.f;
                        rnbVar.g();
                        i(xf3Var2);
                        xf3Var2 = xf3Var7;
                    }
                }
            } else {
                xf3Var2 = xf3Var2.f;
            }
        }
        while (true) {
            xf3 xf3Var8 = this.g;
            if (xf3Var8 != null && xf3Var8 != xf3Var) {
                i(xf3Var8);
            } else {
                return;
            }
        }
    }

    public final void i(xf3 xf3Var) {
        xf3 xf3Var2 = xf3Var.e;
        if (xf3Var2 != null) {
            xf3Var2.f = xf3Var.f;
        }
        xf3 xf3Var3 = xf3Var.f;
        if (xf3Var3 == null) {
            this.g = xf3Var2;
        } else {
            xf3Var3.e = xf3Var2;
        }
    }
}
