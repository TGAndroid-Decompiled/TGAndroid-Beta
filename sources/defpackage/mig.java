package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Map;
import java.util.TreeMap;
public abstract class mig {
    public static final byte[] a = {112, 114, 111, 0};
    public static final byte[] b = {112, 114, 109, 0};

    public static byte[] a(ki3[] ki3VarArr, byte[] bArr) {
        int i = 0;
        for (ki3 ki3Var : ki3VarArr) {
            i += ((((ki3Var.g << 1) + 7) & (-8)) / 8) + b(bArr, ki3Var.a, ki3Var.b).getBytes(StandardCharsets.UTF_8).length + 16 + (ki3Var.e << 1) + ki3Var.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i);
        if (Arrays.equals(bArr, rig.c)) {
            for (ki3 ki3Var2 : ki3VarArr) {
                j(byteArrayOutputStream, ki3Var2, b(bArr, ki3Var2.a, ki3Var2.b));
                l(byteArrayOutputStream, ki3Var2);
                int[] iArr = ki3Var2.h;
                int length = iArr.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    int i4 = iArr[i2];
                    xmh.f(byteArrayOutputStream, i4 - i3);
                    i2++;
                    i3 = i4;
                }
                k(byteArrayOutputStream, ki3Var2);
            }
        } else {
            for (ki3 ki3Var3 : ki3VarArr) {
                j(byteArrayOutputStream, ki3Var3, b(bArr, ki3Var3.a, ki3Var3.b));
            }
            for (ki3 ki3Var4 : ki3VarArr) {
                l(byteArrayOutputStream, ki3Var4);
                int[] iArr2 = ki3Var4.h;
                int length2 = iArr2.length;
                int i5 = 0;
                int i6 = 0;
                while (i5 < length2) {
                    int i7 = iArr2[i5];
                    xmh.f(byteArrayOutputStream, i7 - i6);
                    i5++;
                    i6 = i7;
                }
                k(byteArrayOutputStream, ki3Var4);
            }
        }
        if (byteArrayOutputStream.size() == i) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i);
    }

    public static String b(byte[] bArr, String str, String str2) {
        Object obj;
        byte[] bArr2 = rig.e;
        boolean equals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = rig.d;
        String str3 = "!";
        if (!equals && !Arrays.equals(bArr, bArr3)) {
            obj = "!";
        } else {
            obj = ":";
        }
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            if (":".equals(obj)) {
                return str2.replace("!", ":");
            }
        } else if (str2.equals("classes.dex")) {
            return str;
        } else {
            if (!str2.contains("!") && !str2.contains(":")) {
                if (!str2.endsWith(".apk")) {
                    return h50.k(new StringBuilder(str), (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : ":", str2);
                }
            } else if ("!".equals(obj)) {
                return str2.replace(":", "!");
            } else {
                if (":".equals(obj)) {
                    return str2.replace("!", ":");
                }
            }
        }
        return str2;
    }

    public static int[] c(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += (int) xmh.d(2, byteArrayInputStream);
            iArr[i3] = i2;
        }
        return iArr;
    }

    public static ki3[] d(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, ki3[] ki3VarArr) {
        byte[] bArr3 = rig.f;
        if (Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(rig.a, bArr2)) {
                if (Arrays.equals(bArr, bArr3)) {
                    int d = (int) xmh.d(1, fileInputStream);
                    byte[] c = xmh.c(fileInputStream, (int) xmh.d(4, fileInputStream), (int) xmh.d(4, fileInputStream));
                    if (fileInputStream.read() <= 0) {
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(c);
                        try {
                            ki3[] e = e(byteArrayInputStream, d, ki3VarArr);
                            byteArrayInputStream.close();
                            return e;
                        } catch (Throwable th) {
                            try {
                                byteArrayInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    rfe.b("Content found after the end of file");
                    return null;
                }
                rfe.b("Unsupported meta version");
                return null;
            }
            rfe.b("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        } else if (Arrays.equals(bArr, rig.g)) {
            int d2 = (int) xmh.d(2, fileInputStream);
            byte[] c2 = xmh.c(fileInputStream, (int) xmh.d(4, fileInputStream), (int) xmh.d(4, fileInputStream));
            if (fileInputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(c2);
                try {
                    ki3[] f = f(byteArrayInputStream2, bArr2, d2, ki3VarArr);
                    byteArrayInputStream2.close();
                    return f;
                } catch (Throwable th3) {
                    try {
                        byteArrayInputStream2.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            }
            rfe.b("Content found after the end of file");
            return null;
        } else {
            rfe.b("Unsupported meta version");
            return null;
        }
    }

    public static ki3[] e(ByteArrayInputStream byteArrayInputStream, int i, ki3[] ki3VarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new ki3[0];
        }
        if (i == ki3VarArr.length) {
            String[] strArr = new String[i];
            int[] iArr = new int[i];
            for (int i2 = 0; i2 < i; i2++) {
                iArr[i2] = (int) xmh.d(2, byteArrayInputStream);
                strArr[i2] = new String(xmh.b((int) xmh.d(2, byteArrayInputStream), byteArrayInputStream), StandardCharsets.UTF_8);
            }
            for (int i3 = 0; i3 < i; i3++) {
                ki3 ki3Var = ki3VarArr[i3];
                if (ki3Var.b.equals(strArr[i3])) {
                    int i4 = iArr[i3];
                    ki3Var.e = i4;
                    ki3Var.h = c(byteArrayInputStream, i4);
                } else {
                    rfe.b("Order of dexfiles in metadata did not match baseline");
                    return null;
                }
            }
            return ki3VarArr;
        }
        rfe.b("Mismatched number of dex files found in metadata");
        return null;
    }

    public static ki3[] f(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, ki3[] ki3VarArr) {
        ki3 ki3Var;
        String str;
        if (byteArrayInputStream.available() == 0) {
            return new ki3[0];
        }
        if (i == ki3VarArr.length) {
            for (int i2 = 0; i2 < i; i2++) {
                xmh.d(2, byteArrayInputStream);
                String str2 = new String(xmh.b((int) xmh.d(2, byteArrayInputStream), byteArrayInputStream), StandardCharsets.UTF_8);
                long d = xmh.d(4, byteArrayInputStream);
                int d2 = (int) xmh.d(2, byteArrayInputStream);
                if (ki3VarArr.length > 0) {
                    int indexOf = str2.indexOf("!");
                    if (indexOf < 0) {
                        indexOf = str2.indexOf(":");
                    }
                    if (indexOf > 0) {
                        str = str2.substring(indexOf + 1);
                    } else {
                        str = str2;
                    }
                    for (int i3 = 0; i3 < ki3VarArr.length; i3++) {
                        if (ki3VarArr[i3].b.equals(str)) {
                            ki3Var = ki3VarArr[i3];
                            break;
                        }
                    }
                }
                ki3Var = null;
                if (ki3Var != null) {
                    ki3Var.d = d;
                    int[] c = c(byteArrayInputStream, d2);
                    if (Arrays.equals(bArr, rig.e)) {
                        ki3Var.e = d2;
                        ki3Var.h = c;
                    }
                } else {
                    rfe.b("Missing profile key: ".concat(str2));
                    return null;
                }
            }
            return ki3VarArr;
        }
        rfe.b("Mismatched number of dex files found in metadata");
        return null;
    }

    public static ki3[] g(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (Arrays.equals(bArr, rig.b)) {
            int d = (int) xmh.d(1, fileInputStream);
            byte[] c = xmh.c(fileInputStream, (int) xmh.d(4, fileInputStream), (int) xmh.d(4, fileInputStream));
            if (fileInputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(c);
                try {
                    ki3[] h = h(byteArrayInputStream, str, d);
                    byteArrayInputStream.close();
                    return h;
                } catch (Throwable th) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            rfe.b("Content found after the end of file");
            return null;
        }
        rfe.b("Unsupported version");
        return null;
    }

    public static ki3[] h(ByteArrayInputStream byteArrayInputStream, String str, int i) {
        int i2;
        int i3 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new ki3[0];
        }
        ki3[] ki3VarArr = new ki3[i];
        for (int i4 = 0; i4 < i; i4++) {
            int d = (int) xmh.d(2, byteArrayInputStream);
            ki3VarArr[i4] = new ki3(str, new String(xmh.b((int) xmh.d(2, byteArrayInputStream), byteArrayInputStream), StandardCharsets.UTF_8), xmh.d(4, byteArrayInputStream), d, (int) xmh.d(4, byteArrayInputStream), (int) xmh.d(4, byteArrayInputStream), new int[d], new TreeMap());
        }
        int i5 = 0;
        while (i5 < i) {
            ki3 ki3Var = ki3VarArr[i5];
            int available = byteArrayInputStream.available();
            int i6 = ki3Var.f;
            int i7 = ki3Var.g;
            TreeMap treeMap = ki3Var.i;
            int i8 = available - i6;
            int i9 = i3;
            while (byteArrayInputStream.available() > i8) {
                i9 += (int) xmh.d(2, byteArrayInputStream);
                treeMap.put(Integer.valueOf(i9), 1);
                int d2 = (int) xmh.d(2, byteArrayInputStream);
                while (d2 > 0) {
                    xmh.d(2, byteArrayInputStream);
                    int d3 = (int) xmh.d(1, byteArrayInputStream);
                    if (d3 != 6 && d3 != 7) {
                        while (d3 > 0) {
                            xmh.d(1, byteArrayInputStream);
                            int i10 = i3;
                            int i11 = i5;
                            for (int d4 = (int) xmh.d(1, byteArrayInputStream); d4 > 0; d4--) {
                                xmh.d(2, byteArrayInputStream);
                            }
                            d3--;
                            i3 = i10;
                            i5 = i11;
                        }
                    }
                    d2--;
                    i3 = i3;
                    i5 = i5;
                }
            }
            int i12 = i3;
            int i13 = i5;
            if (byteArrayInputStream.available() == i8) {
                ki3Var.h = c(byteArrayInputStream, ki3Var.e);
                BitSet valueOf = BitSet.valueOf(xmh.b((((i7 << 1) + 7) & (-8)) / 8, byteArrayInputStream));
                for (int i14 = i12; i14 < i7; i14++) {
                    if (valueOf.get(i14)) {
                        i2 = 2;
                    } else {
                        i2 = i12;
                    }
                    if (valueOf.get(i14 + i7)) {
                        i2 |= 4;
                    }
                    if (i2 != 0) {
                        Integer num = (Integer) treeMap.get(Integer.valueOf(i14));
                        if (num == null) {
                            num = Integer.valueOf(i12);
                        }
                        treeMap.put(Integer.valueOf(i14), Integer.valueOf(num.intValue() | i2));
                    }
                }
                i5 = i13 + 1;
                i3 = i12;
            } else {
                rfe.b("Read too much data during profile line parse");
                return null;
            }
        }
        return ki3VarArr;
    }

    public static boolean i(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, ki3[] ki3VarArr) {
        int i;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = rig.a;
        int i2 = 0;
        if (Arrays.equals(bArr, bArr2)) {
            ArrayList arrayList2 = new ArrayList(3);
            ArrayList arrayList3 = new ArrayList(3);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                xmh.f(byteArrayOutputStream2, ki3VarArr.length);
                int i3 = 2;
                for (ki3 ki3Var : ki3VarArr) {
                    xmh.e(byteArrayOutputStream2, ki3Var.c, 4);
                    xmh.e(byteArrayOutputStream2, ki3Var.d, 4);
                    xmh.e(byteArrayOutputStream2, ki3Var.g, 4);
                    String b2 = b(bArr2, ki3Var.a, ki3Var.b);
                    Charset charset = StandardCharsets.UTF_8;
                    int length2 = b2.getBytes(charset).length;
                    xmh.f(byteArrayOutputStream2, length2);
                    i3 = i3 + 14 + length2;
                    byteArrayOutputStream2.write(b2.getBytes(charset));
                }
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                if (i3 == byteArray.length) {
                    x4g x4gVar = new x4g(1, false, byteArray);
                    byteArrayOutputStream2.close();
                    arrayList2.add(x4gVar);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    int i4 = 0;
                    int i5 = 0;
                    while (i4 < ki3VarArr.length) {
                        try {
                            ki3 ki3Var2 = ki3VarArr[i4];
                            xmh.f(byteArrayOutputStream3, i4);
                            xmh.f(byteArrayOutputStream3, ki3Var2.e);
                            i5 = i5 + 4 + (ki3Var2.e << 1);
                            int[] iArr = ki3Var2.h;
                            int length3 = iArr.length;
                            int i6 = i2;
                            while (i2 < length3) {
                                int i7 = iArr[i2];
                                xmh.f(byteArrayOutputStream3, i7 - i6);
                                i2++;
                                i6 = i7;
                            }
                            i4++;
                            i2 = 0;
                        } finally {
                        }
                    }
                    int i8 = 2;
                    byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
                    if (i5 == byteArray2.length) {
                        x4g x4gVar2 = new x4g(3, true, byteArray2);
                        byteArrayOutputStream3.close();
                        arrayList2.add(x4gVar2);
                        byteArrayOutputStream2 = new ByteArrayOutputStream();
                        int i9 = 0;
                        int i10 = 0;
                        while (i9 < ki3VarArr.length) {
                            try {
                                ki3 ki3Var3 = ki3VarArr[i9];
                                int i11 = 0;
                                for (Map.Entry entry : ki3Var3.i.entrySet()) {
                                    i11 |= ((Integer) entry.getValue()).intValue();
                                }
                                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                                k(byteArrayOutputStream4, ki3Var3);
                                byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                                byteArrayOutputStream4.close();
                                ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                                l(byteArrayOutputStream5, ki3Var3);
                                byte[] byteArray4 = byteArrayOutputStream5.toByteArray();
                                byteArrayOutputStream5.close();
                                xmh.f(byteArrayOutputStream2, i9);
                                int length4 = byteArray3.length + 2 + byteArray4.length;
                                int i12 = i10 + 6;
                                ArrayList arrayList4 = arrayList3;
                                xmh.e(byteArrayOutputStream2, length4, 4);
                                xmh.f(byteArrayOutputStream2, i11);
                                byteArrayOutputStream2.write(byteArray3);
                                byteArrayOutputStream2.write(byteArray4);
                                i10 = i12 + length4;
                                i9++;
                                arrayList3 = arrayList4;
                            } finally {
                            }
                        }
                        ArrayList arrayList5 = arrayList3;
                        byte[] byteArray5 = byteArrayOutputStream2.toByteArray();
                        if (i10 == byteArray5.length) {
                            x4g x4gVar3 = new x4g(4, true, byteArray5);
                            byteArrayOutputStream2.close();
                            arrayList2.add(x4gVar3);
                            long size = 12 + (arrayList2.size() << 4);
                            xmh.e(byteArrayOutputStream, arrayList2.size(), 4);
                            int i13 = 0;
                            while (i13 < arrayList2.size()) {
                                x4g x4gVar4 = (x4g) arrayList2.get(i13);
                                int i14 = x4gVar4.a;
                                byte[] bArr3 = x4gVar4.b;
                                if (i14 != 1) {
                                    if (i14 != i8) {
                                        if (i14 != 3) {
                                            if (i14 != 4) {
                                                if (i14 == 5) {
                                                    i = 4;
                                                } else {
                                                    throw null;
                                                }
                                            } else {
                                                i = 3;
                                            }
                                        } else {
                                            i = 2;
                                        }
                                    } else {
                                        i = 1;
                                    }
                                } else {
                                    i = 0;
                                }
                                xmh.e(byteArrayOutputStream, i, 4);
                                xmh.e(byteArrayOutputStream, size, 4);
                                if (x4gVar4.c) {
                                    long length5 = bArr3.length;
                                    byte[] a2 = xmh.a(bArr3);
                                    arrayList = arrayList5;
                                    arrayList.add(a2);
                                    xmh.e(byteArrayOutputStream, a2.length, 4);
                                    xmh.e(byteArrayOutputStream, length5, 4);
                                    length = a2.length;
                                } else {
                                    arrayList = arrayList5;
                                    arrayList.add(bArr3);
                                    xmh.e(byteArrayOutputStream, bArr3.length, 4);
                                    xmh.e(byteArrayOutputStream, 0L, 4);
                                    length = bArr3.length;
                                }
                                size += length;
                                i13++;
                                arrayList5 = arrayList;
                                i8 = 2;
                            }
                            ArrayList arrayList6 = arrayList5;
                            for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                                byteArrayOutputStream.write((byte[]) arrayList6.get(i15));
                            }
                            return true;
                        }
                        throw new IllegalStateException("Expected size " + i10 + ", does not match actual size " + byteArray5.length);
                    }
                    throw new IllegalStateException("Expected size " + i5 + ", does not match actual size " + byteArray2.length);
                }
                throw new IllegalStateException("Expected size " + i3 + ", does not match actual size " + byteArray.length);
            } finally {
                try {
                    byteArrayOutputStream2.close();
                } catch (Throwable th) {
                    th.addSuppressed(th);
                }
            }
        }
        byte[] bArr4 = rig.b;
        if (Arrays.equals(bArr, bArr4)) {
            byte[] a3 = a(ki3VarArr, bArr4);
            xmh.e(byteArrayOutputStream, ki3VarArr.length, 1);
            xmh.e(byteArrayOutputStream, a3.length, 4);
            byte[] a4 = xmh.a(a3);
            xmh.e(byteArrayOutputStream, a4.length, 4);
            byteArrayOutputStream.write(a4);
            return true;
        }
        byte[] bArr5 = rig.d;
        if (Arrays.equals(bArr, bArr5)) {
            xmh.e(byteArrayOutputStream, ki3VarArr.length, 1);
            for (ki3 ki3Var4 : ki3VarArr) {
                String b3 = b(bArr5, ki3Var4.a, ki3Var4.b);
                Charset charset2 = StandardCharsets.UTF_8;
                xmh.f(byteArrayOutputStream, b3.getBytes(charset2).length);
                xmh.f(byteArrayOutputStream, ki3Var4.h.length);
                xmh.e(byteArrayOutputStream, ki3Var4.i.size() << 2, 4);
                xmh.e(byteArrayOutputStream, ki3Var4.c, 4);
                byteArrayOutputStream.write(b3.getBytes(charset2));
                for (Integer num : ki3Var4.i.keySet()) {
                    xmh.f(byteArrayOutputStream, num.intValue());
                    xmh.f(byteArrayOutputStream, 0);
                }
                for (int i16 : ki3Var4.h) {
                    xmh.f(byteArrayOutputStream, i16);
                }
            }
            return true;
        }
        byte[] bArr6 = rig.c;
        if (Arrays.equals(bArr, bArr6)) {
            byte[] a5 = a(ki3VarArr, bArr6);
            xmh.e(byteArrayOutputStream, ki3VarArr.length, 1);
            xmh.e(byteArrayOutputStream, a5.length, 4);
            byte[] a6 = xmh.a(a5);
            xmh.e(byteArrayOutputStream, a6.length, 4);
            byteArrayOutputStream.write(a6);
            return true;
        }
        byte[] bArr7 = rig.e;
        if (Arrays.equals(bArr, bArr7)) {
            xmh.f(byteArrayOutputStream, ki3VarArr.length);
            for (ki3 ki3Var5 : ki3VarArr) {
                String str = ki3Var5.a;
                TreeMap treeMap = ki3Var5.i;
                String b4 = b(bArr7, str, ki3Var5.b);
                Charset charset3 = StandardCharsets.UTF_8;
                xmh.f(byteArrayOutputStream, b4.getBytes(charset3).length);
                xmh.f(byteArrayOutputStream, treeMap.size());
                xmh.f(byteArrayOutputStream, ki3Var5.h.length);
                xmh.e(byteArrayOutputStream, ki3Var5.c, 4);
                byteArrayOutputStream.write(b4.getBytes(charset3));
                for (Integer num2 : treeMap.keySet()) {
                    xmh.f(byteArrayOutputStream, num2.intValue());
                }
                for (int i17 : ki3Var5.h) {
                    xmh.f(byteArrayOutputStream, i17);
                }
            }
            return true;
        }
        return false;
    }

    public static void j(ByteArrayOutputStream byteArrayOutputStream, ki3 ki3Var, String str) {
        Charset charset = StandardCharsets.UTF_8;
        xmh.f(byteArrayOutputStream, str.getBytes(charset).length);
        xmh.f(byteArrayOutputStream, ki3Var.e);
        xmh.e(byteArrayOutputStream, ki3Var.f, 4);
        xmh.e(byteArrayOutputStream, ki3Var.c, 4);
        xmh.e(byteArrayOutputStream, ki3Var.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void k(ByteArrayOutputStream byteArrayOutputStream, ki3 ki3Var) {
        byte[] bArr = new byte[(((ki3Var.g << 1) + 7) & (-8)) / 8];
        for (Map.Entry entry : ki3Var.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int i = intValue / 8;
                bArr[i] = (byte) (bArr[i] | (1 << (intValue % 8)));
            }
            if ((intValue2 & 4) != 0) {
                int i2 = intValue + ki3Var.g;
                int i3 = i2 / 8;
                bArr[i3] = (byte) (bArr[i3] | (1 << (i2 % 8)));
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void l(ByteArrayOutputStream byteArrayOutputStream, ki3 ki3Var) {
        int i = 0;
        for (Map.Entry entry : ki3Var.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                xmh.f(byteArrayOutputStream, intValue - i);
                xmh.f(byteArrayOutputStream, 0);
                i = intValue;
            }
        }
    }
}
