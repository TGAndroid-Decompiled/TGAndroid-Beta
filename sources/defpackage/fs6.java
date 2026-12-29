package defpackage;

import android.util.LruCache;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.View;
import j$.util.Objects;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.telegram.messenger.support.LongSparseLongArray;
public final class fs6 implements k55, j8a {
    public static final fs6[] h = new fs6[4];
    public static final fs6[] n = new fs6[4];
    public final byte a;
    public int b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public fs6(int i, js6 js6Var) {
        long[] jArr;
        this.a = (byte) 0;
        this.e = new HashMap();
        this.f = new LruCache(48);
        this.b = i;
        this.c = js6Var;
        ds6 c = js6Var.c(js6Var.j().index, new b96(js6Var, (byte) 6));
        byte[] g = c.g((int) c.c, 0L);
        if (g.length >= 16 && "MAPINDEX".equals(new String(g, 0, 8, StandardCharsets.US_ASCII))) {
            int t = t(8, g);
            int t2 = t(12, g);
            if (t == 1 && t2 >= 0 && (t2 << 3) + 16 <= g.length) {
                this.d = new long[t2];
                int i2 = 0;
                while (true) {
                    jArr = (long[]) this.d;
                    if (i2 >= t2) {
                        break;
                    }
                    int i3 = i2 << 3;
                    jArr[i2] = (t(i3 + 16, g) & 4294967295L) | (t(i3 + 20, g) << 32);
                    i2++;
                }
                Arrays.sort(jArr);
                ds6 c2 = js6Var.c(js6Var.j().style, new b96(js6Var, (byte) 6));
                ZipInputStream zipInputStream = new ZipInputStream(new ByteArrayInputStream(c2.g((int) c2.c, 0L)));
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        ZipEntry nextEntry = zipInputStream.getNextEntry();
                        if (nextEntry != null) {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            while (true) {
                                int read = zipInputStream.read(bArr);
                                if (read > 0) {
                                    byteArrayOutputStream.write(bArr, 0, read);
                                }
                            }
                            ((HashMap) this.e).put(nextEntry.getName(), byteArrayOutputStream.toString("UTF-8"));
                        } else {
                            zipInputStream.close();
                            return;
                        }
                    }
                } catch (Throwable th) {
                    try {
                        zipInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } else {
                ej6.n(h50.h(t, t2, "unsupported map index ", "/"));
                throw null;
            }
        } else {
            ej6.n("bad map index");
            throw null;
        }
    }

    public static void b(float f, float f2, float f3, float f4, int i, float[] fArr) {
        int i2 = i << 3;
        fArr[i2] = f;
        fArr[i2 + 1] = f2;
        fArr[i2 + 2] = f3;
        fArr[i2 + 3] = f2;
        fArr[i2 + 4] = f3;
        fArr[i2 + 5] = f4;
        fArr[i2 + 6] = f;
        fArr[i2 + 7] = f4;
    }

    public static void n(fs6 fs6Var, String str, int i, int i2) {
        String str2;
        if ((i2 & 2) != 0) {
            i = fs6Var.b;
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        } else {
            str2 = "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'";
        }
        fs6Var.m(i, str, str2);
        throw null;
    }

    public static int t(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public static fs6 u(int i) {
        js6 d = js6.d(i);
        int h2 = d.h();
        fs6[] fs6VarArr = h;
        synchronized (fs6VarArr) {
            fs6 fs6Var = fs6VarArr[i];
            if (fs6Var != null && fs6Var.b == h2) {
                return fs6Var;
            }
            fs6 fs6Var2 = new fs6(h2, d);
            synchronized (fs6VarArr) {
                fs6VarArr[i] = fs6Var2;
            }
            return fs6Var2;
        }
    }

    public final boolean A() {
        int z = z();
        String str = (String) this.f;
        if (z >= str.length() || z == -1 || str.charAt(z) != ',') {
            return false;
        }
        this.b++;
        return true;
    }

    public final void B(char c) {
        int i = this.b;
        if (i > 0 && c == '\"') {
            try {
                this.b = i - 1;
                String l = l();
                this.b = i;
                if (vy5.a(l, "null")) {
                    m(this.b - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.b = i;
                throw th;
            }
        }
        o(nrg.a(c), true);
        throw null;
    }

    @Override
    public final synchronized void C() {
        ype ypeVar = (ype) ((ArrayDeque) this.f).poll();
        if (ypeVar == null) {
            this.b++;
            return;
        }
        ((mef) this.e).f(new wf1(this, ypeVar, (byte) 4), true);
        ype ypeVar2 = (ype) ((ArrayDeque) this.f).peek();
        if (ypeVar2 != null && ypeVar2.b == Long.MIN_VALUE) {
            m55 m55Var = (m55) this.d;
            Objects.requireNonNull(m55Var);
            ((mef) this.e).f(new xf1(m55Var, (byte) 1), true);
            ((ArrayDeque) this.f).remove();
        }
    }

    public final void D(int i) {
        rge[] rgeVarArr;
        int[] iArr = (int[]) this.e;
        if (iArr[i] != 0) {
            return;
        }
        iArr[i] = 1;
        for (rge rgeVar : ((rge[][]) this.d)[i]) {
            D(rgeVar.a.b);
            int i2 = this.b;
            this.b = i2 - 1;
            ((rge[]) this.c)[i2] = rgeVar;
        }
        iArr[i] = 2;
    }

    @Override
    public final synchronized void F0() {
        this.b = 0;
        ((ArrayDeque) this.f).clear();
    }

    public final int a(int i, CharSequence charSequence) {
        int i2 = i + 4;
        if (i2 >= charSequence.length()) {
            this.b = i;
            if (i2 < charSequence.length()) {
                return a(this.b, charSequence);
            }
            n(this, "Unexpected EOF during unicode escape", 0, 6);
            throw null;
        }
        ((StringBuilder) this.e).append((char) (p(i + 3, charSequence) + (p(i, charSequence) << 12) + (p(i + 1, charSequence) << 8) + (p(i + 2, charSequence) << 4)));
        return i2;
    }

    public final boolean c() {
        int i = this.b;
        if (i == -1) {
            return false;
        }
        String str = (String) this.f;
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.b = i;
                if (charAt == ',' || charAt == ':' || charAt == ']' || charAt == '}') {
                    return false;
                }
                return true;
            }
            i++;
        }
        this.b = i;
        return false;
    }

    public final void d(ch9 ch9Var) {
        long j;
        h3d h3dVar;
        caf cafVar = (caf) this.f;
        LongSparseLongArray longSparseLongArray = (LongSparseLongArray) this.c;
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = (ArrayList) this.d;
        arrayList.clear();
        for (int i = 0; i < ch9Var.getChildCount(); i++) {
            View childAt = ch9Var.getChildAt(i);
            if (childAt instanceof yi3) {
                j = ((yi3) childAt).getDialogId();
            } else if (childAt instanceof q9f) {
                j = ((q9f) childAt).getDialogId();
            } else {
                j = 0;
            }
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i3 = this.b;
            if (i2 > 0) {
                k2d b2 = mk7.w1(i3).b2(Long.valueOf(j));
                if (b2 != null && !b2.bot && !b2.self && !b2.contact && (h3dVar = b2.status) != null && !(h3dVar instanceof i3d) && currentTimeMillis - longSparseLongArray.get(j, 0L) > 3600000) {
                    longSparseLongArray.put(j, currentTimeMillis);
                    arrayList.add(Long.valueOf(j));
                }
            } else {
                bxb O0 = mk7.w1(i3).O0(Long.valueOf(-j));
                if (qe2.T(O0) && !qe2.p0(O0) && currentTimeMillis - longSparseLongArray.get(j, 0L) > 3600000) {
                    longSparseLongArray.put(j, currentTimeMillis);
                    arrayList.add(Long.valueOf(j));
                }
            }
        }
        if (!arrayList.isEmpty()) {
            ((ArrayList) this.e).addAll(arrayList);
            nm.r(cafVar);
            nm.i3(cafVar, 300L);
        }
    }

    @Override
    public final void e(r88 r88Var) {
        bre breVar;
        int i;
        bre breVar2;
        SparseArray sparseArray;
        int i2;
        pf1 pf1Var;
        int i3;
        h5f t;
        int i4;
        int i5;
        bre breVar3;
        SparseArray sparseArray2 = (SparseArray) this.d;
        SparseIntArray sparseIntArray = (SparseIntArray) this.e;
        pf1 pf1Var2 = (pf1) this.c;
        e5f e5fVar = (e5f) this.f;
        SparseArray sparseArray3 = e5fVar.h;
        SparseBooleanArray sparseBooleanArray = e5fVar.i;
        ne neVar = e5fVar.f;
        List list = e5fVar.c;
        byte b = e5fVar.a;
        if (r88Var.A() == 2) {
            if (b != 1 && b != 2 && e5fVar.n != 1) {
                breVar = new bre(((bre) list.get(0)).d());
                list.add(breVar);
            } else {
                breVar = (bre) list.get(0);
            }
            if ((r88Var.A() & 128) != 0) {
                r88Var.O(1);
                int H = r88Var.H();
                r88Var.O(3);
                r88Var.k(0, 2, pf1Var2.b);
                pf1Var2.l(0);
                pf1Var2.n(3);
                e5fVar.t = pf1Var2.f(13);
                r88Var.k(0, 2, pf1Var2.b);
                pf1Var2.l(0);
                pf1Var2.n(4);
                r88Var.O(pf1Var2.f(12));
                if (b == 2 && e5fVar.r == null) {
                    h5f t2 = neVar.t(21, new a89(21, null, 0, null, lbf.b));
                    e5fVar.r = t2;
                    if (t2 != null) {
                        t2.f(breVar, e5fVar.m, new g5f(H, 21, 8192));
                    }
                }
                sparseArray2.clear();
                sparseIntArray.clear();
                int a = r88Var.a();
                while (a > 0) {
                    r88Var.k(0, 5, pf1Var2.b);
                    pf1Var2.l(0);
                    int f = pf1Var2.f(8);
                    pf1Var2.n(3);
                    int f2 = pf1Var2.f(13);
                    pf1Var2.n(4);
                    int f3 = pf1Var2.f(12);
                    int i6 = r88Var.b;
                    int i7 = i6 + f3;
                    int i8 = -1;
                    String str = null;
                    ArrayList arrayList = null;
                    int i9 = 0;
                    int i10 = a;
                    while (true) {
                        if (r88Var.b < i7) {
                            int A = r88Var.A();
                            pf1Var = pf1Var2;
                            int A2 = r88Var.b + r88Var.A();
                            if (A2 > i7) {
                                break;
                            }
                            SparseArray sparseArray4 = sparseArray3;
                            if (A == 5) {
                                long C = r88Var.C();
                                if (C == 1094921523) {
                                    i8 = 129;
                                } else if (C == 1161904947) {
                                    i8 = 135;
                                } else {
                                    if (C != 1094921524) {
                                        if (C == 1212503619) {
                                            i8 = 36;
                                        }
                                    }
                                    i8 = 172;
                                }
                                i4 = A2;
                                i5 = H;
                                breVar3 = breVar;
                            } else if (A == 106) {
                                i4 = A2;
                                i5 = H;
                                breVar3 = breVar;
                                i8 = 129;
                            } else if (A == 122) {
                                i5 = H;
                                breVar3 = breVar;
                                i8 = 135;
                                i4 = A2;
                            } else {
                                if (A == 127) {
                                    int A3 = r88Var.A();
                                    if (A3 != 21) {
                                        if (A3 == 14) {
                                            i8 = 136;
                                        } else if (A3 == 33) {
                                            i8 = 139;
                                        }
                                    }
                                    i8 = 172;
                                } else if (A == 123) {
                                    i8 = 138;
                                } else if (A == 10) {
                                    str = r88Var.y(3, StandardCharsets.UTF_8).trim();
                                    i4 = A2;
                                    i9 = r88Var.A();
                                    i5 = H;
                                    breVar3 = breVar;
                                } else if (A == 89) {
                                    ArrayList arrayList2 = new ArrayList();
                                    while (r88Var.b < A2) {
                                        String trim = r88Var.y(3, StandardCharsets.UTF_8).trim();
                                        r88Var.A();
                                        bre breVar4 = breVar;
                                        byte[] bArr = new byte[4];
                                        r88Var.k(0, 4, bArr);
                                        arrayList2.add(new f5f(trim, bArr));
                                        breVar = breVar4;
                                        A2 = A2;
                                        H = H;
                                    }
                                    i4 = A2;
                                    i5 = H;
                                    breVar3 = breVar;
                                    arrayList = arrayList2;
                                    i8 = 89;
                                } else {
                                    i4 = A2;
                                    i5 = H;
                                    breVar3 = breVar;
                                    if (A == 111) {
                                        i8 = 257;
                                    }
                                }
                                i4 = A2;
                                i5 = H;
                                breVar3 = breVar;
                            }
                            r88Var.O(i4 - r88Var.b);
                            breVar = breVar3;
                            pf1Var2 = pf1Var;
                            sparseArray3 = sparseArray4;
                            H = i5;
                        } else {
                            pf1Var = pf1Var2;
                            break;
                        }
                    }
                    SparseArray sparseArray5 = sparseArray3;
                    int i11 = H;
                    bre breVar5 = breVar;
                    r88Var.N(i7);
                    a89 a89Var = new a89(i8, str, i9, arrayList, Arrays.copyOfRange(r88Var.a, i6, i7));
                    if (f == 6 || f == 5) {
                        f = i8;
                    }
                    int i12 = i10 - (f3 + 5);
                    if (b == 2) {
                        i3 = f;
                    } else {
                        i3 = f2;
                    }
                    if (!sparseBooleanArray.get(i3)) {
                        if (b == 2 && f == 21) {
                            t = e5fVar.r;
                        } else {
                            t = neVar.t(f, a89Var);
                        }
                        if (b != 2 || f2 < sparseIntArray.get(i3, 8192)) {
                            sparseIntArray.put(i3, f2);
                            sparseArray2.put(i3, t);
                        }
                    }
                    a = i12;
                    breVar = breVar5;
                    pf1Var2 = pf1Var;
                    sparseArray3 = sparseArray5;
                    H = i11;
                }
                SparseArray sparseArray6 = sparseArray3;
                int i13 = H;
                bre breVar6 = breVar;
                int size = sparseIntArray.size();
                int i14 = 0;
                while (i14 < size) {
                    int keyAt = sparseIntArray.keyAt(i14);
                    int valueAt = sparseIntArray.valueAt(i14);
                    sparseBooleanArray.put(keyAt, true);
                    e5fVar.j.put(valueAt, true);
                    h5f h5fVar = (h5f) sparseArray2.valueAt(i14);
                    if (h5fVar != null) {
                        if (h5fVar != e5fVar.r) {
                            i2 = i13;
                            breVar2 = breVar6;
                            h5fVar.f(breVar2, e5fVar.m, new g5f(i2, keyAt, 8192));
                        } else {
                            breVar2 = breVar6;
                            i2 = i13;
                        }
                        sparseArray = sparseArray6;
                        sparseArray.put(valueAt, h5fVar);
                    } else {
                        breVar2 = breVar6;
                        sparseArray = sparseArray6;
                        i2 = i13;
                    }
                    i14++;
                    sparseArray6 = sparseArray;
                    i13 = i2;
                    breVar6 = breVar2;
                }
                SparseArray sparseArray7 = sparseArray6;
                if (b == 2) {
                    if (!e5fVar.o) {
                        e5fVar.m.z0();
                        e5fVar.n = 0;
                        e5fVar.o = true;
                        return;
                    }
                    return;
                }
                sparseArray7.remove(this.b);
                if (b == 1) {
                    i = 0;
                } else {
                    i = e5fVar.n - 1;
                }
                e5fVar.n = i;
                if (i == 0) {
                    e5fVar.m.z0();
                    e5fVar.o = true;
                }
            }
        }
    }

    public final void g(int i, String str) {
        String str2 = (String) this.f;
        if (str2.length() - i >= str.length()) {
            int length = str.length();
            for (int i2 = 0; i2 < length; i2++) {
                if (str.charAt(i2) != (str2.charAt(i + i2) | ' ')) {
                    n(this, "Expected valid boolean literal prefix, but had '" + l() + '\'', 0, 6);
                    throw null;
                }
            }
            this.b = str.length() + i;
            return;
        }
        n(this, "Unexpected end of boolean literal", 0, 6);
        throw null;
    }

    public final String h() {
        String str;
        char c;
        StringBuilder sb = (StringBuilder) this.e;
        String str2 = (String) this.f;
        i('\"');
        int i = this.b;
        int g = inb.g(str2, '\"', i, 4);
        if (g != -1) {
            int i2 = i;
            while (i2 < g) {
                if (str2.charAt(i2) == '\\') {
                    int i3 = this.b;
                    char charAt = str2.charAt(i2);
                    boolean z = false;
                    while (charAt != '\"') {
                        if (charAt == '\\') {
                            sb.append((CharSequence) str2, i3, i2);
                            int v = v(i2 + 1);
                            if (v != -1) {
                                int i4 = v + 1;
                                char charAt2 = str2.charAt(v);
                                if (charAt2 == 'u') {
                                    i4 = a(i4, str2);
                                } else {
                                    if (charAt2 < 'u') {
                                        c = nl1.a[charAt2];
                                    } else {
                                        c = 0;
                                    }
                                    if (c != 0) {
                                        sb.append(c);
                                    } else {
                                        n(this, "Invalid escaped char '" + charAt2 + '\'', 0, 6);
                                        throw null;
                                    }
                                }
                                i3 = v(i4);
                                if (i3 == -1) {
                                    n(this, "Unexpected EOF", i3, 4);
                                    throw null;
                                }
                            } else {
                                n(this, "Expected escape sequence to continue, got EOF", 0, 6);
                                throw null;
                            }
                        } else {
                            i2++;
                            if (i2 >= str2.length()) {
                                sb.append((CharSequence) str2, i3, i2);
                                i3 = v(i2);
                                if (i3 == -1) {
                                    n(this, "Unexpected EOF", i3, 4);
                                    throw null;
                                }
                            } else {
                                continue;
                                charAt = str2.charAt(i2);
                            }
                        }
                        i2 = i3;
                        z = true;
                        charAt = str2.charAt(i2);
                    }
                    if (!z) {
                        str = str2.subSequence(i3, i2).toString();
                    } else {
                        sb.append((CharSequence) str2, i3, i2);
                        String sb2 = sb.toString();
                        sb.setLength(0);
                        str = sb2;
                    }
                    this.b = i2 + 1;
                    return str;
                }
                i2++;
            }
            this.b = g + 1;
            return str2.substring(i, g);
        }
        l();
        o((byte) 1, false);
        throw null;
    }

    public final void i(char c) {
        int i = this.b;
        if (i != -1) {
            String str = (String) this.f;
            while (i < str.length()) {
                int i2 = i + 1;
                char charAt = str.charAt(i);
                if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                    this.b = i2;
                    if (charAt == c) {
                        return;
                    }
                    B(c);
                    throw null;
                }
                i = i2;
            }
            this.b = -1;
            B(c);
            throw null;
        }
        B(c);
        throw null;
    }

    public final long j() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fs6.j():long");
    }

    public final String k() {
        String str = (String) this.d;
        if (str != null) {
            str.getClass();
            this.d = null;
            return str;
        }
        return h();
    }

    public final String l() {
        String str;
        StringBuilder sb = (StringBuilder) this.e;
        String str2 = (String) this.f;
        String str3 = (String) this.d;
        if (str3 != null) {
            str3.getClass();
            this.d = null;
            return str3;
        }
        int z = z();
        if (z < str2.length() && z != -1) {
            byte a = nrg.a(str2.charAt(z));
            if (a == 1) {
                return k();
            }
            if (a == 0) {
                boolean z2 = false;
                while (nrg.a(str2.charAt(z)) == 0) {
                    z++;
                    if (z >= str2.length()) {
                        sb.append((CharSequence) str2, this.b, z);
                        int v = v(z);
                        if (v == -1) {
                            this.b = z;
                            sb.append((CharSequence) str2, 0, 0);
                            String sb2 = sb.toString();
                            sb.setLength(0);
                            return sb2;
                        }
                        z = v;
                        z2 = true;
                    }
                }
                int i = this.b;
                if (!z2) {
                    str = str2.subSequence(i, z).toString();
                } else {
                    sb.append((CharSequence) str2, i, z);
                    String sb3 = sb.toString();
                    sb.setLength(0);
                    str = sb3;
                }
                this.b = z;
                return str;
            }
            n(this, "Expected beginning of the string, but got " + str2.charAt(z), 0, 6);
            throw null;
        }
        n(this, "EOF", z, 4);
        throw null;
    }

    public final void m(int i, String str, String str2) {
        String concat;
        String str3;
        str2.getClass();
        if (str2.length() == 0) {
            concat = "";
        } else {
            concat = "\n".concat(str2);
        }
        StringBuilder l = h50.l(str, " at path: ");
        l.append(((wq) this.c).m());
        l.append(concat);
        String sb = l.toString();
        ((String) this.f).getClass();
        String str4 = sb + "\nJSON input: " + ((Object) nth.b(i, str3));
        if (i >= 0) {
            str4 = "Unexpected JSON token at offset " + i + ": " + str4;
        }
        throw new IllegalArgumentException(str4);
    }

    public final void o(byte b, boolean z) {
        String str;
        int i;
        String str2;
        String str3 = (String) this.f;
        if (b == 1) {
            str = "quotation mark '\"'";
        } else if (b == 2) {
            str = "string escape sequence '\\'";
        } else if (b == 4) {
            str = "comma ','";
        } else if (b == 5) {
            str = "colon ':'";
        } else if (b == 6) {
            str = "start of the object '{'";
        } else if (b == 7) {
            str = "end of the object '}'";
        } else if (b == 8) {
            str = "start of the array '['";
        } else if (b == 9) {
            str = "end of the array ']'";
        } else if (b == 10) {
            str = "end of the input";
        } else if (b == Byte.MAX_VALUE) {
            str = "invalid token";
        } else {
            str = "valid token";
        }
        int i2 = this.b;
        if (z) {
            i = i2 - 1;
        } else {
            i = i2;
        }
        if (i2 != str3.length() && i >= 0) {
            str2 = String.valueOf(str3.charAt(i));
        } else {
            str2 = "EOF";
        }
        n(this, h50.j("Expected ", str, ", but had '", str2, "' instead"), i, 4);
        throw null;
    }

    public final int p(int i, CharSequence charSequence) {
        char charAt = charSequence.charAt(i);
        if ('0' <= charAt && charAt < ':') {
            return charAt - '0';
        }
        if ('a' <= charAt && charAt < 'g') {
            return charAt - 'W';
        }
        if ('A' <= charAt && charAt < 'G') {
            return charAt - '7';
        }
        n(this, "Invalid toHexChar char '" + charAt + "' in unicode escape", 0, 6);
        throw null;
    }

    public final byte[] q(int i, int i2, int i3) {
        long j;
        c58 c58Var;
        int i4 = i;
        while (true) {
            if (i4 >= 0) {
                int i5 = i - i4;
                j = c58.e(i4, i2 >> i5, i3 >> i5);
                if (Arrays.binarySearch((long[]) this.d, j) >= 0) {
                    break;
                }
                i4--;
            } else {
                j = -1;
                break;
            }
        }
        if (j < 0) {
            return null;
        }
        synchronized (((LruCache) this.f)) {
            c58Var = (c58) ((LruCache) this.f).get(Long.valueOf(j));
            if (c58Var == null) {
                c58Var = new c58(((js6) this.c).e(j));
                synchronized (((LruCache) this.f)) {
                    ((LruCache) this.f).put(Long.valueOf(j), c58Var);
                }
            }
        }
        return c58Var.a(i, i2, i3);
    }

    public final boolean r(fs6 fs6Var, int i) {
        if (Objects.equals(((nk9[]) this.c)[i], ((nk9[]) fs6Var.c)[i]) && Objects.equals(((sa4[]) this.d)[i], ((sa4[]) fs6Var.d)[i])) {
            return true;
        }
        return false;
    }

    public final boolean s(int i) {
        if (((nk9[]) this.c)[i] != null) {
            return true;
        }
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 5:
                StringBuilder sb = new StringBuilder(200);
                sb.append("<<\n mode: ");
                sb.append((jo7) this.c);
                sb.append("\n ecLevel: ");
                sb.append((y74) this.d);
                sb.append("\n version: ");
                sb.append((fdf) this.e);
                sb.append("\n maskPattern: ");
                sb.append(this.b);
                if (((m01) this.f) == null) {
                    sb.append("\n matrix: null\n");
                } else {
                    sb.append("\n matrix:\n");
                    sb.append((m01) this.f);
                }
                sb.append(">>\n");
                return sb.toString();
            case 6:
                return "JsonReader(source='" + ((Object) ((String) this.f)) + "', currentPosition=" + this.b + ')';
            default:
                return super.toString();
        }
    }

    public final int v(int i) {
        if (i < ((String) this.f).length()) {
            return i;
        }
        return -1;
    }

    public final synchronized void w(final n55 n55Var, final long j) {
        if (this.b > 0) {
            ((mef) this.e).f(new lef() {
                @Override
                public final void run() {
                    fs6 fs6Var = fs6.this;
                    ((m55) fs6Var.d).c((g55) fs6Var.c, n55Var, j);
                }
            }, true);
            this.b--;
        } else {
            ((ArrayDeque) this.f).add(new ype(n55Var, j));
        }
    }

    public final void x(int i, int i2) {
        int[] iArr = (int[]) this.f;
        int i3 = i << 2;
        iArr[i3] = i2;
        iArr[i3 + 1] = i2;
        iArr[i3 + 2] = i2;
        iArr[i3 + 3] = i2;
    }

    public final synchronized void y() {
        if (!((ArrayDeque) this.f).isEmpty()) {
            ((ArrayDeque) this.f).add(new ype(n55.e, Long.MIN_VALUE));
        } else {
            m55 m55Var = (m55) this.d;
            Objects.requireNonNull(m55Var);
            ((mef) this.e).f(new xf1(m55Var, (byte) 1), true);
        }
    }

    public final int z() {
        char charAt;
        int i = this.b;
        if (i == -1) {
            return i;
        }
        String str = (String) this.f;
        while (i < str.length() && ((charAt = str.charAt(i)) == ' ' || charAt == '\n' || charAt == '\r' || charAt == '\t')) {
            i++;
        }
        this.b = i;
        return i;
    }

    @Override
    public final void I(n55 n55Var) {
    }

    @Override
    public final void f(bre breVar, zb4 zb4Var, g5f g5fVar) {
    }

    public fs6(int i, byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.b = i;
                int i2 = i << 3;
                this.c = new float[i2];
                this.d = new float[i2];
                this.e = new short[i * 6];
                this.f = new int[i << 2];
                for (short s = 0; s < i; s = (short) (s + 1)) {
                    int i3 = s * 6;
                    int i4 = s << 2;
                    short[] sArr = (short[]) this.e;
                    short s2 = (short) i4;
                    sArr[i3] = s2;
                    sArr[i3 + 1] = (short) (i4 + 1);
                    short s3 = (short) (i4 + 2);
                    sArr[i3 + 2] = s3;
                    sArr[i3 + 3] = s3;
                    sArr[i3 + 4] = (short) (i4 + 3);
                    sArr[i3 + 5] = s2;
                }
                return;
            default:
                this.c = new LongSparseLongArray();
                this.d = new ArrayList();
                this.e = new ArrayList();
                this.f = new caf(this);
                this.b = i;
                return;
        }
    }

    public fs6() {
        this.a = (byte) 5;
    }

    public fs6(g55 g55Var, m55 m55Var, mef mefVar) {
        this.a = (byte) 4;
        this.c = g55Var;
        this.d = m55Var;
        this.e = mefVar;
        this.f = new ArrayDeque();
    }

    public fs6(nk9[] nk9VarArr, sa4[] sa4VarArr, l0f l0fVar, tz4 tz4Var) {
        this.a = (byte) 1;
        wyh.f(nk9VarArr.length == sa4VarArr.length);
        this.c = nk9VarArr;
        this.d = (sa4[]) sa4VarArr.clone();
        this.e = l0fVar;
        this.f = tz4Var;
        this.b = nk9VarArr.length;
    }

    public fs6(String str) {
        this.a = (byte) 6;
        str.getClass();
        wq wqVar = new wq((byte) 7, false);
        wqVar.c = new Object[8];
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        wqVar.d = iArr;
        wqVar.b = -1;
        this.c = wqVar;
        this.e = new StringBuilder();
        this.f = str;
    }

    public fs6(e5f e5fVar, int i) {
        this.a = (byte) 8;
        this.f = e5fVar;
        this.c = new pf1(5, new byte[5]);
        this.d = new SparseArray();
        this.e = new SparseIntArray();
        this.b = i;
    }

    public fs6(tge tgeVar, rge[] rgeVarArr) {
        this.a = (byte) 7;
        this.f = tgeVar;
        int length = rgeVarArr.length;
        this.c = new rge[length];
        this.b = length - 1;
        int e = tgeVar.e() + 1;
        rge[][] rgeVarArr2 = new rge[e];
        int[] iArr = new int[e];
        for (rge rgeVar : rgeVarArr) {
            int i = rgeVar.a.a;
            iArr[i] = iArr[i] + 1;
        }
        for (int i2 = 0; i2 < e; i2++) {
            rgeVarArr2[i2] = new rge[iArr[i2]];
        }
        Arrays.fill(iArr, 0);
        for (rge rgeVar2 : rgeVarArr) {
            int i3 = rgeVar2.a.a;
            rge[] rgeVarArr3 = rgeVarArr2[i3];
            int i4 = iArr[i3];
            iArr[i3] = i4 + 1;
            rgeVarArr3[i4] = rgeVar2;
        }
        this.d = rgeVarArr2;
        this.e = new int[((tge) this.f).e() + 1];
    }
}
