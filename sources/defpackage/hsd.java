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
public abstract class hsd {
    public static final byte[] a = {112, 114, 111, 0};
    public static final byte[] b = {112, 114, 109, 0};

    public static byte[] a(th3[] th3VarArr, byte[] bArr) {
        int i = 0;
        for (th3 th3Var : th3VarArr) {
            i += ((((th3Var.g << 1) + 7) & (-8)) / 8) + b(bArr, th3Var.a, th3Var.b).getBytes(StandardCharsets.UTF_8).length + 16 + (th3Var.e << 1) + th3Var.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i);
        if (Arrays.equals(bArr, jsd.c)) {
            for (th3 th3Var2 : th3VarArr) {
                j(byteArrayOutputStream, th3Var2, b(bArr, th3Var2.a, th3Var2.b));
                l(byteArrayOutputStream, th3Var2);
                int[] iArr = th3Var2.h;
                int length = iArr.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    int i4 = iArr[i2];
                    ove.f(byteArrayOutputStream, i4 - i3);
                    i2++;
                    i3 = i4;
                }
                k(byteArrayOutputStream, th3Var2);
            }
        } else {
            for (th3 th3Var3 : th3VarArr) {
                j(byteArrayOutputStream, th3Var3, b(bArr, th3Var3.a, th3Var3.b));
            }
            for (th3 th3Var4 : th3VarArr) {
                l(byteArrayOutputStream, th3Var4);
                int[] iArr2 = th3Var4.h;
                int length2 = iArr2.length;
                int i5 = 0;
                int i6 = 0;
                while (i5 < length2) {
                    int i7 = iArr2[i5];
                    ove.f(byteArrayOutputStream, i7 - i6);
                    i5++;
                    i6 = i7;
                }
                k(byteArrayOutputStream, th3Var4);
            }
        }
        if (byteArrayOutputStream.size() == i) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i);
    }

    public static String b(byte[] bArr, String str, String str2) {
        Object obj;
        byte[] bArr2 = jsd.e;
        boolean equals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = jsd.d;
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
                    return o40.l(new StringBuilder(str), (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : ":", str2);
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
            i2 += (int) ove.d(2, byteArrayInputStream);
            iArr[i3] = i2;
        }
        return iArr;
    }

    public static th3[] d(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, th3[] th3VarArr) {
        byte[] bArr3 = jsd.f;
        if (Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(jsd.a, bArr2)) {
                if (Arrays.equals(bArr, bArr3)) {
                    int d = (int) ove.d(1, fileInputStream);
                    byte[] c = ove.c(fileInputStream, (int) ove.d(4, fileInputStream), (int) ove.d(4, fileInputStream));
                    if (fileInputStream.read() <= 0) {
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(c);
                        try {
                            th3[] e = e(byteArrayInputStream, d, th3VarArr);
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
                    vrb.b("Content found after the end of file");
                    return null;
                }
                vrb.b("Unsupported meta version");
                return null;
            }
            vrb.b("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        } else if (Arrays.equals(bArr, jsd.g)) {
            int d2 = (int) ove.d(2, fileInputStream);
            byte[] c2 = ove.c(fileInputStream, (int) ove.d(4, fileInputStream), (int) ove.d(4, fileInputStream));
            if (fileInputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(c2);
                try {
                    th3[] f = f(byteArrayInputStream2, bArr2, d2, th3VarArr);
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
            vrb.b("Content found after the end of file");
            return null;
        } else {
            vrb.b("Unsupported meta version");
            return null;
        }
    }

    public static th3[] e(ByteArrayInputStream byteArrayInputStream, int i, th3[] th3VarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new th3[0];
        }
        if (i == th3VarArr.length) {
            String[] strArr = new String[i];
            int[] iArr = new int[i];
            for (int i2 = 0; i2 < i; i2++) {
                iArr[i2] = (int) ove.d(2, byteArrayInputStream);
                strArr[i2] = new String(ove.b((int) ove.d(2, byteArrayInputStream), byteArrayInputStream), StandardCharsets.UTF_8);
            }
            for (int i3 = 0; i3 < i; i3++) {
                th3 th3Var = th3VarArr[i3];
                if (th3Var.b.equals(strArr[i3])) {
                    int i4 = iArr[i3];
                    th3Var.e = i4;
                    th3Var.h = c(byteArrayInputStream, i4);
                } else {
                    vrb.b("Order of dexfiles in metadata did not match baseline");
                    return null;
                }
            }
            return th3VarArr;
        }
        vrb.b("Mismatched number of dex files found in metadata");
        return null;
    }

    public static th3[] f(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, th3[] th3VarArr) {
        th3 th3Var;
        String str;
        if (byteArrayInputStream.available() == 0) {
            return new th3[0];
        }
        if (i == th3VarArr.length) {
            for (int i2 = 0; i2 < i; i2++) {
                ove.d(2, byteArrayInputStream);
                String str2 = new String(ove.b((int) ove.d(2, byteArrayInputStream), byteArrayInputStream), StandardCharsets.UTF_8);
                long d = ove.d(4, byteArrayInputStream);
                int d2 = (int) ove.d(2, byteArrayInputStream);
                if (th3VarArr.length > 0) {
                    int indexOf = str2.indexOf("!");
                    if (indexOf < 0) {
                        indexOf = str2.indexOf(":");
                    }
                    if (indexOf > 0) {
                        str = str2.substring(indexOf + 1);
                    } else {
                        str = str2;
                    }
                    for (int i3 = 0; i3 < th3VarArr.length; i3++) {
                        if (th3VarArr[i3].b.equals(str)) {
                            th3Var = th3VarArr[i3];
                            break;
                        }
                    }
                }
                th3Var = null;
                if (th3Var != null) {
                    th3Var.d = d;
                    int[] c = c(byteArrayInputStream, d2);
                    if (Arrays.equals(bArr, jsd.e)) {
                        th3Var.e = d2;
                        th3Var.h = c;
                    }
                } else {
                    vrb.b("Missing profile key: ".concat(str2));
                    return null;
                }
            }
            return th3VarArr;
        }
        vrb.b("Mismatched number of dex files found in metadata");
        return null;
    }

    public static th3[] g(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (Arrays.equals(bArr, jsd.b)) {
            int d = (int) ove.d(1, fileInputStream);
            byte[] c = ove.c(fileInputStream, (int) ove.d(4, fileInputStream), (int) ove.d(4, fileInputStream));
            if (fileInputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(c);
                try {
                    th3[] h = h(byteArrayInputStream, str, d);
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
            vrb.b("Content found after the end of file");
            return null;
        }
        vrb.b("Unsupported version");
        return null;
    }

    public static th3[] h(ByteArrayInputStream byteArrayInputStream, String str, int i) {
        int i2;
        int i3 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new th3[0];
        }
        th3[] th3VarArr = new th3[i];
        for (int i4 = 0; i4 < i; i4++) {
            int d = (int) ove.d(2, byteArrayInputStream);
            th3VarArr[i4] = new th3(str, new String(ove.b((int) ove.d(2, byteArrayInputStream), byteArrayInputStream), StandardCharsets.UTF_8), ove.d(4, byteArrayInputStream), d, (int) ove.d(4, byteArrayInputStream), (int) ove.d(4, byteArrayInputStream), new int[d], new TreeMap());
        }
        int i5 = 0;
        while (i5 < i) {
            th3 th3Var = th3VarArr[i5];
            int available = byteArrayInputStream.available();
            int i6 = th3Var.f;
            int i7 = th3Var.g;
            TreeMap treeMap = th3Var.i;
            int i8 = available - i6;
            int i9 = i3;
            while (byteArrayInputStream.available() > i8) {
                i9 += (int) ove.d(2, byteArrayInputStream);
                treeMap.put(Integer.valueOf(i9), 1);
                int d2 = (int) ove.d(2, byteArrayInputStream);
                while (d2 > 0) {
                    ove.d(2, byteArrayInputStream);
                    int d3 = (int) ove.d(1, byteArrayInputStream);
                    if (d3 != 6 && d3 != 7) {
                        while (d3 > 0) {
                            ove.d(1, byteArrayInputStream);
                            int i10 = i3;
                            int i11 = i5;
                            for (int d4 = (int) ove.d(1, byteArrayInputStream); d4 > 0; d4--) {
                                ove.d(2, byteArrayInputStream);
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
                th3Var.h = c(byteArrayInputStream, th3Var.e);
                BitSet valueOf = BitSet.valueOf(ove.b((((i7 << 1) + 7) & (-8)) / 8, byteArrayInputStream));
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
                vrb.b("Read too much data during profile line parse");
                return null;
            }
        }
        return th3VarArr;
    }

    public static boolean i(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, th3[] th3VarArr) {
        int i;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = jsd.a;
        int i2 = 0;
        if (Arrays.equals(bArr, bArr2)) {
            ArrayList arrayList2 = new ArrayList(3);
            ArrayList arrayList3 = new ArrayList(3);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                ove.f(byteArrayOutputStream2, th3VarArr.length);
                int i3 = 2;
                for (th3 th3Var : th3VarArr) {
                    ove.e(byteArrayOutputStream2, th3Var.c, 4);
                    ove.e(byteArrayOutputStream2, th3Var.d, 4);
                    ove.e(byteArrayOutputStream2, th3Var.g, 4);
                    String b2 = b(bArr2, th3Var.a, th3Var.b);
                    Charset charset = StandardCharsets.UTF_8;
                    int length2 = b2.getBytes(charset).length;
                    ove.f(byteArrayOutputStream2, length2);
                    i3 = i3 + 14 + length2;
                    byteArrayOutputStream2.write(b2.getBytes(charset));
                }
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                if (i3 == byteArray.length) {
                    ned nedVar = new ned(1, false, byteArray);
                    byteArrayOutputStream2.close();
                    arrayList2.add(nedVar);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    int i4 = 0;
                    int i5 = 0;
                    while (i4 < th3VarArr.length) {
                        try {
                            th3 th3Var2 = th3VarArr[i4];
                            ove.f(byteArrayOutputStream3, i4);
                            ove.f(byteArrayOutputStream3, th3Var2.e);
                            i5 = i5 + 4 + (th3Var2.e << 1);
                            int[] iArr = th3Var2.h;
                            int length3 = iArr.length;
                            int i6 = i2;
                            while (i2 < length3) {
                                int i7 = iArr[i2];
                                ove.f(byteArrayOutputStream3, i7 - i6);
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
                        ned nedVar2 = new ned(3, true, byteArray2);
                        byteArrayOutputStream3.close();
                        arrayList2.add(nedVar2);
                        byteArrayOutputStream2 = new ByteArrayOutputStream();
                        int i9 = 0;
                        int i10 = 0;
                        while (i9 < th3VarArr.length) {
                            try {
                                th3 th3Var3 = th3VarArr[i9];
                                int i11 = 0;
                                for (Map.Entry entry : th3Var3.i.entrySet()) {
                                    i11 |= ((Integer) entry.getValue()).intValue();
                                }
                                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                                k(byteArrayOutputStream4, th3Var3);
                                byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                                byteArrayOutputStream4.close();
                                ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                                l(byteArrayOutputStream5, th3Var3);
                                byte[] byteArray4 = byteArrayOutputStream5.toByteArray();
                                byteArrayOutputStream5.close();
                                ove.f(byteArrayOutputStream2, i9);
                                int length4 = byteArray3.length + 2 + byteArray4.length;
                                int i12 = i10 + 6;
                                ArrayList arrayList4 = arrayList3;
                                ove.e(byteArrayOutputStream2, length4, 4);
                                ove.f(byteArrayOutputStream2, i11);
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
                            ned nedVar3 = new ned(4, true, byteArray5);
                            byteArrayOutputStream2.close();
                            arrayList2.add(nedVar3);
                            long size = 12 + (arrayList2.size() << 4);
                            ove.e(byteArrayOutputStream, arrayList2.size(), 4);
                            int i13 = 0;
                            while (i13 < arrayList2.size()) {
                                ned nedVar4 = (ned) arrayList2.get(i13);
                                int i14 = nedVar4.a;
                                byte[] bArr3 = nedVar4.b;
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
                                ove.e(byteArrayOutputStream, i, 4);
                                ove.e(byteArrayOutputStream, size, 4);
                                if (nedVar4.c) {
                                    long length5 = bArr3.length;
                                    byte[] a2 = ove.a(bArr3);
                                    arrayList = arrayList5;
                                    arrayList.add(a2);
                                    ove.e(byteArrayOutputStream, a2.length, 4);
                                    ove.e(byteArrayOutputStream, length5, 4);
                                    length = a2.length;
                                } else {
                                    arrayList = arrayList5;
                                    arrayList.add(bArr3);
                                    ove.e(byteArrayOutputStream, bArr3.length, 4);
                                    ove.e(byteArrayOutputStream, 0L, 4);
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
        byte[] bArr4 = jsd.b;
        if (Arrays.equals(bArr, bArr4)) {
            byte[] a3 = a(th3VarArr, bArr4);
            ove.e(byteArrayOutputStream, th3VarArr.length, 1);
            ove.e(byteArrayOutputStream, a3.length, 4);
            byte[] a4 = ove.a(a3);
            ove.e(byteArrayOutputStream, a4.length, 4);
            byteArrayOutputStream.write(a4);
            return true;
        }
        byte[] bArr5 = jsd.d;
        if (Arrays.equals(bArr, bArr5)) {
            ove.e(byteArrayOutputStream, th3VarArr.length, 1);
            for (th3 th3Var4 : th3VarArr) {
                String b3 = b(bArr5, th3Var4.a, th3Var4.b);
                Charset charset2 = StandardCharsets.UTF_8;
                ove.f(byteArrayOutputStream, b3.getBytes(charset2).length);
                ove.f(byteArrayOutputStream, th3Var4.h.length);
                ove.e(byteArrayOutputStream, th3Var4.i.size() << 2, 4);
                ove.e(byteArrayOutputStream, th3Var4.c, 4);
                byteArrayOutputStream.write(b3.getBytes(charset2));
                for (Integer num : th3Var4.i.keySet()) {
                    ove.f(byteArrayOutputStream, num.intValue());
                    ove.f(byteArrayOutputStream, 0);
                }
                for (int i16 : th3Var4.h) {
                    ove.f(byteArrayOutputStream, i16);
                }
            }
            return true;
        }
        byte[] bArr6 = jsd.c;
        if (Arrays.equals(bArr, bArr6)) {
            byte[] a5 = a(th3VarArr, bArr6);
            ove.e(byteArrayOutputStream, th3VarArr.length, 1);
            ove.e(byteArrayOutputStream, a5.length, 4);
            byte[] a6 = ove.a(a5);
            ove.e(byteArrayOutputStream, a6.length, 4);
            byteArrayOutputStream.write(a6);
            return true;
        }
        byte[] bArr7 = jsd.e;
        if (Arrays.equals(bArr, bArr7)) {
            ove.f(byteArrayOutputStream, th3VarArr.length);
            for (th3 th3Var5 : th3VarArr) {
                String str = th3Var5.a;
                TreeMap treeMap = th3Var5.i;
                String b4 = b(bArr7, str, th3Var5.b);
                Charset charset3 = StandardCharsets.UTF_8;
                ove.f(byteArrayOutputStream, b4.getBytes(charset3).length);
                ove.f(byteArrayOutputStream, treeMap.size());
                ove.f(byteArrayOutputStream, th3Var5.h.length);
                ove.e(byteArrayOutputStream, th3Var5.c, 4);
                byteArrayOutputStream.write(b4.getBytes(charset3));
                for (Integer num2 : treeMap.keySet()) {
                    ove.f(byteArrayOutputStream, num2.intValue());
                }
                for (int i17 : th3Var5.h) {
                    ove.f(byteArrayOutputStream, i17);
                }
            }
            return true;
        }
        return false;
    }

    public static void j(ByteArrayOutputStream byteArrayOutputStream, th3 th3Var, String str) {
        Charset charset = StandardCharsets.UTF_8;
        ove.f(byteArrayOutputStream, str.getBytes(charset).length);
        ove.f(byteArrayOutputStream, th3Var.e);
        ove.e(byteArrayOutputStream, th3Var.f, 4);
        ove.e(byteArrayOutputStream, th3Var.c, 4);
        ove.e(byteArrayOutputStream, th3Var.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void k(ByteArrayOutputStream byteArrayOutputStream, th3 th3Var) {
        byte[] bArr = new byte[(((th3Var.g << 1) + 7) & (-8)) / 8];
        for (Map.Entry entry : th3Var.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int i = intValue / 8;
                bArr[i] = (byte) (bArr[i] | (1 << (intValue % 8)));
            }
            if ((intValue2 & 4) != 0) {
                int i2 = intValue + th3Var.g;
                int i3 = i2 / 8;
                bArr[i3] = (byte) (bArr[i3] | (1 << (i2 % 8)));
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void l(ByteArrayOutputStream byteArrayOutputStream, th3 th3Var) {
        int i = 0;
        for (Map.Entry entry : th3Var.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                ove.f(byteArrayOutputStream, intValue - i);
                ove.f(byteArrayOutputStream, 0);
                i = intValue;
            }
        }
    }
}
