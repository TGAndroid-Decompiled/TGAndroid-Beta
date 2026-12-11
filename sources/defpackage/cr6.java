package defpackage;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class cr6 implements fv5 {
    public static final Pattern j = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern k = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern l = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern m = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern n = Pattern.compile("\\s+");
    public final it4 a;
    public final BitSet b;
    public final HashMap c;
    public final HashMap d;
    public uo6 e;
    public String f;
    public int g;
    public xg3 h;
    public j01 i;

    public cr6(it4 it4Var, ArrayList arrayList, ArrayList arrayList2) {
        sya syaVar;
        this.a = it4Var;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            iv5 iv5Var = (iv5) obj;
            char c = iv5Var.c();
            List list = (List) hashMap.get(Character.valueOf(c));
            if (list == null) {
                list = new ArrayList(1);
                hashMap.put(Character.valueOf(c), list);
            }
            list.add(iv5Var);
        }
        this.c = hashMap;
        HashMap hashMap2 = new HashMap();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            yg3 yg3Var = (yg3) obj2;
            char e = yg3Var.e();
            char b = yg3Var.b();
            if (e == b) {
                yg3 yg3Var2 = (yg3) hashMap2.get(Character.valueOf(e));
                if (yg3Var2 != null && yg3Var2.e() == yg3Var2.b()) {
                    if (yg3Var2 instanceof sya) {
                        syaVar = (sya) yg3Var2;
                    } else {
                        sya syaVar2 = new sya(e);
                        syaVar2.f(yg3Var2);
                        syaVar = syaVar2;
                    }
                    syaVar.f(yg3Var);
                    hashMap2.put(Character.valueOf(e), syaVar);
                } else {
                    b(e, yg3Var, hashMap2);
                }
            } else {
                b(e, yg3Var, hashMap2);
                b(b, yg3Var, hashMap2);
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

    public static void b(char c, yg3 yg3Var, HashMap hashMap) {
        if (((yg3) hashMap.put(Character.valueOf(c), yg3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    @Override
    public final void a(String str, uo6 uo6Var) {
        zsb zsbVar;
        String substring;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        b12 b12Var;
        this.f = str.trim();
        this.g = 0;
        this.h = null;
        this.i = null;
        this.e = uo6Var;
        while (true) {
            char d = d();
            if (d == 0) {
                zsbVar = null;
            } else {
                List list = (List) this.c.get(Character.valueOf(d));
                if (list != null) {
                    int i = this.g;
                    Iterator it = list.iterator();
                    zsbVar = null;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        iv5 iv5Var = (iv5) it.next();
                        iv5Var.a = this;
                        iv5Var.b = this.e;
                        iv5Var.c = this.f;
                        iv5Var.d = this.g;
                        uo6 b = iv5Var.b();
                        this.g = iv5Var.d;
                        if (b != null) {
                            zsbVar = b;
                            break;
                        } else {
                            this.g = i;
                            zsbVar = b;
                        }
                    }
                } else {
                    yg3 yg3Var = (yg3) this.d.get(Character.valueOf(d));
                    int i2 = this.g;
                    if (yg3Var != null) {
                        int i3 = 0;
                        while (d() == d) {
                            i3++;
                            this.g++;
                        }
                        if (i3 < yg3Var.c()) {
                            this.g = i2;
                            b12Var = null;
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
                                if (z && d == yg3Var.e()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z2 && d == yg3Var.b()) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                z5 = z3;
                            }
                            this.g = i2;
                            b12Var = new b12(i3, z5, z4);
                        }
                        if (b12Var != null) {
                            int i4 = b12Var.a;
                            int i5 = i2 + i4;
                            this.g = i5;
                            zsb zsbVar2 = new zsb(this.f.substring(i2, i5));
                            boolean z6 = b12Var.c;
                            boolean z7 = b12Var.b;
                            xg3 xg3Var = this.h;
                            xg3 xg3Var2 = new xg3(zsbVar2, d, z6, z7, xg3Var);
                            this.h = xg3Var2;
                            xg3Var2.g = i4;
                            xg3Var2.h = i4;
                            if (xg3Var != null) {
                                xg3Var.f = xg3Var2;
                            }
                            zsbVar = zsbVar2;
                        }
                        zsbVar = null;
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
                            zsbVar = new zsb(this.f.substring(i2, i7));
                        }
                        zsbVar = null;
                    }
                }
                if (zsbVar == null) {
                    this.g++;
                    zsbVar = new zsb(String.valueOf(d));
                }
            }
            if (zsbVar == null) {
                break;
            }
            uo6Var.b(zsbVar);
        }
        e(null);
        uo6 uo6Var2 = (uo6) uo6Var.c;
        uo6 uo6Var3 = (uo6) uo6Var.d;
        if (uo6Var2 == uo6Var3) {
            return;
        }
        uye.b(uo6Var2, uo6Var3);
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

    public final void e(xg3 xg3Var) {
        boolean z;
        uo6 uo6Var;
        HashMap hashMap = new HashMap();
        xg3 xg3Var2 = this.h;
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
            yg3 yg3Var = (yg3) this.d.get(Character.valueOf(c));
            if (xg3Var2.d && yg3Var != null) {
                char e = yg3Var.e();
                xg3 xg3Var4 = xg3Var2;
                int i = 0;
                boolean z2 = false;
                while (true) {
                    xg3Var4 = xg3Var4.e;
                    if (xg3Var4 == null || xg3Var4 == xg3Var || xg3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (xg3Var4.c && xg3Var4.b == e) {
                        i = yg3Var.d(xg3Var4, xg3Var2);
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
                        hashMap.put(Character.valueOf(c), xg3Var2.e);
                        if (!xg3Var2.c) {
                            f(xg3Var2);
                        }
                    }
                    xg3Var2 = xg3Var2.f;
                } else {
                    zsb zsbVar2 = xg3Var4.a;
                    xg3Var4.g -= i;
                    xg3Var2.g -= i;
                    zsbVar2.g = ku2.m(i, 0, zsbVar2.g);
                    zsbVar.g = ku2.m(i, 0, zsbVar.g);
                    xg3 xg3Var5 = xg3Var2.e;
                    while (xg3Var5 != null && xg3Var5 != xg3Var4) {
                        xg3 xg3Var6 = xg3Var5.e;
                        f(xg3Var5);
                        xg3Var5 = xg3Var6;
                    }
                    if (zsbVar2 != zsbVar && (uo6Var = (uo6) zsbVar2.f) != zsbVar) {
                        uye.b(uo6Var, (uo6) zsbVar.e);
                    }
                    yg3Var.a(zsbVar2, zsbVar, i);
                    if (xg3Var4.g == 0) {
                        xg3Var4.a.g();
                        f(xg3Var4);
                    }
                    if (xg3Var2.g == 0) {
                        xg3 xg3Var7 = xg3Var2.f;
                        zsbVar.g();
                        f(xg3Var2);
                        xg3Var2 = xg3Var7;
                    }
                }
            } else {
                xg3Var2 = xg3Var2.f;
            }
        }
        while (true) {
            xg3 xg3Var8 = this.h;
            if (xg3Var8 != null && xg3Var8 != xg3Var) {
                f(xg3Var8);
            } else {
                return;
            }
        }
    }

    public final void f(xg3 xg3Var) {
        xg3 xg3Var2 = xg3Var.e;
        if (xg3Var2 != null) {
            xg3Var2.f = xg3Var.f;
        }
        xg3 xg3Var3 = xg3Var.f;
        if (xg3Var3 == null) {
            this.h = xg3Var2;
        } else {
            xg3Var3.e = xg3Var2;
        }
    }
}
