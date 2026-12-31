package defpackage;
public abstract class tog {
    public static ClassLoader a;
    public static Thread b;
    public static final String[] c = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};
    public static final int[] d = {44100, 48000, 32000};
    public static final int[] e = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};
    public static final int[] f = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};
    public static final int[] g = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};
    public static final int[] h = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};
    public static final int[] i = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    public static int a(int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if ((i2 & (-2097152)) != -2097152 || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0 || (i5 = (i2 >>> 12) & 15) == 0 || i5 == 15 || (i6 = (i2 >>> 10) & 3) == 3) {
            return -1;
        }
        int i9 = d[i6];
        if (i3 == 2) {
            i9 /= 2;
        } else if (i3 == 0) {
            i9 /= 4;
        }
        int i10 = (i2 >>> 9) & 1;
        if (i4 == 3) {
            if (i3 == 3) {
                i8 = e[i5 - 1];
            } else {
                i8 = f[i5 - 1];
            }
            return dd8.f(i8, 12, i9, i10) << 2;
        }
        if (i3 == 3) {
            if (i4 == 2) {
                i7 = g[i5 - 1];
            } else {
                i7 = h[i5 - 1];
            }
        } else {
            i7 = i[i5 - 1];
        }
        int i11 = 144;
        if (i3 == 3) {
            return dd8.f(i7, 144, i9, i10);
        }
        if (i4 == 1) {
            i11 = 72;
        }
        return dd8.f(i11, i7, i9, i10);
    }

    public static synchronized java.lang.ClassLoader b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tog.b():java.lang.ClassLoader");
    }
}
