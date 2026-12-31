package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.StaticLayout;
import android.text.TextPaint;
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
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class mo6 implements q25, j2a {
    public static final mo6[] h = new mo6[4];
    public static final mo6[] n = new mo6[4];
    public final byte a;
    public int b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public mo6(int i, qo6 qo6Var) {
        long[] jArr;
        this.a = (byte) 0;
        this.e = new HashMap();
        this.f = new LruCache(48);
        this.b = i;
        this.c = qo6Var;
        ko6 c = qo6Var.c(qo6Var.j().index, new q56(qo6Var, (byte) 6));
        byte[] g = c.g((int) c.c, 0L);
        if (g.length >= 16 && "MAPINDEX".equals(new String(g, 0, 8, StandardCharsets.US_ASCII))) {
            int w = w(8, g);
            int w2 = w(12, g);
            if (w == 1 && w2 >= 0 && (w2 << 3) + 16 <= g.length) {
                this.d = new long[w2];
                int i2 = 0;
                while (true) {
                    jArr = (long[]) this.d;
                    if (i2 >= w2) {
                        break;
                    }
                    int i3 = i2 << 3;
                    jArr[i2] = (w(i3 + 16, g) & 4294967295L) | (w(i3 + 20, g) << 32);
                    i2++;
                }
                Arrays.sort(jArr);
                ko6 c2 = qo6Var.c(qo6Var.j().style, new q56(qo6Var, (byte) 6));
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
                qf6.o(c50.h(w, w2, "unsupported map index ", "/"));
                throw null;
            }
        } else {
            qf6.o("bad map index");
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

    public static void o(mo6 mo6Var, String str, int i, int i2) {
        String str2;
        if ((i2 & 2) != 0) {
            i = mo6Var.b;
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        } else {
            str2 = "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'";
        }
        mo6Var.n(i, str, str2);
        throw null;
    }

    public static int w(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public static mo6 x(int i) {
        qo6 d = qo6.d(i);
        int h2 = d.h();
        mo6[] mo6VarArr = h;
        synchronized (mo6VarArr) {
            mo6 mo6Var = mo6VarArr[i];
            if (mo6Var != null && mo6Var.b == h2) {
                return mo6Var;
            }
            mo6 mo6Var2 = new mo6(h2, d);
            synchronized (mo6VarArr) {
                mo6VarArr[i] = mo6Var2;
            }
            return mo6Var2;
        }
    }

    public final void A(int i, int i2) {
        int[] iArr = (int[]) this.f;
        int i3 = i << 2;
        iArr[i3] = i2;
        iArr[i3 + 1] = i2;
        iArr[i3 + 2] = i2;
        iArr[i3 + 3] = i2;
    }

    public final synchronized void B() {
        if (!((ArrayDeque) this.f).isEmpty()) {
            ((ArrayDeque) this.f).add(new uye(t25.e, Long.MIN_VALUE));
        } else {
            s25 s25Var = (s25) this.d;
            Objects.requireNonNull(s25Var);
            ((pmf) this.e).f(new if1(s25Var, (byte) 1), true);
        }
    }

    @Override
    public final synchronized void C() {
        uye uyeVar = (uye) ((ArrayDeque) this.f).poll();
        if (uyeVar == null) {
            this.b++;
            return;
        }
        ((pmf) this.e).f(new hf1(this, uyeVar, (byte) 4), true);
        uye uyeVar2 = (uye) ((ArrayDeque) this.f).peek();
        if (uyeVar2 != null && uyeVar2.b == Long.MIN_VALUE) {
            s25 s25Var = (s25) this.d;
            Objects.requireNonNull(s25Var);
            ((pmf) this.e).f(new if1(s25Var, (byte) 1), true);
            ((ArrayDeque) this.f).remove();
        }
    }

    public final int D() {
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

    public final boolean F() {
        int D = D();
        String str = (String) this.f;
        if (D >= str.length() || D == -1 || str.charAt(D) != ',') {
            return false;
        }
        this.b++;
        return true;
    }

    public final void G(char c) {
        int i = this.b;
        if (i > 0 && c == '\"') {
            try {
                this.b = i - 1;
                String l = l();
                this.b = i;
                if (lv5.a(l, "null")) {
                    n(this.b - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.b = i;
                throw th;
            }
        }
        p(fzg.a(c), true);
        throw null;
    }

    public final void H(int i) {
        upe[] upeVarArr;
        int[] iArr = (int[]) this.e;
        if (iArr[i] != 0) {
            return;
        }
        iArr[i] = 1;
        for (upe upeVar : ((upe[][]) this.d)[i]) {
            H(upeVar.a.b);
            int i2 = this.b;
            this.b = i2 - 1;
            ((upe[]) this.c)[i2] = upeVar;
        }
        iArr[i] = 2;
    }

    public final int a(int i, CharSequence charSequence) {
        int i2 = i + 4;
        if (i2 >= charSequence.length()) {
            this.b = i;
            if (i2 < charSequence.length()) {
                return a(this.b, charSequence);
            }
            o(this, "Unexpected EOF during unicode escape", 0, 6);
            throw null;
        }
        ((StringBuilder) this.e).append((char) (r(i + 3, charSequence) + (r(i, charSequence) << 12) + (r(i + 1, charSequence) << 8) + (r(i + 2, charSequence) << 4)));
        return i2;
    }

    @Override
    public final void c(h48 h48Var) {
        yze yzeVar;
        int i;
        yze yzeVar2;
        SparseArray sparseArray;
        int i2;
        af1 af1Var;
        int i3;
        ndf t;
        int i4;
        int i5;
        yze yzeVar3;
        SparseArray sparseArray2 = (SparseArray) this.d;
        SparseIntArray sparseIntArray = (SparseIntArray) this.e;
        af1 af1Var2 = (af1) this.c;
        kdf kdfVar = (kdf) this.f;
        SparseArray sparseArray3 = kdfVar.h;
        SparseBooleanArray sparseBooleanArray = kdfVar.i;
        pe peVar = kdfVar.f;
        List list = kdfVar.c;
        byte b = kdfVar.a;
        if (h48Var.A() == 2) {
            if (b != 1 && b != 2 && kdfVar.n != 1) {
                yzeVar = new yze(((yze) list.get(0)).d());
                list.add(yzeVar);
            } else {
                yzeVar = (yze) list.get(0);
            }
            if ((h48Var.A() & 128) != 0) {
                h48Var.O(1);
                int H = h48Var.H();
                h48Var.O(3);
                h48Var.k(0, 2, af1Var2.b);
                af1Var2.l(0);
                af1Var2.n(3);
                kdfVar.t = af1Var2.f(13);
                h48Var.k(0, 2, af1Var2.b);
                af1Var2.l(0);
                af1Var2.n(4);
                h48Var.O(af1Var2.f(12));
                if (b == 2 && kdfVar.r == null) {
                    ndf t2 = peVar.t(21, new r29(21, null, 0, null, pjf.b));
                    kdfVar.r = t2;
                    if (t2 != null) {
                        t2.e(yzeVar, kdfVar.m, new mdf(H, 21, 8192));
                    }
                }
                sparseArray2.clear();
                sparseIntArray.clear();
                int a = h48Var.a();
                while (a > 0) {
                    h48Var.k(0, 5, af1Var2.b);
                    af1Var2.l(0);
                    int f = af1Var2.f(8);
                    af1Var2.n(3);
                    int f2 = af1Var2.f(13);
                    af1Var2.n(4);
                    int f3 = af1Var2.f(12);
                    int i6 = h48Var.b;
                    int i7 = i6 + f3;
                    int i8 = -1;
                    String str = null;
                    ArrayList arrayList = null;
                    int i9 = 0;
                    int i10 = a;
                    while (true) {
                        if (h48Var.b < i7) {
                            int A = h48Var.A();
                            af1Var = af1Var2;
                            int A2 = h48Var.b + h48Var.A();
                            if (A2 > i7) {
                                break;
                            }
                            SparseArray sparseArray4 = sparseArray3;
                            if (A == 5) {
                                long C = h48Var.C();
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
                                yzeVar3 = yzeVar;
                            } else if (A == 106) {
                                i4 = A2;
                                i5 = H;
                                yzeVar3 = yzeVar;
                                i8 = 129;
                            } else if (A == 122) {
                                i5 = H;
                                yzeVar3 = yzeVar;
                                i8 = 135;
                                i4 = A2;
                            } else {
                                if (A == 127) {
                                    int A3 = h48Var.A();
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
                                    str = h48Var.y(3, StandardCharsets.UTF_8).trim();
                                    i4 = A2;
                                    i9 = h48Var.A();
                                    i5 = H;
                                    yzeVar3 = yzeVar;
                                } else if (A == 89) {
                                    ArrayList arrayList2 = new ArrayList();
                                    while (h48Var.b < A2) {
                                        String trim = h48Var.y(3, StandardCharsets.UTF_8).trim();
                                        h48Var.A();
                                        yze yzeVar4 = yzeVar;
                                        byte[] bArr = new byte[4];
                                        h48Var.k(0, 4, bArr);
                                        arrayList2.add(new ldf(trim, bArr));
                                        yzeVar = yzeVar4;
                                        A2 = A2;
                                        H = H;
                                    }
                                    i4 = A2;
                                    i5 = H;
                                    yzeVar3 = yzeVar;
                                    arrayList = arrayList2;
                                    i8 = 89;
                                } else {
                                    i4 = A2;
                                    i5 = H;
                                    yzeVar3 = yzeVar;
                                    if (A == 111) {
                                        i8 = 257;
                                    }
                                }
                                i4 = A2;
                                i5 = H;
                                yzeVar3 = yzeVar;
                            }
                            h48Var.O(i4 - h48Var.b);
                            yzeVar = yzeVar3;
                            af1Var2 = af1Var;
                            sparseArray3 = sparseArray4;
                            H = i5;
                        } else {
                            af1Var = af1Var2;
                            break;
                        }
                    }
                    SparseArray sparseArray5 = sparseArray3;
                    int i11 = H;
                    yze yzeVar5 = yzeVar;
                    h48Var.N(i7);
                    r29 r29Var = new r29(i8, str, i9, arrayList, Arrays.copyOfRange(h48Var.a, i6, i7));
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
                            t = kdfVar.r;
                        } else {
                            t = peVar.t(f, r29Var);
                        }
                        if (b != 2 || f2 < sparseIntArray.get(i3, 8192)) {
                            sparseIntArray.put(i3, f2);
                            sparseArray2.put(i3, t);
                        }
                    }
                    a = i12;
                    yzeVar = yzeVar5;
                    af1Var2 = af1Var;
                    sparseArray3 = sparseArray5;
                    H = i11;
                }
                SparseArray sparseArray6 = sparseArray3;
                int i13 = H;
                yze yzeVar6 = yzeVar;
                int size = sparseIntArray.size();
                int i14 = 0;
                while (i14 < size) {
                    int keyAt = sparseIntArray.keyAt(i14);
                    int valueAt = sparseIntArray.valueAt(i14);
                    sparseBooleanArray.put(keyAt, true);
                    kdfVar.j.put(valueAt, true);
                    ndf ndfVar = (ndf) sparseArray2.valueAt(i14);
                    if (ndfVar != null) {
                        if (ndfVar != kdfVar.r) {
                            i2 = i13;
                            yzeVar2 = yzeVar6;
                            ndfVar.e(yzeVar2, kdfVar.m, new mdf(i2, keyAt, 8192));
                        } else {
                            yzeVar2 = yzeVar6;
                            i2 = i13;
                        }
                        sparseArray = sparseArray6;
                        sparseArray.put(valueAt, ndfVar);
                    } else {
                        yzeVar2 = yzeVar6;
                        sparseArray = sparseArray6;
                        i2 = i13;
                    }
                    i14++;
                    sparseArray6 = sparseArray;
                    i13 = i2;
                    yzeVar6 = yzeVar2;
                }
                SparseArray sparseArray7 = sparseArray6;
                if (b == 2) {
                    if (!kdfVar.o) {
                        kdfVar.m.O0();
                        kdfVar.n = 0;
                        kdfVar.o = true;
                        return;
                    }
                    return;
                }
                sparseArray7.remove(this.b);
                if (b == 1) {
                    i = 0;
                } else {
                    i = kdfVar.n - 1;
                }
                kdfVar.n = i;
                if (i == 0) {
                    kdfVar.m.O0();
                    kdfVar.o = true;
                }
            }
        }
    }

    public final boolean d() {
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

    public final void f(rb9 rb9Var) {
        long j;
        t9d t9dVar;
        o6a o6aVar = (o6a) this.f;
        LongSparseLongArray longSparseLongArray = (LongSparseLongArray) this.c;
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = (ArrayList) this.d;
        arrayList.clear();
        for (int i = 0; i < rb9Var.getChildCount(); i++) {
            View childAt = rb9Var.getChildAt(i);
            if (childAt instanceof hh3) {
                j = ((hh3) childAt).getDialogId();
            } else if (childAt instanceof whf) {
                j = ((whf) childAt).getDialogId();
            } else {
                j = 0;
            }
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i3 = this.b;
            if (i2 > 0) {
                s8d b2 = gg7.w1(i3).b2(Long.valueOf(j));
                if (b2 != null && !b2.bot && !b2.self && !b2.contact && (t9dVar = b2.status) != null && !(t9dVar instanceof u9d) && currentTimeMillis - longSparseLongArray.get(j, 0L) > 3600000) {
                    longSparseLongArray.put(j, currentTimeMillis);
                    arrayList.add(Long.valueOf(j));
                }
            } else {
                iqb O0 = gg7.w1(i3).O0(Long.valueOf(-j));
                if (gd2.T(O0) && !gd2.p0(O0) && currentTimeMillis - longSparseLongArray.get(j, 0L) > 3600000) {
                    longSparseLongArray.put(j, currentTimeMillis);
                    arrayList.add(Long.valueOf(j));
                }
            }
        }
        if (!arrayList.isEmpty()) {
            ((ArrayList) this.e).addAll(arrayList);
            pm.r(o6aVar);
            pm.i3(o6aVar, 300L);
        }
    }

    public final void g(int i, String str) {
        String str2 = (String) this.f;
        if (str2.length() - i >= str.length()) {
            int length = str.length();
            for (int i2 = 0; i2 < length; i2++) {
                if (str.charAt(i2) != (str2.charAt(i + i2) | ' ')) {
                    o(this, "Expected valid boolean literal prefix, but had '" + l() + '\'', 0, 6);
                    throw null;
                }
            }
            this.b = str.length() + i;
            return;
        }
        o(this, "Unexpected end of boolean literal", 0, 6);
        throw null;
    }

    public final String h() {
        String str;
        char c;
        StringBuilder sb = (StringBuilder) this.e;
        String str2 = (String) this.f;
        i('\"');
        int i = this.b;
        int g = zfb.g(str2, '\"', i, 4);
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
                            int y = y(i2 + 1);
                            if (y != -1) {
                                int i4 = y + 1;
                                char charAt2 = str2.charAt(y);
                                if (charAt2 == 'u') {
                                    i4 = a(i4, str2);
                                } else {
                                    if (charAt2 < 'u') {
                                        c = uk1.a[charAt2];
                                    } else {
                                        c = 0;
                                    }
                                    if (c != 0) {
                                        sb.append(c);
                                    } else {
                                        o(this, "Invalid escaped char '" + charAt2 + '\'', 0, 6);
                                        throw null;
                                    }
                                }
                                i3 = y(i4);
                                if (i3 == -1) {
                                    o(this, "Unexpected EOF", i3, 4);
                                    throw null;
                                }
                            } else {
                                o(this, "Expected escape sequence to continue, got EOF", 0, 6);
                                throw null;
                            }
                        } else {
                            i2++;
                            if (i2 >= str2.length()) {
                                sb.append((CharSequence) str2, i3, i2);
                                i3 = y(i2);
                                if (i3 == -1) {
                                    o(this, "Unexpected EOF", i3, 4);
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
        p((byte) 1, false);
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
                    G(c);
                    throw null;
                }
                i = i2;
            }
            this.b = -1;
            G(c);
            throw null;
        }
        G(c);
        throw null;
    }

    public final long j() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mo6.j():long");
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
        int D = D();
        if (D < str2.length() && D != -1) {
            byte a = fzg.a(str2.charAt(D));
            if (a == 1) {
                return k();
            }
            if (a == 0) {
                boolean z = false;
                while (fzg.a(str2.charAt(D)) == 0) {
                    D++;
                    if (D >= str2.length()) {
                        sb.append((CharSequence) str2, this.b, D);
                        int y = y(D);
                        if (y == -1) {
                            this.b = D;
                            sb.append((CharSequence) str2, 0, 0);
                            String sb2 = sb.toString();
                            sb.setLength(0);
                            return sb2;
                        }
                        D = y;
                        z = true;
                    }
                }
                int i = this.b;
                if (!z) {
                    str = str2.subSequence(i, D).toString();
                } else {
                    sb.append((CharSequence) str2, i, D);
                    String sb3 = sb.toString();
                    sb.setLength(0);
                    str = sb3;
                }
                this.b = D;
                return str;
            }
            o(this, "Expected beginning of the string, but got " + str2.charAt(D), 0, 6);
            throw null;
        }
        o(this, "EOF", D, 4);
        throw null;
    }

    public final void m(Canvas canvas) {
        Drawable drawable;
        Drawable drawable2;
        String str;
        int i;
        int M;
        int i2;
        StaticLayout staticLayout;
        float f;
        int i3;
        int i4;
        int i5;
        hc2 hc2Var = (hc2) this.c;
        boolean X4 = hc2Var.W5.X4();
        z77 z77Var = hc2Var.W5;
        if (z77Var.k.action instanceof gbc) {
            if (z77Var.c4()) {
                drawable = ave.I4;
            } else {
                drawable = ave.J4;
            }
            if (((Drawable) this.f) == null) {
                Resources resources = hc2Var.getContext().getResources();
                if (hc2Var.W5.X4()) {
                    i5 = 2131231191;
                } else {
                    i5 = 2131231097;
                }
                this.f = resources.getDrawable(i5).mutate();
            }
            if (hc2Var.W5.c4()) {
                i4 = ave.Gb;
            } else {
                i4 = ave.od;
            }
            int u0 = ave.u0(i4, hc2Var.Dc);
            if (this.b != u0) {
                this.b = u0;
                ((Drawable) this.f).setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = (Drawable) this.f;
        } else if (z77Var.c4()) {
            drawable = ave.I4;
            if (hc2Var.W5.X4()) {
                hc2Var.M2();
                drawable2 = hc2Var.i2("drawableMsgOutCallVideo");
            } else {
                if (hc2Var.M2()) {
                    str = "drawableMsgOutCallAudioSelected";
                } else {
                    str = "drawableMsgOutCallAudio";
                }
                drawable2 = hc2Var.i2(str);
            }
        } else {
            aoc aocVar = hc2Var.W5.k.action.reason;
            if (!(aocVar instanceof eoc) && !(aocVar instanceof boc)) {
                drawable = ave.K4;
            } else {
                drawable = ave.J4;
            }
            if (hc2Var.M2()) {
                drawable2 = ave.B4[X4 ? 1 : 0];
            } else {
                drawable2 = ave.A4[X4 ? 1 : 0];
            }
        }
        Drawable drawable3 = drawable;
        Drawable drawable4 = drawable2;
        if (hc2Var.W5.c4()) {
            ave.I2.setColor(ave.u0(ave.Qc, hc2Var.Dc));
            TextPaint textPaint = ave.M2;
            if (hc2Var.M2()) {
                i3 = ave.Yb;
            } else {
                i3 = ave.dc;
            }
            textPaint.setColor(ave.u0(i3, hc2Var.Dc));
        } else {
            ave.I2.setColor(ave.u0(ave.Pc, hc2Var.Dc));
            TextPaint textPaint2 = ave.M2;
            if (hc2Var.M2()) {
                i = ave.Zd;
            } else {
                i = ave.Yd;
            }
            textPaint2.setColor(ave.u0(i, hc2Var.Dc));
        }
        hc2Var.oa = true;
        if (hc2Var.W5.c4()) {
            M = pm.M(16.0f) + (hc2Var.l7 - hc2Var.j7);
        } else if (hc2Var.q3()) {
            M = pm.M(74.0f);
        } else {
            M = pm.M(25.0f);
        }
        hc2Var.Y3 = M;
        if (rf6.a0) {
            M = dd8.v(12.0f, drawable4.getIntrinsicWidth(), M);
        }
        int i6 = M;
        if (hc2Var.r2 != null) {
            canvas.save();
            canvas.translate(i6, pm.M(12.0f) + hc2Var.Gb);
            hc2Var.r2.draw(canvas);
            canvas.restore();
        }
        float f2 = -19.0f;
        if (hc2Var.k3 != null) {
            canvas.save();
            if (rf6.a0) {
                f = -19.0f;
            } else {
                f = 19.0f;
            }
            canvas.translate(pm.M(f) + i6, pm.M(37.0f) + hc2Var.Gb);
            hc2Var.k3.draw(canvas);
            canvas.restore();
        }
        if (((ore) this.e) != null && ((ce0) this.d) != null) {
            canvas.save();
            if (!rf6.a0) {
                f2 = 19.0f;
            }
            canvas.translate(pm.M(6.0f) + pm.M(f2) + i6 + hc2Var.l3, pm.M(36.0f) + hc2Var.Gb);
            ((ce0) this.d).g(canvas);
            canvas.translate(((ce0) this.d).A + pm.M(5.0f), pm.M(8.0f));
            ((ore) this.e).c(0.0f, 0.0f, 1.0f, ave.M2.getColor(), canvas);
            canvas.restore();
        }
        int i7 = 0;
        if (rf6.a0 && (staticLayout = hc2Var.k3) != null) {
            i2 = staticLayout.getWidth() - drawable3.getIntrinsicWidth();
        } else {
            i2 = 0;
        }
        bh0.q((i6 + i2) - pm.M(1.0f), pm.M(37.0f) + hc2Var.Gb, drawable3);
        drawable3.draw(canvas);
        Drawable drawable5 = hc2Var.M2[0];
        if (drawable5 != null && hc2Var.O2[0] == 4) {
            drawable5.draw(canvas);
        }
        boolean z = hc2Var.I;
        boolean z2 = hc2Var.H;
        if (!z) {
            if (!z2) {
                hc2Var.Z3 = pm.M(18.5f);
            } else {
                hc2Var.Z3 = pm.M(17.0f);
            }
        } else if (z2) {
            hc2Var.Z3 = pm.M(18.0f);
        } else {
            hc2Var.Z3 = pm.M(19.0f);
        }
        int i8 = hc2Var.Y3;
        if (!rf6.a0) {
            i7 = hc2Var.j7 - pm.M(70.0f);
        }
        bh0.q(pm.M(!X4 ? 1 : 0) + i8 + i7, hc2Var.Z3, drawable4);
        drawable4.draw(canvas);
    }

    public final void n(int i, String str, String str2) {
        String concat;
        String str3;
        str2.getClass();
        if (str2.length() == 0) {
            concat = "";
        } else {
            concat = "\n".concat(str2);
        }
        StringBuilder l = c50.l(str, " at path: ");
        l.append(((yq) this.c).n());
        l.append(concat);
        String sb = l.toString();
        ((String) this.f).getClass();
        String str4 = sb + "\nJSON input: " + ((Object) v1i.b(i, str3));
        if (i >= 0) {
            str4 = "Unexpected JSON token at offset " + i + ": " + str4;
        }
        throw new IllegalArgumentException(str4);
    }

    public final void p(byte b, boolean z) {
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
        o(this, c50.j("Expected ", str, ", but had '", str2, "' instead"), i, 4);
        throw null;
    }

    public final void q() {
        LinkedHashMap linkedHashMap;
        HashMap hashMap;
        int i;
        int i2;
        long j;
        String str;
        pm.r((xx3) this.f);
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        int i3 = 0;
        sc4.a(sc4.k.e(0, 0, elapsedRealtime, true));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        HashMap hashMap2 = new HashMap();
        ArrayList arrayList = (ArrayList) this.e;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            xc4 xc4Var = (xc4) obj;
            h4c j2 = sc4.j(this.b, xc4Var.c, 0L, xc4Var.a, xc4Var.b);
            if (j2 != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(xc4Var.c);
                if (j2 instanceof k4c) {
                    str = "/" + xc4Var.a + ":" + xc4Var.b;
                } else {
                    str = "";
                }
                sb.append(str);
                String sb2 = sb.toString();
                if (!linkedHashMap2.containsKey(sb2)) {
                    linkedHashMap2.put(sb2, new ArrayList());
                }
                ((ArrayList) linkedHashMap2.get(sb2)).add(xc4Var);
                hashMap2.put(sb2, j2);
            }
        }
        arrayList.clear();
        Iterator it = linkedHashMap2.keySet().iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            List list = (List) linkedHashMap2.get(str2);
            ArrayList arrayList2 = new ArrayList();
            int i5 = i3;
            while (i5 < list.size()) {
                int i6 = i5 + 100;
                arrayList2.add(list.subList(i5, Math.min(list.size(), i6)));
                i5 = i6;
            }
            int size2 = arrayList2.size();
            int i7 = i3;
            while (i7 < size2) {
                Object obj2 = arrayList2.get(i7);
                i7++;
                ?? tLMethod = new TLMethod();
                tLMethod.metrics = new ArrayList<>();
                tLMethod.peer = (h4c) hashMap2.get(str2);
                tLMethod.metrics = new ArrayList<>();
                for (xc4 xc4Var2 : (List) obj2) {
                    ?? tLObject = new TLObject();
                    int i8 = xc4Var2.e;
                    tc4 tc4Var = xc4Var2.j;
                    tLObject.msg_id = i8;
                    Iterator it2 = it;
                    tLObject.view_id = xc4Var2.d;
                    tLObject.time_in_view_ms = xc4Var2.f;
                    tLObject.active_time_in_view_ms = xc4Var2.g;
                    tLObject.height_to_viewport_ratio_permille = xc4Var2.h;
                    tLObject.seen_range_ratio_permille = xc4Var2.i;
                    tLObject.flags = 24;
                    tLObject.surface = xc4Var2.k;
                    tLObject.event_time = xc4Var2.l;
                    if (tc4Var != null) {
                        String str3 = tc4Var.c;
                        if (str3 != null) {
                            i = 4;
                        } else {
                            i = 0;
                        }
                        Long l = tc4Var.a;
                        if (l != null) {
                            i2 = 3;
                        } else {
                            i2 = 0;
                        }
                        tLObject.flags = 24 | i | i2;
                        if (l != null) {
                            j = l.longValue();
                        } else {
                            j = 0;
                        }
                        linkedHashMap = linkedHashMap2;
                        hashMap = hashMap2;
                        tLObject.recommendation_id = j;
                        tLObject.recommendation_rank = tc4Var.b;
                        tLObject.recommendation_role = str3;
                    } else {
                        linkedHashMap = linkedHashMap2;
                        hashMap = hashMap2;
                    }
                    tLMethod.metrics.add(tLObject);
                    linkedHashMap2 = linkedHashMap;
                    hashMap2 = hashMap;
                    it = it2;
                }
                sc4.k((String) this.d, this.b, tLMethod, new mf1((byte) 2), elapsedRealtime + 3600);
                linkedHashMap2 = linkedHashMap2;
                hashMap2 = hashMap2;
                it = it;
            }
            i3 = 0;
        }
    }

    public final int r(int i, CharSequence charSequence) {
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
        o(this, "Invalid toHexChar char '" + charAt + "' in unicode escape", 0, 6);
        throw null;
    }

    public final byte[] s(int i, int i2, int i3) {
        long j;
        s08 s08Var;
        int i4 = i;
        while (true) {
            if (i4 >= 0) {
                int i5 = i - i4;
                j = s08.e(i4, i2 >> i5, i3 >> i5);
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
            s08Var = (s08) ((LruCache) this.f).get(Long.valueOf(j));
            if (s08Var == null) {
                s08Var = new s08(((qo6) this.c).e(j));
                synchronized (((LruCache) this.f)) {
                    ((LruCache) this.f).put(Long.valueOf(j), s08Var);
                }
            }
        }
        return s08Var.a(i, i2, i3);
    }

    public final boolean t(mo6 mo6Var, int i) {
        if (Objects.equals(((df9[]) this.c)[i], ((df9[]) mo6Var.c)[i]) && Objects.equals(((r84[]) this.d)[i], ((r84[]) mo6Var.d)[i])) {
            return true;
        }
        return false;
    }

    @Override
    public final synchronized void t0() {
        this.b = 0;
        ((ArrayDeque) this.f).clear();
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                StringBuilder sb = new StringBuilder(200);
                sb.append("<<\n mode: ");
                sb.append((dk7) this.c);
                sb.append("\n ecLevel: ");
                sb.append((x54) this.d);
                sb.append("\n version: ");
                sb.append((ilf) this.e);
                sb.append("\n maskPattern: ");
                sb.append(this.b);
                if (((b01) this.f) == null) {
                    sb.append("\n matrix: null\n");
                } else {
                    sb.append("\n matrix:\n");
                    sb.append((b01) this.f);
                }
                sb.append(">>\n");
                return sb.toString();
            case 8:
                return "JsonReader(source='" + ((Object) ((String) this.f)) + "', currentPosition=" + this.b + ')';
            default:
                return super.toString();
        }
    }

    public final boolean u(int i) {
        if (((df9[]) this.c)[i] != null) {
            return true;
        }
        return false;
    }

    public final void v(defpackage.z77 r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mo6.v(z77, boolean):void");
    }

    public final int y(int i) {
        if (i < ((String) this.f).length()) {
            return i;
        }
        return -1;
    }

    public final synchronized void z(final t25 t25Var, final long j) {
        if (this.b > 0) {
            ((pmf) this.e).f(new omf() {
                @Override
                public final void run() {
                    mo6 mo6Var = mo6.this;
                    ((s25) mo6Var.d).c((m25) mo6Var.c, t25Var, j);
                }
            }, true);
            this.b--;
        } else {
            ((ArrayDeque) this.f).add(new uye(t25Var, j));
        }
    }

    @Override
    public final void E(t25 t25Var) {
    }

    @Override
    public final void e(yze yzeVar, y94 y94Var, mdf mdfVar) {
    }

    public mo6(int i, byte b) {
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
                this.f = new o6a(this, (byte) 16);
                this.b = i;
                return;
        }
    }

    public mo6(hc2 hc2Var) {
        this.a = (byte) 4;
        this.c = hc2Var;
    }

    public mo6() {
        this.a = (byte) 7;
    }

    public mo6(m25 m25Var, s25 s25Var, pmf pmfVar) {
        this.a = (byte) 6;
        this.c = m25Var;
        this.d = s25Var;
        this.e = pmfVar;
        this.f = new ArrayDeque();
    }

    public mo6(df9[] df9VarArr, r84[] r84VarArr, t8f t8fVar, dx4 dx4Var) {
        this.a = (byte) 1;
        a7i.f(df9VarArr.length == r84VarArr.length);
        this.c = df9VarArr;
        this.d = (r84[]) r84VarArr.clone();
        this.e = t8fVar;
        this.f = dx4Var;
        this.b = df9VarArr.length;
    }

    public mo6(int i, String str) {
        this.a = (byte) 5;
        this.e = new ArrayList();
        this.f = new xx3(this, (byte) 19);
        this.b = i;
        this.d = sc4.i(i);
        this.c = new ad4(new lq3((byte) 27), str, this);
    }

    public mo6(String str) {
        this.a = (byte) 8;
        str.getClass();
        yq yqVar = new yq((byte) 7, false);
        yqVar.c = new Object[8];
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        yqVar.d = iArr;
        yqVar.b = -1;
        this.c = yqVar;
        this.e = new StringBuilder();
        this.f = str;
    }

    public mo6(kdf kdfVar, int i) {
        this.a = (byte) 10;
        this.f = kdfVar;
        this.c = new af1(5, new byte[5]);
        this.d = new SparseArray();
        this.e = new SparseIntArray();
        this.b = i;
    }

    public mo6(wpe wpeVar, upe[] upeVarArr) {
        this.a = (byte) 9;
        this.f = wpeVar;
        int length = upeVarArr.length;
        this.c = new upe[length];
        this.b = length - 1;
        int e = wpeVar.e() + 1;
        upe[][] upeVarArr2 = new upe[e];
        int[] iArr = new int[e];
        for (upe upeVar : upeVarArr) {
            int i = upeVar.a.a;
            iArr[i] = iArr[i] + 1;
        }
        for (int i2 = 0; i2 < e; i2++) {
            upeVarArr2[i2] = new upe[iArr[i2]];
        }
        Arrays.fill(iArr, 0);
        for (upe upeVar2 : upeVarArr) {
            int i3 = upeVar2.a.a;
            upe[] upeVarArr3 = upeVarArr2[i3];
            int i4 = iArr[i3];
            iArr[i3] = i4 + 1;
            upeVarArr3[i4] = upeVar2;
        }
        this.d = upeVarArr2;
        this.e = new int[((wpe) this.f).e() + 1];
    }
}
