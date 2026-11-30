package defpackage;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class lm6 implements sq5 {
    public static final Pattern j = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern k = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern l = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern m = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern n = Pattern.compile("\\s+");
    public final rn4 a;
    public final BitSet b;
    public final HashMap c;
    public final HashMap d;
    public dk6 e;
    public String f;
    public int g;
    public xe3 h;
    public bz0 i;

    public lm6(rn4 rn4Var, ArrayList arrayList, ArrayList arrayList2) {
        ata ataVar;
        this.a = rn4Var;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            vq5 vq5Var = (vq5) obj;
            char c = vq5Var.c();
            List list = (List) hashMap.get(Character.valueOf(c));
            if (list == null) {
                list = new ArrayList(1);
                hashMap.put(Character.valueOf(c), list);
            }
            list.add(vq5Var);
        }
        this.c = hashMap;
        HashMap hashMap2 = new HashMap();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            ye3 ye3Var = (ye3) obj2;
            char e = ye3Var.e();
            char b = ye3Var.b();
            if (e == b) {
                ye3 ye3Var2 = (ye3) hashMap2.get(Character.valueOf(e));
                if (ye3Var2 != null && ye3Var2.e() == ye3Var2.b()) {
                    if (ye3Var2 instanceof ata) {
                        ataVar = (ata) ye3Var2;
                    } else {
                        ata ataVar2 = new ata(e);
                        ataVar2.f(ye3Var2);
                        ataVar = ataVar2;
                    }
                    ataVar.f(ye3Var);
                    hashMap2.put(Character.valueOf(e), ataVar);
                } else {
                    b(e, ye3Var, hashMap2);
                }
            } else {
                b(e, ye3Var, hashMap2);
                b(b, ye3Var, hashMap2);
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

    public static void b(char c, ye3 ye3Var, HashMap hashMap) {
        if (((ye3) hashMap.put(Character.valueOf(c), ye3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    @Override
    public final void a(String str, dk6 dk6Var) {
        fnb fnbVar;
        String substring;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        xz1 xz1Var;
        this.f = str.trim();
        this.g = 0;
        this.h = null;
        this.i = null;
        this.e = dk6Var;
        while (true) {
            char d = d();
            if (d == 0) {
                fnbVar = null;
            } else {
                List list = (List) this.c.get(Character.valueOf(d));
                if (list != null) {
                    int i = this.g;
                    Iterator it = list.iterator();
                    fnbVar = null;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        vq5 vq5Var = (vq5) it.next();
                        vq5Var.a = this;
                        vq5Var.b = this.e;
                        vq5Var.c = this.f;
                        vq5Var.d = this.g;
                        dk6 b = vq5Var.b();
                        this.g = vq5Var.d;
                        if (b != null) {
                            fnbVar = b;
                            break;
                        } else {
                            this.g = i;
                            fnbVar = b;
                        }
                    }
                } else {
                    ye3 ye3Var = (ye3) this.d.get(Character.valueOf(d));
                    int i2 = this.g;
                    if (ye3Var != null) {
                        int i3 = 0;
                        while (d() == d) {
                            i3++;
                            this.g++;
                        }
                        if (i3 < ye3Var.c()) {
                            this.g = i2;
                            xz1Var = null;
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
                                if (z && d == ye3Var.e()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z2 && d == ye3Var.b()) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                z5 = z3;
                            }
                            this.g = i2;
                            xz1Var = new xz1(i3, z5, z4);
                        }
                        if (xz1Var != null) {
                            int i4 = xz1Var.a;
                            int i5 = i2 + i4;
                            this.g = i5;
                            fnb fnbVar2 = new fnb(this.f.substring(i2, i5));
                            boolean z6 = xz1Var.c;
                            boolean z7 = xz1Var.b;
                            xe3 xe3Var = this.h;
                            xe3 xe3Var2 = new xe3(fnbVar2, d, z6, z7, xe3Var);
                            this.h = xe3Var2;
                            xe3Var2.g = i4;
                            xe3Var2.h = i4;
                            if (xe3Var != null) {
                                xe3Var.f = xe3Var2;
                            }
                            fnbVar = fnbVar2;
                        }
                        fnbVar = null;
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
                            fnbVar = new fnb(this.f.substring(i2, i7));
                        }
                        fnbVar = null;
                    }
                }
                if (fnbVar == null) {
                    this.g++;
                    fnbVar = new fnb(String.valueOf(d));
                }
            }
            if (fnbVar == null) {
                break;
            }
            dk6Var.b(fnbVar);
        }
        e(null);
        dk6 dk6Var2 = (dk6) dk6Var.c;
        dk6 dk6Var3 = (dk6) dk6Var.d;
        if (dk6Var2 == dk6Var3) {
            return;
        }
        pse.b(dk6Var2, dk6Var3);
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

    public final void e(xe3 xe3Var) {
        boolean z;
        dk6 dk6Var;
        HashMap hashMap = new HashMap();
        xe3 xe3Var2 = this.h;
        while (xe3Var2 != null) {
            xe3 xe3Var3 = xe3Var2.e;
            if (xe3Var3 == xe3Var) {
                break;
            }
            xe3Var2 = xe3Var3;
        }
        while (xe3Var2 != null) {
            fnb fnbVar = xe3Var2.a;
            char c = xe3Var2.b;
            ye3 ye3Var = (ye3) this.d.get(Character.valueOf(c));
            if (xe3Var2.d && ye3Var != null) {
                char e = ye3Var.e();
                xe3 xe3Var4 = xe3Var2;
                int i = 0;
                boolean z2 = false;
                while (true) {
                    xe3Var4 = xe3Var4.e;
                    if (xe3Var4 == null || xe3Var4 == xe3Var || xe3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (xe3Var4.c && xe3Var4.b == e) {
                        i = ye3Var.d(xe3Var4, xe3Var2);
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
                        hashMap.put(Character.valueOf(c), xe3Var2.e);
                        if (!xe3Var2.c) {
                            f(xe3Var2);
                        }
                    }
                    xe3Var2 = xe3Var2.f;
                } else {
                    fnb fnbVar2 = xe3Var4.a;
                    xe3Var4.g -= i;
                    xe3Var2.g -= i;
                    fnbVar2.g = ks2.n(i, 0, fnbVar2.g);
                    fnbVar.g = ks2.n(i, 0, fnbVar.g);
                    xe3 xe3Var5 = xe3Var2.e;
                    while (xe3Var5 != null && xe3Var5 != xe3Var4) {
                        xe3 xe3Var6 = xe3Var5.e;
                        f(xe3Var5);
                        xe3Var5 = xe3Var6;
                    }
                    if (fnbVar2 != fnbVar && (dk6Var = (dk6) fnbVar2.f) != fnbVar) {
                        pse.b(dk6Var, (dk6) fnbVar.e);
                    }
                    ye3Var.a(fnbVar2, fnbVar, i);
                    if (xe3Var4.g == 0) {
                        xe3Var4.a.g();
                        f(xe3Var4);
                    }
                    if (xe3Var2.g == 0) {
                        xe3 xe3Var7 = xe3Var2.f;
                        fnbVar.g();
                        f(xe3Var2);
                        xe3Var2 = xe3Var7;
                    }
                }
            } else {
                xe3Var2 = xe3Var2.f;
            }
        }
        while (true) {
            xe3 xe3Var8 = this.h;
            if (xe3Var8 != null && xe3Var8 != xe3Var) {
                f(xe3Var8);
            } else {
                return;
            }
        }
    }

    public final void f(xe3 xe3Var) {
        xe3 xe3Var2 = xe3Var.e;
        if (xe3Var2 != null) {
            xe3Var2.f = xe3Var.f;
        }
        xe3 xe3Var3 = xe3Var.f;
        if (xe3Var3 == null) {
            this.h = xe3Var2;
        } else {
            xe3Var3.e = xe3Var2;
        }
    }
}
