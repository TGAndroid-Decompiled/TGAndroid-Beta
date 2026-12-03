package defpackage;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class ep6 implements mt5 {
    public static final Pattern j = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern k = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern l = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern m = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern n = Pattern.compile("\\s+");
    public final sp4 a;
    public final BitSet b;
    public final HashMap c;
    public final HashMap d;
    public xm6 e;
    public String f;
    public int g;
    public ng3 h;
    public yz0 i;

    public ep6(sp4 sp4Var, ArrayList arrayList, ArrayList arrayList2) {
        fwa fwaVar;
        this.a = sp4Var;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            pt5 pt5Var = (pt5) obj;
            char c = pt5Var.c();
            List list = (List) hashMap.get(Character.valueOf(c));
            if (list == null) {
                list = new ArrayList(1);
                hashMap.put(Character.valueOf(c), list);
            }
            list.add(pt5Var);
        }
        this.c = hashMap;
        HashMap hashMap2 = new HashMap();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            og3 og3Var = (og3) obj2;
            char e = og3Var.e();
            char b = og3Var.b();
            if (e == b) {
                og3 og3Var2 = (og3) hashMap2.get(Character.valueOf(e));
                if (og3Var2 != null && og3Var2.e() == og3Var2.b()) {
                    if (og3Var2 instanceof fwa) {
                        fwaVar = (fwa) og3Var2;
                    } else {
                        fwa fwaVar2 = new fwa(e);
                        fwaVar2.f(og3Var2);
                        fwaVar = fwaVar2;
                    }
                    fwaVar.f(og3Var);
                    hashMap2.put(Character.valueOf(e), fwaVar);
                } else {
                    b(e, og3Var, hashMap2);
                }
            } else {
                b(e, og3Var, hashMap2);
                b(b, og3Var, hashMap2);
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

    public static void b(char c, og3 og3Var, HashMap hashMap) {
        if (((og3) hashMap.put(Character.valueOf(c), og3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    @Override
    public final void a(String str, xm6 xm6Var) {
        nqb nqbVar;
        String substring;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        v02 v02Var;
        this.f = str.trim();
        this.g = 0;
        this.h = null;
        this.i = null;
        this.e = xm6Var;
        while (true) {
            char d = d();
            if (d == 0) {
                nqbVar = null;
            } else {
                List list = (List) this.c.get(Character.valueOf(d));
                if (list != null) {
                    int i = this.g;
                    Iterator it = list.iterator();
                    nqbVar = null;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        pt5 pt5Var = (pt5) it.next();
                        pt5Var.a = this;
                        pt5Var.b = this.e;
                        pt5Var.c = this.f;
                        pt5Var.d = this.g;
                        xm6 b = pt5Var.b();
                        this.g = pt5Var.d;
                        if (b != null) {
                            nqbVar = b;
                            break;
                        } else {
                            this.g = i;
                            nqbVar = b;
                        }
                    }
                } else {
                    og3 og3Var = (og3) this.d.get(Character.valueOf(d));
                    int i2 = this.g;
                    if (og3Var != null) {
                        int i3 = 0;
                        while (d() == d) {
                            i3++;
                            this.g++;
                        }
                        if (i3 < og3Var.c()) {
                            this.g = i2;
                            v02Var = null;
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
                                if (z && d == og3Var.e()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z2 && d == og3Var.b()) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                z5 = z3;
                            }
                            this.g = i2;
                            v02Var = new v02(i3, z5, z4);
                        }
                        if (v02Var != null) {
                            int i4 = v02Var.a;
                            int i5 = i2 + i4;
                            this.g = i5;
                            nqb nqbVar2 = new nqb(this.f.substring(i2, i5));
                            boolean z6 = v02Var.c;
                            boolean z7 = v02Var.b;
                            ng3 ng3Var = this.h;
                            ng3 ng3Var2 = new ng3(nqbVar2, d, z6, z7, ng3Var);
                            this.h = ng3Var2;
                            ng3Var2.g = i4;
                            ng3Var2.h = i4;
                            if (ng3Var != null) {
                                ng3Var.f = ng3Var2;
                            }
                            nqbVar = nqbVar2;
                        }
                        nqbVar = null;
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
                            nqbVar = new nqb(this.f.substring(i2, i7));
                        }
                        nqbVar = null;
                    }
                }
                if (nqbVar == null) {
                    this.g++;
                    nqbVar = new nqb(String.valueOf(d));
                }
            }
            if (nqbVar == null) {
                break;
            }
            xm6Var.b(nqbVar);
        }
        e(null);
        xm6 xm6Var2 = (xm6) xm6Var.c;
        xm6 xm6Var3 = (xm6) xm6Var.d;
        if (xm6Var2 == xm6Var3) {
            return;
        }
        nwe.b(xm6Var2, xm6Var3);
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

    public final void e(ng3 ng3Var) {
        boolean z;
        xm6 xm6Var;
        HashMap hashMap = new HashMap();
        ng3 ng3Var2 = this.h;
        while (ng3Var2 != null) {
            ng3 ng3Var3 = ng3Var2.e;
            if (ng3Var3 == ng3Var) {
                break;
            }
            ng3Var2 = ng3Var3;
        }
        while (ng3Var2 != null) {
            nqb nqbVar = ng3Var2.a;
            char c = ng3Var2.b;
            og3 og3Var = (og3) this.d.get(Character.valueOf(c));
            if (ng3Var2.d && og3Var != null) {
                char e = og3Var.e();
                ng3 ng3Var4 = ng3Var2;
                int i = 0;
                boolean z2 = false;
                while (true) {
                    ng3Var4 = ng3Var4.e;
                    if (ng3Var4 == null || ng3Var4 == ng3Var || ng3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (ng3Var4.c && ng3Var4.b == e) {
                        i = og3Var.d(ng3Var4, ng3Var2);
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
                        hashMap.put(Character.valueOf(c), ng3Var2.e);
                        if (!ng3Var2.c) {
                            f(ng3Var2);
                        }
                    }
                    ng3Var2 = ng3Var2.f;
                } else {
                    nqb nqbVar2 = ng3Var4.a;
                    ng3Var4.g -= i;
                    ng3Var2.g -= i;
                    nqbVar2.g = wt2.n(i, 0, nqbVar2.g);
                    nqbVar.g = wt2.n(i, 0, nqbVar.g);
                    ng3 ng3Var5 = ng3Var2.e;
                    while (ng3Var5 != null && ng3Var5 != ng3Var4) {
                        ng3 ng3Var6 = ng3Var5.e;
                        f(ng3Var5);
                        ng3Var5 = ng3Var6;
                    }
                    if (nqbVar2 != nqbVar && (xm6Var = (xm6) nqbVar2.f) != nqbVar) {
                        nwe.b(xm6Var, (xm6) nqbVar.e);
                    }
                    og3Var.a(nqbVar2, nqbVar, i);
                    if (ng3Var4.g == 0) {
                        ng3Var4.a.g();
                        f(ng3Var4);
                    }
                    if (ng3Var2.g == 0) {
                        ng3 ng3Var7 = ng3Var2.f;
                        nqbVar.g();
                        f(ng3Var2);
                        ng3Var2 = ng3Var7;
                    }
                }
            } else {
                ng3Var2 = ng3Var2.f;
            }
        }
        while (true) {
            ng3 ng3Var8 = this.h;
            if (ng3Var8 != null && ng3Var8 != ng3Var) {
                f(ng3Var8);
            } else {
                return;
            }
        }
    }

    public final void f(ng3 ng3Var) {
        ng3 ng3Var2 = ng3Var.e;
        if (ng3Var2 != null) {
            ng3Var2.f = ng3Var.f;
        }
        ng3 ng3Var3 = ng3Var.f;
        if (ng3Var3 == null) {
            this.h = ng3Var2;
        } else {
            ng3Var3.e = ng3Var2;
        }
    }
}
