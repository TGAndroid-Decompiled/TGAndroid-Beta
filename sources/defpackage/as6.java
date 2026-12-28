package defpackage;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class as6 implements jw5 {
    public static final Pattern j = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern k = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern l = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern m = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern n = Pattern.compile("\\s+");
    public final dy3 a;
    public final BitSet b;
    public final HashMap c;
    public final HashMap d;
    public wp6 e;
    public String f;
    public int g;
    public zh3 h;
    public r01 i;

    public as6(dy3 dy3Var, ArrayList arrayList, ArrayList arrayList2) {
        qya qyaVar;
        this.a = dy3Var;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            mw5 mw5Var = (mw5) obj;
            char c = mw5Var.c();
            List list = (List) hashMap.get(Character.valueOf(c));
            if (list == null) {
                list = new ArrayList(1);
                hashMap.put(Character.valueOf(c), list);
            }
            list.add(mw5Var);
        }
        this.c = hashMap;
        HashMap hashMap2 = new HashMap();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            ai3 ai3Var = (ai3) obj2;
            char e = ai3Var.e();
            char b = ai3Var.b();
            if (e == b) {
                ai3 ai3Var2 = (ai3) hashMap2.get(Character.valueOf(e));
                if (ai3Var2 != null && ai3Var2.e() == ai3Var2.b()) {
                    if (ai3Var2 instanceof qya) {
                        qyaVar = (qya) ai3Var2;
                    } else {
                        qya qyaVar2 = new qya(e);
                        qyaVar2.f(ai3Var2);
                        qyaVar = qyaVar2;
                    }
                    qyaVar.f(ai3Var);
                    hashMap2.put(Character.valueOf(e), qyaVar);
                } else {
                    b(e, ai3Var, hashMap2);
                }
            } else {
                b(e, ai3Var, hashMap2);
                b(b, ai3Var, hashMap2);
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

    public static void b(char c, ai3 ai3Var, HashMap hashMap) {
        if (((ai3) hashMap.put(Character.valueOf(c), ai3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    @Override
    public final void a(String str, wp6 wp6Var) {
        rfe rfeVar;
        String substring;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        y02 y02Var;
        this.f = str.trim();
        this.g = 0;
        this.h = null;
        this.i = null;
        this.e = wp6Var;
        while (true) {
            char d = d();
            if (d == 0) {
                rfeVar = null;
            } else {
                List list = (List) this.c.get(Character.valueOf(d));
                if (list != null) {
                    int i = this.g;
                    Iterator it = list.iterator();
                    rfeVar = null;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        mw5 mw5Var = (mw5) it.next();
                        mw5Var.a = this;
                        mw5Var.b = this.e;
                        mw5Var.c = this.f;
                        mw5Var.d = this.g;
                        wp6 b = mw5Var.b();
                        this.g = mw5Var.d;
                        if (b != null) {
                            rfeVar = b;
                            break;
                        } else {
                            this.g = i;
                            rfeVar = b;
                        }
                    }
                } else {
                    ai3 ai3Var = (ai3) this.d.get(Character.valueOf(d));
                    int i2 = this.g;
                    if (ai3Var != null) {
                        int i3 = 0;
                        while (d() == d) {
                            i3++;
                            this.g++;
                        }
                        if (i3 < ai3Var.c()) {
                            this.g = i2;
                            y02Var = null;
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
                                if (z && d == ai3Var.e()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z2 && d == ai3Var.b()) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                z5 = z3;
                            }
                            this.g = i2;
                            y02Var = new y02(i3, z5, z4);
                        }
                        if (y02Var != null) {
                            int i4 = y02Var.a;
                            int i5 = i2 + i4;
                            this.g = i5;
                            rfe rfeVar2 = new rfe(this.f.substring(i2, i5));
                            boolean z6 = y02Var.c;
                            boolean z7 = y02Var.b;
                            zh3 zh3Var = this.h;
                            zh3 zh3Var2 = new zh3(rfeVar2, d, z6, z7, zh3Var);
                            this.h = zh3Var2;
                            zh3Var2.g = i4;
                            zh3Var2.h = i4;
                            if (zh3Var != null) {
                                zh3Var.f = zh3Var2;
                            }
                            rfeVar = rfeVar2;
                        }
                        rfeVar = null;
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
                            rfeVar = new rfe(this.f.substring(i2, i7));
                        }
                        rfeVar = null;
                    }
                }
                if (rfeVar == null) {
                    this.g++;
                    rfeVar = new rfe(String.valueOf(d));
                }
            }
            if (rfeVar == null) {
                break;
            }
            wp6Var.b(rfeVar);
        }
        e(null);
        wp6 wp6Var2 = (wp6) wp6Var.c;
        wp6 wp6Var3 = (wp6) wp6Var.d;
        if (wp6Var2 == wp6Var3) {
            return;
        }
        hoh.b(wp6Var2, wp6Var3);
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

    public final void e(zh3 zh3Var) {
        boolean z;
        wp6 wp6Var;
        HashMap hashMap = new HashMap();
        zh3 zh3Var2 = this.h;
        while (zh3Var2 != null) {
            zh3 zh3Var3 = zh3Var2.e;
            if (zh3Var3 == zh3Var) {
                break;
            }
            zh3Var2 = zh3Var3;
        }
        while (zh3Var2 != null) {
            rfe rfeVar = zh3Var2.a;
            char c = zh3Var2.b;
            ai3 ai3Var = (ai3) this.d.get(Character.valueOf(c));
            if (zh3Var2.d && ai3Var != null) {
                char e = ai3Var.e();
                zh3 zh3Var4 = zh3Var2;
                int i = 0;
                boolean z2 = false;
                while (true) {
                    zh3Var4 = zh3Var4.e;
                    if (zh3Var4 == null || zh3Var4 == zh3Var || zh3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (zh3Var4.c && zh3Var4.b == e) {
                        i = ai3Var.d(zh3Var4, zh3Var2);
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
                        hashMap.put(Character.valueOf(c), zh3Var2.e);
                        if (!zh3Var2.c) {
                            f(zh3Var2);
                        }
                    }
                    zh3Var2 = zh3Var2.f;
                } else {
                    rfe rfeVar2 = zh3Var4.a;
                    zh3Var4.g -= i;
                    zh3Var2.g -= i;
                    rfeVar2.g = du2.n(i, 0, rfeVar2.g);
                    rfeVar.g = du2.n(i, 0, rfeVar.g);
                    zh3 zh3Var5 = zh3Var2.e;
                    while (zh3Var5 != null && zh3Var5 != zh3Var4) {
                        zh3 zh3Var6 = zh3Var5.e;
                        f(zh3Var5);
                        zh3Var5 = zh3Var6;
                    }
                    if (rfeVar2 != rfeVar && (wp6Var = (wp6) rfeVar2.f) != rfeVar) {
                        hoh.b(wp6Var, (wp6) rfeVar.e);
                    }
                    ai3Var.a(rfeVar2, rfeVar, i);
                    if (zh3Var4.g == 0) {
                        zh3Var4.a.g();
                        f(zh3Var4);
                    }
                    if (zh3Var2.g == 0) {
                        zh3 zh3Var7 = zh3Var2.f;
                        rfeVar.g();
                        f(zh3Var2);
                        zh3Var2 = zh3Var7;
                    }
                }
            } else {
                zh3Var2 = zh3Var2.f;
            }
        }
        while (true) {
            zh3 zh3Var8 = this.h;
            if (zh3Var8 != null && zh3Var8 != zh3Var) {
                f(zh3Var8);
            } else {
                return;
            }
        }
    }

    public final void f(zh3 zh3Var) {
        zh3 zh3Var2 = zh3Var.e;
        if (zh3Var2 != null) {
            zh3Var2.f = zh3Var.f;
        }
        zh3 zh3Var3 = zh3Var.f;
        if (zh3Var3 == null) {
            this.h = zh3Var2;
        } else {
            zh3Var3.e = zh3Var2;
        }
    }
}
