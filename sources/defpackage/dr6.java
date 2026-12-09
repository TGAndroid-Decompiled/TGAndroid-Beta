package defpackage;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class dr6 implements gv5 {
    public static final Pattern j = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern k = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern l = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern m = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern n = Pattern.compile("\\s+");
    public final kt4 a;
    public final BitSet b;
    public final HashMap c;
    public final HashMap d;
    public vo6 e;
    public String f;
    public int g;
    public yg3 h;
    public j01 i;

    public dr6(kt4 kt4Var, ArrayList arrayList, ArrayList arrayList2) {
        yya yyaVar;
        this.a = kt4Var;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            jv5 jv5Var = (jv5) obj;
            char c = jv5Var.c();
            List list = (List) hashMap.get(Character.valueOf(c));
            if (list == null) {
                list = new ArrayList(1);
                hashMap.put(Character.valueOf(c), list);
            }
            list.add(jv5Var);
        }
        this.c = hashMap;
        HashMap hashMap2 = new HashMap();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            zg3 zg3Var = (zg3) obj2;
            char e = zg3Var.e();
            char b = zg3Var.b();
            if (e == b) {
                zg3 zg3Var2 = (zg3) hashMap2.get(Character.valueOf(e));
                if (zg3Var2 != null && zg3Var2.e() == zg3Var2.b()) {
                    if (zg3Var2 instanceof yya) {
                        yyaVar = (yya) zg3Var2;
                    } else {
                        yya yyaVar2 = new yya(e);
                        yyaVar2.f(zg3Var2);
                        yyaVar = yyaVar2;
                    }
                    yyaVar.f(zg3Var);
                    hashMap2.put(Character.valueOf(e), yyaVar);
                } else {
                    b(e, zg3Var, hashMap2);
                }
            } else {
                b(e, zg3Var, hashMap2);
                b(b, zg3Var, hashMap2);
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

    public static void b(char c, zg3 zg3Var, HashMap hashMap) {
        if (((zg3) hashMap.put(Character.valueOf(c), zg3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    @Override
    public final void a(String str, vo6 vo6Var) {
        etb etbVar;
        String substring;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        e12 e12Var;
        this.f = str.trim();
        this.g = 0;
        this.h = null;
        this.i = null;
        this.e = vo6Var;
        while (true) {
            char d = d();
            if (d == 0) {
                etbVar = null;
            } else {
                List list = (List) this.c.get(Character.valueOf(d));
                if (list != null) {
                    int i = this.g;
                    Iterator it = list.iterator();
                    etbVar = null;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        jv5 jv5Var = (jv5) it.next();
                        jv5Var.a = this;
                        jv5Var.b = this.e;
                        jv5Var.c = this.f;
                        jv5Var.d = this.g;
                        vo6 b = jv5Var.b();
                        this.g = jv5Var.d;
                        if (b != null) {
                            etbVar = b;
                            break;
                        } else {
                            this.g = i;
                            etbVar = b;
                        }
                    }
                } else {
                    zg3 zg3Var = (zg3) this.d.get(Character.valueOf(d));
                    int i2 = this.g;
                    if (zg3Var != null) {
                        int i3 = 0;
                        while (d() == d) {
                            i3++;
                            this.g++;
                        }
                        if (i3 < zg3Var.c()) {
                            this.g = i2;
                            e12Var = null;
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
                                if (z && d == zg3Var.e()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z2 && d == zg3Var.b()) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                z5 = z3;
                            }
                            this.g = i2;
                            e12Var = new e12(i3, z5, z4);
                        }
                        if (e12Var != null) {
                            int i4 = e12Var.a;
                            int i5 = i2 + i4;
                            this.g = i5;
                            etb etbVar2 = new etb(this.f.substring(i2, i5));
                            boolean z6 = e12Var.c;
                            boolean z7 = e12Var.b;
                            yg3 yg3Var = this.h;
                            yg3 yg3Var2 = new yg3(etbVar2, d, z6, z7, yg3Var);
                            this.h = yg3Var2;
                            yg3Var2.g = i4;
                            yg3Var2.h = i4;
                            if (yg3Var != null) {
                                yg3Var.f = yg3Var2;
                            }
                            etbVar = etbVar2;
                        }
                        etbVar = null;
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
                            etbVar = new etb(this.f.substring(i2, i7));
                        }
                        etbVar = null;
                    }
                }
                if (etbVar == null) {
                    this.g++;
                    etbVar = new etb(String.valueOf(d));
                }
            }
            if (etbVar == null) {
                break;
            }
            vo6Var.b(etbVar);
        }
        e(null);
        vo6 vo6Var2 = (vo6) vo6Var.c;
        vo6 vo6Var3 = (vo6) vo6Var.d;
        if (vo6Var2 == vo6Var3) {
            return;
        }
        dze.b(vo6Var2, vo6Var3);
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

    public final void e(yg3 yg3Var) {
        boolean z;
        vo6 vo6Var;
        HashMap hashMap = new HashMap();
        yg3 yg3Var2 = this.h;
        while (yg3Var2 != null) {
            yg3 yg3Var3 = yg3Var2.e;
            if (yg3Var3 == yg3Var) {
                break;
            }
            yg3Var2 = yg3Var3;
        }
        while (yg3Var2 != null) {
            etb etbVar = yg3Var2.a;
            char c = yg3Var2.b;
            zg3 zg3Var = (zg3) this.d.get(Character.valueOf(c));
            if (yg3Var2.d && zg3Var != null) {
                char e = zg3Var.e();
                yg3 yg3Var4 = yg3Var2;
                int i = 0;
                boolean z2 = false;
                while (true) {
                    yg3Var4 = yg3Var4.e;
                    if (yg3Var4 == null || yg3Var4 == yg3Var || yg3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (yg3Var4.c && yg3Var4.b == e) {
                        i = zg3Var.d(yg3Var4, yg3Var2);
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
                        hashMap.put(Character.valueOf(c), yg3Var2.e);
                        if (!yg3Var2.c) {
                            f(yg3Var2);
                        }
                    }
                    yg3Var2 = yg3Var2.f;
                } else {
                    etb etbVar2 = yg3Var4.a;
                    yg3Var4.g -= i;
                    yg3Var2.g -= i;
                    etbVar2.g = lu2.m(i, 0, etbVar2.g);
                    etbVar.g = lu2.m(i, 0, etbVar.g);
                    yg3 yg3Var5 = yg3Var2.e;
                    while (yg3Var5 != null && yg3Var5 != yg3Var4) {
                        yg3 yg3Var6 = yg3Var5.e;
                        f(yg3Var5);
                        yg3Var5 = yg3Var6;
                    }
                    if (etbVar2 != etbVar && (vo6Var = (vo6) etbVar2.f) != etbVar) {
                        dze.b(vo6Var, (vo6) etbVar.e);
                    }
                    zg3Var.a(etbVar2, etbVar, i);
                    if (yg3Var4.g == 0) {
                        yg3Var4.a.g();
                        f(yg3Var4);
                    }
                    if (yg3Var2.g == 0) {
                        yg3 yg3Var7 = yg3Var2.f;
                        etbVar.g();
                        f(yg3Var2);
                        yg3Var2 = yg3Var7;
                    }
                }
            } else {
                yg3Var2 = yg3Var2.f;
            }
        }
        while (true) {
            yg3 yg3Var8 = this.h;
            if (yg3Var8 != null && yg3Var8 != yg3Var) {
                f(yg3Var8);
            } else {
                return;
            }
        }
    }

    public final void f(yg3 yg3Var) {
        yg3 yg3Var2 = yg3Var.e;
        if (yg3Var2 != null) {
            yg3Var2.f = yg3Var.f;
        }
        yg3 yg3Var3 = yg3Var.f;
        if (yg3Var3 == null) {
            this.h = yg3Var2;
        } else {
            yg3Var3.e = yg3Var2;
        }
    }
}
