package defpackage;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class fz6 implements h26 {
    public static final Pattern j = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern k = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern l = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern m = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern n = Pattern.compile("\\s+");
    public final aj4 a;
    public final BitSet b;
    public final HashMap c;
    public final HashMap d;
    public lw6 e;
    public String f;
    public int g;
    public dl3 h;
    public z11 i;

    public fz6(aj4 aj4Var, ArrayList arrayList, ArrayList arrayList2) {
        z9b z9bVar;
        this.a = aj4Var;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            k26 k26Var = (k26) obj;
            char c = k26Var.c();
            List list = (List) hashMap.get(Character.valueOf(c));
            if (list == null) {
                list = new ArrayList(1);
                hashMap.put(Character.valueOf(c), list);
            }
            list.add(k26Var);
        }
        this.c = hashMap;
        HashMap hashMap2 = new HashMap();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            el3 el3Var = (el3) obj2;
            char e = el3Var.e();
            char b = el3Var.b();
            if (e == b) {
                el3 el3Var2 = (el3) hashMap2.get(Character.valueOf(e));
                if (el3Var2 != null && el3Var2.e() == el3Var2.b()) {
                    if (el3Var2 instanceof z9b) {
                        z9bVar = (z9b) el3Var2;
                    } else {
                        z9b z9bVar2 = new z9b(e);
                        z9bVar2.f(el3Var2);
                        z9bVar = z9bVar2;
                    }
                    z9bVar.f(el3Var);
                    hashMap2.put(Character.valueOf(e), z9bVar);
                } else {
                    b(e, el3Var, hashMap2);
                }
            } else {
                b(e, el3Var, hashMap2);
                b(b, el3Var, hashMap2);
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

    public static void b(char c, el3 el3Var, HashMap hashMap) {
        if (((el3) hashMap.put(Character.valueOf(c), el3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    @Override
    public final void a(String str, lw6 lw6Var) {
        a5c a5cVar;
        String substring;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        a32 a32Var;
        this.f = str.trim();
        this.g = 0;
        this.h = null;
        this.i = null;
        this.e = lw6Var;
        while (true) {
            char d = d();
            if (d == 0) {
                a5cVar = null;
            } else {
                List list = (List) this.c.get(Character.valueOf(d));
                if (list != null) {
                    int i = this.g;
                    Iterator it = list.iterator();
                    a5cVar = null;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        k26 k26Var = (k26) it.next();
                        k26Var.a = this;
                        k26Var.b = this.e;
                        k26Var.c = this.f;
                        k26Var.d = this.g;
                        lw6 b = k26Var.b();
                        this.g = k26Var.d;
                        if (b != null) {
                            a5cVar = b;
                            break;
                        } else {
                            this.g = i;
                            a5cVar = b;
                        }
                    }
                } else {
                    el3 el3Var = (el3) this.d.get(Character.valueOf(d));
                    int i2 = this.g;
                    if (el3Var != null) {
                        int i3 = 0;
                        while (d() == d) {
                            i3++;
                            this.g++;
                        }
                        if (i3 < el3Var.c()) {
                            this.g = i2;
                            a32Var = null;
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
                                if (z && d == el3Var.e()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z2 && d == el3Var.b()) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                z5 = z3;
                            }
                            this.g = i2;
                            a32Var = new a32(i3, z5, z4);
                        }
                        if (a32Var != null) {
                            int i4 = a32Var.a;
                            int i5 = i2 + i4;
                            this.g = i5;
                            a5c a5cVar2 = new a5c(this.f.substring(i2, i5));
                            boolean z6 = a32Var.c;
                            boolean z7 = a32Var.b;
                            dl3 dl3Var = this.h;
                            dl3 dl3Var2 = new dl3(a5cVar2, d, z6, z7, dl3Var);
                            this.h = dl3Var2;
                            dl3Var2.g = i4;
                            dl3Var2.h = i4;
                            if (dl3Var != null) {
                                dl3Var.f = dl3Var2;
                            }
                            a5cVar = a5cVar2;
                        }
                        a5cVar = null;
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
                            a5cVar = new a5c(this.f.substring(i2, i7));
                        }
                        a5cVar = null;
                    }
                }
                if (a5cVar == null) {
                    this.g++;
                    a5cVar = new a5c(String.valueOf(d));
                }
            }
            if (a5cVar == null) {
                break;
            }
            lw6Var.b(a5cVar);
        }
        e(null);
        lw6 lw6Var2 = (lw6) lw6Var.c;
        lw6 lw6Var3 = (lw6) lw6Var.d;
        if (lw6Var2 == lw6Var3) {
            return;
        }
        def.b(lw6Var2, lw6Var3);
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

    public final void e(dl3 dl3Var) {
        boolean z;
        lw6 lw6Var;
        HashMap hashMap = new HashMap();
        dl3 dl3Var2 = this.h;
        while (dl3Var2 != null) {
            dl3 dl3Var3 = dl3Var2.e;
            if (dl3Var3 == dl3Var) {
                break;
            }
            dl3Var2 = dl3Var3;
        }
        while (dl3Var2 != null) {
            a5c a5cVar = dl3Var2.a;
            char c = dl3Var2.b;
            el3 el3Var = (el3) this.d.get(Character.valueOf(c));
            if (dl3Var2.d && el3Var != null) {
                char e = el3Var.e();
                dl3 dl3Var4 = dl3Var2;
                int i = 0;
                boolean z2 = false;
                while (true) {
                    dl3Var4 = dl3Var4.e;
                    if (dl3Var4 == null || dl3Var4 == dl3Var || dl3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (dl3Var4.c && dl3Var4.b == e) {
                        i = el3Var.d(dl3Var4, dl3Var2);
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
                        hashMap.put(Character.valueOf(c), dl3Var2.e);
                        if (!dl3Var2.c) {
                            f(dl3Var2);
                        }
                    }
                    dl3Var2 = dl3Var2.f;
                } else {
                    a5c a5cVar2 = dl3Var4.a;
                    dl3Var4.g -= i;
                    dl3Var2.g -= i;
                    a5cVar2.g = ax2.n(i, 0, a5cVar2.g);
                    a5cVar.g = ax2.n(i, 0, a5cVar.g);
                    dl3 dl3Var5 = dl3Var2.e;
                    while (dl3Var5 != null && dl3Var5 != dl3Var4) {
                        dl3 dl3Var6 = dl3Var5.e;
                        f(dl3Var5);
                        dl3Var5 = dl3Var6;
                    }
                    if (a5cVar2 != a5cVar && (lw6Var = (lw6) a5cVar2.f) != a5cVar) {
                        def.b(lw6Var, (lw6) a5cVar.e);
                    }
                    el3Var.a(a5cVar2, a5cVar, i);
                    if (dl3Var4.g == 0) {
                        dl3Var4.a.g();
                        f(dl3Var4);
                    }
                    if (dl3Var2.g == 0) {
                        dl3 dl3Var7 = dl3Var2.f;
                        a5cVar.g();
                        f(dl3Var2);
                        dl3Var2 = dl3Var7;
                    }
                }
            } else {
                dl3Var2 = dl3Var2.f;
            }
        }
        while (true) {
            dl3 dl3Var8 = this.h;
            if (dl3Var8 != null && dl3Var8 != dl3Var) {
                f(dl3Var8);
            } else {
                return;
            }
        }
    }

    public final void f(dl3 dl3Var) {
        dl3 dl3Var2 = dl3Var.e;
        if (dl3Var2 != null) {
            dl3Var2.f = dl3Var.f;
        }
        dl3 dl3Var3 = dl3Var.f;
        if (dl3Var3 == null) {
            this.h = dl3Var2;
        } else {
            dl3Var3.e = dl3Var2;
        }
    }
}
