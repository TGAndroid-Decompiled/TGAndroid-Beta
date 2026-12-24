package defpackage;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class dt6 implements pw5 {
    public static final Pattern j = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern k = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern l = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern m = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern n = Pattern.compile("\\s+");
    public final xq4 a;
    public final BitSet b;
    public final HashMap c;
    public final HashMap d;
    public jq6 e;
    public String f;
    public int g;
    public gh3 h;
    public g01 i;

    public dt6(xq4 xq4Var, ArrayList arrayList, ArrayList arrayList2) {
        e2b e2bVar;
        this.a = xq4Var;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            sw5 sw5Var = (sw5) obj;
            char c = sw5Var.c();
            List list = (List) hashMap.get(Character.valueOf(c));
            if (list == null) {
                list = new ArrayList(1);
                hashMap.put(Character.valueOf(c), list);
            }
            list.add(sw5Var);
        }
        this.c = hashMap;
        HashMap hashMap2 = new HashMap();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            hh3 hh3Var = (hh3) obj2;
            char e = hh3Var.e();
            char b = hh3Var.b();
            if (e == b) {
                hh3 hh3Var2 = (hh3) hashMap2.get(Character.valueOf(e));
                if (hh3Var2 != null && hh3Var2.e() == hh3Var2.b()) {
                    if (hh3Var2 instanceof e2b) {
                        e2bVar = (e2b) hh3Var2;
                    } else {
                        e2b e2bVar2 = new e2b(e);
                        e2bVar2.f(hh3Var2);
                        e2bVar = e2bVar2;
                    }
                    e2bVar.f(hh3Var);
                    hashMap2.put(Character.valueOf(e), e2bVar);
                } else {
                    b(e, hh3Var, hashMap2);
                }
            } else {
                b(e, hh3Var, hashMap2);
                b(b, hh3Var, hashMap2);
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

    public static void b(char c, hh3 hh3Var, HashMap hashMap) {
        if (((hh3) hashMap.put(Character.valueOf(c), hh3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    @Override
    public final void a(String str, jq6 jq6Var) {
        exb exbVar;
        String substring;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        u02 u02Var;
        this.f = str.trim();
        this.g = 0;
        this.h = null;
        this.i = null;
        this.e = jq6Var;
        while (true) {
            char d = d();
            if (d == 0) {
                exbVar = null;
            } else {
                List list = (List) this.c.get(Character.valueOf(d));
                if (list != null) {
                    int i = this.g;
                    Iterator it = list.iterator();
                    exbVar = null;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        sw5 sw5Var = (sw5) it.next();
                        sw5Var.a = this;
                        sw5Var.b = this.e;
                        sw5Var.c = this.f;
                        sw5Var.d = this.g;
                        jq6 b = sw5Var.b();
                        this.g = sw5Var.d;
                        if (b != null) {
                            exbVar = b;
                            break;
                        } else {
                            this.g = i;
                            exbVar = b;
                        }
                    }
                } else {
                    hh3 hh3Var = (hh3) this.d.get(Character.valueOf(d));
                    int i2 = this.g;
                    if (hh3Var != null) {
                        int i3 = 0;
                        while (d() == d) {
                            i3++;
                            this.g++;
                        }
                        if (i3 < hh3Var.c()) {
                            this.g = i2;
                            u02Var = null;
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
                                if (z && d == hh3Var.e()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z2 && d == hh3Var.b()) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                z5 = z3;
                            }
                            this.g = i2;
                            u02Var = new u02(i3, z5, z4);
                        }
                        if (u02Var != null) {
                            int i4 = u02Var.a;
                            int i5 = i2 + i4;
                            this.g = i5;
                            exb exbVar2 = new exb(this.f.substring(i2, i5));
                            boolean z6 = u02Var.c;
                            boolean z7 = u02Var.b;
                            gh3 gh3Var = this.h;
                            gh3 gh3Var2 = new gh3(exbVar2, d, z6, z7, gh3Var);
                            this.h = gh3Var2;
                            gh3Var2.g = i4;
                            gh3Var2.h = i4;
                            if (gh3Var != null) {
                                gh3Var.f = gh3Var2;
                            }
                            exbVar = exbVar2;
                        }
                        exbVar = null;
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
                            exbVar = new exb(this.f.substring(i2, i7));
                        }
                        exbVar = null;
                    }
                }
                if (exbVar == null) {
                    this.g++;
                    exbVar = new exb(String.valueOf(d));
                }
            }
            if (exbVar == null) {
                break;
            }
            jq6Var.b(exbVar);
        }
        e(null);
        jq6 jq6Var2 = (jq6) jq6Var.c;
        jq6 jq6Var3 = (jq6) jq6Var.d;
        if (jq6Var2 == jq6Var3) {
            return;
        }
        i4f.b(jq6Var2, jq6Var3);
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

    public final void e(gh3 gh3Var) {
        boolean z;
        jq6 jq6Var;
        HashMap hashMap = new HashMap();
        gh3 gh3Var2 = this.h;
        while (gh3Var2 != null) {
            gh3 gh3Var3 = gh3Var2.e;
            if (gh3Var3 == gh3Var) {
                break;
            }
            gh3Var2 = gh3Var3;
        }
        while (gh3Var2 != null) {
            exb exbVar = gh3Var2.a;
            char c = gh3Var2.b;
            hh3 hh3Var = (hh3) this.d.get(Character.valueOf(c));
            if (gh3Var2.d && hh3Var != null) {
                char e = hh3Var.e();
                gh3 gh3Var4 = gh3Var2;
                int i = 0;
                boolean z2 = false;
                while (true) {
                    gh3Var4 = gh3Var4.e;
                    if (gh3Var4 == null || gh3Var4 == gh3Var || gh3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (gh3Var4.c && gh3Var4.b == e) {
                        i = hh3Var.d(gh3Var4, gh3Var2);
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
                        hashMap.put(Character.valueOf(c), gh3Var2.e);
                        if (!gh3Var2.c) {
                            f(gh3Var2);
                        }
                    }
                    gh3Var2 = gh3Var2.f;
                } else {
                    exb exbVar2 = gh3Var4.a;
                    gh3Var4.g -= i;
                    gh3Var2.g -= i;
                    exbVar2.g = xu2.l(i, 0, exbVar2.g);
                    exbVar.g = xu2.l(i, 0, exbVar.g);
                    gh3 gh3Var5 = gh3Var2.e;
                    while (gh3Var5 != null && gh3Var5 != gh3Var4) {
                        gh3 gh3Var6 = gh3Var5.e;
                        f(gh3Var5);
                        gh3Var5 = gh3Var6;
                    }
                    if (exbVar2 != exbVar && (jq6Var = (jq6) exbVar2.f) != exbVar) {
                        i4f.b(jq6Var, (jq6) exbVar.e);
                    }
                    hh3Var.a(exbVar2, exbVar, i);
                    if (gh3Var4.g == 0) {
                        gh3Var4.a.g();
                        f(gh3Var4);
                    }
                    if (gh3Var2.g == 0) {
                        gh3 gh3Var7 = gh3Var2.f;
                        exbVar.g();
                        f(gh3Var2);
                        gh3Var2 = gh3Var7;
                    }
                }
            } else {
                gh3Var2 = gh3Var2.f;
            }
        }
        while (true) {
            gh3 gh3Var8 = this.h;
            if (gh3Var8 != null && gh3Var8 != gh3Var) {
                f(gh3Var8);
            } else {
                return;
            }
        }
    }

    public final void f(gh3 gh3Var) {
        gh3 gh3Var2 = gh3Var.e;
        if (gh3Var2 != null) {
            gh3Var2.f = gh3Var.f;
        }
        gh3 gh3Var3 = gh3Var.f;
        if (gh3Var3 == null) {
            this.h = gh3Var2;
        } else {
            gh3Var3.e = gh3Var2;
        }
    }
}
