package defpackage;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class qy6 implements d26 {
    public static final Pattern j = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern k = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern l = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern m = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern n = Pattern.compile("\\s+");
    public final yi4 a;
    public final BitSet b;
    public final HashMap c;
    public final HashMap d;
    public iw6 e;
    public String f;
    public int g;
    public bl3 h;
    public x11 i;

    public qy6(yi4 yi4Var, ArrayList arrayList, ArrayList arrayList2) {
        a9b a9bVar;
        this.a = yi4Var;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            g26 g26Var = (g26) obj;
            char c = g26Var.c();
            List list = (List) hashMap.get(Character.valueOf(c));
            if (list == null) {
                list = new ArrayList(1);
                hashMap.put(Character.valueOf(c), list);
            }
            list.add(g26Var);
        }
        this.c = hashMap;
        HashMap hashMap2 = new HashMap();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            cl3 cl3Var = (cl3) obj2;
            char e = cl3Var.e();
            char b = cl3Var.b();
            if (e == b) {
                cl3 cl3Var2 = (cl3) hashMap2.get(Character.valueOf(e));
                if (cl3Var2 != null && cl3Var2.e() == cl3Var2.b()) {
                    if (cl3Var2 instanceof a9b) {
                        a9bVar = (a9b) cl3Var2;
                    } else {
                        a9b a9bVar2 = new a9b(e);
                        a9bVar2.f(cl3Var2);
                        a9bVar = a9bVar2;
                    }
                    a9bVar.f(cl3Var);
                    hashMap2.put(Character.valueOf(e), a9bVar);
                } else {
                    b(e, cl3Var, hashMap2);
                }
            } else {
                b(e, cl3Var, hashMap2);
                b(b, cl3Var, hashMap2);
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

    public static void b(char c, cl3 cl3Var, HashMap hashMap) {
        if (((cl3) hashMap.put(Character.valueOf(c), cl3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    @Override
    public final void a(String str, iw6 iw6Var) {
        u3c u3cVar;
        String substring;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        y22 y22Var;
        this.f = str.trim();
        this.g = 0;
        this.h = null;
        this.i = null;
        this.e = iw6Var;
        while (true) {
            char d = d();
            if (d == 0) {
                u3cVar = null;
            } else {
                List list = (List) this.c.get(Character.valueOf(d));
                if (list != null) {
                    int i = this.g;
                    Iterator it = list.iterator();
                    u3cVar = null;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        g26 g26Var = (g26) it.next();
                        g26Var.a = this;
                        g26Var.b = this.e;
                        g26Var.c = this.f;
                        g26Var.d = this.g;
                        iw6 b = g26Var.b();
                        this.g = g26Var.d;
                        if (b != null) {
                            u3cVar = b;
                            break;
                        } else {
                            this.g = i;
                            u3cVar = b;
                        }
                    }
                } else {
                    cl3 cl3Var = (cl3) this.d.get(Character.valueOf(d));
                    int i2 = this.g;
                    if (cl3Var != null) {
                        int i3 = 0;
                        while (d() == d) {
                            i3++;
                            this.g++;
                        }
                        if (i3 < cl3Var.c()) {
                            this.g = i2;
                            y22Var = null;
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
                                if (z && d == cl3Var.e()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z2 && d == cl3Var.b()) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                z5 = z3;
                            }
                            this.g = i2;
                            y22Var = new y22(i3, z5, z4);
                        }
                        if (y22Var != null) {
                            int i4 = y22Var.a;
                            int i5 = i2 + i4;
                            this.g = i5;
                            u3c u3cVar2 = new u3c(this.f.substring(i2, i5));
                            boolean z6 = y22Var.c;
                            boolean z7 = y22Var.b;
                            bl3 bl3Var = this.h;
                            bl3 bl3Var2 = new bl3(u3cVar2, d, z6, z7, bl3Var);
                            this.h = bl3Var2;
                            bl3Var2.g = i4;
                            bl3Var2.h = i4;
                            if (bl3Var != null) {
                                bl3Var.f = bl3Var2;
                            }
                            u3cVar = u3cVar2;
                        }
                        u3cVar = null;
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
                            u3cVar = new u3c(this.f.substring(i2, i7));
                        }
                        u3cVar = null;
                    }
                }
                if (u3cVar == null) {
                    this.g++;
                    u3cVar = new u3c(String.valueOf(d));
                }
            }
            if (u3cVar == null) {
                break;
            }
            iw6Var.b(u3cVar);
        }
        e(null);
        iw6 iw6Var2 = (iw6) iw6Var.c;
        iw6 iw6Var3 = (iw6) iw6Var.d;
        if (iw6Var2 == iw6Var3) {
            return;
        }
        vcf.b(iw6Var2, iw6Var3);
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

    public final void e(bl3 bl3Var) {
        boolean z;
        iw6 iw6Var;
        HashMap hashMap = new HashMap();
        bl3 bl3Var2 = this.h;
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
            cl3 cl3Var = (cl3) this.d.get(Character.valueOf(c));
            if (bl3Var2.d && cl3Var != null) {
                char e = cl3Var.e();
                bl3 bl3Var4 = bl3Var2;
                int i = 0;
                boolean z2 = false;
                while (true) {
                    bl3Var4 = bl3Var4.e;
                    if (bl3Var4 == null || bl3Var4 == bl3Var || bl3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (bl3Var4.c && bl3Var4.b == e) {
                        i = cl3Var.d(bl3Var4, bl3Var2);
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
                        hashMap.put(Character.valueOf(c), bl3Var2.e);
                        if (!bl3Var2.c) {
                            f(bl3Var2);
                        }
                    }
                    bl3Var2 = bl3Var2.f;
                } else {
                    u3c u3cVar2 = bl3Var4.a;
                    bl3Var4.g -= i;
                    bl3Var2.g -= i;
                    u3cVar2.g = yw2.n(i, 0, u3cVar2.g);
                    u3cVar.g = yw2.n(i, 0, u3cVar.g);
                    bl3 bl3Var5 = bl3Var2.e;
                    while (bl3Var5 != null && bl3Var5 != bl3Var4) {
                        bl3 bl3Var6 = bl3Var5.e;
                        f(bl3Var5);
                        bl3Var5 = bl3Var6;
                    }
                    if (u3cVar2 != u3cVar && (iw6Var = (iw6) u3cVar2.f) != u3cVar) {
                        vcf.b(iw6Var, (iw6) u3cVar.e);
                    }
                    cl3Var.a(u3cVar2, u3cVar, i);
                    if (bl3Var4.g == 0) {
                        bl3Var4.a.g();
                        f(bl3Var4);
                    }
                    if (bl3Var2.g == 0) {
                        bl3 bl3Var7 = bl3Var2.f;
                        u3cVar.g();
                        f(bl3Var2);
                        bl3Var2 = bl3Var7;
                    }
                }
            } else {
                bl3Var2 = bl3Var2.f;
            }
        }
        while (true) {
            bl3 bl3Var8 = this.h;
            if (bl3Var8 != null && bl3Var8 != bl3Var) {
                f(bl3Var8);
            } else {
                return;
            }
        }
    }

    public final void f(bl3 bl3Var) {
        bl3 bl3Var2 = bl3Var.e;
        if (bl3Var2 != null) {
            bl3Var2.f = bl3Var.f;
        }
        bl3 bl3Var3 = bl3Var.f;
        if (bl3Var3 == null) {
            this.h = bl3Var2;
        } else {
            bl3Var3.e = bl3Var2;
        }
    }
}
