package defpackage;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class lo6 implements ss5 {
    public static final Pattern j = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern k = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern l = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern m = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern n = Pattern.compile("\\s+");
    public final zo4 a;
    public final BitSet b;
    public final HashMap c;
    public final HashMap d;
    public em6 e;
    public String f;
    public int g;
    public uf3 h;
    public mz0 i;

    public lo6(zo4 zo4Var, ArrayList arrayList, ArrayList arrayList2) {
        jva jvaVar;
        this.a = zo4Var;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            vs5 vs5Var = (vs5) obj;
            char c = vs5Var.c();
            List list = (List) hashMap.get(Character.valueOf(c));
            if (list == null) {
                list = new ArrayList(1);
                hashMap.put(Character.valueOf(c), list);
            }
            list.add(vs5Var);
        }
        this.c = hashMap;
        HashMap hashMap2 = new HashMap();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            vf3 vf3Var = (vf3) obj2;
            char e = vf3Var.e();
            char b = vf3Var.b();
            if (e == b) {
                vf3 vf3Var2 = (vf3) hashMap2.get(Character.valueOf(e));
                if (vf3Var2 != null && vf3Var2.e() == vf3Var2.b()) {
                    if (vf3Var2 instanceof jva) {
                        jvaVar = (jva) vf3Var2;
                    } else {
                        jva jvaVar2 = new jva(e);
                        jvaVar2.f(vf3Var2);
                        jvaVar = jvaVar2;
                    }
                    jvaVar.f(vf3Var);
                    hashMap2.put(Character.valueOf(e), jvaVar);
                } else {
                    b(e, vf3Var, hashMap2);
                }
            } else {
                b(e, vf3Var, hashMap2);
                b(b, vf3Var, hashMap2);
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

    public static void b(char c, vf3 vf3Var, HashMap hashMap) {
        if (((vf3) hashMap.put(Character.valueOf(c), vf3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    @Override
    public final void a(String str, em6 em6Var) {
        qpb qpbVar;
        String substring;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        i02 i02Var;
        this.f = str.trim();
        this.g = 0;
        this.h = null;
        this.i = null;
        this.e = em6Var;
        while (true) {
            char d = d();
            if (d == 0) {
                qpbVar = null;
            } else {
                List list = (List) this.c.get(Character.valueOf(d));
                if (list != null) {
                    int i = this.g;
                    Iterator it = list.iterator();
                    qpbVar = null;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        vs5 vs5Var = (vs5) it.next();
                        vs5Var.a = this;
                        vs5Var.b = this.e;
                        vs5Var.c = this.f;
                        vs5Var.d = this.g;
                        em6 b = vs5Var.b();
                        this.g = vs5Var.d;
                        if (b != null) {
                            qpbVar = b;
                            break;
                        } else {
                            this.g = i;
                            qpbVar = b;
                        }
                    }
                } else {
                    vf3 vf3Var = (vf3) this.d.get(Character.valueOf(d));
                    int i2 = this.g;
                    if (vf3Var != null) {
                        int i3 = 0;
                        while (d() == d) {
                            i3++;
                            this.g++;
                        }
                        if (i3 < vf3Var.c()) {
                            this.g = i2;
                            i02Var = null;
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
                                if (z && d == vf3Var.e()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z2 && d == vf3Var.b()) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                z5 = z3;
                            }
                            this.g = i2;
                            i02Var = new i02(i3, z5, z4);
                        }
                        if (i02Var != null) {
                            int i4 = i02Var.a;
                            int i5 = i2 + i4;
                            this.g = i5;
                            qpb qpbVar2 = new qpb(this.f.substring(i2, i5));
                            boolean z6 = i02Var.c;
                            boolean z7 = i02Var.b;
                            uf3 uf3Var = this.h;
                            uf3 uf3Var2 = new uf3(qpbVar2, d, z6, z7, uf3Var);
                            this.h = uf3Var2;
                            uf3Var2.g = i4;
                            uf3Var2.h = i4;
                            if (uf3Var != null) {
                                uf3Var.f = uf3Var2;
                            }
                            qpbVar = qpbVar2;
                        }
                        qpbVar = null;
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
                            qpbVar = new qpb(this.f.substring(i2, i7));
                        }
                        qpbVar = null;
                    }
                }
                if (qpbVar == null) {
                    this.g++;
                    qpbVar = new qpb(String.valueOf(d));
                }
            }
            if (qpbVar == null) {
                break;
            }
            em6Var.b(qpbVar);
        }
        e(null);
        em6 em6Var2 = (em6) em6Var.c;
        em6 em6Var3 = (em6) em6Var.d;
        if (em6Var2 == em6Var3) {
            return;
        }
        mve.b(em6Var2, em6Var3);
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

    public final void e(uf3 uf3Var) {
        boolean z;
        em6 em6Var;
        HashMap hashMap = new HashMap();
        uf3 uf3Var2 = this.h;
        while (uf3Var2 != null) {
            uf3 uf3Var3 = uf3Var2.e;
            if (uf3Var3 == uf3Var) {
                break;
            }
            uf3Var2 = uf3Var3;
        }
        while (uf3Var2 != null) {
            qpb qpbVar = uf3Var2.a;
            char c = uf3Var2.b;
            vf3 vf3Var = (vf3) this.d.get(Character.valueOf(c));
            if (uf3Var2.d && vf3Var != null) {
                char e = vf3Var.e();
                uf3 uf3Var4 = uf3Var2;
                int i = 0;
                boolean z2 = false;
                while (true) {
                    uf3Var4 = uf3Var4.e;
                    if (uf3Var4 == null || uf3Var4 == uf3Var || uf3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (uf3Var4.c && uf3Var4.b == e) {
                        i = vf3Var.d(uf3Var4, uf3Var2);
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
                        hashMap.put(Character.valueOf(c), uf3Var2.e);
                        if (!uf3Var2.c) {
                            f(uf3Var2);
                        }
                    }
                    uf3Var2 = uf3Var2.f;
                } else {
                    qpb qpbVar2 = uf3Var4.a;
                    uf3Var4.g -= i;
                    uf3Var2.g -= i;
                    qpbVar2.g = et2.m(i, 0, qpbVar2.g);
                    qpbVar.g = et2.m(i, 0, qpbVar.g);
                    uf3 uf3Var5 = uf3Var2.e;
                    while (uf3Var5 != null && uf3Var5 != uf3Var4) {
                        uf3 uf3Var6 = uf3Var5.e;
                        f(uf3Var5);
                        uf3Var5 = uf3Var6;
                    }
                    if (qpbVar2 != qpbVar && (em6Var = (em6) qpbVar2.f) != qpbVar) {
                        mve.b(em6Var, (em6) qpbVar.e);
                    }
                    vf3Var.a(qpbVar2, qpbVar, i);
                    if (uf3Var4.g == 0) {
                        uf3Var4.a.g();
                        f(uf3Var4);
                    }
                    if (uf3Var2.g == 0) {
                        uf3 uf3Var7 = uf3Var2.f;
                        qpbVar.g();
                        f(uf3Var2);
                        uf3Var2 = uf3Var7;
                    }
                }
            } else {
                uf3Var2 = uf3Var2.f;
            }
        }
        while (true) {
            uf3 uf3Var8 = this.h;
            if (uf3Var8 != null && uf3Var8 != uf3Var) {
                f(uf3Var8);
            } else {
                return;
            }
        }
    }

    public final void f(uf3 uf3Var) {
        uf3 uf3Var2 = uf3Var.e;
        if (uf3Var2 != null) {
            uf3Var2.f = uf3Var.f;
        }
        uf3 uf3Var3 = uf3Var.f;
        if (uf3Var3 == null) {
            this.h = uf3Var2;
        } else {
            uf3Var3.e = uf3Var2;
        }
    }
}
