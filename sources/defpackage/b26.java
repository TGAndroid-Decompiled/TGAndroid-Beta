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
public final class b26 implements z16 {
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
    public final ti4 d;
    public String e;
    public int f;
    public vk3 g;
    public t11 h;

    public b26(ti4 ti4Var) {
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new mz((byte) 0), new mz((byte) 1)), hashMap);
        c((ArrayList) ti4Var.b, hashMap);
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
        this.d = ti4Var;
    }

    public static void b(char c, wk3 wk3Var, HashMap hashMap) {
        if (((wk3) hashMap.put(Character.valueOf(c), wk3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        r9b r9bVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wk3 wk3Var = (wk3) it.next();
            char e = wk3Var.e();
            char b = wk3Var.b();
            if (e == b) {
                wk3 wk3Var2 = (wk3) hashMap.get(Character.valueOf(e));
                if (wk3Var2 != null && wk3Var2.e() == wk3Var2.b()) {
                    if (wk3Var2 instanceof r9b) {
                        r9bVar = (r9b) wk3Var2;
                    } else {
                        r9b r9bVar2 = new r9b(e);
                        r9bVar2.f(wk3Var2);
                        r9bVar = r9bVar2;
                    }
                    r9bVar.f(wk3Var);
                    hashMap.put(Character.valueOf(e), r9bVar);
                } else {
                    b(e, wk3Var, hashMap);
                }
            } else {
                b(e, wk3Var, hashMap);
                b(b, wk3Var, hashMap);
            }
        }
    }

    public static void e(fod fodVar, fod fodVar2, int i2) {
        if (fodVar != null && fodVar2 != null && fodVar != fodVar2) {
            StringBuilder sb = new StringBuilder(i2);
            sb.append(fodVar.g);
            ew6 ew6Var = (ew6) fodVar2.f;
            for (ew6 ew6Var2 = (ew6) fodVar.f; ew6Var2 != ew6Var; ew6Var2 = (ew6) ew6Var2.f) {
                sb.append(((fod) ew6Var2).g);
                ew6Var2.g();
            }
            fodVar.g = sb.toString();
        }
    }

    public static void f(ew6 ew6Var, ew6 ew6Var2) {
        fod fodVar = null;
        fod fodVar2 = null;
        int i2 = 0;
        while (ew6Var != null) {
            if (ew6Var instanceof fod) {
                fodVar2 = (fod) ew6Var;
                if (fodVar == null) {
                    fodVar = fodVar2;
                }
                i2 = fodVar2.g.length() + i2;
            } else {
                e(fodVar, fodVar2, i2);
                fodVar = null;
                fodVar2 = null;
                i2 = 0;
            }
            if (ew6Var == ew6Var2) {
                break;
            }
            ew6Var = (ew6) ew6Var.f;
        }
        e(fodVar, fodVar2, i2);
    }

    @Override
    public final void a(java.lang.String r26, defpackage.ew6 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b26.a(java.lang.String, ew6):void");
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

    public final void h(vk3 vk3Var) {
        boolean z;
        ew6 ew6Var;
        HashMap hashMap = new HashMap();
        vk3 vk3Var2 = this.g;
        while (vk3Var2 != null) {
            vk3 vk3Var3 = vk3Var2.e;
            if (vk3Var3 == vk3Var) {
                break;
            }
            vk3Var2 = vk3Var3;
        }
        while (vk3Var2 != null) {
            fod fodVar = vk3Var2.a;
            char c = vk3Var2.b;
            wk3 wk3Var = (wk3) this.c.get(Character.valueOf(c));
            if (vk3Var2.d && wk3Var != null) {
                char e = wk3Var.e();
                vk3 vk3Var4 = vk3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    vk3Var4 = vk3Var4.e;
                    if (vk3Var4 == null || vk3Var4 == vk3Var || vk3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (vk3Var4.c && vk3Var4.b == e) {
                        i2 = wk3Var.d(vk3Var4, vk3Var2);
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
                        hashMap.put(Character.valueOf(c), vk3Var2.e);
                        if (!vk3Var2.c) {
                            i(vk3Var2);
                        }
                    }
                    vk3Var2 = vk3Var2.f;
                } else {
                    fod fodVar2 = vk3Var4.a;
                    vk3Var4.g -= i2;
                    vk3Var2.g -= i2;
                    fodVar2.g = sw2.n(i2, 0, fodVar2.g);
                    fodVar.g = sw2.n(i2, 0, fodVar.g);
                    vk3 vk3Var5 = vk3Var2.e;
                    while (vk3Var5 != null && vk3Var5 != vk3Var4) {
                        vk3 vk3Var6 = vk3Var5.e;
                        i(vk3Var5);
                        vk3Var5 = vk3Var6;
                    }
                    if (fodVar2 != fodVar && (ew6Var = (ew6) fodVar2.f) != fodVar) {
                        f(ew6Var, (ew6) fodVar.e);
                    }
                    wk3Var.a(fodVar2, fodVar, i2);
                    if (vk3Var4.g == 0) {
                        vk3Var4.a.g();
                        i(vk3Var4);
                    }
                    if (vk3Var2.g == 0) {
                        vk3 vk3Var7 = vk3Var2.f;
                        fodVar.g();
                        i(vk3Var2);
                        vk3Var2 = vk3Var7;
                    }
                }
            } else {
                vk3Var2 = vk3Var2.f;
            }
        }
        while (true) {
            vk3 vk3Var8 = this.g;
            if (vk3Var8 != null && vk3Var8 != vk3Var) {
                i(vk3Var8);
            } else {
                return;
            }
        }
    }

    public final void i(vk3 vk3Var) {
        vk3 vk3Var2 = vk3Var.e;
        if (vk3Var2 != null) {
            vk3Var2.f = vk3Var.f;
        }
        vk3 vk3Var3 = vk3Var.f;
        if (vk3Var3 == null) {
            this.g = vk3Var2;
        } else {
            vk3Var3.e = vk3Var2;
        }
    }
}
