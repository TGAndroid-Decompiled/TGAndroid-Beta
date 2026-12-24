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
public final class j26 implements h26 {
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
    public final aj4 d;
    public String e;
    public int f;
    public dl3 g;
    public z11 h;

    public j26(aj4 aj4Var) {
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new oz((byte) 0), new oz((byte) 1)), hashMap);
        c((ArrayList) aj4Var.b, hashMap);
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
        this.d = aj4Var;
    }

    public static void b(char c, el3 el3Var, HashMap hashMap) {
        if (((el3) hashMap.put(Character.valueOf(c), el3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        y9b y9bVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            el3 el3Var = (el3) it.next();
            char e = el3Var.e();
            char b = el3Var.b();
            if (e == b) {
                el3 el3Var2 = (el3) hashMap.get(Character.valueOf(e));
                if (el3Var2 != null && el3Var2.e() == el3Var2.b()) {
                    if (el3Var2 instanceof y9b) {
                        y9bVar = (y9b) el3Var2;
                    } else {
                        y9b y9bVar2 = new y9b(e);
                        y9bVar2.f(el3Var2);
                        y9bVar = y9bVar2;
                    }
                    y9bVar.f(el3Var);
                    hashMap.put(Character.valueOf(e), y9bVar);
                } else {
                    b(e, el3Var, hashMap);
                }
            } else {
                b(e, el3Var, hashMap);
                b(b, el3Var, hashMap);
            }
        }
    }

    public static void e(a5c a5cVar, a5c a5cVar2, int i2) {
        if (a5cVar != null && a5cVar2 != null && a5cVar != a5cVar2) {
            StringBuilder sb = new StringBuilder(i2);
            sb.append(a5cVar.g);
            lw6 lw6Var = (lw6) a5cVar2.f;
            for (lw6 lw6Var2 = (lw6) a5cVar.f; lw6Var2 != lw6Var; lw6Var2 = (lw6) lw6Var2.f) {
                sb.append(((a5c) lw6Var2).g);
                lw6Var2.g();
            }
            a5cVar.g = sb.toString();
        }
    }

    public static void f(lw6 lw6Var, lw6 lw6Var2) {
        a5c a5cVar = null;
        a5c a5cVar2 = null;
        int i2 = 0;
        while (lw6Var != null) {
            if (lw6Var instanceof a5c) {
                a5cVar2 = (a5c) lw6Var;
                if (a5cVar == null) {
                    a5cVar = a5cVar2;
                }
                i2 = a5cVar2.g.length() + i2;
            } else {
                e(a5cVar, a5cVar2, i2);
                a5cVar = null;
                a5cVar2 = null;
                i2 = 0;
            }
            if (lw6Var == lw6Var2) {
                break;
            }
            lw6Var = (lw6) lw6Var.f;
        }
        e(a5cVar, a5cVar2, i2);
    }

    @Override
    public final void a(java.lang.String r26, defpackage.lw6 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j26.a(java.lang.String, lw6):void");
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

    public final void h(dl3 dl3Var) {
        boolean z;
        lw6 lw6Var;
        HashMap hashMap = new HashMap();
        dl3 dl3Var2 = this.g;
        while (dl3Var2 != null) {
            dl3 dl3Var3 = dl3Var2.e;
            if (dl3Var3 == dl3Var) {
                break;
            }
            dl3Var2 = dl3Var3;
        }
        while (dl3Var2 != null) {
            a5c a5cVar = dl3Var2.a;
            char c = dl3Var2.b;
            el3 el3Var = (el3) this.c.get(Character.valueOf(c));
            if (dl3Var2.d && el3Var != null) {
                char e = el3Var.e();
                dl3 dl3Var4 = dl3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    dl3Var4 = dl3Var4.e;
                    if (dl3Var4 == null || dl3Var4 == dl3Var || dl3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (dl3Var4.c && dl3Var4.b == e) {
                        i2 = el3Var.d(dl3Var4, dl3Var2);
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
                        hashMap.put(Character.valueOf(c), dl3Var2.e);
                        if (!dl3Var2.c) {
                            i(dl3Var2);
                        }
                    }
                    dl3Var2 = dl3Var2.f;
                } else {
                    a5c a5cVar2 = dl3Var4.a;
                    dl3Var4.g -= i2;
                    dl3Var2.g -= i2;
                    a5cVar2.g = ax2.n(i2, 0, a5cVar2.g);
                    a5cVar.g = ax2.n(i2, 0, a5cVar.g);
                    dl3 dl3Var5 = dl3Var2.e;
                    while (dl3Var5 != null && dl3Var5 != dl3Var4) {
                        dl3 dl3Var6 = dl3Var5.e;
                        i(dl3Var5);
                        dl3Var5 = dl3Var6;
                    }
                    if (a5cVar2 != a5cVar && (lw6Var = (lw6) a5cVar2.f) != a5cVar) {
                        f(lw6Var, (lw6) a5cVar.e);
                    }
                    el3Var.a(a5cVar2, a5cVar, i2);
                    if (dl3Var4.g == 0) {
                        dl3Var4.a.g();
                        i(dl3Var4);
                    }
                    if (dl3Var2.g == 0) {
                        dl3 dl3Var7 = dl3Var2.f;
                        a5cVar.g();
                        i(dl3Var2);
                        dl3Var2 = dl3Var7;
                    }
                }
            } else {
                dl3Var2 = dl3Var2.f;
            }
        }
        while (true) {
            dl3 dl3Var8 = this.g;
            if (dl3Var8 != null && dl3Var8 != dl3Var) {
                i(dl3Var8);
            } else {
                return;
            }
        }
    }

    public final void i(dl3 dl3Var) {
        dl3 dl3Var2 = dl3Var.e;
        if (dl3Var2 != null) {
            dl3Var2.f = dl3Var.f;
        }
        dl3 dl3Var3 = dl3Var.f;
        if (dl3Var3 == null) {
            this.g = dl3Var2;
        } else {
            dl3Var3.e = dl3Var2;
        }
    }
}
