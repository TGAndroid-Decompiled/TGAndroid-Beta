package defpackage;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class gp6 implements ot5 {
    public static final Pattern j = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern k = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern l = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern m = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern n = Pattern.compile("\\s+");
    public final up4 a;
    public final BitSet b;
    public final HashMap c;
    public final HashMap d;
    public zm6 e;
    public String f;
    public int g;
    public og3 h;
    public zz0 i;

    public gp6(up4 up4Var, ArrayList arrayList, ArrayList arrayList2) {
        gwa gwaVar;
        this.a = up4Var;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            rt5 rt5Var = (rt5) obj;
            char c = rt5Var.c();
            List list = (List) hashMap.get(Character.valueOf(c));
            if (list == null) {
                list = new ArrayList(1);
                hashMap.put(Character.valueOf(c), list);
            }
            list.add(rt5Var);
        }
        this.c = hashMap;
        HashMap hashMap2 = new HashMap();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            pg3 pg3Var = (pg3) obj2;
            char e = pg3Var.e();
            char b = pg3Var.b();
            if (e == b) {
                pg3 pg3Var2 = (pg3) hashMap2.get(Character.valueOf(e));
                if (pg3Var2 != null && pg3Var2.e() == pg3Var2.b()) {
                    if (pg3Var2 instanceof gwa) {
                        gwaVar = (gwa) pg3Var2;
                    } else {
                        gwa gwaVar2 = new gwa(e);
                        gwaVar2.f(pg3Var2);
                        gwaVar = gwaVar2;
                    }
                    gwaVar.f(pg3Var);
                    hashMap2.put(Character.valueOf(e), gwaVar);
                } else {
                    b(e, pg3Var, hashMap2);
                }
            } else {
                b(e, pg3Var, hashMap2);
                b(b, pg3Var, hashMap2);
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

    public static void b(char c, pg3 pg3Var, HashMap hashMap) {
        if (((pg3) hashMap.put(Character.valueOf(c), pg3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    @Override
    public final void a(String str, zm6 zm6Var) {
        oqb oqbVar;
        String substring;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        w02 w02Var;
        this.f = str.trim();
        this.g = 0;
        this.h = null;
        this.i = null;
        this.e = zm6Var;
        while (true) {
            char d = d();
            if (d == 0) {
                oqbVar = null;
            } else {
                List list = (List) this.c.get(Character.valueOf(d));
                if (list != null) {
                    int i = this.g;
                    Iterator it = list.iterator();
                    oqbVar = null;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        rt5 rt5Var = (rt5) it.next();
                        rt5Var.a = this;
                        rt5Var.b = this.e;
                        rt5Var.c = this.f;
                        rt5Var.d = this.g;
                        zm6 b = rt5Var.b();
                        this.g = rt5Var.d;
                        if (b != null) {
                            oqbVar = b;
                            break;
                        } else {
                            this.g = i;
                            oqbVar = b;
                        }
                    }
                } else {
                    pg3 pg3Var = (pg3) this.d.get(Character.valueOf(d));
                    int i2 = this.g;
                    if (pg3Var != null) {
                        int i3 = 0;
                        while (d() == d) {
                            i3++;
                            this.g++;
                        }
                        if (i3 < pg3Var.c()) {
                            this.g = i2;
                            w02Var = null;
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
                                if (z && d == pg3Var.e()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z2 && d == pg3Var.b()) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                z5 = z3;
                            }
                            this.g = i2;
                            w02Var = new w02(i3, z5, z4);
                        }
                        if (w02Var != null) {
                            int i4 = w02Var.a;
                            int i5 = i2 + i4;
                            this.g = i5;
                            oqb oqbVar2 = new oqb(this.f.substring(i2, i5));
                            boolean z6 = w02Var.c;
                            boolean z7 = w02Var.b;
                            og3 og3Var = this.h;
                            og3 og3Var2 = new og3(oqbVar2, d, z6, z7, og3Var);
                            this.h = og3Var2;
                            og3Var2.g = i4;
                            og3Var2.h = i4;
                            if (og3Var != null) {
                                og3Var.f = og3Var2;
                            }
                            oqbVar = oqbVar2;
                        }
                        oqbVar = null;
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
                            oqbVar = new oqb(this.f.substring(i2, i7));
                        }
                        oqbVar = null;
                    }
                }
                if (oqbVar == null) {
                    this.g++;
                    oqbVar = new oqb(String.valueOf(d));
                }
            }
            if (oqbVar == null) {
                break;
            }
            zm6Var.b(oqbVar);
        }
        e(null);
        zm6 zm6Var2 = (zm6) zm6Var.c;
        zm6 zm6Var3 = (zm6) zm6Var.d;
        if (zm6Var2 == zm6Var3) {
            return;
        }
        nwe.b(zm6Var2, zm6Var3);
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

    public final void e(og3 og3Var) {
        boolean z;
        zm6 zm6Var;
        HashMap hashMap = new HashMap();
        og3 og3Var2 = this.h;
        while (og3Var2 != null) {
            og3 og3Var3 = og3Var2.e;
            if (og3Var3 == og3Var) {
                break;
            }
            og3Var2 = og3Var3;
        }
        while (og3Var2 != null) {
            oqb oqbVar = og3Var2.a;
            char c = og3Var2.b;
            pg3 pg3Var = (pg3) this.d.get(Character.valueOf(c));
            if (og3Var2.d && pg3Var != null) {
                char e = pg3Var.e();
                og3 og3Var4 = og3Var2;
                int i = 0;
                boolean z2 = false;
                while (true) {
                    og3Var4 = og3Var4.e;
                    if (og3Var4 == null || og3Var4 == og3Var || og3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (og3Var4.c && og3Var4.b == e) {
                        i = pg3Var.d(og3Var4, og3Var2);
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
                        hashMap.put(Character.valueOf(c), og3Var2.e);
                        if (!og3Var2.c) {
                            f(og3Var2);
                        }
                    }
                    og3Var2 = og3Var2.f;
                } else {
                    oqb oqbVar2 = og3Var4.a;
                    og3Var4.g -= i;
                    og3Var2.g -= i;
                    oqbVar2.g = zt2.m(i, 0, oqbVar2.g);
                    oqbVar.g = zt2.m(i, 0, oqbVar.g);
                    og3 og3Var5 = og3Var2.e;
                    while (og3Var5 != null && og3Var5 != og3Var4) {
                        og3 og3Var6 = og3Var5.e;
                        f(og3Var5);
                        og3Var5 = og3Var6;
                    }
                    if (oqbVar2 != oqbVar && (zm6Var = (zm6) oqbVar2.f) != oqbVar) {
                        nwe.b(zm6Var, (zm6) oqbVar.e);
                    }
                    pg3Var.a(oqbVar2, oqbVar, i);
                    if (og3Var4.g == 0) {
                        og3Var4.a.g();
                        f(og3Var4);
                    }
                    if (og3Var2.g == 0) {
                        og3 og3Var7 = og3Var2.f;
                        oqbVar.g();
                        f(og3Var2);
                        og3Var2 = og3Var7;
                    }
                }
            } else {
                og3Var2 = og3Var2.f;
            }
        }
        while (true) {
            og3 og3Var8 = this.h;
            if (og3Var8 != null && og3Var8 != og3Var) {
                f(og3Var8);
            } else {
                return;
            }
        }
    }

    public final void f(og3 og3Var) {
        og3 og3Var2 = og3Var.e;
        if (og3Var2 != null) {
            og3Var2.f = og3Var.f;
        }
        og3 og3Var3 = og3Var.f;
        if (og3Var3 == null) {
            this.h = og3Var2;
        } else {
            og3Var3.e = og3Var2;
        }
    }
}
