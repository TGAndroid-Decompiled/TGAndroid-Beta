package defpackage;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class fn6 implements or5 {
    public static final Pattern j = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern k = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern l = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern m = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern n = Pattern.compile("\\s+");
    public final do4 a;
    public final BitSet b;
    public final HashMap c;
    public final HashMap d;
    public yk6 e;
    public String f;
    public int g;
    public xf3 h;
    public a01 i;

    public fn6(do4 do4Var, ArrayList arrayList, ArrayList arrayList2) {
        jta jtaVar;
        this.a = do4Var;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            rr5 rr5Var = (rr5) obj;
            char c = rr5Var.c();
            List list = (List) hashMap.get(Character.valueOf(c));
            if (list == null) {
                list = new ArrayList(1);
                hashMap.put(Character.valueOf(c), list);
            }
            list.add(rr5Var);
        }
        this.c = hashMap;
        HashMap hashMap2 = new HashMap();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            yf3 yf3Var = (yf3) obj2;
            char e = yf3Var.e();
            char b = yf3Var.b();
            if (e == b) {
                yf3 yf3Var2 = (yf3) hashMap2.get(Character.valueOf(e));
                if (yf3Var2 != null && yf3Var2.e() == yf3Var2.b()) {
                    if (yf3Var2 instanceof jta) {
                        jtaVar = (jta) yf3Var2;
                    } else {
                        jta jtaVar2 = new jta(e);
                        jtaVar2.f(yf3Var2);
                        jtaVar = jtaVar2;
                    }
                    jtaVar.f(yf3Var);
                    hashMap2.put(Character.valueOf(e), jtaVar);
                } else {
                    b(e, yf3Var, hashMap2);
                }
            } else {
                b(e, yf3Var, hashMap2);
                b(b, yf3Var, hashMap2);
            }
        }
        this.d = hashMap2;
        Set<Character> keySet = this.c.keySet();
        Set<Character> keySet2 = hashMap2.keySet();
        BitSet bitSet = new BitSet();
        for (Character ch : keySet) {
            bitSet.set(ch.charValue());
        }
        for (Character ch2 : keySet2) {
            bitSet.set(ch2.charValue());
        }
        this.b = bitSet;
    }

    public static void b(char c, yf3 yf3Var, HashMap hashMap) {
        if (((yf3) hashMap.put(Character.valueOf(c), yf3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    @Override
    public final void a(String str, yk6 yk6Var) {
        rnb rnbVar;
        String substring;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        t02 t02Var;
        this.f = str.trim();
        this.g = 0;
        this.h = null;
        this.i = null;
        this.e = yk6Var;
        while (true) {
            char d = d();
            if (d == 0) {
                rnbVar = null;
            } else {
                List list = (List) this.c.get(Character.valueOf(d));
                if (list != null) {
                    int i = this.g;
                    Iterator it = list.iterator();
                    rnbVar = null;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        rr5 rr5Var = (rr5) it.next();
                        rr5Var.a = this;
                        rr5Var.b = this.e;
                        rr5Var.c = this.f;
                        rr5Var.d = this.g;
                        yk6 b = rr5Var.b();
                        this.g = rr5Var.d;
                        if (b != null) {
                            rnbVar = b;
                            break;
                        } else {
                            this.g = i;
                            rnbVar = b;
                        }
                    }
                } else {
                    yf3 yf3Var = (yf3) this.d.get(Character.valueOf(d));
                    int i2 = this.g;
                    if (yf3Var != null) {
                        int i3 = 0;
                        while (d() == d) {
                            i3++;
                            this.g++;
                        }
                        if (i3 < yf3Var.c()) {
                            this.g = i2;
                            t02Var = null;
                        } else {
                            String str2 = "\n";
                            if (i2 == 0) {
                                substring = "\n";
                            } else {
                                substring = this.f.substring(i2 - 1, i2);
                            }
                            char d2 = d();
                            if (d2 != 0) {
                                str2 = String.valueOf(d2);
                            }
                            Pattern pattern = j;
                            boolean matches = pattern.matcher(substring).matches();
                            Pattern pattern2 = l;
                            boolean matches2 = pattern2.matcher(substring).matches();
                            boolean matches3 = pattern.matcher(str2).matches();
                            boolean matches4 = pattern2.matcher(str2).matches();
                            if (!matches4 && (!matches3 || matches2 || matches)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!matches2 && (!matches || matches4 || matches3)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (d == '_') {
                                if (z && (!z2 || matches)) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (z2 && (!z || matches3)) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                            } else {
                                if (z && d == yf3Var.e()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z2 && d == yf3Var.b()) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                z5 = z3;
                            }
                            this.g = i2;
                            t02Var = new t02(i3, z5, z4);
                        }
                        if (t02Var != null) {
                            int i4 = t02Var.a;
                            int i5 = i2 + i4;
                            this.g = i5;
                            rnb rnbVar2 = new rnb(this.f.substring(i2, i5));
                            boolean z6 = t02Var.c;
                            boolean z7 = t02Var.b;
                            xf3 xf3Var = this.h;
                            xf3 xf3Var2 = new xf3(rnbVar2, d, z6, z7, xf3Var);
                            this.h = xf3Var2;
                            xf3Var2.g = i4;
                            xf3Var2.h = i4;
                            if (xf3Var != null) {
                                xf3Var.f = xf3Var2;
                            }
                            rnbVar = rnbVar2;
                        }
                        rnbVar = null;
                    } else {
                        int length = this.f.length();
                        while (true) {
                            int i6 = this.g;
                            if (i6 == length) {
                                break;
                            }
                            if (this.b.get(this.f.charAt(i6))) {
                                break;
                            }
                            this.g++;
                        }
                        int i7 = this.g;
                        if (i2 != i7) {
                            rnbVar = new rnb(this.f.substring(i2, i7));
                        }
                        rnbVar = null;
                    }
                }
                if (rnbVar == null) {
                    this.g++;
                    rnbVar = new rnb(String.valueOf(d));
                }
            }
            if (rnbVar == null) {
                break;
            }
            yk6Var.b(rnbVar);
        }
        e(null);
        yk6 yk6Var2 = (yk6) yk6Var.c;
        yk6 yk6Var3 = (yk6) yk6Var.d;
        if (yk6Var2 == yk6Var3) {
            return;
        }
        cte.b(yk6Var2, yk6Var3);
    }

    public final String c(Pattern pattern) {
        if (this.g >= this.f.length()) {
            return null;
        }
        Matcher matcher = pattern.matcher(this.f);
        matcher.region(this.g, this.f.length());
        if (!matcher.find()) {
            return null;
        }
        this.g = matcher.end();
        return matcher.group();
    }

    public final char d() {
        if (this.g < this.f.length()) {
            return this.f.charAt(this.g);
        }
        return (char) 0;
    }

    public final void e(xf3 xf3Var) {
        boolean z;
        yk6 yk6Var;
        HashMap hashMap = new HashMap();
        xf3 xf3Var2 = this.h;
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
            yf3 yf3Var = (yf3) this.d.get(Character.valueOf(c));
            if (xf3Var2.d && yf3Var != null) {
                char e = yf3Var.e();
                xf3 xf3Var4 = xf3Var2;
                int i = 0;
                boolean z2 = false;
                while (true) {
                    xf3Var4 = xf3Var4.e;
                    if (xf3Var4 == null || xf3Var4 == xf3Var || xf3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (xf3Var4.c && xf3Var4.b == e) {
                        i = yf3Var.d(xf3Var4, xf3Var2);
                        z2 = true;
                        if (i > 0) {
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
                            f(xf3Var2);
                        }
                    }
                    xf3Var2 = xf3Var2.f;
                } else {
                    rnb rnbVar2 = xf3Var4.a;
                    xf3Var4.g -= i;
                    xf3Var2.g -= i;
                    rnbVar2.g = ht2.n(i, 0, rnbVar2.g);
                    rnbVar.g = ht2.n(i, 0, rnbVar.g);
                    xf3 xf3Var5 = xf3Var2.e;
                    while (xf3Var5 != null && xf3Var5 != xf3Var4) {
                        xf3 xf3Var6 = xf3Var5.e;
                        f(xf3Var5);
                        xf3Var5 = xf3Var6;
                    }
                    if (rnbVar2 != rnbVar && (yk6Var = (yk6) rnbVar2.f) != rnbVar) {
                        cte.b(yk6Var, (yk6) rnbVar.e);
                    }
                    yf3Var.a(rnbVar2, rnbVar, i);
                    if (xf3Var4.g == 0) {
                        xf3Var4.a.g();
                        f(xf3Var4);
                    }
                    if (xf3Var2.g == 0) {
                        xf3 xf3Var7 = xf3Var2.f;
                        rnbVar.g();
                        f(xf3Var2);
                        xf3Var2 = xf3Var7;
                    }
                }
            } else {
                xf3Var2 = xf3Var2.f;
            }
        }
        while (true) {
            xf3 xf3Var8 = this.h;
            if (xf3Var8 != null && xf3Var8 != xf3Var) {
                f(xf3Var8);
            } else {
                return;
            }
        }
    }

    public final void f(xf3 xf3Var) {
        xf3 xf3Var2 = xf3Var.e;
        if (xf3Var2 != null) {
            xf3Var2.f = xf3Var.f;
        }
        xf3 xf3Var3 = xf3Var.f;
        if (xf3Var3 == null) {
            this.h = xf3Var2;
        } else {
            xf3Var3.e = xf3Var2;
        }
    }
}
