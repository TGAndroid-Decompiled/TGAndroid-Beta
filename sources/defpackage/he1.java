package defpackage;

import androidx.car.app.model.CarIcon;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
public final class he1 implements yv3 {
    public static final he1 c = new he1(new int[]{1, 2});
    public final byte a = 1;
    public final int[] b;

    public he1(String str, Charset charset) {
        int i;
        int i2;
        xv3 xv3Var = new xv3(str, charset);
        CharsetEncoder[] charsetEncoderArr = xv3Var.a;
        int i3 = 0;
        int i4 = -1;
        if (charsetEncoderArr.length == 1) {
            this.b = new int[str.length()];
            while (i3 < this.b.length) {
                char charAt = str.charAt(i3);
                int[] iArr = this.b;
                if (charAt == 65535) {
                    charAt = 1000;
                }
                iArr[i3] = charAt;
                i3++;
            }
            return;
        }
        int length = str.length();
        um7[][] um7VarArr = (um7[][]) Array.newInstance(um7.class, length + 1, charsetEncoderArr.length);
        c(str, xv3Var, um7VarArr, 0, null);
        for (int i5 = 1; i5 <= length; i5++) {
            for (int i6 = 0; i6 < charsetEncoderArr.length; i6++) {
                um7 um7Var = um7VarArr[i5][i6];
                if (um7Var != null && i5 < length) {
                    c(str, xv3Var, um7VarArr, i5, um7Var);
                }
            }
            for (int i7 = 0; i7 < charsetEncoderArr.length; i7++) {
                um7VarArr[i5 - 1][i7] = null;
            }
        }
        int i8 = Integer.MAX_VALUE;
        for (int i9 = 0; i9 < charsetEncoderArr.length; i9++) {
            um7 um7Var2 = um7VarArr[length][i9];
            if (um7Var2 != null && (i2 = um7Var2.d) < i8) {
                i4 = i9;
                i8 = i2;
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList = new ArrayList();
            um7 um7Var3 = um7VarArr[length][i4];
            while (um7Var3 != null) {
                um7 um7Var4 = um7Var3.c;
                int i10 = um7Var3.b;
                char c2 = um7Var3.a;
                if (c2 == 1000) {
                    arrayList.add(0, 1000);
                } else {
                    byte[] bytes = String.valueOf(c2).getBytes(charsetEncoderArr[i10].charset());
                    for (int length2 = bytes.length - 1; length2 >= 0; length2--) {
                        arrayList.add(0, Integer.valueOf(bytes[length2] & 255));
                    }
                }
                if (um7Var4 == null) {
                    i = 0;
                } else {
                    i = um7Var4.b;
                }
                if (i != i10) {
                    arrayList.add(0, Integer.valueOf(vl1.a(charsetEncoderArr[i10].charset()).a[0] + 256));
                }
                um7Var3 = um7Var4;
            }
            int size = arrayList.size();
            int[] iArr2 = new int[size];
            while (i3 < size) {
                iArr2[i3] = ((Integer) arrayList.get(i3)).intValue();
                i3++;
            }
            this.b = iArr2;
            return;
        }
        prb.b(io4.x("Failed to encode \"", str, "\""));
        throw null;
    }

    public static void c(String str, xv3 xv3Var, um7[][] um7VarArr, int i, um7 um7Var) {
        char charAt = str.charAt(i);
        CharsetEncoder[] charsetEncoderArr = xv3Var.a;
        int length = charsetEncoderArr.length;
        int i2 = xv3Var.b;
        if (i2 >= 0 && (charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt)))) {
            length = i2 + 1;
        } else {
            i2 = 0;
        }
        while (i2 < length) {
            if (charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt))) {
                um7 um7Var2 = new um7(charAt, xv3Var, i2, um7Var);
                um7[] um7VarArr2 = um7VarArr[i + 1];
                um7 um7Var3 = um7VarArr2[i2];
                if (um7Var3 == null || um7Var3.d > um7Var2.d) {
                    um7VarArr2[i2] = um7Var2;
                }
            }
            i2++;
        }
    }

    @Override
    public final int a(int i) {
        if (i >= 0) {
            int[] iArr = this.b;
            if (i < iArr.length) {
                if (b(i)) {
                    return iArr[i] - 256;
                }
                gi6.j(io4.n(i, "value at ", " is not an ECI but a character"));
                return 0;
            }
        }
        vu3.g(String.valueOf(i));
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
        vu3.g(String.valueOf(i));
        return false;
    }

    @Override
    public final char charAt(int i) {
        if (i >= 0) {
            int[] iArr = this.b;
            if (i < iArr.length) {
                if (!b(i)) {
                    if (i >= 0 && i < iArr.length) {
                        int i2 = iArr[i];
                        if (i2 == 1000) {
                            return (char) 65535;
                        }
                        return (char) i2;
                    }
                    vu3.g(String.valueOf(i));
                    return (char) 0;
                }
                gi6.j(io4.n(i, "value at ", " is not a character but an ECI"));
                return (char) 0;
            }
        }
        vu3.g(String.valueOf(i));
        return (char) 0;
    }

    public final void d(CarIcon carIcon) {
        if (carIcon != null && carIcon.getType() == 1) {
            IconCompat icon = carIcon.getIcon();
            if (icon != null) {
                int i = icon.i();
                for (int i2 : this.b) {
                    if (i == i2) {
                        if (i == 4 && !"content".equalsIgnoreCase(icon.j().getScheme())) {
                            gi6.i(icon, "Unsupported URI scheme for: ");
                            return;
                        }
                        return;
                    }
                }
                gi6.j(ps9.j(i, "Custom icon type is not allowed: "));
                return;
            }
            prb.b("Custom icon does not have a backing IconCompat");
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
                    gi6.j(io4.n(i, "value at ", " is not a character but an ECI"));
                    return null;
                }
            }
            return sb;
        }
        vu3.g(String.valueOf(i));
        return null;
    }

    public final String toString() {
        switch (this.a) {
            case 1:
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

    public he1(int[] iArr) {
        this.b = iArr;
    }
}
