package defpackage;

import android.graphics.PointF;
import androidx.car.app.model.CarIcon;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
public final class sf1 implements oz3 {
    public static final sf1 c = new sf1(new int[]{1, 2});
    public final byte a = 1;
    public int[] b;

    public sf1(String str, Charset charset) {
        byte[] bytes;
        int i;
        int i2;
        nz3 nz3Var = new nz3(str, charset);
        int i3 = 0;
        int i4 = -1;
        if (!str.isEmpty()) {
            CharsetEncoder[] charsetEncoderArr = nz3Var.a;
            if (charsetEncoderArr.length != 1) {
                int length = str.length();
                wt7[][] wt7VarArr = (wt7[][]) Array.newInstance(wt7.class, length + 1, charsetEncoderArr.length);
                c(str, nz3Var, wt7VarArr, 0, null);
                for (int i5 = 1; i5 <= length; i5++) {
                    for (int i6 = 0; i6 < charsetEncoderArr.length; i6++) {
                        wt7 wt7Var = wt7VarArr[i5][i6];
                        if (wt7Var != null && i5 < length) {
                            c(str, nz3Var, wt7VarArr, i5, wt7Var);
                        }
                    }
                    for (int i7 = 0; i7 < charsetEncoderArr.length; i7++) {
                        wt7VarArr[i5 - 1][i7] = null;
                    }
                }
                int i8 = Integer.MAX_VALUE;
                for (int i9 = 0; i9 < charsetEncoderArr.length; i9++) {
                    wt7 wt7Var2 = wt7VarArr[length][i9];
                    if (wt7Var2 != null && (i2 = wt7Var2.f) < i8) {
                        i4 = i9;
                        i8 = i2;
                    }
                }
                if (i4 >= 0) {
                    ArrayList arrayList = new ArrayList();
                    wt7 wt7Var3 = wt7VarArr[length][i4];
                    while (wt7Var3 != null) {
                        wt7 wt7Var4 = wt7Var3.e;
                        int i10 = wt7Var3.d;
                        if (wt7Var3.c) {
                            arrayList.add(0, 1000);
                        } else {
                            byte b = wt7Var3.b;
                            int i11 = wt7Var3.a;
                            if (b == 2) {
                                bytes = str.substring(i11, i11 + 2).getBytes(charsetEncoderArr[i10].charset());
                            } else {
                                bytes = String.valueOf(str.charAt(i11)).getBytes(charsetEncoderArr[i10].charset());
                            }
                            for (int length2 = bytes.length - 1; length2 >= 0; length2--) {
                                arrayList.add(0, Integer.valueOf(bytes[length2] & 255));
                            }
                        }
                        if (wt7Var4 == null) {
                            i = 0;
                        } else {
                            i = wt7Var4.d;
                        }
                        if (i != i10) {
                            arrayList.add(0, Integer.valueOf(jn1.a(charsetEncoderArr[i10].charset()).a[0] + 256));
                        }
                        wt7Var3 = wt7Var4;
                    }
                    int size = arrayList.size();
                    int[] iArr = new int[size];
                    while (i3 < size) {
                        iArr[i3] = ((Integer) arrayList.get(i3)).intValue();
                        i3++;
                    }
                    this.b = iArr;
                    return;
                }
                dld.b(qz6.n("Failed to encode \"", str, "\""));
                throw null;
            }
        }
        this.b = new int[str.length()];
        while (i3 < this.b.length) {
            char charAt = str.charAt(i3);
            int[] iArr2 = this.b;
            if (charAt == 65535) {
                charAt = 1000;
            }
            iArr2[i3] = charAt;
            i3++;
        }
    }

    public static void c(java.lang.String r13, defpackage.nz3 r14, defpackage.wt7[][] r15, int r16, defpackage.wt7 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sf1.c(java.lang.String, nz3, wt7[][], int, wt7):void");
    }

    public static float[] d(ArrayList arrayList) {
        float f;
        int i;
        int i2;
        float f2;
        double d;
        double d2;
        double[] dArr;
        ArrayList arrayList2;
        float f3;
        float f4;
        int i3;
        float f5;
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            f = 255.0f;
            if (i5 >= size) {
                break;
            }
            PointF pointF = (PointF) arrayList.get(i5);
            pointF.x *= 255.0f;
            pointF.y *= 255.0f;
            i5++;
        }
        int size2 = arrayList.size();
        int i6 = 1;
        double d3 = 1.0d;
        if (size2 > 0 && size2 != 1) {
            char c2 = 2;
            double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, size2, 3);
            double[] dArr3 = new double[size2];
            double[] dArr4 = dArr2[0];
            dArr4[1] = 1.0d;
            double d4 = 0.0d;
            dArr4[0] = 0.0d;
            dArr4[2] = 0.0d;
            int i7 = 1;
            while (true) {
                i3 = size2 - 1;
                if (i7 >= i3) {
                    break;
                }
                PointF pointF2 = (PointF) arrayList.get(i7 - 1);
                PointF pointF3 = (PointF) arrayList.get(i7);
                int i8 = i7 + 1;
                double d5 = d3;
                PointF pointF4 = (PointF) arrayList.get(i8);
                double[] dArr5 = dArr2[i7];
                char c3 = c2;
                float f6 = pointF3.x;
                double d6 = d4;
                int i9 = i4;
                int i10 = i6;
                double d7 = f6 - pointF2.x;
                dArr5[i9] = d7 / 6.0d;
                float f7 = pointF4.x;
                float f8 = f;
                dArr5[i10] = (f7 - f5) / 3.0d;
                double d8 = f7 - f6;
                dArr5[c3] = d8 / 6.0d;
                float f9 = pointF4.y;
                float f10 = pointF3.y;
                dArr3[i7] = ((f9 - f10) / d8) - ((f10 - pointF2.y) / d7);
                i7 = i8;
                c2 = c3;
                d3 = d5;
                d4 = d6;
                i4 = i9;
                i6 = i10;
                f = f8;
            }
            i = i4;
            i2 = i6;
            f2 = f;
            d = d3;
            char c4 = c2;
            double d9 = d4;
            d2 = 6.0d;
            dArr3[i] = d9;
            dArr3[i3] = d9;
            double[] dArr6 = dArr2[i3];
            dArr6[i2] = d;
            dArr6[i] = d9;
            dArr6[c4] = d9;
            for (int i11 = i2; i11 < size2; i11++) {
                double[] dArr7 = dArr2[i11];
                double d10 = dArr7[i];
                int i12 = i11 - 1;
                double[] dArr8 = dArr2[i12];
                double d11 = d10 / dArr8[i2];
                dArr7[i2] = dArr7[i2] - (dArr8[c4] * d11);
                dArr7[i] = d9;
                dArr3[i11] = dArr3[i11] - (d11 * dArr3[i12]);
            }
            for (int i13 = size2 - 2; i13 >= 0; i13--) {
                double[] dArr9 = dArr2[i13];
                double d12 = dArr9[c4];
                int i14 = i13 + 1;
                double[] dArr10 = dArr2[i14];
                double d13 = d12 / dArr10[i2];
                dArr9[i2] = dArr9[i2] - (dArr10[i] * d13);
                dArr9[c4] = d9;
                dArr3[i13] = dArr3[i13] - (d13 * dArr3[i14]);
            }
            dArr = new double[size2];
            for (int i15 = i; i15 < size2; i15++) {
                dArr[i15] = dArr3[i15] / dArr2[i15][i2];
            }
        } else {
            i = 0;
            i2 = 1;
            f2 = 255.0f;
            d = 1.0d;
            d2 = 6.0d;
            dArr = null;
        }
        int length = dArr.length;
        if (length < i2) {
            arrayList2 = null;
            f3 = 0.0f;
        } else {
            arrayList2 = new ArrayList(length + 1);
            int i16 = i;
            while (i16 < length - 1) {
                PointF pointF5 = (PointF) arrayList.get(i16);
                int i17 = i16 + 1;
                PointF pointF6 = (PointF) arrayList.get(i17);
                int i18 = (int) pointF5.x;
                while (true) {
                    float f11 = pointF6.x;
                    if (i18 < ((int) f11)) {
                        float f12 = i18;
                        PointF pointF7 = pointF5;
                        double d14 = f11 - pointF5.x;
                        double d15 = (f12 - f4) / d14;
                        double d16 = d - d15;
                        int i19 = length;
                        double[] dArr11 = dArr;
                        float f13 = (float) (((((((d15 * d15) * d15) - d15) * dArr11[i17]) + ((((d16 * d16) * d16) - d16) * dArr11[i16])) * ((d14 * d14) / d2)) + (pointF6.y * d15) + (pointF7.y * d16));
                        if (f13 > f2) {
                            f13 = f2;
                        } else if (f13 < 0.0f) {
                            f13 = 0.0f;
                        }
                        arrayList2.add(new PointF(f12, f13));
                        i18++;
                        dArr = dArr11;
                        pointF5 = pointF7;
                        length = i19;
                    }
                }
                i16 = i17;
            }
            f3 = 0.0f;
            arrayList2.add((PointF) w50.g(1, arrayList));
        }
        int i20 = i;
        float f14 = ((PointF) arrayList2.get(i20)).x;
        if (f14 > f3) {
            for (int i21 = (int) f14; i21 >= 0; i21--) {
                arrayList2.add(i20, new PointF(i21, f3));
            }
        }
        float f15 = ((PointF) w50.g(1, arrayList2)).x;
        if (f15 < f2) {
            for (int i22 = ((int) f15) + 1; i22 <= 255; i22++) {
                arrayList2.add(new PointF(i22, f2));
            }
        }
        float[] fArr = new float[arrayList2.size()];
        int size3 = arrayList2.size();
        while (i20 < size3) {
            PointF pointF8 = (PointF) arrayList2.get(i20);
            float sqrt = (float) Math.sqrt(Math.pow(pointF8.x - pointF8.y, 2.0d));
            if (pointF8.x > pointF8.y) {
                sqrt = -sqrt;
            }
            fArr[i20] = sqrt;
            i20++;
        }
        return fArr;
    }

    @Override
    public final int a(int i) {
        int[] iArr = this.b;
        if (i >= 0 && i < iArr.length) {
            if (b(i)) {
                return iArr[i] - 256;
            }
            po6.j(kl4.p(i, "value at ", " is not an ECI but a character"));
            return 0;
        }
        bv3.d(String.valueOf(i));
        return 0;
    }

    @Override
    public final boolean b(int i) {
        if (i >= 0) {
            int[] iArr = this.b;
            if (i < iArr.length) {
                int i2 = iArr[i];
                if (i2 > 255 && i2 <= 999) {
                    return true;
                }
                return false;
            }
        }
        bv3.d(String.valueOf(i));
        return false;
    }

    @Override
    public final char charAt(int i) {
        int[] iArr = this.b;
        if (i >= 0 && i < iArr.length) {
            if (!b(i)) {
                if (i >= 0 && i < iArr.length) {
                    int i2 = iArr[i];
                    if (i2 == 1000) {
                        return (char) 65535;
                    }
                    return (char) i2;
                }
                bv3.d(String.valueOf(i));
                return (char) 0;
            }
            po6.j(kl4.p(i, "value at ", " is not a character but an ECI"));
            return (char) 0;
        }
        bv3.d(String.valueOf(i));
        return (char) 0;
    }

    public final void e(CarIcon carIcon) {
        if (carIcon != null && carIcon.getType() == 1) {
            IconCompat icon = carIcon.getIcon();
            if (icon != null) {
                int i = icon.i();
                for (int i2 : this.b) {
                    if (i == i2) {
                        if (i == 4 && !"content".equalsIgnoreCase(icon.j().getScheme())) {
                            po6.i(icon, "Unsupported URI scheme for: ");
                            return;
                        }
                        return;
                    }
                }
                po6.j(ayb.i(i, "Custom icon type is not allowed: "));
                return;
            }
            dld.b("Custom icon does not have a backing IconCompat");
        }
    }

    @Override
    public final int length() {
        return this.b.length;
    }

    @Override
    public final CharSequence subSequence(int i, int i2) {
        if (i >= 0 && i <= i2 && i2 <= this.b.length) {
            StringBuilder sb = new StringBuilder();
            while (i < i2) {
                if (!b(i)) {
                    sb.append(charAt(i));
                    i++;
                } else {
                    po6.j(kl4.p(i, "value at ", " is not a character but an ECI"));
                    return null;
                }
            }
            return sb;
        }
        bv3.d(String.valueOf(i));
        return null;
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < this.b.length; i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    if (b(i)) {
                        sb.append("ECI(");
                        sb.append(a(i));
                        sb.append(')');
                    } else if (charAt(i) < 128) {
                        sb.append('\'');
                        sb.append(charAt(i));
                        sb.append('\'');
                    } else {
                        sb.append((int) charAt(i));
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public sf1() {
    }

    public sf1(int[] iArr) {
        this.b = iArr;
    }
}
