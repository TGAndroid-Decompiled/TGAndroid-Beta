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
public final class vs5 implements ts5 {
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
    public final ap4 d;
    public String e;
    public int f;
    public uf3 g;
    public mz0 h;

    public vs5(ap4 ap4Var) {
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new kx((byte) 0), new kx((byte) 1)), hashMap);
        c((ArrayList) ap4Var.b, hashMap);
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
        this.d = ap4Var;
    }

    public static void b(char c, vf3 vf3Var, HashMap hashMap) {
        if (((vf3) hashMap.put(Character.valueOf(c), vf3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        lva lvaVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            vf3 vf3Var = (vf3) it.next();
            char e = vf3Var.e();
            char b = vf3Var.b();
            if (e == b) {
                vf3 vf3Var2 = (vf3) hashMap.get(Character.valueOf(e));
                if (vf3Var2 != null && vf3Var2.e() == vf3Var2.b()) {
                    if (vf3Var2 instanceof lva) {
                        lvaVar = (lva) vf3Var2;
                    } else {
                        lva lvaVar2 = new lva(e);
                        lvaVar2.f(vf3Var2);
                        lvaVar = lvaVar2;
                    }
                    lvaVar.f(vf3Var);
                    hashMap.put(Character.valueOf(e), lvaVar);
                } else {
                    b(e, vf3Var, hashMap);
                }
            } else {
                b(e, vf3Var, hashMap);
                b(b, vf3Var, hashMap);
            }
        }
    }

    public static void e(tpb tpbVar, tpb tpbVar2, int i2) {
        if (tpbVar != null && tpbVar2 != null && tpbVar != tpbVar2) {
            StringBuilder sb = new StringBuilder(i2);
            sb.append(tpbVar.g);
            fm6 fm6Var = (fm6) tpbVar2.f;
            for (fm6 fm6Var2 = (fm6) tpbVar.f; fm6Var2 != fm6Var; fm6Var2 = (fm6) fm6Var2.f) {
                sb.append(((tpb) fm6Var2).g);
                fm6Var2.g();
            }
            tpbVar.g = sb.toString();
        }
    }

    public static void f(fm6 fm6Var, fm6 fm6Var2) {
        tpb tpbVar = null;
        tpb tpbVar2 = null;
        int i2 = 0;
        while (fm6Var != null) {
            if (fm6Var instanceof tpb) {
                tpbVar2 = (tpb) fm6Var;
                if (tpbVar == null) {
                    tpbVar = tpbVar2;
                }
                i2 = tpbVar2.g.length() + i2;
            } else {
                e(tpbVar, tpbVar2, i2);
                tpbVar = null;
                tpbVar2 = null;
                i2 = 0;
            }
            if (fm6Var == fm6Var2) {
                break;
            }
            fm6Var = (fm6) fm6Var.f;
        }
        e(tpbVar, tpbVar2, i2);
    }

    @Override
    public final void a(java.lang.String r26, defpackage.fm6 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vs5.a(java.lang.String, fm6):void");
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

    public final void h(uf3 uf3Var) {
        boolean z;
        fm6 fm6Var;
        HashMap hashMap = new HashMap();
        uf3 uf3Var2 = this.g;
        while (uf3Var2 != null) {
            uf3 uf3Var3 = uf3Var2.e;
            if (uf3Var3 == uf3Var) {
                break;
            }
            uf3Var2 = uf3Var3;
        }
        while (uf3Var2 != null) {
            tpb tpbVar = uf3Var2.a;
            char c = uf3Var2.b;
            vf3 vf3Var = (vf3) this.c.get(Character.valueOf(c));
            if (uf3Var2.d && vf3Var != null) {
                char e = vf3Var.e();
                uf3 uf3Var4 = uf3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    uf3Var4 = uf3Var4.e;
                    if (uf3Var4 == null || uf3Var4 == uf3Var || uf3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (uf3Var4.c && uf3Var4.b == e) {
                        i2 = vf3Var.d(uf3Var4, uf3Var2);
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
                        hashMap.put(Character.valueOf(c), uf3Var2.e);
                        if (!uf3Var2.c) {
                            i(uf3Var2);
                        }
                    }
                    uf3Var2 = uf3Var2.f;
                } else {
                    tpb tpbVar2 = uf3Var4.a;
                    uf3Var4.g -= i2;
                    uf3Var2.g -= i2;
                    tpbVar2.g = et2.m(i2, 0, tpbVar2.g);
                    tpbVar.g = et2.m(i2, 0, tpbVar.g);
                    uf3 uf3Var5 = uf3Var2.e;
                    while (uf3Var5 != null && uf3Var5 != uf3Var4) {
                        uf3 uf3Var6 = uf3Var5.e;
                        i(uf3Var5);
                        uf3Var5 = uf3Var6;
                    }
                    if (tpbVar2 != tpbVar && (fm6Var = (fm6) tpbVar2.f) != tpbVar) {
                        f(fm6Var, (fm6) tpbVar.e);
                    }
                    vf3Var.a(tpbVar2, tpbVar, i2);
                    if (uf3Var4.g == 0) {
                        uf3Var4.a.g();
                        i(uf3Var4);
                    }
                    if (uf3Var2.g == 0) {
                        uf3 uf3Var7 = uf3Var2.f;
                        tpbVar.g();
                        i(uf3Var2);
                        uf3Var2 = uf3Var7;
                    }
                }
            } else {
                uf3Var2 = uf3Var2.f;
            }
        }
        while (true) {
            uf3 uf3Var8 = this.g;
            if (uf3Var8 != null && uf3Var8 != uf3Var) {
                i(uf3Var8);
            } else {
                return;
            }
        }
    }

    public final void i(uf3 uf3Var) {
        uf3 uf3Var2 = uf3Var.e;
        if (uf3Var2 != null) {
            uf3Var2.f = uf3Var.f;
        }
        uf3 uf3Var3 = uf3Var.f;
        if (uf3Var3 == null) {
            this.g = uf3Var2;
        } else {
            uf3Var3.e = uf3Var2;
        }
    }
}
