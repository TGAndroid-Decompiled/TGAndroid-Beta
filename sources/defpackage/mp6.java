package defpackage;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class mp6 implements bt5 {
    public static final Pattern j = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern k = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern l = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern m = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern n = Pattern.compile("\\s+");
    public final oj3 a;
    public final BitSet b;
    public final HashMap c;
    public final HashMap d;
    public an6 e;
    public String f;
    public int g;
    public ig3 h;
    public h01 i;

    public mp6(oj3 oj3Var, ArrayList arrayList, ArrayList arrayList2) {
        tta ttaVar;
        this.a = oj3Var;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            et5 et5Var = (et5) obj;
            char c = et5Var.c();
            List list = (List) hashMap.get(Character.valueOf(c));
            if (list == null) {
                list = new ArrayList(1);
                hashMap.put(Character.valueOf(c), list);
            }
            list.add(et5Var);
        }
        this.c = hashMap;
        HashMap hashMap2 = new HashMap();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            jg3 jg3Var = (jg3) obj2;
            char e = jg3Var.e();
            char b = jg3Var.b();
            if (e == b) {
                jg3 jg3Var2 = (jg3) hashMap2.get(Character.valueOf(e));
                if (jg3Var2 != null && jg3Var2.e() == jg3Var2.b()) {
                    if (jg3Var2 instanceof tta) {
                        ttaVar = (tta) jg3Var2;
                    } else {
                        tta ttaVar2 = new tta(e);
                        ttaVar2.f(jg3Var2);
                        ttaVar = ttaVar2;
                    }
                    ttaVar.f(jg3Var);
                    hashMap2.put(Character.valueOf(e), ttaVar);
                } else {
                    b(e, jg3Var, hashMap2);
                }
            } else {
                b(e, jg3Var, hashMap2);
                b(b, jg3Var, hashMap2);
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

    public static void b(char c, jg3 jg3Var, HashMap hashMap) {
        if (((jg3) hashMap.put(Character.valueOf(c), jg3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    @Override
    public final void a(String str, an6 an6Var) {
        pre preVar;
        String substring;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        vz1 vz1Var;
        this.f = str.trim();
        this.g = 0;
        this.h = null;
        this.i = null;
        this.e = an6Var;
        while (true) {
            char d = d();
            if (d == 0) {
                preVar = null;
            } else {
                List list = (List) this.c.get(Character.valueOf(d));
                if (list != null) {
                    int i = this.g;
                    Iterator it = list.iterator();
                    preVar = null;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        et5 et5Var = (et5) it.next();
                        et5Var.a = this;
                        et5Var.b = this.e;
                        et5Var.c = this.f;
                        et5Var.d = this.g;
                        an6 b = et5Var.b();
                        this.g = et5Var.d;
                        if (b != null) {
                            preVar = b;
                            break;
                        } else {
                            this.g = i;
                            preVar = b;
                        }
                    }
                } else {
                    jg3 jg3Var = (jg3) this.d.get(Character.valueOf(d));
                    int i2 = this.g;
                    if (jg3Var != null) {
                        int i3 = 0;
                        while (d() == d) {
                            i3++;
                            this.g++;
                        }
                        if (i3 < jg3Var.c()) {
                            this.g = i2;
                            vz1Var = null;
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
                                if (z && d == jg3Var.e()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z2 && d == jg3Var.b()) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                z5 = z3;
                            }
                            this.g = i2;
                            vz1Var = new vz1(i3, z5, z4);
                        }
                        if (vz1Var != null) {
                            int i4 = vz1Var.a;
                            int i5 = i2 + i4;
                            this.g = i5;
                            pre preVar2 = new pre(this.f.substring(i2, i5));
                            boolean z6 = vz1Var.c;
                            boolean z7 = vz1Var.b;
                            ig3 ig3Var = this.h;
                            ig3 ig3Var2 = new ig3(preVar2, d, z6, z7, ig3Var);
                            this.h = ig3Var2;
                            ig3Var2.g = i4;
                            ig3Var2.h = i4;
                            if (ig3Var != null) {
                                ig3Var.f = ig3Var2;
                            }
                            preVar = preVar2;
                        }
                        preVar = null;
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
                            preVar = new pre(this.f.substring(i2, i7));
                        }
                        preVar = null;
                    }
                }
                if (preVar == null) {
                    this.g++;
                    preVar = new pre(String.valueOf(d));
                }
            }
            if (preVar == null) {
                break;
            }
            an6Var.b(preVar);
        }
        e(null);
        an6 an6Var2 = (an6) an6Var.c;
        an6 an6Var3 = (an6) an6Var.d;
        if (an6Var2 == an6Var3) {
            return;
        }
        x0i.b(an6Var2, an6Var3);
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

    public final void e(ig3 ig3Var) {
        boolean z;
        an6 an6Var;
        HashMap hashMap = new HashMap();
        ig3 ig3Var2 = this.h;
        while (ig3Var2 != null) {
            ig3 ig3Var3 = ig3Var2.e;
            if (ig3Var3 == ig3Var) {
                break;
            }
            ig3Var2 = ig3Var3;
        }
        while (ig3Var2 != null) {
            pre preVar = ig3Var2.a;
            char c = ig3Var2.b;
            jg3 jg3Var = (jg3) this.d.get(Character.valueOf(c));
            if (ig3Var2.d && jg3Var != null) {
                char e = jg3Var.e();
                ig3 ig3Var4 = ig3Var2;
                int i = 0;
                boolean z2 = false;
                while (true) {
                    ig3Var4 = ig3Var4.e;
                    if (ig3Var4 == null || ig3Var4 == ig3Var || ig3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (ig3Var4.c && ig3Var4.b == e) {
                        i = jg3Var.d(ig3Var4, ig3Var2);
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
                        hashMap.put(Character.valueOf(c), ig3Var2.e);
                        if (!ig3Var2.c) {
                            f(ig3Var2);
                        }
                    }
                    ig3Var2 = ig3Var2.f;
                } else {
                    pre preVar2 = ig3Var4.a;
                    ig3Var4.g -= i;
                    ig3Var2.g -= i;
                    preVar2.g = os2.n(i, 0, preVar2.g);
                    preVar.g = os2.n(i, 0, preVar.g);
                    ig3 ig3Var5 = ig3Var2.e;
                    while (ig3Var5 != null && ig3Var5 != ig3Var4) {
                        ig3 ig3Var6 = ig3Var5.e;
                        f(ig3Var5);
                        ig3Var5 = ig3Var6;
                    }
                    if (preVar2 != preVar && (an6Var = (an6) preVar2.f) != preVar) {
                        x0i.b(an6Var, (an6) preVar.e);
                    }
                    jg3Var.a(preVar2, preVar, i);
                    if (ig3Var4.g == 0) {
                        ig3Var4.a.g();
                        f(ig3Var4);
                    }
                    if (ig3Var2.g == 0) {
                        ig3 ig3Var7 = ig3Var2.f;
                        preVar.g();
                        f(ig3Var2);
                        ig3Var2 = ig3Var7;
                    }
                }
            } else {
                ig3Var2 = ig3Var2.f;
            }
        }
        while (true) {
            ig3 ig3Var8 = this.h;
            if (ig3Var8 != null && ig3Var8 != ig3Var) {
                f(ig3Var8);
            } else {
                return;
            }
        }
    }

    public final void f(ig3 ig3Var) {
        ig3 ig3Var2 = ig3Var.e;
        if (ig3Var2 != null) {
            ig3Var2.f = ig3Var.f;
        }
        ig3 ig3Var3 = ig3Var.f;
        if (ig3Var3 == null) {
            this.h = ig3Var2;
        } else {
            ig3Var3.e = ig3Var2;
        }
    }
}
